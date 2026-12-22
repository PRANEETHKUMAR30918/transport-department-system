package in.transport.vehicle;
import in.transport.citizen.CitizenRepository; import in.transport.common.ResourceNotFoundException; import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service @Transactional public class VehicleService {
 private final VehicleRepository repo; private final CitizenRepository citizens; public VehicleService(VehicleRepository repo,CitizenRepository citizens){this.repo=repo;this.citizens=citizens;}
 @Transactional(readOnly=true) public Page<Vehicle> list(Pageable p){return repo.findAll(p);}
 @Transactional(readOnly=true) public Vehicle get(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Vehicle not found: "+id));}
 public Vehicle create(Vehicle v){validate(v);if(repo.existsByRegistrationNumberIgnoreCase(v.getRegistrationNumber()))throw new IllegalArgumentException("Registration number already exists");return repo.save(v);}
 public Vehicle update(Long id,Vehicle v){Vehicle old=get(id);validate(v);repo.findByRegistrationNumberIgnoreCase(v.getRegistrationNumber()).filter(x->!x.getId().equals(id)).ifPresent(x->{throw new IllegalArgumentException("Registration number already exists");});old.setRegistrationNumber(v.getRegistrationNumber());old.setMake(v.getMake());old.setModel(v.getModel());old.setManufactureYear(v.getManufactureYear());old.setOwnerCitizenId(v.getOwnerCitizenId());old.setStatus(v.getStatus());return repo.save(old);}
 public void delete(Long id){repo.delete(get(id));} private void validate(Vehicle v){if(!citizens.existsById(v.getOwnerCitizenId()))throw new ResourceNotFoundException("Owner citizen not found: "+v.getOwnerCitizenId());}
}