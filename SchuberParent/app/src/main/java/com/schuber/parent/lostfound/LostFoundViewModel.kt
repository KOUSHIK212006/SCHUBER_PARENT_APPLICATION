package com.schuber.parent.lostfound

import android.os.Parcelable
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schuber.parent.common.Constants
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.parcelize.Parcelize

@Parcelize
data class LostItem(
    val id: String = "",
    val itemName: String = "",
    val description: String = "",
    val photoUrl: String? = null,
    val status: String = "REPORTED",   // REPORTED, FOUND, RETURNED
    val reportedDate: Long = System.currentTimeMillis(),
    val foundDate: Long? = null,
    val returnedDate: Long? = null,
    val childName: String = ""
) : Parcelable

class LostFoundViewModel : ViewModel() {

    private val _items = MutableLiveData<List<LostItem>>()
    val items: LiveData<List<LostItem>> = _items

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _reportSuccess = MutableLiveData<Boolean>()
    val reportSuccess: LiveData<Boolean> = _reportSuccess

    init { loadItems() }

    fun loadItems() {
        _isLoading.value = true
        viewModelScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            _items.value = listOf(
                LostItem("l1","Water Bottle","Blue Cello bottle with name sticker",null,"RETURNED",
                    System.currentTimeMillis()-86400000*3,System.currentTimeMillis()-86400000*2,System.currentTimeMillis()-86400000,"Arjun"),
                LostItem("l2","School Bag","Dark blue Wildcraft bag",null,"FOUND",
                    System.currentTimeMillis()-86400000,System.currentTimeMillis()-3600000,null,"Arjun"),
                LostItem("l3","Lunch Box","Red Superman lunch box",null,"REPORTED",
                    System.currentTimeMillis()-3600000,null,null,"Arjun"),
            )
            _isLoading.value = false
        }
    }

    fun reportItem(itemName: String, description: String, childName: String) {
        _isLoading.value = true
        viewModelScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            val newItem = LostItem(
                id = "l${System.currentTimeMillis()}",
                itemName = itemName,
                description = description,
                status = "REPORTED",
                childName = childName
            )
            val current = _items.value?.toMutableList() ?: mutableListOf()
            current.add(0, newItem)
            _items.value = current
            _isLoading.value = false
            _reportSuccess.value = true
        }
    }
}
