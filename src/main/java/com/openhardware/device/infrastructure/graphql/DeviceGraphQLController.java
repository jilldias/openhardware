
package com.openhardware.device.infrastructure.graphql;

import java.util.List;
import java.util.UUID;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.openhardware.device.application.command.CreateDeviceCommand;
import com.openhardware.device.application.command.UpdateDeviceCommand;
import com.openhardware.device.application.usecase.CreateDeviceUseCase;
import com.openhardware.device.application.usecase.DeleteDeviceUseCase;
import com.openhardware.device.application.usecase.FindDeviceByIdUseCase;
import com.openhardware.device.application.usecase.ListDevicesUseCase;
import com.openhardware.device.application.usecase.UpdateDeviceUseCase;
import com.openhardware.device.domain.model.Device;
import com.openhardware.device.infrastructure.graphql.input.CreateDeviceInput;
import com.openhardware.device.infrastructure.graphql.input.UpdateDeviceInput;

@Controller
public class DeviceGraphQLController {

    private final CreateDeviceUseCase createDeviceUseCase;
    private final FindDeviceByIdUseCase findDeviceByIdUseCase;
    private final ListDevicesUseCase listDevicesUseCase;
    private final UpdateDeviceUseCase updateDeviceUseCase;
    private final DeleteDeviceUseCase deleteDeviceUseCase;

    public DeviceGraphQLController(
            CreateDeviceUseCase createDeviceUseCase,
            FindDeviceByIdUseCase findDeviceByIdUseCase,
            ListDevicesUseCase listDevicesUseCase,
            UpdateDeviceUseCase updateDeviceUseCase,
            DeleteDeviceUseCase deleteDeviceUseCase
    ) {
        this.createDeviceUseCase = createDeviceUseCase;
        this.findDeviceByIdUseCase = findDeviceByIdUseCase;
        this.listDevicesUseCase = listDevicesUseCase;
        this.updateDeviceUseCase = updateDeviceUseCase;
        this.deleteDeviceUseCase = deleteDeviceUseCase;
    }

    @QueryMapping
    public List<DeviceGraphQLResponse> devices() {
        return listDevicesUseCase.execute()
                .stream()
                .map(DeviceGraphQLResponse::from)
                .toList();
    }

    @QueryMapping
    public DeviceGraphQLResponse device(@Argument("id") String id) {
        UUID deviceId = UUID.fromString(id);

        return findDeviceByIdUseCase.execute(deviceId)
                .map(DeviceGraphQLResponse::from)
                .orElse(null);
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

    @MutationMapping
    public DeviceGraphQLResponse updateDevice(
            @Argument("input") UpdateDeviceInput input
    ) {
        UpdateDeviceCommand command = new UpdateDeviceCommand(
                input.id(),
                input.deviceType(),
                input.manufacturer(),
                input.model(),
                input.description(),
                input.serialNumber()
        );

        Device updatedDevice = updateDeviceUseCase.execute(command);

        return DeviceGraphQLResponse.from(updatedDevice);
    }

    @MutationMapping
    public boolean deleteDevice(@Argument("id") String id) {
        return deleteDeviceUseCase.execute(UUID.fromString(id));
    }
}
