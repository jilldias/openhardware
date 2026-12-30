package com.openhardware.device.infrastructure.graphql.input;

import java.util.UUID;

import com.openhardware.device.domain.model.DeviceType;

public record UpdateDeviceInput(
        UUID id,
        DeviceType deviceType,
        String manufacturer,
        String model,
        String description,
        String serialNumber
) {
}