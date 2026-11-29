# CTAPDEVL - Activity 1: Build Your "About Me" Screen

An introductory Android application project built in Android Studio (Java + XML) to get familiar with the Android Studio workspace and customize the starting screen using `ConstraintLayout` and Design/XML attributes.

---

## 📋 Student & Course Information

* **Student Name:** Cesar S. Jondiz III
* **Course:** CTAPDEVL (App Development and Emerging Technologies)
* **Section:** INF25A
* **Submission Date:** November 12, 2026
* **Activity:** Hands-On Activity – Build Your "About Me" Screen

---

## 🛠️ Tech Stack & Environment

* **IDE:** Android Studio
* **Language:** Java
* **Template:** Empty Views Activity
* **UI Framework:** Android Views / XML Layouts (`androidx.constraintlayout.widget.ConstraintLayout`)
* **Target Emulator/Device:** Medium Phone API 37.0

---

## 📱 Instructions & Completion Status

### Part A – Create the Android Project ✅
* Created an **Empty Views Activity** project named `AboutMe` using **Java** (`com.example.aboutme`) and completed initial Gradle sync.

### Part B – Explore the Android Studio Window ✅
* Identified the Main menu, Project window (`Android` view), Editor (`Code` / `Split` / `Design`), Run button & device menu, and Tool window icons (`Logcat`, `Device Manager`).

### Part C – Build Your "About Me" Screen ✅
* **C1–C2 (Text):** Updated the `TextView` in `res/layout/activity_main.xml` to display `"Cesar S. Jondiz III!"`.
* **C3 (Styling):** Configured `android:textSize="30sp"`, `android:textColor="#FF0000"`, and `android:textStyle="bold"`.
* **C4–C5 (XML & Background):** Inspected the generated XML and added `android:background="#F7F5EF"` to the root `ConstraintLayout`.
* **C6 (Run):** Verified centered alignment (`app:layout_constraint*` to `parent`) and ran the app on the emulator.
* **+Bonus (Optional):** Second `TextView` for section/program was skipped (optional).

---

## 📄 XML Layout (`app/src/main/res/layout/activity_main.xml`)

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
