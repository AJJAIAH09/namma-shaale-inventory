package com.example.nammashaale.ui.navigation

sealed class Screen(val route: String) {

    object Dashboard : Screen("dashboard")

    object AddAsset : Screen("add_asset")

    object AssetList : Screen("asset_list")

    object Repair : Screen("repair")

    object Issue : Screen("issue")

    object Report : Screen("report")
}