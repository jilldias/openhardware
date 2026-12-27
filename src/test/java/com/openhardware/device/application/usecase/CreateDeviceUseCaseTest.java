package com.openhardware.device.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.openhardware.device.application.command.CreateDeviceCommand;
import com.openhardware.device.domain.model.Device;
import com.openhardware.device.domain.model.DeviceType;
import com.openhardware.device.domain.repository.DeviceRepository;

@ExtendWith(MockitoExtension.class)
class CreateDeviceUseCaseTest {

    @Mock
    private DeviceRepository deviceRepository;

    @InjectMocks
    private CreateDeviceUseCase createDeviceUseCase;

    @Test
    void shouldCreateAndSaveDevice() {

    // Arrange
    CreateDeviceCommand command = new CreateDeviceCommand(
            DeviceType.LAPTOP,
            "Lenovo",
            "ThinkPad T480",
            "Notebook para desenvolvimento",
            "SN123456"
    );

    when(deviceRepository.save(any(Device.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

    // Act
    Device result = createDeviceUseCase.execute(command);

    // Assert
    assertNotNull(result);
    assertEquals(DeviceType.LAPTOP, result.getDeviceType());
    assertEquals("Lenovo", result.getManufacturer());
    assertEquals("ThinkPad T480", result.getModel());

    verify(deviceRepository, times(1)).save(any(Device.class));
}


}