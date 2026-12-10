package com.example.mycity

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CityViewModel : ViewModel() {
    private val _places = MutableStateFlow(PlaceData.places)
    val places: StateFlow<List<Place>> = _places.asStateFlow()

    fun getPlacesByCategory(category: Category): List<Place> {
        return _places.value.filter { it.category == category }
    }
}