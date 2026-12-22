package in.transport.citizen;

import in.transport.common.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CitizenServiceTest {
    @Mock CitizenRepository repository;
    @InjectMocks CitizenService service;

    @Test void createRejectsAnEmailAlreadyInUse() {
        Citizen citizen = new Citizen(); citizen.setEmail("person@example.com");
        when(repository.existsByEmailIgnoreCase("person@example.com")).thenReturn(true);
        assertThrows(IllegalArgumentException.class, () -> service.create(citizen));
        verify(repository, never()).save(any());
    }

    @Test void getReturnsNotFoundForAnUnknownCitizen() {
        when(repository.findById(404L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.get(404L));
    }
}
