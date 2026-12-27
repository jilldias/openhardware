package com.openhardware.device.application.usecase;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.openhardware.device.domain.repository.DeviceRepository;

@ExtendWith(MockitoExtension.class)
class CreateDeviceUseCaseTest {

    @Mock
    private DeviceRepository deviceRepository;

    @InjectMocks
    private CreateDeviceUseCase createDeviceUseCase;

}