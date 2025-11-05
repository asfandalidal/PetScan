package com.azeemi.petscan.utils

import android.content.res.AssetFileDescriptor
import android.content.res.AssetManager
import android.graphics.Bitmap
import org.tensorflow.lite.Interpreter
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.channels.FileChannel

class TFLiteClassifier(assetManager: AssetManager, modelPath: String = "cat_dog_model.tflite") {
    private val interpreter: Interpreter

    init {
        val model = loadModelFile(assetManager, modelPath)
        val options = Interpreter.Options().setNumThreads(4)
        interpreter = Interpreter(model, options)
    }

    private fun loadModelFile(assetManager: AssetManager, path: String): ByteBuffer {
        val afd: AssetFileDescriptor = assetManager.openFd(path)
        val inputStream = FileInputStream(afd.fileDescriptor)
        val fileChannel: FileChannel = inputStream.channel
        val startOffset = afd.startOffset
        val declaredLength = afd.declaredLength
        val modelBuffer = fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength)
        modelBuffer.order(ByteOrder.nativeOrder())
        return modelBuffer
    }

    fun predict(bitmap: Bitmap): Float {
        val inputBuffer = convertBitmapToByteBuffer(bitmap)
        val output = Array(1) { FloatArray(1) }
        interpreter.run(inputBuffer, output)
        return output[0][0]
    }

    private fun convertBitmapToByteBuffer(bmp: Bitmap): ByteBuffer {
        val imgSize = 160
        val bytePerChannel = 4
        val buffer = ByteBuffer.allocateDirect(imgSize * imgSize * 3 * bytePerChannel)
        buffer.order(ByteOrder.nativeOrder())

        val scaled = Bitmap.createScaledBitmap(bmp, imgSize, imgSize, true)
        val intValues = IntArray(imgSize * imgSize)
        scaled.getPixels(intValues, 0, imgSize, 0, 0, imgSize, imgSize)

        var pixel = 0
        for (i in 0 until imgSize) {
            for (j in 0 until imgSize) {
                val v = intValues[pixel++]
                val r = ((v shr 16) and 0xFF) / 255.0f
                val g = ((v shr 8) and 0xFF) / 255.0f
                val b = (v and 0xFF) / 255.0f
                buffer.putFloat(r)
                buffer.putFloat(g)
                buffer.putFloat(b)
            }
        }
        buffer.rewind()
        return buffer
    }

    fun close() { interpreter.close() }
}