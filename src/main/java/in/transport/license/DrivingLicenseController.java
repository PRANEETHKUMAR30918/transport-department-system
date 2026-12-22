package in.transport.license;
import jakarta.validation.Valid; import org.springframework.data.domain.*; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/licences") public class DrivingLicenseController {
 private final DrivingLicenseService service; public DrivingLicenseController(DrivingLicenseService service){this.service=service;}
 @GetMapping public Page<DrivingLicense> list(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size){if(page<0||size<1||size>100)throw new IllegalArgumentException("page must be >= 0 and size must be 1..100");return service.list(PageRequest.of(page,size,Sort.by("createdAt").descending()));}
 @GetMapping("/{id}") public DrivingLicense get(@PathVariable Long id){return service.get(id);}
 @PostMapping public ResponseEntity<DrivingLicense> create(@Valid @RequestBody DrivingLicense x){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(x));}
 @PutMapping("/{id}") public DrivingLicense update(@PathVariable Long id,@Valid @RequestBody DrivingLicense x){return service.update(id,x);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
}