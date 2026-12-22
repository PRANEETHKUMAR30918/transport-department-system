package in.transport.citizen;
import in.transport.common.ResourceNotFoundException; import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service @Transactional public class CitizenService {
 private final CitizenRepository repo; public CitizenService(CitizenRepository repo){this.repo=repo;}
 @Transactional(readOnly=true) public Page<Citizen> list(Pageable p){return repo.findAll(p);}
 @Transactional(readOnly=true) public Citizen get(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Citizen not found: "+id));}
 public Citizen create(Citizen c){if(repo.existsByEmailIgnoreCase(c.getEmail()))throw new IllegalArgumentException("Email is already registered");return repo.save(c);}
 public Citizen update(Long id,Citizen input){Citizen c=get(id);repo.findByEmailIgnoreCase(input.getEmail()).filter(x->!x.getId().equals(id)).ifPresent(x->{throw new IllegalArgumentException("Email is already registered");});c.setFullName(input.getFullName());c.setEmail(input.getEmail());c.setPhone(input.getPhone());c.setAddress(input.getAddress());return repo.save(c);}
 public void delete(Long id){repo.delete(get(id));}
}