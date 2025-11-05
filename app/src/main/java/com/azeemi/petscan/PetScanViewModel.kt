package com.azeemi.petscan

import android.app.Application
import android.graphics.Bitmap
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.azeemi.petscan.utils.TFLiteClassifier
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PetScanViewModel(application: Application) : AndroidViewModel(application) {
    private val classifier = TFLiteClassifier(application.assets)

    private val _result = MutableStateFlow("Waiting...")
    val result: StateFlow<String> = _result

    fun classifyBitmap(bitmap: Bitmap) {
        viewModelScope.launch {
            val prob = withContext(Dispatchers.Default) { classifier.predict(bitmap) }
            val label = if (prob >= 0.5f) "Dog" else "Cat"
            _result.value = "$label (${String.format("%.2f", prob)})"
        }
    }

    override fun onCleared() {
        classifier.close()
        super.onCleared()
    }
}
