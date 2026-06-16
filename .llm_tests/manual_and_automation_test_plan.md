**Test Plan for Migrated Java Project**

### Unit Test Inventory

| Class/Function | Description | Assertions |
| --- | --- | --- |
| `ProjectApplication` | Main application class | `SpringApplication.run` successful |
| `AttendanceController` | Attendance API controller | `sendAttendanceEmailHtml` successful, `getAttendanceReport` successful |
| `AttendanceCronPM` | Attendance cron job | `sendDailyEmail` successful |
| `AttendanceService` | Attendance service | `getAttendanceReport` successful, `sendAttendanceEmail` successful |
| `WeeklyAttendanceReportService` | Weekly attendance report service | `generateReport` successful |
| `EmailService` | Email service | `sendEmail` successful |
| `SoapClient` | SOAP client | `sendSoapRequest` successful |
| `SoapParser` | SOAP parser | `parseSoapResponse` successful |

### Automated Test Plan

#### Integration/API Checks

* `AttendanceController` API endpoints:
	+ `GET /api/attendance/report`: successful response with attendance report data
	+ `POST /api/attendance/email`: successful email sent
* `SoapClient` integration:
	+ Successful SOAP request sent and received
* `EmailService` integration:
	+ Successful email sent

#### Regression Suite

* Run existing unit tests to ensure no regressions
* Run integration tests to ensure API endpoints and services work as expected

### Manual Test Cases

| Test Case | Steps | Expected Results |
| --- | --- | --- |
| 1. Attendance Report | 1. Access `/api/attendance/report` endpoint | Attendance report data displayed |
| 2. Daily Email | 1. Trigger daily email cron job | Daily email sent successfully |
| 3. Manual Attendance | 1. Create manual attendance record | Attendance record created successfully |
| 4. SOAP Integration | 1. Send SOAP request to external service | Successful SOAP response received |

### Version-Migration Focus

* Tests likely to break due to dependency/runtime version changes:
	+ `jakarta.xml.soap` dependency (SOAP API changes)
	+ `org.springframework.boot` dependency (Spring Boot version changes)
	+ `org.springframework.scheduling` dependency (cron job scheduling changes)
	+ `com.example.project.soap` dependency (SOAP client and parser changes)