package in.transport.permit;
import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional;
public interface RoutePermitRepository extends JpaRepository<RoutePermit,Long>{Optional<RoutePermit> findByPermitNumberIgnoreCase(String number);boolean existsByPermitNumberIgnoreCase(String number);long countByVehicleId(Long vehicleId);}