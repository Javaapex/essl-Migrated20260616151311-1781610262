package com.example.project.cron;

.example.project.cron;

import com.example.project.controller.AttendanceController;
import com.example.project.service.WeeklyAttendanceReportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceCronPMTest {

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceController attendanceController;

    @InjectMocks
    private AttendanceCronPM attendanceCronPM;

    @BeforeEach
    void setup() {
        attendanceCronPM = new AttendanceCronPM(weeklyReportService, attendanceController);
    }

    @Test
    void sendDailyEmail_NoArgs_SendEmail() {
        // Arrange
        when(attendanceController.sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString())).thenReturn("Email sent");

        // Act
        attendanceCronPM.sendDailyEmail();

        // Assert
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());
        verifyNoMoreInteractions(attendanceController);
    }

    @Test
    void sendDailyEmail_ThrowsException_LogError() {
        // Arrange
        when(attendanceController.sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString())).thenThrow(new RuntimeException("Test exception"));

        // Act
        attendanceCronPM.sendDailyEmail();

        // Assert
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());
        verifyNoMoreInteractions(attendanceController);
        verify(log, times(1)).error("Error while executing daily attendance cron", any(Throwable.class));
    }

    @Test
    void sendWeeklyEmail_ValidDates_SendWeeklyEmail() {
        // Arrange
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(LocalDate.now().minusDays(7));
        when(attendanceController.sendWeeklyAttendanceEmailHtml(anyString(), anyString())).thenReturn("Weekly email sent");

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(weeklyReportService, times(1)).getWeekStartMonday(any());
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(anyString(), anyString());
        verifyNoMoreInteractions(attendanceController);
    }

    @Test
    void sendWeeklyEmail_ThrowsException_LogError() {
        // Arrange
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(LocalDate.now().minusDays(7));
        when(attendanceController.sendWeeklyAttendanceEmailHtml(anyString(), anyString())).thenThrow(new RuntimeException("Test exception"));

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(weeklyReportService, times(1)).getWeekStartMonday(any());
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(anyString(), anyString());
        verifyNoMoreInteractions(attendanceController);
        verify(log, times(1)).error("Error while executing weekly attendance cron", any(Throwable.class));
    }

    @Test
    void sendWeeklyEmail_NullPreviousMonday_ThrowsNullPointerException() {
        // Arrange
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceCronPM.sendWeeklyEmail());
    }

    @Test
    void sendWeeklyEmail_EmptyPreviousMonday_ThrowsIllegalArgumentException() {
        // Arrange
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(LocalDate.now().minusDays(7));

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> attendanceCronPM.sendWeeklyEmail());
    }
}