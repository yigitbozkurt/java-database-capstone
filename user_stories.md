# Smart Clinic Management System - User Stories

## Doctor User Stories

### User Story 1: Doctor Login
**As a** Doctor,
**I want to** log in to the clinic management system using my credentials,
**So that** I can access my dashboard and manage my appointments.

**Acceptance Criteria:**
- Doctor can enter email and password to log in
- System validates credentials and returns a JWT token
- Invalid credentials show an appropriate error message

### User Story 2: View Appointments
**As a** Doctor,
**I want to** view all my patient appointments for a specific date,
**So that** I can prepare for my daily schedule.

**Acceptance Criteria:**
- Doctor can select a date to view appointments
- Appointments are listed with patient name, time, and status
- Doctor can see appointment details

### User Story 3: View Available Time Slots
**As a** Doctor,
**I want to** see my available time slots,
**So that** I can manage my schedule effectively.

**Acceptance Criteria:**
- Available time slots are displayed for a selected date
- Booked slots are marked as unavailable
- Doctor can update availability

### User Story 4: Write Prescription
**As a** Doctor,
**I want to** write prescriptions for my patients,
**So that** patients can receive the correct medication.

**Acceptance Criteria:**
- Doctor can select a patient and write a prescription
- Prescription includes medication name, dosage, and instructions
- Prescription is saved and linked to the patient record

---

## Patient User Stories

### User Story 5: Patient Registration
**As a** Patient,
**I want to** register an account in the system,
**So that** I can book appointments with doctors.

**Acceptance Criteria:**
- Patient can register with name, email, phone, and password
- System validates unique email
- Registration confirmation is displayed

### User Story 6: Search Doctor
**As a** Patient,
**I want to** search for doctors by name or speciality,
**So that** I can find the right doctor for my needs.

**Acceptance Criteria:**
- Patient can search by doctor name
- Patient can filter by speciality
- Search results display doctor name, speciality, and availability

### User Story 7: Book Appointment
**As a** Patient,
**I want to** book an appointment with a doctor,
**So that** I can receive medical consultation.

**Acceptance Criteria:**
- Patient can select a doctor and available time slot
- Appointment is confirmed and saved
- Patient receives confirmation details

### User Story 8: View My Appointments
**As a** Patient,
**I want to** view all my booked appointments,
**So that** I can keep track of my medical visits.

**Acceptance Criteria:**
- Patient can see a list of all past and upcoming appointments
- Each appointment shows doctor name, date, time, and status
- Patient can cancel upcoming appointments

### User Story 9: Patient Login
**As a** Patient,
**I want to** log in to the system securely,
**So that** I can access my medical records and appointments.

**Acceptance Criteria:**
- Patient can log in with email and password
- JWT token is generated upon successful login
- Unauthorized access is prevented

---

## Admin User Stories

### User Story 10: Admin Login
**As an** Admin,
**I want to** log in to the admin portal,
**So that** I can manage doctors and system settings.

**Acceptance Criteria:**
- Admin can log in with admin credentials
- Admin dashboard is displayed after login
- Non-admin users cannot access admin portal

### User Story 11: Add Doctor
**As an** Admin,
**I want to** add new doctors to the system,
**So that** patients can book appointments with them.

**Acceptance Criteria:**
- Admin can enter doctor details (name, email, speciality, phone)
- Doctor account is created with login credentials
- New doctor appears in the doctor directory

### User Story 12: View All Doctors
**As an** Admin,
**I want to** view a list of all registered doctors,
**So that** I can manage the clinic's medical staff.

**Acceptance Criteria:**
- Admin can see all doctors with their details
- Admin can search and filter doctors
- Admin can edit or deactivate doctor accounts

### User Story 13: View Reports
**As an** Admin,
**I want to** view daily appointment reports,
**So that** I can monitor clinic operations and performance.

**Acceptance Criteria:**
- Admin can generate daily appointment reports by doctor
- Reports show number of patients, appointment times
- Admin can view monthly and yearly statistics
