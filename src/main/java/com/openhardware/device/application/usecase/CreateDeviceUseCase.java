package com.openhardware.device.application.usecase;

import org.springframework.stereotype.Service;

import com.openhardware.device.application.command.CreateDeviceCommand;
import com.openhardware.device.domain.model.Device;
import com.openhardware.device.domain.repository.DeviceRepository;

@Service
public class CreateDeviceUseCase {

    private final DeviceRepository deviceRepository;


    public CreateDeviceUseCase(DeviceRepository deviceRepository) {
    this.deviceRepository = deviceRepository;
}

    public Device execute(CreateDeviceCommand command) {
        Device device = new Device(
                command.deviceType(),
                command.manufacturer(),
                command.model(),
                command.description(),
                command.serialNumber()
        );
        return deviceRepository.save(device);
    }
}
