package com.openhardware.device.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import com.openhardware.device.domain.model.Device;
import com.openhardware.device.infrastructure.persistence.entity.DeviceEntity;

@Component
public class DeviceMapper {

    public DeviceEntity toEntity(Device device) {
        return new DeviceEntity(
                device.getId(),
                device.getDeviceType(),
                device.getManufacturer(),
                device.getModel(),
                device.getDescription(),
                device.getSerialNumber(),
                device.getCreatedAt()
        );
    }

    public Device toDomain(DeviceEntity entity) {
        return new Device(
                entity.getId(),
                entity.getDeviceType(),
                entity.getManufacturer(),
                entity.getModel(),
                entity.getDescription(),
                entity.getSerialNumber(),
                entity.getCreatedAt()
        );
    }
}