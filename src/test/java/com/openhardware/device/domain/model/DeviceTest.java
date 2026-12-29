package com.openhardware.device.domain.model;
import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

    @Test
    void shouldSetCreationDateAutomatically() {
    // Arrange
    Instant beforeCreation = Instant.now();

    // Act
    Device device = new Device(
            DeviceType.LAPTOP,
            "Lenovo",
            "ThinkPad T480",
            null,
            null
    );

    Instant afterCreation = Instant.now();

    // Assert
    assertNotNull(device.getCreatedAt());
    assertFalse(device.getCreatedAt().isBefore(beforeCreation));
    assertFalse(device.getCreatedAt().isAfter(afterCreation));
}

    @Test
    void shouldNormalizeManufacturer() {
    Device device = new Device(
            DeviceType.LAPTOP,
            " Lenovo ",
            null,
            null,
            null
    );

    assertEquals("Lenovo", device.getManufacturer());
    }

    @Test
    void shouldReturnNullWhenManufacturerIsBlank() {
    Device device = new Device(
            DeviceType.LAPTOP,
            "   ",
            null,
            null,
            null
    );

    assertNull(device.getManufacturer());
    }

    @Test
    void shouldNormalizeAllOptionalTextFields() {
    Device device = new Device(
            DeviceType.LAPTOP,
            " Lenovo ",
            " ThinkPad T480 ",
            " Notebook para desenvolvimento ",
            " SN123456 "
    );

    assertEquals("Lenovo", device.getManufacturer());
    assertEquals("ThinkPad T480", device.getModel());
    assertEquals("Notebook para desenvolvimento", device.getDescription());
    assertEquals("SN123456", device.getSerialNumber());
    }

    @Test
    void shouldAllowAllOptionalTextFieldsToBeNull() {
    Device device = new Device(
            DeviceType.LAPTOP,
            null,
            null,
            null,
            null
    );

    assertNull(device.getManufacturer());
    assertNull(device.getModel());
    assertNull(device.getDescription());
    assertNull(device.getSerialNumber());
    }

    @Test
    void shouldRejectNullDeviceType() {
    assertThrows(
            NullPointerException.class,
            () -> new Device(null, null, null, null, null)
    );
}

}