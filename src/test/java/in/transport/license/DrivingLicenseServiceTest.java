package in.transport.license;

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
class DrivingLicenseServiceTest {
    @Mock DrivingLicenseRepository licences;
    @Mock CitizenRepository citizens;
    @InjectMocks DrivingLicenseService service;

    @Test void createRejectsApplicationForUnknownCitizen() {
        DrivingLicense licence = new DrivingLicense(); licence.setCitizenId(88L);
        when(citizens.existsById(88L)).thenReturn(false);
        assertThrows(ResourceNotFoundException.class, () -> service.create(licence));
        verify(licences, never()).save(any());
    }

    @Test void createRejectsDuplicateApplicationNumber() {
        DrivingLicense licence = new DrivingLicense(); licence.setCitizenId(8L); licence.setApplicationNumber("DL-2026-008");
        when(citizens.existsById(8L)).thenReturn(true);
        when(licences.existsByApplicationNumberIgnoreCase("DL-2026-008")).thenReturn(true);
        assertThrows(IllegalArgumentException.class, () -> service.create(licence));
        verify(licences, never()).save(any());
    }
}
