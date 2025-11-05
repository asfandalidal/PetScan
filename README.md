# 🐾 PetScan — Cat vs Dog Image Classifier

**PetScan** is an Android application built using **Jetpack Compose** and **TensorFlow Lite (TFLite)** that identifies whether an image is of a **cat** or a **dog**.
Users can either **capture a photo** using the camera or **choose from gallery**, and the app will instantly classify the image.

---

## ✨ Features

* 📸 Capture image from camera
* 🖼️ Pick photo from gallery
* 🧠 TensorFlow Lite model for real-time inference
* ⚡ Built with Jetpack Compose + Kotlin
* 💡 Simple, modern UI with instant results

---

## 🏗️ Tech Stack

* **Language:** Kotlin
* **UI:** Jetpack Compose
* **ML Framework:** TensorFlow Lite
* **Architecture:** MVVM
* **Minimum SDK:** 24

---

## 📂 Project Structure

```
app/
 ├── ui/                # Compose UI screens
 ├── viewmodel/         # ViewModel (PetScanViewModel)
 ├── tflite/            # TensorFlow Lite model (.tflite, labels.txt)
 ├── MainActivity.kt
 └── build.gradle
```

---

## ⚙️ Setup Instructions

1. **Clone the repository:**

   ```bash
   git clone https://github.com/yourusername/PetScan.git
   cd PetScan
   ```

2. **Open in Android Studio**

    * Android Studio → *Open Project* → Select the `PetScan` folder.

3. **Add your TensorFlow Lite model**

    * Place your model file (`model.tflite`) in:

      ```
      app/src/main/assets/
      ```
    * Also include a `labels.txt` file.

4. **Build and Run**

    * Connect your device or emulator.
    * Click ▶️ **Run App** in Android Studio.

---

## 🧠 How It Works

1. User selects or captures an image.
2. The app loads it into a TensorFlow Lite interpreter.
3. Model outputs a prediction (Dog 🐶 or Cat 🐱).
4. Result is displayed on the screen.

## 📚 Future Improvements

* Add confidence score
* Support more animals
* Integrate online dataset for retraining
