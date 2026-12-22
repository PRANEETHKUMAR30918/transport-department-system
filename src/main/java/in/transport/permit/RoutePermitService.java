package in.transport.permit;
import in.transport.vehicle.VehicleRepository; import in.transport.common.ResourceNotFoundException; import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service @Transactional public class RoutePermitService {
 private final RoutePermitRepository repo; private final VehicleRepository vehicles; public RoutePermitService(RoutePermitRepository repo,VehicleRepository vehicles){this.repo=repo;this.vehicles=vehicles;}
 @Transactional(readOnly=true) public Page<RoutePermit> list(Pageable p){return repo.findAll(p);}
 @Transactional(readOnly=true) public RoutePermit get(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Permit not found: "+id));}
 public RoutePermit create(RoutePermit x){validate(x);if(repo.existsByPermitNumberIgnoreCase(x.getPermitNumber()))throw new IllegalArgumentException("Permit number already exists");return repo.save(x);}
 public RoutePermit update(Long id,RoutePermit x){RoutePermit old=get(id);validate(x);repo.findByPermitNumberIgnoreCase(x.getPermitNumber()).filter(y->!y.getId().equals(id)).ifPresent(y->{throw new IllegalArgumentException("Permit number already exists");});old.setPermitNumber(x.getPermitNumber());old.setVehicleId(x.getVehicleId());old.setRouteDescription(x.getRouteDescription());old.setStatus(x.getStatus());return repo.save(old);}
 public void delete(Long id){repo.delete(get(id));} private void validate(RoutePermit x){if(!vehicles.existsById(x.getVehicleId()))throw new ResourceNotFoundException("Vehicle not found: "+x.getVehicleId());}
}