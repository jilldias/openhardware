package com.openhardware.device.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.openhardware.device.domain.model.Device;
import com.openhardware.device.domain.model.DeviceType;
import com.openhardware.device.domain.repository.DeviceRepository;

class ListDevicesUseCaseTest {

    private DeviceRepository deviceRepository;
    private ListDevicesUseCase listDevicesUseCase;

    @BeforeEach
    void setUp() {
        deviceRepository = mock(DeviceRepository.class);
        listDevicesUseCase = new ListDevicesUseCase(deviceRepository);
    }

    @Test
    void shouldReturnAllDevices() {
        Device device = new Device(
                DeviceType.LAPTOP,
                "Lenovo",
                "ThinkPad",
                "Development notebook",
                null
        );

        when(deviceRepository.findAll()).thenReturn(List.of(device));

        List<Device> result = listDevicesUseCase.execute();

        assertEquals(1, result.size());
        assertEquals(device, result.getFirst());

        verify(deviceRepository).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoDevicesExist() {
        when(deviceRepository.findAll()).thenReturn(List.of());

        List<Device> result = listDevicesUseCase.execute();

        assertEquals(0, result.size());

        verify(deviceRepository).findAll();
    }
}