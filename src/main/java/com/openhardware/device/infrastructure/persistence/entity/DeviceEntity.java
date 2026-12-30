
package com.openhardware.device.infrastructure.persistence.entity;

import java.time.Instant;
import java.util.UUID;

import com.openhardware.device.domain.model.DeviceType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "devices")
public class DeviceEntity {

    @Id
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "device_type", nullable = false, length = 20)
    private DeviceType deviceType;

    @Column(length = 255)
    private String manufacturer;

    @Column(length = 255)
    private String model;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "serial_number", length = 255)
    private String serialNumber;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected DeviceEntity() {
        // Required by JPA
    }

    public DeviceEntity(
            UUID id,
            DeviceType deviceType,
            String manufacturer,
            String model,
            String description,
            String serialNumber,
            Instant createdAt
    ) {
        this.id = id;
        this.deviceType = deviceType;
        this.manufacturer = manufacturer;
        this.model = model;
        this.description = description;
        this.serialNumber = serialNumber;
        this.createdAt = createdAt;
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
