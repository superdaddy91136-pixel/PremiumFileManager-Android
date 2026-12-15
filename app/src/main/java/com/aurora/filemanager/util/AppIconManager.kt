package com.aurora.filemanager.util

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import androidx.annotation.AnyRes
import androidx.annotation.DrawableRes
import com.aurora.filemanager.R

enum class AppIconCategory(val title: String) {
    CLASSIC("Classic & Blue"),
    METALLIC("Gold & Warm"),
    ACCENT("Vibrant"),
    SEASONAL("Seasonal")
}

/**
 * Represents each selectable launcher icon backed by an `<activity-alias>` in AndroidManifest.xml.
 */
enum class AppIconPreset(
    val id: String,
    val displayName: String,
    val aliasName: String,
    val category: AppIconCategory,
    @AnyRes val mipmapRes: Int,
    @DrawableRes val bgDrawableRes: Int,
    @DrawableRes val fgDrawableRes: Int? = null
) {
    DEFAULT(
        id = "default",
        displayName = "Aurora Default",
        aliasName = "LauncherDefault",
        category = AppIconCategory.CLASSIC,
        mipmapRes = R.mipmap.ic_launcher,
        bgDrawableRes = R.drawable.ic_launcher_background,
        fgDrawableRes = null
    ),
    BLUE_MEDIA(
        id = "blue_media",
        displayName = "Media Vault",
        aliasName = "LauncherBlueMedia",
        category = AppIconCategory.CLASSIC,
        mipmapRes = R.mipmap.ic_launcher_blue_media,
        bgDrawableRes = R.drawable.ic_bg_blue_media,
        fgDrawableRes = R.drawable.ic_fg_blue_media
    ),
    BLUE_MATTE(
        id = "blue_matte",
        displayName = "Obsidian Blue",
        aliasName = "LauncherBlueMatte",
        category = AppIconCategory.CLASSIC,
        mipmapRes = R.mipmap.ic_launcher_blue_matte,
        bgDrawableRes = R.drawable.ic_bg_blue_matte,
        fgDrawableRes = R.drawable.ic_fg_blue_matte
    ),
    BLUE_OBSIDIAN(
        id = "blue_obsidian",
        displayName = "Midnight Blue",
        aliasName = "LauncherBlueObsidian",
        category = AppIconCategory.CLASSIC,
        mipmapRes = R.mipmap.ic_launcher_blue_obsidian,
        bgDrawableRes = R.drawable.ic_bg_blue_obsidian,
        fgDrawableRes = R.drawable.ic_fg_blue_obsidian
    ),
    BLUE_NEBULA(
        id = "blue_nebula",
        displayName = "Nebula Blue",
        aliasName = "LauncherBlueNebula",
        category = AppIconCategory.CLASSIC,
        mipmapRes = R.mipmap.ic_launcher_blue_nebula,
        bgDrawableRes = R.drawable.ic_bg_blue_nebula,
        fgDrawableRes = R.drawable.ic_fg_blue_nebula
    ),
    BLUE_ROYAL(
        id = "blue_royal",
        displayName = "Royal Blue",
        aliasName = "LauncherBlueRoyal",
        category = AppIconCategory.CLASSIC,
        mipmapRes = R.mipmap.ic_launcher_blue_royal,
        bgDrawableRes = R.drawable.ic_bg_blue_royal,
        fgDrawableRes = R.drawable.ic_fg_blue_royal
    ),
    GOLD_SLATE(
        id = "gold_slate",
        displayName = "Slate Gold",
        aliasName = "LauncherGoldSlate",
        category = AppIconCategory.METALLIC,
        mipmapRes = R.mipmap.ic_launcher_gold_slate,
        bgDrawableRes = R.drawable.ic_bg_gold_slate,
        fgDrawableRes = R.drawable.ic_fg_gold_slate
    ),
    AMBER_MATTE(
        id = "amber_matte",
        displayName = "Matte Amber",
        aliasName = "LauncherAmberMatte",
        category = AppIconCategory.METALLIC,
        mipmapRes = R.mipmap.ic_launcher_amber_matte,
        bgDrawableRes = R.drawable.ic_bg_amber_matte,
        fgDrawableRes = R.drawable.ic_fg_amber_matte
    ),
    GOLD_BLACK(
        id = "gold_black",
        displayName = "Onyx Gold",
        aliasName = "LauncherGoldBlack",
        category = AppIconCategory.METALLIC,
        mipmapRes = R.mipmap.ic_launcher_gold_black,
        bgDrawableRes = R.drawable.ic_bg_gold_black,
        fgDrawableRes = R.drawable.ic_fg_gold_black
    ),
    CRIMSON(
        id = "crimson",
        displayName = "Crimson Glass",
        aliasName = "LauncherCrimson",
        category = AppIconCategory.ACCENT,
        mipmapRes = R.mipmap.ic_launcher_crimson,
        bgDrawableRes = R.drawable.ic_bg_crimson,
        fgDrawableRes = R.drawable.ic_fg_crimson
    ),
    VIOLET(
        id = "violet",
        displayName = "Ultra Violet",
        aliasName = "LauncherViolet",
        category = AppIconCategory.ACCENT,
        mipmapRes = R.mipmap.ic_launcher_violet,
        bgDrawableRes = R.drawable.ic_bg_violet,
        fgDrawableRes = R.drawable.ic_fg_violet
    ),
    HALLOWEEN_ORANGE(
        id = "halloween_orange",
        displayName = "Spooky Amber",
        aliasName = "LauncherHalloweenOrange",
        category = AppIconCategory.SEASONAL,
        mipmapRes = R.mipmap.ic_launcher_halloween_orange,
        bgDrawableRes = R.drawable.ic_bg_halloween_orange,
        fgDrawableRes = R.drawable.ic_fg_halloween_orange
    ),
    HALLOWEEN_PURPLE(
        id = "halloween_purple",
        displayName = "Phantom Violet",
        aliasName = "LauncherHalloweenPurple",
        category = AppIconCategory.SEASONAL,
        mipmapRes = R.mipmap.ic_launcher_halloween_purple,
        bgDrawableRes = R.drawable.ic_bg_halloween_purple,
        fgDrawableRes = R.drawable.ic_fg_halloween_purple
    ),
    WINTER(
        id = "winter",
        displayName = "Winter Cabin",
        aliasName = "LauncherWinter",
        category = AppIconCategory.SEASONAL,
        mipmapRes = R.mipmap.ic_launcher_winter,
        bgDrawableRes = R.drawable.ic_bg_winter,
        fgDrawableRes = R.drawable.ic_fg_winter
    )
}

/**
 * Manages switching between launcher `<activity-alias>` components via [PackageManager].
 *
 * Always uses the manifest namespace (`com.aurora.filemanager`) for the class name and
 * `context.packageName` for the package so both debug (`.debug` suffix) and release builds resolve accurately.
 */
object AppIconManager {

    const val MANIFEST_NAMESPACE = "com.aurora.filemanager"

    fun fullClassNameFor(preset: AppIconPreset): String {
        return "$MANIFEST_NAMESPACE.${preset.aliasName}"
    }

    fun componentNameFor(packageName: String, preset: AppIconPreset): ComponentName {
        return ComponentName(packageName, fullClassNameFor(preset))
    }

    fun getActivePreset(context: Context): AppIconPreset {
        val pm = context.packageManager
        val pkg = context.packageName
        for (preset in AppIconPreset.entries) {
            val state = pm.getComponentEnabledSetting(componentNameFor(pkg, preset))
            if (state == PackageManager.COMPONENT_ENABLED_STATE_ENABLED) {
                return preset
            }
        }
        // LauncherDefault starts with android:enabled="true" (COMPONENT_ENABLED_STATE_DEFAULT)
        val defaultState = pm.getComponentEnabledSetting(componentNameFor(pkg, AppIconPreset.DEFAULT))
        return if (defaultState != PackageManager.COMPONENT_ENABLED_STATE_DISABLED) {
            AppIconPreset.DEFAULT
        } else {
            AppIconPreset.DEFAULT
        }
    }

    /**
     * Switches the active launcher icon to [target].
     * Enables [target] before disabling previous aliases to guarantee a launcher entry is always present.
     * Returns true if the icon changed, false if [target] was already active.
     */
    fun applyPreset(context: Context, target: AppIconPreset): Boolean {
        val current = getActivePreset(context)
        if (current == target) return false

        val pm = context.packageManager
        val pkg = context.packageName

        // Enable target first so the launcher never sees zero enabled MAIN/LAUNCHER components
        pm.setComponentEnabledSetting(
            componentNameFor(pkg, target),
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
            PackageManager.DONT_KILL_APP
        )

        for (preset in AppIconPreset.entries) {
            if (preset != target) {
                val component = componentNameFor(pkg, preset)
                val existingState = pm.getComponentEnabledSetting(component)
                if (existingState != PackageManager.COMPONENT_ENABLED_STATE_DISABLED) {
                    pm.setComponentEnabledSetting(
                        component,
                        PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                        PackageManager.DONT_KILL_APP
                    )
                }
            }
        }
        return true
    }
}
