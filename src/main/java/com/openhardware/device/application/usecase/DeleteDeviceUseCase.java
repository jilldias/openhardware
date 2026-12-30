package com.openhardware.device.application.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.openhardware.device.domain.repository.DeviceRepository;

@Service
public class DeleteDeviceUseCase {

    private final DeviceRepository deviceRepository;

    public DeleteDeviceUseCase(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    public boolean execute(UUID id) {

        deviceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Device not found: " + id
                ));

        deviceRepository.deleteById(id);

        return true;
    }
}
