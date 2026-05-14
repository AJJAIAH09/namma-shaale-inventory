package com.example.nammashaale.util

import com.example.nammashaale.model.AssetCategory

object RepairSuggestionHelper {

    fun getSuggestion(
        assetName: String,
        category: AssetCategory
    ): String {

        return when(category) {

            AssetCategory.LAB -> {
                "Check laboratory equipment parts and contact lab technician for $assetName."
            }

            AssetCategory.SPORTS -> {
                "Inspect sports equipment damage and replace damaged parts for $assetName."
            }

            AssetCategory.ELECTRONICS -> {
                "Restart device, inspect hardware, and contact IT support for $assetName."
            }
        }
    }
}