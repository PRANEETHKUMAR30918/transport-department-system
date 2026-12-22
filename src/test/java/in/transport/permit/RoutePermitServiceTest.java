package in.transport.permit;

import in.transport.common.ResourceNotFoundException;
import in.transport.vehicle.VehicleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RoutePermitServiceTest {
    @Mock RoutePermitRepository permits;
    @Mock VehicleRepository vehicles;
    @InjectMocks RoutePermitService service;

    @Test void createRejectsPermitForUnknownVehicle() {
        RoutePermit permit = new RoutePermit(); permit.setVehicleId(99L);
        when(vehicles.existsById(99L)).thenReturn(false);
        assertThrows(ResourceNotFoundException.class, () -> service.create(permit));
        verify(permits, never()).save(any());
    }

    @Test void createRejectsDuplicatePermitNumber() {
        RoutePermit permit = new RoutePermit(); permit.setVehicleId(9L); permit.setPermitNumber("RP-2026-009");
        when(vehicles.existsById(9L)).thenReturn(true);
        when(permits.existsByPermitNumberIgnoreCase("RP-2026-009")).thenReturn(true);
        assertThrows(IllegalArgumentException.class, () -> service.create(permit));
        verify(permits, never()).save(any());
    }
}
