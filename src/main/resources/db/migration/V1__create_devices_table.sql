
CREATE TABLE devices (
    id UUID PRIMARY KEY,

    device_type VARCHAR(20) NOT NULL,

    manufacturer VARCHAR(255),

    model VARCHAR(255),

    description TEXT,

    serial_number VARCHAR(255),

    created_at TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT chk_devices_device_type
        CHECK (
            device_type IN (
                'DESKTOP',
                'LAPTOP',
                'SERVER',
                'TABLET',
                'SMARTPHONE',
                'WORKSTATION',
                'OTHER'
            )
        )
);
