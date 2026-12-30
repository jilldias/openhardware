package com.openhardware.device.domain.model;

import java.time.Instant;
import java.util.Objects;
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
        this.deviceType = Objects.requireNonNull(
                deviceType,
                "Device type cannot be null"
        );
        this.manufacturer = normalizeOptionalText(manufacturer);
        this.model = normalizeOptionalText(model);
        this.description = normalizeOptionalText(description);
        this.serialNumber = normalizeOptionalText(serialNumber);
        this.createdAt = Instant.now();
    }

    public Device(
            UUID id,
            DeviceType deviceType,
            String manufacturer,
            String model,
            String description,
            String serialNumber,
            Instant createdAt
    ) {
        this.id = Objects.requireNonNull(id, "Device ID cannot be null");
        this.deviceType = Objects.requireNonNull(
                deviceType,
                "Device type cannot be null"
        );
        this.manufacturer = normalizeOptionalText(manufacturer);
        this.model = normalizeOptionalText(model);
        this.description = normalizeOptionalText(description);
        this.serialNumber = normalizeOptionalText(serialNumber);
        this.createdAt = Objects.requireNonNull(
                createdAt,
                "Creation date cannot be null"
        );
    }

    private String normalizeOptionalText(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.strip();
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
