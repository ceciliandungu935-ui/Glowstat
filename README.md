# GlowStat 💗
### Your Beauty, Your Time, Your Glow.

GlowStat is an Android beauty appointment booking application designed to make booking beauty services easier and more convenient. Users can explore beauty services, choose their preferred appointment date and time, and proceed to a payment screen.

The application is built using **Kotlin and Jetpack Compose**, with Firebase Authentication supporting user registration and login.

---

## ✨ Features

- **User Authentication:** Create an account and log in using email and password.
- **Google Sign-In:** Google authentication support.
- **Onboarding Screens:** Introduces users to the GlowStat application.
- **Beauty Services:** Browse and select available beauty treatments.
- **Appointment Booking:** Choose a preferred appointment date and time.
- **Booking Summary:** Review the selected service, appointment details, and total price.
- **Payment Interface:** Select a payment method, including M-Pesa or debit/credit card.
- **Booking Confirmation:** View a confirmation message after completing the demonstration payment flow.



## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Main programming language |
| Jetpack Compose | User interface development |
| Android Studio | Development environment |
| Firebase Authentication | User registration and login |
| Cloud Firestore | Firebase database setup |
| Navigation Compose | Navigation between application screens |

---

## 📱 Application Flow

1. User opens GlowStat.
2. User goes through the onboarding screens.
3. User registers or logs into their account.
4. User accesses the home screen.
5. User selects a beauty service.
6. User chooses an appointment date and time.
7. User reviews the booking summary.
8. User proceeds to the payment screen.
9. User selects a payment method.
10. User receives a booking confirmation message.

---

## 🚀 Getting Started

Follow these steps to run GlowStat locally.

### Prerequisites

- Android Studio
- Android SDK
- Kotlin support
- A Firebase account
- An Android device or emulator

### Installation

**1. Clone the repository**


**2. Open the project**

Open the cloned project folder in Android Studio.

**3. Configure Firebase**

- Create or open a Firebase project.
- Register your Android application using its package name.
- Download the `google-services.json` configuration file.
- Place the file inside the project's `app/` directory.
- Enable Email/Password authentication in Firebase Authentication.
- Configure Google Sign-In if you intend to use it.

**4. Sync Gradle**

Allow Android Studio to download the required dependencies and synchronize the project.

**5. Run the application**

Connect an Android device or launch an emulator, then click the Run button in Android Studio.

---

## 📂 Project Structure

The project is organized into different packages to keep the application manageable.

```text
GlowStat/
│
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/beauty/glowstat/
│   │       │
│   │       ├── data/
│   │       │
│   │       ├── screens/
│   │       │   ├── auth/
│   │       │   ├── navigations/
│   │       │   ├── order/
│   │       │   ├── scaffold/
│   │       │   ├── splash/
│   │       │   ├── BookingScreen.kt
│   │       │   ├── PaymentsScreen.kt
│   │       │   └── Homepage.kt
│   │       │
│   │       └── MainActivity.kt
│   │
│   └── google-services.json
│
└── README.md
```

---

## 💳 Payment Integration

The current payment screen is a prototype interface.

It provides payment method selection and a simulated booking confirmation. Actual M-Pesa STK Push and debit/credit card payment processing have not yet been integrated.

---

## 🔮 Future Improvements

- Integrate real M-Pesa payments.
- Integrate secure debit and credit card payments.
- Store appointment bookings in Cloud Firestore.
- Add appointment management and cancellation.
- Add booking history for registered users.
- Add beauty service provider profiles.
- Add appointment reminders and notifications.
- Improve the overall user experience and interface.

---

## 🎯 Project Objective

GlowStat aims to simplify the beauty appointment booking experience by providing a convenient digital platform where customers can select beauty services and schedule appointments.

The project also explores Android application development, Firebase integration, user authentication
