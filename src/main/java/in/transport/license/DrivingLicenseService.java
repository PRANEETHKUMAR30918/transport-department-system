package in.transport.license;
import in.transport.citizen.CitizenRepository; import in.transport.common.ResourceNotFoundException; import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service @Transactional public class DrivingLicenseService {
 private final DrivingLicenseRepository repo; private final CitizenRepository citizens; public DrivingLicenseService(DrivingLicenseRepository repo,CitizenRepository citizens){this.repo=repo;this.citizens=citizens;}
 @Transactional(readOnly=true) public Page<DrivingLicense> list(Pageable p){return repo.findAll(p);}
 @Transactional(readOnly=true) public DrivingLicense get(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Licence application not found: "+id));}
 public DrivingLicense create(DrivingLicense x){validate(x);if(repo.existsByApplicationNumberIgnoreCase(x.getApplicationNumber()))throw new IllegalArgumentException("Application number already exists");return repo.save(x);}
 public DrivingLicense update(Long id,DrivingLicense x){DrivingLicense old=get(id);validate(x);repo.findByApplicationNumberIgnoreCase(x.getApplicationNumber()).filter(y->!y.getId().equals(id)).ifPresent(y->{throw new IllegalArgumentException("Application number already exists");});old.setApplicationNumber(x.getApplicationNumber());old.setCitizenId(x.getCitizenId());old.setCategory(x.getCategory());old.setStatus(x.getStatus());return repo.save(old);}
 public void delete(Long id){repo.delete(get(id));} private void validate(DrivingLicense x){if(!citizens.existsById(x.getCitizenId()))throw new ResourceNotFoundException("Citizen not found: "+x.getCitizenId());}
}