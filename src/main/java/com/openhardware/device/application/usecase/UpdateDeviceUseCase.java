
package com.openhardware.device.application.usecase;

import org.springframework.stereotype.Service;

import com.openhardware.device.application.command.UpdateDeviceCommand;
import com.openhardware.device.domain.model.Device;
import com.openhardware.device.domain.repository.DeviceRepository;

@Service
public class UpdateDeviceUseCase {

    private final DeviceRepository deviceRepository;

    public UpdateDeviceUseCase(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    public Device execute(UpdateDeviceCommand command) {

        Device existingDevice = deviceRepository.findById(command.id())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Device not found: " + command.id()
                ));

        Device updatedDevice = new Device(
                existingDevice.getId(),
                command.deviceType(),
                command.manufacturer(),
                command.model(),
                command.description(),
                command.serialNumber(),
                existingDevice.getCreatedAt()
        );

        return deviceRepository.save(updatedDevice);
    }
}
