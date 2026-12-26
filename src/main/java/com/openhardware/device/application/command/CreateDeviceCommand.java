package com.openhardware.device.application.command;
import com.openhardware.device.domain.model.DeviceType;

public class CreateDeviceCommand {
    private final DeviceType deviceType;
    private final String manufacturer;
    private final String model;
    private final String description;
    private final String serialNumber;

    public CreateDeviceCommand(
            DeviceType deviceType,
            String manufacturer,
            String model,
            String description,
            String serialNumber
    ) {
        this.deviceType = deviceType;
        this.manufacturer = manufacturer;
        this.model = model;
        this.description = description;
        this.serialNumber = serialNumber;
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
