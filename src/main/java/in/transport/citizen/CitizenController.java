package in.transport.citizen;
import jakarta.validation.Valid; import org.springframework.data.domain.*; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/citizens") public class CitizenController {
 private final CitizenService service; public CitizenController(CitizenService service){this.service=service;}
 @GetMapping public Page<Citizen> list(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size){if(page<0||size<1||size>100)throw new IllegalArgumentException("page must be >= 0 and size must be 1..100");return service.list(PageRequest.of(page,size,Sort.by("createdAt").descending()));}
 @GetMapping("/{id}") public Citizen get(@PathVariable Long id){return service.get(id);}
 @PostMapping public ResponseEntity<Citizen> create(@Valid @RequestBody Citizen c){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(c));}
 @PutMapping("/{id}") public Citizen update(@PathVariable Long id,@Valid @RequestBody Citizen c){return service.update(id,c);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
}