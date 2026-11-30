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
| **Activity 3** | Tindahan Order App (Lab 1 of 4): Add the Views | [`Act3_ViewsAndParameters`](./Act3_ViewsAndParameters) | ✅ Completed |
| **Activity 4** | Tindahan Order App (Lab 2 of 5): Arrange It in Rows (`LinearLayout`) | [`Act4_Linear_Layout`](./Act4_Linear_Layout) | ✅ Completed |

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

<details>
<summary><strong>Activity 3: Tindahan Order App – Add the Views (Lab 1 of 4) — Click to show more</strong></summary>

* **Full README:** [Act3_ViewsAndParameters/README.md](./Act3_ViewsAndParameters/README.md)
* **Instructions DOCX:** [Lab1_Tindahan_Add_the_Views_Student_Copy.docx](./Act3_ViewsAndParameters/Lab1_Tindahan_Add_the_Views_Student_Copy.docx)
* **Date:** November 30, 2026

### My Store Details
* **Store Name:** Tindahan ni AJ
* **Product:** Itlog (`₱12.00`)
* **Delivery Fee:** `₱20`
* **Location & Hours (for later lab):** San Isidro · `6 am - 9 pm`

### What Was Done
* **Step A – Project Setup:** Configured `TindahanApp` in Java with package & `applicationId` set to `ph.edu.nu.jondiz.tindahan`.
* **Step B – Layout & Activity:** Replaced `activity_main.xml` with the Lab 1 `LinearLayout` view hierarchy and kept `MainActivity.java` as the default Android Studio template.
* **Step C – Views & Parameters:** Configured `TextView` (`txtStore`, `txtProduct`, `txtPrice`), `ImageView` (`imgProduct`), `EditText` (`edtQty` with `inputType="number"`), `CheckBox` (`chkDeliver`), and `Button` (`btnAdd`).
* **Make It Yours:** Customized `txtStore` (`Tindahan ni AJ`), `txtProduct` (`Itlog`), `txtPrice` (`₱12.00`), and `chkDeliver` (`Deliver to my house (+₱20)`).

### XML Layout (`Act3_ViewsAndParameters/app/src/main/res/layout/activity_main.xml`)

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:background="#F7F5EF">

    <!-- EXAMPLE: this TextView is done for you -->
    <TextView
        android:id="@+id/txtStore"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Tindahan ni AJ"
        android:textSize="24sp"
        android:textStyle="bold"
        android:textColor="#1B2A56" />

    <LinearLayout
        android:id="@+id/content"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:padding="24dp">

        <ImageView
            android:id="@+id/imgProduct"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:src="@mipmap/ic_launcher"
            android:contentDescription="Product photo" />

        <TextView
            android:id="@+id/txtProduct"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Itlog"
            android:textSize="20sp" />

        <TextView
            android:id="@+id/txtPrice"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="₱12.00"
            android:textSize="18sp"
            android:textColor="#8A6A0E" />

        <EditText
            android:id="@+id/edtQty"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:hint="Quantity"
            android:inputType="number" />

        <CheckBox
            android:id="@+id/chkDeliver"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Deliver to my house (+₱20)" />

        <Button
            android:id="@+id/btnAdd"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Add to Order" />

    </LinearLayout>

</LinearLayout>
```

</details>

<details>
<summary><strong>Activity 4: Tindahan Order App – Arrange It in Rows (Lab 2 of 5) — Click to show more</strong></summary>

* **Full README:** [Act4_Linear_Layout/README.md](./Act4_Linear_Layout/README.md)
* **Instructions DOCX:** [Lab_Tindahan_Arrange_It_in_Rows_Student_Copy.docx](./Act4_Linear_Layout/Lab_Tindahan_Arrange_It_in_Rows_Student_Copy.docx)
* **Date:** November 30, 2026

### What Was Done
* **Step A & B – Nested `LinearLayout` Rows:** Replaced the `content` `LinearLayout` with 3 horizontal rows inside the vertical `content` container while keeping `txtStore` (`Tindahan ni AJ`).
* **Step C – `layout_weight` & Row Structure:**
  * **Row 1 (Product):** `imgProduct` (`96dp × 96dp`) beside a nested vertical `LinearLayout` (`layout_width="0dp"`, `layout_weight="1"`) containing `txtProduct` and `txtPrice`.
  * **Row 2 (Quantity):** `btnMinus`, `edtQty`, and `btnPlus` sharing row width with `layout_width="0dp"` and weights `1 : 3 : 1`.
  * **Row 3 (Buttons):** `btnClear` and `btnAdd` sharing row width with `layout_width="0dp"` and weights `1 : 2`.
* **Make It Yours:**
  1. Restored `Itlog`, `₱12.00`, and `Deliver to my house (+₱20)`.
  2. Set `btnAdd` `layout_weight="2"` (twice as wide as `btnClear`).
  3. Set `edtQty` `layout_weight="3"` (three times as wide as `-` and `+`).
  4. Changed `edtQty` starting quantity `android:text` from `"1"` to `"2"`.

### XML Layout (`Act4_Linear_Layout/app/src/main/res/layout/activity_main.xml`)

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:background="#F7F5EF">

    <!-- EXAMPLE: this TextView is done for you -->
    <TextView
        android:id="@+id/txtStore"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Tindahan ni AJ"
        android:textSize="24sp"
        android:textStyle="bold"
        android:textColor="#1B2A56" />

    <LinearLayout
        android:id="@+id/content"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:padding="24dp">

        <!-- ROW 1: product (horizontal) -->
        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="horizontal"
            android:gravity="center_vertical">

            <ImageView
                android:id="@+id/imgProduct"
                android:layout_width="96dp"
                android:layout_height="96dp"
                android:src="@mipmap/ic_launcher"
                android:contentDescription="Product photo" />

            <LinearLayout
                android:layout_width="0dp"
                android:layout_height="wrap_content"
                android:layout_weight="1"
                android:layout_marginStart="16dp"
                android:orientation="vertical">

                <TextView
                    android:id="@+id/txtProduct"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="Itlog"
                    android:textSize="20sp" />

                <TextView
                    android:id="@+id/txtPrice"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="₱12.00"
                    android:textSize="18sp"
                    android:textColor="#8A6A0E" />

            </LinearLayout>
        </LinearLayout>

        <!-- ROW 2: quantity (horizontal, weights 1 : 3 : 1) -->
        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="16dp"
            android:orientation="horizontal">

            <Button
                android:id="@+id/btnMinus"
                android:layout_width="0dp"
                android:layout_height="wrap_content"
                android:layout_weight="1"
                android:text="-" />

            <EditText
                android:id="@+id/edtQty"
                android:layout_width="0dp"
                android:layout_height="wrap_content"
                android:layout_weight="3"
                android:gravity="center"
                android:text="2"
                android:hint="Quantity"
                android:inputType="number" />

            <Button
                android:id="@+id/btnPlus"
                android:layout_width="0dp"
                android:layout_height="wrap_content"
                android:layout_weight="1"
                android:text="+" />

        </LinearLayout>

        <CheckBox
            android:id="@+id/chkDeliver"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="8dp"
            android:text="Deliver to my house (+₱20)" />

        <!-- ROW 3: buttons (horizontal, weights 1 : 2) -->
        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="16dp"
            android:orientation="horizontal">

            <Button
                android:id="@+id/btnClear"
                android:layout_width="0dp"
                android:layout_height="wrap_content"
                android:layout_weight="1"
                android:text="Clear" />

            <Button
                android:id="@+id/btnAdd"
                android:layout_width="0dp"
                android:layout_height="wrap_content"
                android:layout_weight="2"
                android:layout_marginStart="8dp"
                android:text="Add to Order" />

        </LinearLayout>

    </LinearLayout>

</LinearLayout>
```

</details>
