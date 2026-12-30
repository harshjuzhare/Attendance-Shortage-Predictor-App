# Attendance Shortage Predictor App

An Android-based attendance management and prediction application designed to help students monitor their academic attendance, identify attendance shortages, and plan their upcoming lectures to meet the required attendance criteria.

## About the Project

The Attendance Shortage Predictor App helps students maintain track of their subject-wise attendance through a simple and interactive mobile application.

The application automatically calculates attendance percentages, identifies subjects with insufficient attendance, and predicts how many consecutive lectures a student needs to attend to achieve the required attendance percentage.

## Objectives

- Simplify student attendance management.
- Monitor subject-wise attendance.
- Automatically calculate attendance percentages.
- Predict attendance shortages.
- Help students maintain the minimum required attendance.
- Provide alerts for low-attendance subjects.

## Key Features

### 1. Student Dashboard
- Overall attendance overview.
- Subject-wise attendance statistics.
- Visual attendance indicators.
- Quick access to important features.

### 2. Subject Management
- Add new subjects.
- Edit subject information.
- Delete subjects.
- Maintain individual subject records.

### 3. Attendance Tracking
- Mark lectures as Present or Absent.
- Maintain attendance history.
- Track total and attended lectures.

### 4. Attendance Calculator
- Automatically calculate attendance percentages.
- Display subject-wise attendance.
- Identify attendance below the required threshold.

### 5. Attendance Shortage Prediction
- Calculate the number of consecutive lectures required to reach the target percentage.
- Predict future attendance scenarios.
- Identify subjects that require immediate attention.

### 6. Notifications and Alerts
- Notify students about low attendance.
- Provide attendance shortage warnings.
- Remind students to monitor their attendance.

## Technology Stack

| Component | Technology |
|---|---|
| Platform | Android |
| Programming Language | Java |
| Development Environment | Android Studio |
| UI Design | XML |
| Database | SQLite |
| Architecture | MVC |
| Notifications | Android Notification Manager |
| Version Control | Git & GitHub |

## Attendance Prediction Formula

The application uses the following mathematical formula:

**Attendance Percentage:**

Attendance (%) = (Attended Lectures / Total Lectures) × 100

**Required Future Lectures:**

Let:
- A = Lectures attended
- T = Total lectures conducted
- P = Required attendance percentage
- X = Additional consecutive lectures to attend

Then:

(A + X) / (T + X) ≥ P / 100

The application calculates the minimum value of X required to reach the target attendance percentage.

## Project Structure

```text
Attendance-Shortage-Predictor-App/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/harsh/attendancepredictor/
│           │       ├── activities/
│           │       ├── adapters/
│           │       ├── database/
│           │       ├── models/
│           │       └── utils/
│           │
│           ├── res/
│           │   ├── drawable/
│           │   ├── layout/
│           │   ├── mipmap/
│           │   └── values/
│           │
│           └── AndroidManifest.xml
│
├── README.md
└── .gitignore
```

## Development Status

Project development is currently in progress.

| Module | Status |
|---|---|
| Project Setup | Pending |
| Dashboard UI | Pending |
| Subject Management | Pending |
| Attendance Tracking | Pending |
| SQLite Integration | Pending |
| Prediction Algorithm | Pending |
| Notifications | Pending |
| Testing | Pending |

## Future Enhancements

- Cloud-based attendance backup.
- Attendance reports and analytics.
- Export attendance reports to PDF.
- Multiple semester management.
- Interactive attendance charts.
- Data synchronization across devices.

## Installation

The installation instructions and APK will be provided after the application development and testing are completed.

## Developer

**Harsh Juzhare**

B.Tech – Information Technology

JD College of Engineering and Management

GitHub: [@harshjuzhare](https://github.com/harshjuzhare)

LinkedIn: [Harsh Juzhare](https://linkedin.com/in/harsh-juzhare-610a75365)

---

## License

This project is developed for academic and educational purposes.
