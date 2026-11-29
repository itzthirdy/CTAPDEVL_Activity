# CTAPDEVL - Activity 2: Bug Hunt (Debugging Your About Me App)

A hands-on Android debugging project built in Android Studio that transforms the "About Me" app into a **Tap Counter**, fixes three intentional bugs using Logcat and the Debugger, and assigns a unique `applicationId`.

---

## 📋 Student & Course Information

* **Student Name:** Cesar S. Jondiz III
* **Course:** CTAPDEVL (App Development and Emerging Technologies)
* **Section:** INF25A
* **Date:** November 29, 2026
* **Activity:** Hands-On Activity – Bug Hunt: Debugging Your About Me App

---

## 🛠️ Tech Stack & Environment

* **IDE:** Android Studio
* **Language:** Java
* **UI Framework:** Android Views / XML Layouts
* **Layout Manager:** `LinearLayout`
* **Target Emulator/Device:** Medium Phone API 37.0

---

## 📱 Instructions & Completion Status

### Step A – Set Up the Tap Counter ✅
* Replaced `res/layout/activity_main.xml` with a vertical `LinearLayout` containing `txtName` (`Cesar Jondiz III`), `txtTaps` (`Taps: 0`), `btnTap` (`Tap Me`), and `btnReset` (`Reset`).
* Added starter `MainActivity.java` click listeners and `Log.d` lifecycle/event logging.

### Step B – Debug the App (3 Bugs Fixed) ✅
1. **Bug #1 – App crashes immediately on launch (`NullPointerException`):**
   * **Cause:** `findViewById(R.id.txtTaps)` was called before `setContentView(R.layout.activity_main)`, so `txtTaps` was `null`.
   * **Fix:** Moved `setContentView(R.layout.activity_main);` before `txtTaps = findViewById(R.id.txtTaps);`.
2. **Bug #2 – Tapping `Tap Me` always displays `Taps: 01`:**
   * **Cause:** `count` was never incremented, and `"Taps: " + count + 1` concatenated strings left-to-right instead of adding `1`.
   * **Fix:** Updated `btnTap` listener to `count = count + 1;` followed by `txtTaps.setText("Taps: " + count);`.
3. **Bug #3 – `Reset` does not update the number on screen:**
   * **Cause:** `btnReset` set `count = 0;` in memory without updating `txtTaps`.
   * **Fix:** Added `txtTaps.setText("Taps: " + count);` inside `btnReset.setOnClickListener(...)`.

### Step C – Give Your App Its Own Application ID ✅
* Updated `applicationId` inside `defaultConfig` in `app/build.gradle.kts` from `"com.example.aboutme"` to `"ph.edu.nu.jondiz.aboutme"` while keeping `namespace = "com.example.aboutme"` unchanged.
* Synced Gradle and ran the app successfully.

---

## 📄 Key Modified Files

### `app/src/main/res/layout/activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:gravity="center"
    android:padding="24dp"
    android:background="#F7F5EF">

    <TextView
        android:id="@+id/txtName"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Cesar Jondiz III"
        android:textSize="30sp"
        android:textColor="#1B2A56"
        android:textStyle="bold" />

    <TextView
        android:id="@+id/txtTaps"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="24dp"
        android:text="Taps: 0"
        android:textSize="24sp" />

    <Button
        android:id="@+id/btnTap"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="16dp"
        android:text="Tap Me" />

    <Button
        android:id="@+id/btnReset"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Reset" />

</LinearLayout>
```

### `app/src/main/java/com/example/aboutme/MainActivity.java`

```java
package com.example.aboutme;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "Lifecycle";
    private int count = 0;
    private TextView txtTaps;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        txtTaps = findViewById(R.id.txtTaps);
        Log.d(TAG, "onCreate called");

        txtTaps.setText("Taps: " + count);

        Button btnTap = findViewById(R.id.btnTap);
        Button btnReset = findViewById(R.id.btnReset);

        btnTap.setOnClickListener(v -> {
            count = count + 1;
            txtTaps.setText("Taps: " + count);
            Log.d(TAG, "Tap pressed");
        });

        btnReset.setOnClickListener(v -> {
            count = 0;
            txtTaps.setText("Taps: " + count);
            Log.d(TAG, "Reset pressed");
        });
    }
}
```
