
package com.openhardware.device.infrastructure.graphql;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

import com.openhardware.device.application.command.CreateDeviceCommand;
import com.openhardware.device.application.usecase.CreateDeviceUseCase;
import com.openhardware.device.infrastructure.graphql.input.CreateDeviceInput;

@Controller
public class DeviceGraphQLController {

    private final CreateDeviceUseCase createDeviceUseCase;

    public DeviceGraphQLController(
            CreateDeviceUseCase createDeviceUseCase
    ) {
        this.createDeviceUseCase = createDeviceUseCase;
    }

    @MutationMapping
    public DeviceGraphQLResponse createDevice(
            @Argument("input") CreateDeviceInput input
    ) {
        CreateDeviceCommand command = new CreateDeviceCommand(
                input.deviceType(),
                input.manufacturer(),
                input.model(),
                input.description(),
                input.serialNumber()
        );

        var device = createDeviceUseCase.execute(command);

        return DeviceGraphQLResponse.from(device);
    }
}
