package in.transport.license;
import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional;
public interface DrivingLicenseRepository extends JpaRepository<DrivingLicense,Long>{Optional<DrivingLicense> findByApplicationNumberIgnoreCase(String number);boolean existsByApplicationNumberIgnoreCase(String number);long countByCitizenId(Long citizenId);}