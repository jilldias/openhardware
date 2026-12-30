
package com.openhardware.device.application.usecase;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.openhardware.device.domain.model.Device;
import com.openhardware.device.domain.model.DeviceType;
import com.openhardware.device.domain.repository.DeviceRepository;

@ExtendWith(MockitoExtension.class)
class DeleteDeviceUseCaseTest {

    @Mock
    private DeviceRepository deviceRepository;

    @InjectMocks
    private DeleteDeviceUseCase deleteDeviceUseCase;

    @Test
    void shouldDeleteDeviceWhenItExists() {
        UUID id = UUID.randomUUID();

        Device device = new Device(
                DeviceType.LAPTOP,
                "Lenovo",
                "ThinkPad",
                "Development notebook",
                "OH-001"
        );

        when(deviceRepository.findById(id))
                .thenReturn(Optional.of(device));

        boolean result = deleteDeviceUseCase.execute(id);

        assertTrue(result);

        verify(deviceRepository).findById(id);
        verify(deviceRepository).deleteById(id);
    }

    @Test
    void shouldThrowExceptionWhenDeviceDoesNotExist() {
        UUID id = UUID.randomUUID();

        when(deviceRepository.findById(id))
                .thenReturn(Optional.empty());

        assertThrows(
                IllegalArgumentException.class,
                () -> deleteDeviceUseCase.execute(id)
        );

        verify(deviceRepository).findById(id);
        verify(deviceRepository, never()).deleteById(id);
    }
}
