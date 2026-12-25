package com.openhardware.device.domain.model;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

class DeviceTest {

    @Test
    void shouldCreateDeviceWithValidData() {
        // Arrange
        DeviceType deviceType = DeviceType.LAPTOP;

        // Act
        Device device = new Device(
                deviceType,
                "Lenovo",
                "ThinkPad T480",
                "Notebook para desenvolvimento",
                "SN123456"
        );

        // Assert
        assertNotNull(device);
        assertEquals(deviceType, device.getDeviceType());
        assertEquals("Lenovo", device.getManufacturer());
        assertEquals("ThinkPad T480", device.getModel());
        assertEquals("Notebook para desenvolvimento", device.getDescription());
        assertEquals("SN123456", device.getSerialNumber());
    }

    @Test
    void shouldGenerateUniqueIdWhenCreatingDevice() {
        // Arrange
        Device firstDevice = new Device(
                DeviceType.LAPTOP, "Lenovo", "ThinkPad T480", null, null
        );

        Device secondDevice = new Device(
                DeviceType.DESKTOP, "Dell", "OptiPlex", null, null
        );

        // Act
        UUID firstId = firstDevice.getId();
        UUID secondId = secondDevice.getId();

        // Assert
        assertNotNull(firstId);
        assertNotNull(secondId);
        assertNotEquals(firstId, secondId);
    }
}