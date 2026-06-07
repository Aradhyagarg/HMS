# HMS Multi-Role Testing Guide

This guide describes how to test the Hospital Management System (HMS) with different user roles (**Admin**, **Doctor**, and **Patient**).

## Prerequisites
- All microservices (Eureka, Gateway, UserMs, ProfileMs, AppointmentMs) must be running.
- The Frontend application should be running on `http://localhost:3000`.

---

## 1. Testing as a Patient

### Step 1: Registration
1. Navigate to the **Signup** page.
2. Fill in the Name, Email, and Password.
3. Select **Role: Patient**.
4. Click **Register**. You should be redirected to the Login page.

### Step 2: Login
1. Enter your registered email and password.
2. click **Login**.
3. Verify you are redirected to the Patient Dashboard.

### Step 3: Flow Verification
- Browse available doctors.
- Book an appointment.
- View your booked appointments.

---

## 2. Testing as a Doctor

### Step 1: Registration
1. Navigate to the **Signup** page.
2. Fill in Name, Email, and Password.
3. Select **Role: Doctor**.
4. **New Feature**: Select a **Specialization** (e.g., Cardiologist).
5. Click **Register**.

### Step 2: Login
1. Enter the doctor's email and password.
2. Click **Login**.
3. Verify that the doctor is correctly logged in.
4. (Developer Check): Verify that the JWT token contains the `specialization` and `profileId` claims.

### Step 3: Flow Verification
- View appointments assigned to you.
- Update your availability (if available).
- Manage patient visits.

---

## 3. Testing as an Admin

### Step 1: Registration (Optional)
- Admin accounts are usually pre-created, but you can register one via the Signup page by selecting **Role: Admin**.

### Step 2: Flow Verification
- View system-wide stats.
- Manage users (Doctors/Patients).
- Oversee all appointments.

---

## Troubleshooting

> [!WARNING]
> If you encounter a `USER_ALREADY_EXISTS` error during registration, use a unique email (e.g., `doctor1@hms.com`).

> [!TIP]
> Use the Browser Console (F12 -> Application -> Local Storage) to inspect the stored JWT token and verify the `role` and `specialization` claims after login.
