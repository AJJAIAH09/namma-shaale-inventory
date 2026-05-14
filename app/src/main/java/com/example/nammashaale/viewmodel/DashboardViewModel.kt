package com.example.nammashaale.viewmodel

import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class DashboardViewModel : ViewModel() {

    private val firestore = FirebaseFirestore.getInstance()

    private val _totalAssets = MutableStateFlow(0)
    val totalAssets: StateFlow<Int> = _totalAssets

    private val _repairAssets = MutableStateFlow(0)
    val repairAssets: StateFlow<Int> = _repairAssets

    private val _brokenAssets = MutableStateFlow(0)
    val brokenAssets: StateFlow<Int> = _brokenAssets

    init {
        loadDashboardData()
    }

    private fun loadDashboardData() {

        firestore.collection("assets")
            .addSnapshotListener { value, error ->

                if (error == null && value != null) {

                    val list = value.documents

                    // Total Assets
                    _totalAssets.value = list.size

                    // Needs Repair Count
                    _repairAssets.value =
                        list.count {

                            it.getString("condition")== "Needs Repair"
                        }

                    // Broken Count
                    _brokenAssets.value =
                        list.count {

                            it.getString("condition")== "Broken"
                        }
                }
            }
    }
}