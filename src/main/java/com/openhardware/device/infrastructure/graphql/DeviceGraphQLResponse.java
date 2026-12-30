
package com.openhardware.device.infrastructure.graphql;

import java.util.UUID;

import com.openhardware.device.domain.model.Device;
import com.openhardware.device.domain.model.DeviceType;

public record DeviceGraphQLResponse(
        UUID id,
        DeviceType deviceType,
        String manufacturer,
        String model,
        String description,
        String serialNumber,
        String createdAt
) {
    public static DeviceGraphQLResponse from(Device device) {
        return new DeviceGraphQLResponse(
                device.getId(),
                device.getDeviceType(),
                device.getManufacturer(),
                device.getModel(),
                device.getDescription(),
                device.getSerialNumber(),
                device.getCreatedAt().toString()
        );
    }
}
