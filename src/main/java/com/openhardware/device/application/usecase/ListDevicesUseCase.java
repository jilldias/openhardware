package com.openhardware.device.application.usecase;

import java.util.List;

import org.springframework.stereotype.Service;

import com.openhardware.device.domain.model.Device;
import com.openhardware.device.domain.repository.DeviceRepository;

@Service
public class ListDevicesUseCase {

    private final DeviceRepository deviceRepository;

    public ListDevicesUseCase(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    public List<Device> execute() {
        return deviceRepository.findAll();
    }
}