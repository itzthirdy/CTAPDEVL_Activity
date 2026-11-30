# CTAPDEVL - Activity 3: Tindahan Order App (Lab 1 of 4 – Add the Views)

Lab 1 of a 4-part Android Studio project building a sari-sari store ordering app (**TindahanApp**) focused on Android Views and XML view parameters.

---

## 📋 Student & Course Information

* **Student Name:** Cesar S. Jondiz III
* **Course:** CTAPDEVL (App Development and Emerging Technologies)
* **Section:** INF25A
* **Date:** November 30, 2026
* **Activity:** Hands-On Activity (Lab 1 of 4) – Tindahan Order App: Add the Views

---

## 🛠️ Tech Stack & Environment

* **IDE:** Android Studio
* **Language:** Java
* **Package / Application ID:** `ph.edu.nu.jondiz.tindahan`
* **UI Framework:** Android Views / XML Layouts (`LinearLayout`)
* **Target Emulator/Device:** Medium Phone API 37.0

---

## 🏪 My Store Configuration

* **Store Name:** Tindahan ni AJ
* **Product:** Itlog
* **Price:** ₱12.00
* **Delivery Fee:** ₱20
* **Location & Store Hours (for Lab 4):** San Isidro · 6 am - 9 pm

---

## 📱 Instructions & Completion Status

### Step A – Project Setup ✅
* Configured `TindahanApp` in Java with package & `applicationId` set to `ph.edu.nu.jondiz.tindahan`.

### Step B – Copy the Layout ✅
* Updated `app/src/main/res/layout/activity_main.xml` with the Lab 1 `LinearLayout` starter layout.
* Kept `MainActivity.java` as the default Android Studio template preserving `R.id.main`.

### Step C – Views & Parameters ✅
* `TextView` (`txtStore`, `txtProduct`, `txtPrice`) — store name, product name, and price styling (`text`, `textSize`, `textStyle`, `textColor`)
* `ImageView` (`imgProduct`) — product image (`src`, `contentDescription`)
* `EditText` (`edtQty`) — numeric quantity field (`hint`, `inputType="number"`)
* `CheckBox` (`chkDeliver`) — delivery option toggle (`text`)
* `Button` (`btnAdd`) — `Add to Order` action button (`text`)

### Make It Yours ✅
* `txtStore` → `Tindahan ni AJ`
* `txtProduct` → `Itlog`
* `txtPrice` → `₱12.00`
* `chkDeliver` → `Deliver to my house (+₱20)`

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
