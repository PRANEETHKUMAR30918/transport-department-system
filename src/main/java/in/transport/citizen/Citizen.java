package in.transport.citizen;

import in.transport.common.AuditedEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity @Table(name = "citizens")
@Getter @Setter @NoArgsConstructor
public class Citizen extends AuditedEntity {
    @NotBlank @Size(max = 120) @Column(nullable = false, length = 120)
    private String fullName;
    @Email @NotBlank @Size(max = 160) @Column(nullable = false, unique = true, length = 160)
    private String email;
    @NotBlank @Pattern(regexp = "^[+0-9() -]{7,20}$") @Column(nullable = false, length = 20)
    private String phone;
    @Size(max = 500) @Column(length = 500)
    private String address;
}
