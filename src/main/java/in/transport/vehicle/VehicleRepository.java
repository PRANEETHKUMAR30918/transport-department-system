package in.transport.vehicle;
import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional;
public interface VehicleRepository extends JpaRepository<Vehicle,Long>{Optional<Vehicle> findByRegistrationNumberIgnoreCase(String number);boolean existsByRegistrationNumberIgnoreCase(String number);long countByOwnerCitizenId(Long citizenId);}