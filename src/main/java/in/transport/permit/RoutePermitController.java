package in.transport.permit;
import jakarta.validation.Valid; import org.springframework.data.domain.*; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/permits") public class RoutePermitController {
 private final RoutePermitService service; public RoutePermitController(RoutePermitService service){this.service=service;}
 @GetMapping public Page<RoutePermit> list(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size){if(page<0||size<1||size>100)throw new IllegalArgumentException("page must be >= 0 and size must be 1..100");return service.list(PageRequest.of(page,size,Sort.by("createdAt").descending()));}
 @GetMapping("/{id}") public RoutePermit get(@PathVariable Long id){return service.get(id);}
 @PostMapping public ResponseEntity<RoutePermit> create(@Valid @RequestBody RoutePermit x){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(x));}
 @PutMapping("/{id}") public RoutePermit update(@PathVariable Long id,@Valid @RequestBody RoutePermit x){return service.update(id,x);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
}