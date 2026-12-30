package com.openhardware.device.domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.openhardware.device.domain.model.Device;

public interface DeviceRepository {

    Device save(Device device);

    Optional<Device> findById(UUID id);

    List<Device> findAll();

    void deleteById(UUID id);
}
