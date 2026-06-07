# HMS Frontend Testing Flow Guide

This guide provides a step-by-step visual and interactive flow for testing the Hospital Management System (HMS) through your browser. 

---

## 🚀 Getting Started
1. Open your browser to: `http://localhost:3000`
2. You should see the **Login** screen.

---

## 👩‍⚕️ Doctor Flow (Specialization Test)

This flow verifies that a doctor can sign up with a specialization and that it persists through login.

### 1. Signup
- Click on **"Create account"**.
- Fill in:
    - **Name**: `Dr. Alice`
    - **Email**: `alice@hms.com` (use a unique email)
    - **Role**: Select `Doctor`
    - **Specialization**: Select `Neurologist` (or any other)
- Click **Register**.

### 2. Login
- Use `alice@hms.com` and your password.
- Click **Sign in**.

### 3. Verify Dashboard & Profile
- You should be at `/doctor/dashboard`.
- **Dynamic Name**: Look at the top right header. It should now say **"Dr. Alice"** instead of "Marshal".
- **Specialization Check**: 
    - Click on the user icon in the top right and select **"Profile"**.
    - Verify that the **Full Name** is `Dr. Alice` and **Specialization** is `Neurologist` automatically.

---

## 👤 Patient Flow

### 1. Signup
- Click **"Create account"**.
- Register with Role: `Patient`.

### 2. Dashboard
- Verify you see the Patient Dashboard.
- You can now browse doctors (filtered by specialization) and book appointments.

---

## 🔐 Admin Flow
- Register or login as `Admin`.
- Verify access to system-wide reports and user management.

---

## 💡 Pro Tips for Testing
> [!TIP]
> **Check the Token**: If you want to see the "magic" behind the scenes, press `F12`, go to the **Application** tab -> **Local Storage** -> `http://localhost:3000`. Look at the `token`. You can paste it into [jwt.io](https://jwt.io) to see your `specialization` and `profileId` claims!

> [!IMPORTANT]
> If you create a new user and don't see the name in the header immediately, try refreshing the page once.
