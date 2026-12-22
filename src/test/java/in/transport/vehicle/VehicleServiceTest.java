package in.transport.vehicle;

import in.transport.citizen.CitizenRepository;
import in.transport.common.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehicleServiceTest {
    @Mock VehicleRepository vehicles;
    @Mock CitizenRepository citizens;
    @InjectMocks VehicleService service;

    @Test void createRejectsUnknownOwner() {
        Vehicle vehicle = new Vehicle(); vehicle.setOwnerCitizenId(77L);
        when(citizens.existsById(77L)).thenReturn(false);
        assertThrows(ResourceNotFoundException.class, () -> service.create(vehicle));
        verify(vehicles, never()).save(any());
    }

    @Test void createRejectsDuplicateRegistrationNumber() {
        Vehicle vehicle = new Vehicle(); vehicle.setOwnerCitizenId(7L); vehicle.setRegistrationNumber("AP01AB1234");
        when(citizens.existsById(7L)).thenReturn(true);
        when(vehicles.existsByRegistrationNumberIgnoreCase("AP01AB1234")).thenReturn(true);
        assertThrows(IllegalArgumentException.class, () -> service.create(vehicle));
        verify(vehicles, never()).save(any());
    }
}
