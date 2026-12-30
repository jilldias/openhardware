package com.openhardware.device.infrastructure.persistence.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.openhardware.device.infrastructure.persistence.entity.DeviceEntity;

public interface SpringDataDeviceRepository
        extends JpaRepository<DeviceEntity, UUID> {
}