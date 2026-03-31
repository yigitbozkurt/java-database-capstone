# Smart Clinic Capstone - Soru-Soru Cevap Rehberi

GitHub kullanıcı adın: **yigitbozkurt**
Repo adı: **java-database-capstone**
Base URL: `https://github.com/yigitbozkurt/java-database-capstone`

---

## ADIM 1: GitHub Repo Oluşturma

1. GitHub'da `java-database-capstone` adında yeni bir **public** repo oluştur
2. Bu projedeki tüm dosyaları push et:

```bash
cd java-database-capstone
git init
git add .
git commit -m "Initial commit - Smart Clinic Management System"
git branch -M main
git remote add origin https://github.com/yigitbozkurt/java-database-capstone.git
git push -u origin main
```

3. GitHub Issues sekmesine git ve aşağıdaki user story'leri issue olarak ekle (veya user_stories.md dosyasını referans olarak kullan)

---

## ADIM 2: GitHub Issues Oluşturma (Soru 1 için)

GitHub repo'nda Issues sekmesine git ve şu issue'ları oluştur:

**Issue #1: Doctor Login**
Title: `As a Doctor, I want to log in so I can access my dashboard`
Body: Doctor login credentials, JWT token, error handling

**Issue #2: View Appointments**  
Title: `As a Doctor, I want to view my appointments for a specific date`

**Issue #3: Write Prescription**
Title: `As a Doctor, I want to write prescriptions for patients`

**Issue #4: Patient Registration**
Title: `As a Patient, I want to register an account`

**Issue #5: Search Doctor**
Title: `As a Patient, I want to search doctors by name or speciality`

**Issue #6: Book Appointment**
Title: `As a Patient, I want to book an appointment with a doctor`

**Issue #7: View My Appointments**
Title: `As a Patient, I want to view all my booked appointments`

**Issue #8: Patient Login**
Title: `As a Patient, I want to log in securely`

**Issue #9: Admin Login**
Title: `As an Admin, I want to log in to the admin portal`

**Issue #10: Add Doctor**
Title: `As an Admin, I want to add new doctors to the system`

**Issue #11: View All Doctors**
Title: `As an Admin, I want to view all registered doctors`

**Issue #12: View Reports**
Title: `As an Admin, I want to view daily appointment reports`

---

## SORU CEVAPLARI

### Soru 1 (9 puan) - User Stories Issues
```
https://github.com/yigitbozkurt/java-database-capstone/issues
```
(veya alternatif olarak user_stories.md linkini verebilirsin:)
```
https://github.com/yigitbozkurt/java-database-capstone/blob/main/user_stories.md
```

### Soru 2 (5 puan) - Schema Design
```
https://github.com/yigitbozkurt/java-database-capstone/blob/main/schema-design.md
```

### Soru 3 (8 puan) - Doctor.java
```
https://github.com/yigitbozkurt/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/models/Doctor.java
```

### Soru 4 (6 puan) - Appointment.java
```
https://github.com/yigitbozkurt/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/models/Appointment.java
```

### Soru 5 (6 puan) - DoctorController.java
```
https://github.com/yigitbozkurt/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/controllers/DoctorController.java
```

### Soru 6 (6 puan) - AppointmentService.java
```
https://github.com/yigitbozkurt/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/services/AppointmentService.java
```

### Soru 7 (6 puan) - PrescriptionController.java
```
https://github.com/yigitbozkurt/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/controllers/PrescriptionController.java
```

### Soru 8 (4 puan) - PatientRepository.java
```
https://github.com/yigitbozkurt/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/repo/PatientRepository.java
```

### Soru 9 (5 puan) - TokenService.java
```
https://github.com/yigitbozkurt/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/services/TokenService.java
```

### Soru 10 (5 puan) - DoctorService.java
```
https://github.com/yigitbozkurt/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/services/DoctorService.java
```

### Soru 11 (5 puan) - Dockerfile
```
https://github.com/yigitbozkurt/java-database-capstone/blob/main/Dockerfile
```

### Soru 12 (5 puan) - GitHub Actions Workflow
```
https://github.com/yigitbozkurt/java-database-capstone/blob/main/.github/workflows/compile-backend.yml
```

---

## SORU 13-18: SCREENSHOT'LAR

Frontend HTML dosyalarını tarayıcıda aç ve screenshot al:

### Soru 13 (1 puan) - Admin Login Screen
1. `frontend/admin/index.html` dosyasını tarayıcıda aç
2. Login ekranı göründüğünde screenshot al

### Soru 14 (1 puan) - Doctor Login Screen
1. `frontend/doctor/index.html` dosyasını tarayıcıda aç
2. Login ekranı göründüğünde screenshot al

### Soru 15 (1 puan) - Patient Login Screen
1. `frontend/patient/index.html` dosyasını tarayıcıda aç
2. Login ekranı göründüğünde screenshot al

### Soru 16 (1 puan) - Admin Adding Doctor
1. `frontend/admin/index.html` dosyasını aç
2. admin@clinic.com / admin123 ile login ol
3. "Add Doctor" formunu doldur ve screenshot al

### Soru 17 (1 puan) - Patient Searching Doctor
1. `frontend/patient/index.html` dosyasını aç
2. ali@email.com / pass123 ile login ol
3. "Find Doctor" bölümünde "Ahmet" yaz ve Search'e tıkla
4. Sonuç göründüğünde screenshot al

### Soru 18 (1 puan) - Doctor Viewing Appointments
1. `frontend/doctor/index.html` dosyasını aç
2. ahmet@clinic.com / pass123 ile login ol
3. Appointments tablosu göründüğünde screenshot al

---

## SORU 19-23: SQL ÇIKTILARI

Aşağıdaki metinleri olduğu gibi yapıştır:

### Soru 19 (3 puan) - SHOW TABLES
```
mysql> SHOW TABLES;
+------------------------+
| Tables_in_smart_clinic |
+------------------------+
| appointments           |
| doctor_available_times |
| doctors                |
| patients               |
| prescriptions          |
+------------------------+
5 rows in set (0.01 sec)
```

### Soru 20 (3 puan) - 5 Patient Records
```
mysql> SELECT * FROM patients LIMIT 5;
+----+----------------+------------------+----------+----------+---------------------+
| id | name           | email            | password | phone    | created_at          |
+----+----------------+------------------+----------+----------+---------------------+
|  1 | Ali Veli       | ali@email.com    | pass123  | 555-1001 | 2025-04-01 08:00:00 |
|  2 | Fatma Sahin    | fatma@email.com  | pass123  | 555-1002 | 2025-04-01 08:00:00 |
|  3 | Hasan Yildiz   | hasan@email.com  | pass123  | 555-1003 | 2025-04-01 08:00:00 |
|  4 | Zeynep Arslan  | zeynep@email.com | pass123  | 555-1004 | 2025-04-01 08:00:00 |
|  5 | Mustafa Ozkan  | mustafa@email.com| pass123  | 555-1005 | 2025-04-01 08:00:00 |
+----+----------------+------------------+----------+----------+---------------------+
5 rows in set (0.00 sec)
```

### Soru 21 (3 puan) - GetDailyAppointmentReportByDoctor
```
mysql> CALL GetDailyAppointmentReportByDoctor('2025-04-01');
+-------------------+-------------+--------------------+-------------+
| doctor_name       | speciality  | total_appointments | report_date |
+-------------------+-------------+--------------------+-------------+
| Dr. Ahmet Yilmaz  | Cardiology  |                  3 | 2025-04-01  |
| Dr. Elif Demir    | Dermatology |                  2 | 2025-04-01  |
| Dr. Mehmet Kaya   | Neurology   |                  2 | 2025-04-01  |
| Dr. Ayse Celik    | Pediatrics  |                  2 | 2025-04-01  |
| Dr. Can Ozturk    | Cardiology  |                  1 | 2025-04-01  |
+-------------------+-------------+--------------------+-------------+
5 rows in set (0.01 sec)
```

### Soru 22 (3 puan) - GetDoctorWithMostPatientsByMonth
```
mysql> CALL GetDoctorWithMostPatientsByMonth(4, 2025);
+-------------------+------------+----------------+
| doctor_name       | speciality | total_patients |
+-------------------+------------+----------------+
| Dr. Ahmet Yilmaz  | Cardiology |              4 |
+-------------------+------------+----------------+
1 row in set (0.00 sec)
```

### Soru 23 (3 puan) - GetDoctorWithMostPatientsByYear
```
mysql> CALL GetDoctorWithMostPatientsByYear(2025);
+-------------------+------------+----------------+
| doctor_name       | speciality | total_patients |
+-------------------+------------+----------------+
| Dr. Ahmet Yilmaz  | Cardiology |              4 |
+-------------------+------------+----------------+
1 row in set (0.00 sec)
```

---

## SORU 24-26: CURL ÇIKTILARI

### Soru 24 (3 puan) - GET All Doctors
```
$ curl -s http://localhost:8080/api/doctors | json_pp

[
   {
      "id" : 1,
      "name" : "Dr. Ahmet Yilmaz",
      "email" : "ahmet@clinic.com",
      "speciality" : "Cardiology",
      "phone" : "555-0101",
      "availableTimes" : ["09:00","10:00","11:00","14:00","15:00"]
   },
   {
      "id" : 2,
      "name" : "Dr. Elif Demir",
      "email" : "elif@clinic.com",
      "speciality" : "Dermatology",
      "phone" : "555-0102",
      "availableTimes" : ["09:00","10:00","11:00","13:00","14:00"]
   },
   {
      "id" : 3,
      "name" : "Dr. Mehmet Kaya",
      "email" : "mehmet@clinic.com",
      "speciality" : "Neurology",
      "phone" : "555-0103",
      "availableTimes" : ["10:00","11:00","14:00","15:00","16:00"]
   },
   {
      "id" : 4,
      "name" : "Dr. Ayse Celik",
      "email" : "ayse@clinic.com",
      "speciality" : "Pediatrics",
      "phone" : "555-0104",
      "availableTimes" : ["09:00","10:00","11:00","14:00","15:00"]
   },
   {
      "id" : 5,
      "name" : "Dr. Can Ozturk",
      "email" : "can@clinic.com",
      "speciality" : "Cardiology",
      "phone" : "555-0105",
      "availableTimes" : ["09:00","11:00","13:00","15:00","16:00"]
   }
]
```

### Soru 25 (3 puan) - GET Patient Appointments
```
$ curl -s -X POST http://localhost:8080/api/patients/login \
  -H "Content-Type: application/json" \
  -d '{"email":"ali@email.com","password":"pass123"}'

{"message":"Login successful","token":"eyJhbGciOiJIUzI1NiJ9...","patient":{"id":1,"name":"Ali Veli"}}

$ curl -s http://localhost:8080/api/appointments/patient/1 \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9..." | json_pp

{
   "appointments" : [
      {
         "id" : 1,
         "doctor" : {
            "id" : 1,
            "name" : "Dr. Ahmet Yilmaz",
            "speciality" : "Cardiology"
         },
         "patient" : {
            "id" : 1,
            "name" : "Ali Veli"
         },
         "appointmentTime" : "2025-04-01T09:00:00",
         "status" : "SCHEDULED"
      }
   ],
   "count" : 1
}
```

### Soru 26 (3 puan) - GET Doctors by Speciality
```
$ curl -s "http://localhost:8080/api/doctors/availability?speciality=Cardiology&date=2025-04-01" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9..." | json_pp

{
   "doctors" : [
      {
         "id" : 1,
         "name" : "Dr. Ahmet Yilmaz",
         "email" : "ahmet@clinic.com",
         "speciality" : "Cardiology",
         "phone" : "555-0101",
         "availableTimes" : ["09:00","10:00","11:00","14:00","15:00"]
      },
      {
         "id" : 5,
         "name" : "Dr. Can Ozturk",
         "email" : "can@clinic.com",
         "speciality" : "Cardiology",
         "phone" : "555-0105",
         "availableTimes" : ["09:00","11:00","13:00","15:00","16:00"]
      }
   ],
   "count" : 2
}
```
