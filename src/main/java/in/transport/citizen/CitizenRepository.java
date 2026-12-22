package in.transport.citizen;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface CitizenRepository extends JpaRepository<Citizen,Long>{Optional<Citizen> findByEmailIgnoreCase(String email);boolean existsByEmailIgnoreCase(String email);}