package in.transport.vehicle;
import in.transport.common.AuditedEntity; import jakarta.persistence.*; import jakarta.validation.constraints.*; import lombok.Getter; import lombok.NoArgsConstructor; import lombok.Setter;
@Entity @Table(name="vehicles") @Getter @Setter @NoArgsConstructor public class Vehicle extends AuditedEntity {
 @NotBlank @Size(max=20) @Column(nullable=false,unique=true,length=20) private String registrationNumber;
 @NotBlank @Size(max=80) @Column(nullable=false,length=80) private String make;
 @NotBlank @Size(max=80) @Column(nullable=false,length=80) private String model;
 @NotNull @Min(1900) @Max(2100) @Column(nullable=false) private Integer manufactureYear;
 @NotNull @Positive @Column(nullable=false) private Long ownerCitizenId;
 @NotBlank @Pattern(regexp="^(ACTIVE|SUSPENDED|SCRAPPED)$") @Column(nullable=false,length=20) private String status="ACTIVE";
}