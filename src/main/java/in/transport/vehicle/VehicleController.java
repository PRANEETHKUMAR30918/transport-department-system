package in.transport.vehicle;
import jakarta.validation.Valid; import org.springframework.data.domain.*; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/vehicles") public class VehicleController {
 private final VehicleService service; public VehicleController(VehicleService service){this.service=service;}
 @GetMapping public Page<Vehicle> list(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size){if(page<0||size<1||size>100)throw new IllegalArgumentException("page must be >= 0 and size must be 1..100");return service.list(PageRequest.of(page,size,Sort.by("createdAt").descending()));}
 @GetMapping("/{id}") public Vehicle get(@PathVariable Long id){return service.get(id);}
 @PostMapping public ResponseEntity<Vehicle> create(@Valid @RequestBody Vehicle v){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(v));}
 @PutMapping("/{id}") public Vehicle update(@PathVariable Long id,@Valid @RequestBody Vehicle v){return service.update(id,v);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
}