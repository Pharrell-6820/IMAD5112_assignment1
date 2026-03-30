# IMAD5112_assignment1
Assignment1
IMAD5112 Assignment 1 – Welcome App
===================================

Overview
--------
This Android app demonstrates basic UI layout and activity navigation using Kotlin and XML. It features a WelcomeActivity screen with interactive buttons and a MainActivity that users can navigate to. The app is built using ConstraintLayout for flexible UI positioning and follows best practices for Android development.

File Structure
--------------
app/
├── src/
│   ├── main/
│   │   ├── java/.../WelcomeActivity.kt
│   │   ├── java/.../MainActivity.kt
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_welcome.xml
│   │   │   │   ├── activity_main.xml

activity_welcome.xml
--------------------
This XML file defines the layout for the welcome screen. It uses ConstraintLayout to position elements responsively.

Key Components:
- TextView (@+id/suggestionText)
  Displays a welcome message or suggestion to the user.

- Button 1 (@+id/startButton)
  - android:text="Start"
  - android:backgroundTint="#030AC5"
  - Navigates to MainActivity when clicked.

- Button 2 (@+id/resetButton)
  - android:text="Reset"
  - android:backgroundTint="#FF5252"
  - Clears or resets the suggestion text.

Each element is anchored using constraints like:
  app:layout_constraintStart_toStartOf="parent"
  app:layout_constraintTop_toTopOf="parent"

WelcomeActivity.kt
------------------
This Kotlin file controls the logic for the welcome screen.

Key Functions:
- onCreate()
  - Sets the layout using setContentView(R.layout.activity_welcome)
  - Initializes buttons and text views using findViewById

- Start Button Listener
  - Uses Intent to launch MainActivity

- Reset Button Listener
  - Clears the suggestionText using setText("")

Example snippet:
val startButton = findViewById<Button>(R.id.startButton)
startButton.setOnClickListener {
    val intent = Intent(this, MainActivity::class.java)
    startActivity(intent)
}

How to Run
----------
1. Open the project in Android Studio.
2. Connect a device or use an emulator.
3. Click Run ▶️ to launch the app.
4. The welcome screen appears with two buttons:
   - Start: navigates to the main screen.
   - Reset: clears the welcome message.

System Context
--------------
This app was developed and tested in a virtual lab environment using Remote Desktop Connection. The development tools include Android Studio, GitHub for version control, and Microsoft Edge for documentation editing. The desktop environment also includes Spotify, WhatsApp, and Windows Explorer, which were open during development.
