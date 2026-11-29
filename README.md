# CTAPDEVL – Application Development and Emerging Technologies

Repository for Android Studio (Java + XML) hands-on laboratory activities for **CTAPDEVL**.

---

## 📋 Student & Course Information

* **Student Name:** Cesar S. Jondiz III
* **Course:** CTAPDEVL (App Development and Emerging Technologies)
* **Section:** INF25A
* **IDE & Language:** Android Studio · Java · XML Layouts

---

## 📂 Activities Overview

| Activity | Title | Folder | Status |
| :--- | :--- | :--- | :--- |
| **Activity 1** | Build Your "About Me" Screen | [`Act1_AboutMe`](./Act1_AboutMe) | ✅ Completed |
| **Activity 2** | Bug Hunt: Debugging Your About Me App | [`Act2_Debugging`](./Act2_Debugging) | ✅ Completed |

---

## 📱 Activity Details (Expand to View)

<details>
<summary><strong>Activity 1: Build Your "About Me" Screen — Click to show more</strong></summary>

* **Full README:** [Act1_AboutMe/README.md](./Act1_AboutMe/README.md)
* **Instructions PDF:** [About_Me_Screen_Hands-On_Activity.pdf](./Act1_AboutMe/About_Me_Screen_Hands-On_Activity.pdf)
* **Submission PDF:** [Jondiz_CesarIII_AboutMe.pdf](./Act1_AboutMe/Jondiz_CesarIII_AboutMe.pdf)
* **Date:** November 12, 2026

### What Was Done
* **Part A – Create the Android Project:** Created an **Empty Views Activity** project named `AboutMe` using **Java** (`com.example.aboutme`).
* **Part B – Explore Android Studio:** Navigated Project view (`Android`), Editor (`Code` / `Split` / `Design`), Run toolbar, and tool windows.
* **Part C – Build Your "About Me" Screen:**
  * Updated `TextView` in `app/src/main/res/layout/activity_main.xml` to `"Cesar S. Jondiz III!"`.
  * Styled with `android:textSize="30sp"`, `android:textColor="#FF0000"`, and `android:textStyle="bold"`.
  * Added `android:background="#F7F5EF"` to the root `ConstraintLayout` and kept all 4 parent constraints centered.

### XML Layout (`Act1_AboutMe/app/src/main/res/layout/activity_main.xml`)

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#F7F5EF"
    tools:context=".MainActivity">

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Cesar S. Jondiz III!"
        android:textColor="#FF0000"
        android:textSize="30sp"
        android:textStyle="bold"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />

</androidx.constraintlayout.widget.ConstraintLayout>
```

</details>

<details>
<summary><strong>Activity 2: Bug Hunt (Debugging Your About Me App) — Click to show more</strong></summary>

* **Full README:** [Act2_Debugging/README.md](./Act2_Debugging/README.md)
* **Instructions DOCX:** [HandsOn_BugHunt_AboutMe_Student_Copy.docx](./Act2_Debugging/HandsOn_BugHunt_AboutMe_Student_Copy.docx)
* **Submission PDF:** [Jondiz_CesarIII_Debugging.pdf](./Act2_Debugging/Jondiz_CesarIII_Debugging.pdf)
* **Date:** November 29, 2026

### What Was Done
* **Step A – Set Up the Tap Counter:**
  * Replaced `activity_main.xml` with a vertical `LinearLayout` displaying `txtName` (`Cesar Jondiz III`), `txtTaps` (`Taps: 0`), `btnTap` (`Tap Me`), and `btnReset` (`Reset`).
  * Added starter `MainActivity.java` code with `Log.d` logging and button click listeners.
* **Step B – Debug the App (3 Bugs Fixed):**
  1. **Bug #1 (Startup `NullPointerException` crash):** Moved `setContentView(R.layout.activity_main);` *before* `txtTaps = findViewById(R.id.txtTaps);` so views exist before searching for them.
  2. **Bug #2 (`Tap Me` stuck at `Taps: 01`):** Incremented `count = count + 1;` and displayed `txtTaps.setText("Taps: " + count);` instead of concatenating `"Taps: " + count + 1`.
  3. **Bug #3 (`Reset` didn't update screen):** Added `txtTaps.setText("Taps: " + count);` inside `btnReset.setOnClickListener(...)` after `count = 0;`.
* **Step C – Unique Application ID:**
  * Changed `applicationId` inside `defaultConfig` in `Act2_Debugging/app/build.gradle.kts` to `"ph.edu.nu.jondiz.aboutme"` while keeping `namespace = "com.example.aboutme"` unchanged.

### Java Code (`Act2_Debugging/app/src/main/java/com/example/aboutme/MainActivity.java`)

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

</details>
