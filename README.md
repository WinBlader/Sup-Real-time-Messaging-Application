# 💬 Sup – Real-Time Messaging Application

<p align="center">
  <b>A modern real-time messaging application inspired by WhatsApp, built using Kotlin, Jetpack Compose, Firebase, and Material 3.</b>
</p>

---

## 📱 About the Project

**Sup** is a modern Android messaging application developed using the latest Android development technologies. It provides a clean and intuitive chat experience with real-time communication, phone number authentication, user profiles, and a beautiful Material 3 interface with Light and Dark themes.

The project follows the **MVVM architecture** and leverages **Jetpack Compose** for building responsive and declarative user interfaces.

---

## ✨ Features

### 🔐 Authentication
- 📲 Phone Number Authentication
- 🔑 OTP Verification
- 👤 User Registration
- 📝 User Profile Setup

### 💬 Messaging
- 💬 Real-time chat support
- 👥 Chat List
- 📨 Last message preview
- 🕒 Message timestamps
- 🔍 Search users by phone number
- ➕ Add new chat

### 👤 User Profile
- 📷 Profile image selection
- 😊 Display name
- 📝 Status message
- ☁️ Profile data stored in Firebase

### 🎨 User Interface
- 🌙 Light & Dark Mode
- 🎨 Material 3 Design
- ⚡ Jetpack Compose UI
- 📱 Responsive layouts
- 🚀 Modern Android UI components

### 📂 Additional Screens
- 💬 Chats
- 🔄 Updates
- 👥 Communities
- 📞 Calls
- ⚙️ Settings
- 👤 Profile Screen

---

# 🏗️ Architecture

This project follows the **MVVM (Model–View–ViewModel)** architecture.

```
Presentation
│
├── Screens
├── Components
├── ViewModels
│
Models
│
Firebase
│
Realtime Database
```

This architecture separates the UI from business logic, making the application easier to maintain and scale.

---

# 🛠️ Tech Stack

### Language
- Kotlin

### UI
- Jetpack Compose
- Material 3

### Architecture
- MVVM

### Dependency Injection
- Hilt

### Navigation
- Navigation Compose

### Backend
- Firebase Authentication
- Firebase Realtime Database

### Image Handling
- Coil
- Base64 Encoding/Decoding

### State Management
- StateFlow
- MutableState
- Remember
- Compose State

### Asynchronous Programming
- Kotlin Coroutines

---

# 📂 Project Structure

```
app
│
├── models
├── presentation
│   ├── chatbox
│   ├── homescreen
│   ├── callscreen
│   ├── communities
│   ├── updatescreen
│   ├── profilescreen
│   ├── navigation
│   ├── viewmodels
│   └── theme
│
├── utils
└── MainActivity
```

---

# 🔥 Firebase Services Used

✅ Firebase Authentication

- Phone Number Authentication
- OTP Verification

✅ Firebase Realtime Database

- User Profiles
- Chat List
- Messages
- User Data

---

# 🎯 Android Concepts Used

- Jetpack Compose
- Material 3
- MVVM
- Hilt Dependency Injection
- State Management
- Navigation Compose
- Firebase Authentication
- Firebase Realtime Database
- Coroutines
- Base64 Image Encoding
- Image Picker
- Kotlin Data Classes
- ViewModels
- StateFlow

---

# 📸 Screenshots

Add your screenshots inside the **screenshots/** folder.

Example:

```
screenshots/
│
├── splash.png
├── welcome.png
├── registration.png
├── home_light.png
├── home_dark.png
├── profile.png
├── chat.png
├── updates.png
├── communities.png
└── calls.png
```

Then display them like this:

```md
## Home Screen

![Home](screenshots/home_light.png)

## Dark Mode

![Dark](screenshots/home_dark.png)
```

---

# 🚀 Getting Started

### Clone the repository

```bash
git clone https://github.com/WinBlader/Sup-Real-time-Messaging-Application.git
```

### Open in Android Studio

Open the project in the latest version of Android Studio.

### Sync Gradle

Allow Gradle to download all required dependencies.

### Firebase Setup

1. Create a Firebase project.
2. Enable **Phone Authentication**.
3. Enable **Realtime Database**.
4. Add your `google-services.json` file to the `app/` directory.
5. Run the application.

---

# 📌 Future Improvements

- 📩 One-to-one real-time messaging
- 👥 Group chats
- 🎙️ Voice messages
- 📹 Video calling
- 📞 Voice calling
- 😀 Emoji & GIF support
- 📎 File sharing
- 📍 Location sharing
- ☁️ Firebase Cloud Storage integration
- 🔔 Push Notifications (FCM)
- ✉️ Read receipts
- ⌨️ Typing indicators
- 🌐 Offline message caching

---

# 🎓 Learning Outcomes

This project helped me gain practical experience with:

- Modern Android Development
- Kotlin Programming
- Jetpack Compose
- Firebase Integration
- MVVM Architecture
- Dependency Injection with Hilt
- State Management
- Material 3 Design
- Android Navigation
- Building scalable Android applications

---

# 👨‍💻 Author

**Waleed Wani**

📧 Feel free to connect and provide feedback!

---

## ⭐ If you like this project

Give this repository a ⭐ on GitHub!
