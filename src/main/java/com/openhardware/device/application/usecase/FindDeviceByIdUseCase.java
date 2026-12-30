
package com.openhardware.device.application.usecase;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.openhardware.device.domain.model.Device;
import com.openhardware.device.domain.repository.DeviceRepository;

@Service
public class FindDeviceByIdUseCase {

    private final DeviceRepository deviceRepository;

    public FindDeviceByIdUseCase(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    public Optional<Device> execute(UUID id) {
        return deviceRepository.findById(id);
    }
}

