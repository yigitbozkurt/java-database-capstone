# Smart Clinic Management System - MySQL Database Schema Design

## Entity Relationship Diagram

```
┌──────────────┐       ┌──────────────────┐       ┌──────────────┐
│   doctors    │       │   appointments   │       │   patients   │
├──────────────┤       ├──────────────────┤       ├──────────────┤
│ id (PK)      │──┐    │ id (PK)          │   ┌──│ id (PK)      │
│ name         │  └───>│ doctor_id (FK)   │   │  │ name         │
│ email        │       │ patient_id (FK)  │<──┘  │ email        │
│ password     │       │ appointment_time │       │ password     │
│ speciality   │       │ status           │       │ phone        │
│ phone        │       │ created_at       │       │ created_at   │
│ available_times│      └──────────────────┘       └──────┬───────┘
│ created_at   │                                         │
└──────────────┘       ┌──────────────────┐              │
                       │  prescriptions   │              │
                       ├──────────────────┤              │
                       │ id (PK)          │              │
                       │ doctor_id (FK)   │              │
                       │ patient_id (FK)  │──────────────┘
                       │ medication       │
                       │ dosage           │
                       │ instructions     │
                       │ prescribed_date  │
                       └──────────────────┘
```

## Table Definitions

### 1. doctors
| Column          | Data Type       | Constraints                    |
|-----------------|-----------------|--------------------------------|
| id              | INT             | PRIMARY KEY, AUTO_INCREMENT    |
| name            | VARCHAR(100)    | NOT NULL                       |
| email           | VARCHAR(100)    | NOT NULL, UNIQUE               |
| password        | VARCHAR(255)    | NOT NULL                       |
| speciality      | VARCHAR(100)    | NOT NULL                       |
| phone           | VARCHAR(20)     | NOT NULL                       |
| available_times | JSON            | NULL                           |
| created_at      | TIMESTAMP       | DEFAULT CURRENT_TIMESTAMP      |

### 2. patients
| Column     | Data Type       | Constraints                    |
|------------|-----------------|--------------------------------|
| id         | INT             | PRIMARY KEY, AUTO_INCREMENT    |
| name       | VARCHAR(100)    | NOT NULL                       |
| email      | VARCHAR(100)    | NOT NULL, UNIQUE               |
| password   | VARCHAR(255)    | NOT NULL                       |
| phone      | VARCHAR(20)     | NOT NULL                       |
| created_at | TIMESTAMP       | DEFAULT CURRENT_TIMESTAMP      |

### 3. appointments
| Column           | Data Type       | Constraints                           |
|------------------|-----------------|---------------------------------------|
| id               | INT             | PRIMARY KEY, AUTO_INCREMENT           |
| doctor_id        | INT             | FOREIGN KEY REFERENCES doctors(id)    |
| patient_id       | INT             | FOREIGN KEY REFERENCES patients(id)   |
| appointment_time | DATETIME        | NOT NULL                              |
| status           | VARCHAR(20)     | DEFAULT 'SCHEDULED'                   |
| created_at       | TIMESTAMP       | DEFAULT CURRENT_TIMESTAMP             |

### 4. prescriptions
| Column          | Data Type       | Constraints                           |
|-----------------|-----------------|---------------------------------------|
| id              | INT             | PRIMARY KEY, AUTO_INCREMENT           |
| doctor_id       | INT             | FOREIGN KEY REFERENCES doctors(id)    |
| patient_id      | INT             | FOREIGN KEY REFERENCES patients(id)   |
| medication      | VARCHAR(200)    | NOT NULL                              |
| dosage          | VARCHAR(100)    | NOT NULL                              |
| instructions    | TEXT            | NULL                                  |
| prescribed_date | DATE            | NOT NULL                              |

## Relationships
- **doctors → appointments**: One-to-Many (A doctor can have many appointments)
- **patients → appointments**: One-to-Many (A patient can have many appointments)
- **doctors → prescriptions**: One-to-Many (A doctor can write many prescriptions)
- **patients → prescriptions**: One-to-Many (A patient can have many prescriptions)

## SQL Create Statements

```sql
CREATE DATABASE IF NOT EXISTS smart_clinic;
USE smart_clinic;

CREATE TABLE doctors (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    speciality VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    available_times JSON,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE patients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE appointments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    doctor_id INT NOT NULL,
    patient_id INT NOT NULL,
    appointment_time DATETIME NOT NULL,
    status VARCHAR(20) DEFAULT 'SCHEDULED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (doctor_id) REFERENCES doctors(id),
    FOREIGN KEY (patient_id) REFERENCES patients(id)
);

CREATE TABLE prescriptions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    doctor_id INT NOT NULL,
    patient_id INT NOT NULL,
    medication VARCHAR(200) NOT NULL,
    dosage VARCHAR(100) NOT NULL,
    instructions TEXT,
    prescribed_date DATE NOT NULL,
    FOREIGN KEY (doctor_id) REFERENCES doctors(id),
    FOREIGN KEY (patient_id) REFERENCES patients(id)
);
```

## Stored Procedures

```sql
-- GetDailyAppointmentReportByDoctor
DELIMITER //
CREATE PROCEDURE GetDailyAppointmentReportByDoctor(IN report_date DATE)
BEGIN
    SELECT 
        d.name AS doctor_name,
        d.speciality,
        COUNT(a.id) AS total_appointments,
        report_date AS report_date
    FROM doctors d
    LEFT JOIN appointments a ON d.id = a.doctor_id 
        AND DATE(a.appointment_time) = report_date
    GROUP BY d.id, d.name, d.speciality
    ORDER BY total_appointments DESC;
END //
DELIMITER ;

-- GetDoctorWithMostPatientsByMonth
DELIMITER //
CREATE PROCEDURE GetDoctorWithMostPatientsByMonth(IN report_month INT, IN report_year INT)
BEGIN
    SELECT 
        d.name AS doctor_name,
        d.speciality,
        COUNT(DISTINCT a.patient_id) AS total_patients
    FROM doctors d
    JOIN appointments a ON d.id = a.doctor_id
    WHERE MONTH(a.appointment_time) = report_month 
        AND YEAR(a.appointment_time) = report_year
    GROUP BY d.id, d.name, d.speciality
    ORDER BY total_patients DESC
    LIMIT 1;
END //
DELIMITER ;

-- GetDoctorWithMostPatientsByYear
DELIMITER //
CREATE PROCEDURE GetDoctorWithMostPatientsByYear(IN report_year INT)
BEGIN
    SELECT 
        d.name AS doctor_name,
        d.speciality,
        COUNT(DISTINCT a.patient_id) AS total_patients
    FROM doctors d
    JOIN appointments a ON d.id = a.doctor_id
    WHERE YEAR(a.appointment_time) = report_year
    GROUP BY d.id, d.name, d.speciality
    ORDER BY total_patients DESC
    LIMIT 1;
END //
DELIMITER ;
```

## Sample Data

```sql
-- Insert Doctors
INSERT INTO doctors (name, email, password, speciality, phone, available_times) VALUES
('Dr. Ahmet Yilmaz', 'ahmet@clinic.com', 'pass123', 'Cardiology', '555-0101', '["09:00","10:00","11:00","14:00","15:00"]'),
('Dr. Elif Demir', 'elif@clinic.com', 'pass123', 'Dermatology', '555-0102', '["09:00","10:00","11:00","13:00","14:00"]'),
('Dr. Mehmet Kaya', 'mehmet@clinic.com', 'pass123', 'Neurology', '555-0103', '["10:00","11:00","14:00","15:00","16:00"]'),
('Dr. Ayse Celik', 'ayse@clinic.com', 'pass123', 'Pediatrics', '555-0104', '["09:00","10:00","11:00","14:00","15:00"]'),
('Dr. Can Ozturk', 'can@clinic.com', 'pass123', 'Cardiology', '555-0105', '["09:00","11:00","13:00","15:00","16:00"]');

-- Insert Patients
INSERT INTO patients (name, email, password, phone) VALUES
('Ali Veli', 'ali@email.com', 'pass123', '555-1001'),
('Fatma Sahin', 'fatma@email.com', 'pass123', '555-1002'),
('Hasan Yildiz', 'hasan@email.com', 'pass123', '555-1003'),
('Zeynep Arslan', 'zeynep@email.com', 'pass123', '555-1004'),
('Mustafa Ozkan', 'mustafa@email.com', 'pass123', '555-1005'),
('Selin Dogan', 'selin@email.com', 'pass123', '555-1006'),
('Emre Tas', 'emre@email.com', 'pass123', '555-1007');

-- Insert Appointments
INSERT INTO appointments (doctor_id, patient_id, appointment_time, status) VALUES
(1, 1, '2025-04-01 09:00:00', 'SCHEDULED'),
(1, 2, '2025-04-01 10:00:00', 'COMPLETED'),
(1, 3, '2025-04-01 11:00:00', 'SCHEDULED'),
(2, 4, '2025-04-01 09:00:00', 'SCHEDULED'),
(2, 5, '2025-04-01 10:00:00', 'COMPLETED'),
(3, 6, '2025-04-01 14:00:00', 'SCHEDULED'),
(3, 7, '2025-04-01 15:00:00', 'SCHEDULED'),
(1, 4, '2025-04-02 09:00:00', 'SCHEDULED'),
(2, 1, '2025-04-02 13:00:00', 'SCHEDULED'),
(4, 2, '2025-04-01 09:00:00', 'COMPLETED'),
(4, 3, '2025-04-01 10:00:00', 'SCHEDULED'),
(5, 5, '2025-04-01 09:00:00', 'SCHEDULED');

-- Insert Prescriptions
INSERT INTO prescriptions (doctor_id, patient_id, medication, dosage, instructions, prescribed_date) VALUES
(1, 1, 'Aspirin', '100mg', 'Take once daily after breakfast', '2025-04-01'),
(1, 2, 'Metoprolol', '50mg', 'Take twice daily', '2025-04-01'),
(2, 4, 'Hydrocortisone Cream', '1%', 'Apply to affected area twice daily', '2025-04-01'),
(3, 6, 'Gabapentin', '300mg', 'Take three times daily with food', '2025-04-01');
```
