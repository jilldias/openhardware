package com.openhardware.device.application.command;

import java.util.UUID;

import com.openhardware.device.domain.model.DeviceType;

public class UpdateDeviceCommand {

    private final UUID id;
    private final DeviceType deviceType;
    private final String manufacturer;
    private final String model;
    private final String description;
    private final String serialNumber;

    public UpdateDeviceCommand(
            UUID id,
            DeviceType deviceType,
            String manufacturer,
            String model,
            String description,
            String serialNumber
    ) {
        this.id = id;
        this.deviceType = deviceType;
        this.manufacturer = manufacturer;
        this.model = model;
        this.description = description;
        this.serialNumber = serialNumber;
    }

    public UUID id() {
        return id;
    }

    public DeviceType deviceType() {
        return deviceType;
    }

    public String manufacturer() {
        return manufacturer;
    }

    public String model() {
        return model;
    }

    public String description() {
        return description;
    }

    public String serialNumber() {
        return serialNumber;
    }
}