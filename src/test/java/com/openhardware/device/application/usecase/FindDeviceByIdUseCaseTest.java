
package com.openhardware.device.application.usecase;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.openhardware.device.domain.model.Device;
import com.openhardware.device.domain.repository.DeviceRepository;

@ExtendWith(MockitoExtension.class)
class FindDeviceByIdUseCaseTest {

    @Mock
    private DeviceRepository deviceRepository;

    @InjectMocks
    private FindDeviceByIdUseCase findDeviceByIdUseCase;

    @Test
    void shouldReturnDeviceWhenDeviceExists() {

        // Arrange
        UUID id = UUID.randomUUID();
        Device device = org.mockito.Mockito.mock(Device.class);

        when(deviceRepository.findById(id))
                .thenReturn(Optional.of(device));

        // Act
        Optional<Device> result = findDeviceByIdUseCase.execute(id);

        // Assert
        assertTrue(result.isPresent());
        assertSame(device, result.get());

        verify(deviceRepository, times(1)).findById(id);
    }

    @Test
    void shouldReturnEmptyWhenDeviceDoesNotExist() {

        // Arrange
        UUID id = UUID.randomUUID();

        when(deviceRepository.findById(id))
                .thenReturn(Optional.empty());

        // Act
        Optional<Device> result = findDeviceByIdUseCase.execute(id);

        // Assert
        assertTrue(result.isEmpty());

        verify(deviceRepository, times(1)).findById(id);
    }
}
