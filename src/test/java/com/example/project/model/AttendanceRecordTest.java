package com.example.project.model;

.example.project.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class AttendanceRecordTest {

    @Mock
    private AttendanceRecord attendanceRecord;

    @BeforeEach
    void setup() {
        attendanceRecord = new AttendanceRecord();
    }

    @Test
    void testGetUserId() {
        // Arrange
        String expectedUserId = "testUser";
        attendanceRecord.setUserId(expectedUserId);

        // Act
        String actualUserId = attendanceRecord.getUserId();

        // Assert
        assertEquals(expectedUserId, actualUserId);
    }

    @Test
    void testSetUserId() {
        // Arrange
        String expectedUserId = "testUser";

        // Act
        attendanceRecord.setUserId(expectedUserId);

        // Assert
        assertEquals(expectedUserId, attendanceRecord.getUserId());
    }

    @Test
    void testGetUserName() {
        // Arrange
        String expectedUserName = "testUser";
        attendanceRecord.setUserName(expectedUserName);

        // Act
        String actualUserName = attendanceRecord.getUserName();

        // Assert
        assertEquals(expectedUserName, actualUserName);
    }

    @Test
    void testSetUserName() {
        // Arrange
        String expectedUserName = "testUser";

        // Act
        attendanceRecord.setUserName(expectedUserName);

        // Assert
        assertEquals(expectedUserName, attendanceRecord.getUserName());
    }

    @Test
    void testGetDate() {
        // Arrange
        LocalDate expectedDate = LocalDate.now();
        attendanceRecord.setDate(expectedDate);

        // Act
        LocalDate actualDate = attendanceRecord.getDate();

        // Assert
        assertEquals(expectedDate, actualDate);
    }

    @Test
    void testSetDate() {
        // Arrange
        LocalDate expectedDate = LocalDate.now();

        // Act
        attendanceRecord.setDate(expectedDate);

        // Assert
        assertEquals(expectedDate, attendanceRecord.getDate());
    }

    @Test
    void testGetInTime() {
        // Arrange
        LocalDateTime expectedInTime = LocalDateTime.now();
        attendanceRecord.setInTime(expectedInTime);

        // Act
        LocalDateTime actualInTime = attendanceRecord.getInTime();

        // Assert
        assertEquals(expectedInTime, actualInTime);
    }

    @Test
    void testSetInTime() {
        // Arrange
        LocalDateTime expectedInTime = LocalDateTime.now();

        // Act
        attendanceRecord.setInTime(expectedInTime);

        // Assert
        assertEquals(expectedInTime, attendanceRecord.getInTime());
    }

    @Test
    void testGetOutTime() {
        // Arrange
        LocalDateTime expectedOutTime = LocalDateTime.now();
        attendanceRecord.setOutTime(expectedOutTime);

        // Act
        LocalDateTime actualOutTime = attendanceRecord.getOutTime();

        // Assert
        assertEquals(expectedOutTime, actualOutTime);
    }

    @Test
    void testSetOutTime() {
        // Arrange
        LocalDateTime expectedOutTime = LocalDateTime.now();

        // Act
        attendanceRecord.setOutTime(expectedOutTime);

        // Assert
        assertEquals(expectedOutTime, attendanceRecord.getOutTime());
    }

    @Test
    void testGetDuration() {
        // Arrange
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(6).plusMinutes(4);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);

        // Act
        String actualDuration = attendanceRecord.getDuration();

        // Assert
        assertEquals("6h 4m", actualDuration);
    }

    @Test
    void testUpdateDuration() {
        // Arrange
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(6).plusMinutes(4);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);

        // Act
        attendanceRecord.updateDuration();

        // Assert
        assertEquals("6h 4m", attendanceRecord.getDuration());
    }

    @Test
    void testUpdateDurationNullInTime() {
        // Arrange
        attendanceRecord.setOutTime(LocalDateTime.now());

        // Act and Assert
        assertThrows(NullPointerException.class, attendanceRecord::updateDuration);
    }

    @Test
    void testUpdateDurationNullOutTime() {
        // Arrange
        attendanceRecord.setInTime(LocalDateTime.now());

        // Act and Assert
        assertThrows(NullPointerException.class, attendanceRecord::updateDuration);
    }

    @Test
    void testUpdateDurationBothNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, attendanceRecord::updateDuration);
    }
}