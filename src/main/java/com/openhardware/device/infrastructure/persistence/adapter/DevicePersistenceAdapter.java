package com.openhardware.device.infrastructure.persistence.adapter;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.openhardware.device.domain.model.Device;
import com.openhardware.device.domain.repository.DeviceRepository;
import com.openhardware.device.infrastructure.persistence.entity.DeviceEntity;
import com.openhardware.device.infrastructure.persistence.mapper.DeviceMapper;
import com.openhardware.device.infrastructure.persistence.repository.SpringDataDeviceRepository;

@Repository
public class DevicePersistenceAdapter implements DeviceRepository {

    private final SpringDataDeviceRepository springDataDeviceRepository;
    private final DeviceMapper deviceMapper;

    public DevicePersistenceAdapter(
            SpringDataDeviceRepository springDataDeviceRepository,
            DeviceMapper deviceMapper
    ) {
        this.springDataDeviceRepository = springDataDeviceRepository;
        this.deviceMapper = deviceMapper;
    }

    @Override
    public Device save(Device device) {
        DeviceEntity entity = deviceMapper.toEntity(device);

        DeviceEntity savedEntity = springDataDeviceRepository.save(entity);

        return deviceMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Device> findById(UUID id) {
        return springDataDeviceRepository.findById(id)
                .map(deviceMapper::toDomain);
    }

    @Override
    public List<Device> findAll() {
        return springDataDeviceRepository.findAll()
                .stream()
                .map(deviceMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(UUID id) {
        springDataDeviceRepository.deleteById(id);
    }
}
