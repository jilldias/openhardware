
package com.openhardware.device.infrastructure.graphql.input;

import com.openhardware.device.domain.model.DeviceType;

public record CreateDeviceInput(
        DeviceType deviceType,
        String manufacturer,
        String model,
        String description,
        String serialNumber
) {
}
