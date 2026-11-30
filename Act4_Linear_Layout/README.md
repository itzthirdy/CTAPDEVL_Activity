# CTAPDEVL - Activity 4: Tindahan Order App (Lab 2 of 5 – Arrange It in Rows)

Lab 2 of the **TindahanApp** sari-sari store ordering app, focused on nested `LinearLayout` rows and proportional sizing with `layout_weight`.

---

## 📋 Student & Course Information

* **Student Name:** Cesar S. Jondiz III
* **Course:** CTAPDEVL (App Development and Emerging Technologies)
* **Section:** INF25A
* **Date:** November 30, 2026
* **Activity:** Hands-On Activity (Lab 2 of 5) – Tindahan Order App: Arrange It in Rows

---

## 🛠️ Tech Stack & Environment

* **IDE:** Android Studio
* **Language:** Java
* **Package / Application ID:** `ph.edu.nu.jondiz.tindahan`
* **UI Framework:** Android Views / XML Layouts (`LinearLayout`, `layout_weight`)
* **Target Emulator/Device:** Medium Phone API 37.0

---

## 🏪 My Store Configuration

* **Store Name:** Tindahan ni AJ
* **Product:** Itlog
* **Price:** ₱12.00
* **Delivery Fee:** ₱20
* **Location & Store Hours (for later lab):** San Isidro · 6 am - 9 pm

---

## 📱 Instructions & Completion Status

### Step A – Continue `TindahanApp` ✅
* Continued from Lab 1 (`ph.edu.nu.jondiz.tindahan`), keeping `txtStore` (`Tindahan ni AJ`) above `content`.

### Step B – Copy the Rows ✅
* Replaced the `content` `LinearLayout` in `app/src/main/res/layout/activity_main.xml` with three nested horizontal rows inside the vertical `content` container.

### Step C – Nested `LinearLayout` & `layout_weight` ✅
* **Row 1 (Product):** Horizontal `LinearLayout` containing `imgProduct` (`96dp × 96dp`) beside a nested vertical `LinearLayout` (`layout_width="0dp"`, `layout_weight="1"`) holding `txtProduct` and `txtPrice`.
* **Row 2 (Quantity):** Horizontal `LinearLayout` containing `btnMinus`, `edtQty`, and `btnPlus` sharing space via `layout_width="0dp"` and `layout_weight`.
* **`chkDeliver`:** Placed vertically below Row 2.
* **Row 3 (Buttons):** Horizontal `LinearLayout` containing `btnClear` and `btnAdd`.

### Make It Yours ✅
1. Restored store details: `txtProduct` (`Itlog`), `txtPrice` (`₱12.00`), and `chkDeliver` (`Deliver to my house (+₱20)`).
2. Row 3 weights set to `1 : 2` (`btnClear` = `1`, `btnAdd` = `2`) so **Add to Order** is twice as wide as **Clear**.
3. Row 2 weights set to `1 : 3 : 1` (`btnMinus` = `1`, `edtQty` = `3`, `btnPlus` = `1`) so the quantity box is three times as wide as each `-` and `+` button.
4. Changed `edtQty` starting quantity `android:text` from `"1"` to `"2"`.

---

## 📄 XML Layout (`app/src/main/res/layout/activity_main.xml`)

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
