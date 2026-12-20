
package com.openhardware.device.domain.model;

import java.time.Instant;
import java.util.UUID;

public class Device {

    private final UUID id;
    private final DeviceType deviceType;
    private final String manufacturer;
    private final String model;
    private final String description;
    private final String serialNumber;
    private final Instant createdAt;

    public Device(
            DeviceType deviceType,
            String manufacturer,
            String model,
            String description,
            String serialNumber
    ) {
        this.id = UUID.randomUUID();
        this.deviceType = deviceType;
        this.manufacturer = manufacturer;
        this.model = model;
        this.description = description;
        this.serialNumber = serialNumber;
        this.createdAt = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public DeviceType getDeviceType() {
        return deviceType;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getModel() {
        return model;
    }

    public String getDescription() {
        return description;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
