package com.openhardware.device.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.openhardware.device.application.command.UpdateDeviceCommand;
import com.openhardware.device.domain.model.Device;
import com.openhardware.device.domain.model.DeviceType;
import com.openhardware.device.domain.repository.DeviceRepository;

@ExtendWith(MockitoExtension.class)
class UpdateDeviceUseCaseTest {

    @Mock
    private DeviceRepository deviceRepository;

    @InjectMocks
    private UpdateDeviceUseCase updateDeviceUseCase;

    private UUID deviceId;
    private Instant createdAt;
    private Device existingDevice;

    @BeforeEach
    void setUp() {
        deviceId = UUID.randomUUID();
        createdAt = Instant.parse("2026-12-29T10:00:00Z");

        existingDevice = new Device(
                deviceId,
                DeviceType.LAPTOP,
                "Lenovo",
                "ThinkPad T14",
                "Development notebook",
                "OH-001",
                createdAt
        );
    }

    @Test
    void shouldUpdateDeviceWhenDeviceExists() {
        UpdateDeviceCommand command = new UpdateDeviceCommand(
                deviceId,
                DeviceType.WORKSTATION,
                "Dell",
                "Precision 3680",
                "Professional workstation",
                "OH-002"
        );

        when(deviceRepository.findById(deviceId))
                .thenReturn(Optional.of(existingDevice));

        when(deviceRepository.save(org.mockito.ArgumentMatchers.any(Device.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Device result = updateDeviceUseCase.execute(command);

        assertEquals(deviceId, result.getId());
        assertEquals(DeviceType.WORKSTATION, result.getDeviceType());
        assertEquals("Dell", result.getManufacturer());
        assertEquals("Precision 3680", result.getModel());
        assertEquals("Professional workstation", result.getDescription());
        assertEquals("OH-002", result.getSerialNumber());
        assertEquals(createdAt, result.getCreatedAt());

        verify(deviceRepository, times(1)).findById(deviceId);
        verify(deviceRepository, times(1))
                .save(org.mockito.ArgumentMatchers.any(Device.class));
    }

    @Test
    void shouldThrowExceptionWhenDeviceDoesNotExist() {
        UpdateDeviceCommand command = new UpdateDeviceCommand(
                deviceId,
                DeviceType.LAPTOP,
                "Lenovo",
                "ThinkPad T14",
                "Development notebook",
                "OH-001"
        );

        when(deviceRepository.findById(deviceId))
                .thenReturn(Optional.empty());

        assertThrows(
                IllegalArgumentException.class,
                () -> updateDeviceUseCase.execute(command)
        );

        verify(deviceRepository, times(1)).findById(deviceId);
        verify(deviceRepository, times(0)).save(
                org.mockito.ArgumentMatchers.any(Device.class)
        );
    }
}
