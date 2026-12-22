package in.transport.permit;
import in.transport.common.AuditedEntity; import jakarta.persistence.*; import jakarta.validation.constraints.*; import lombok.Getter; import lombok.NoArgsConstructor; import lombok.Setter;
@Entity @Table(name="route_permits") @Getter @Setter @NoArgsConstructor public class RoutePermit extends AuditedEntity {
 @NotBlank @Size(max=40) @Column(nullable=false,unique=true,length=40) private String permitNumber;
 @NotNull @Positive @Column(nullable=false) private Long vehicleId;
 @NotBlank @Size(max=300) @Column(nullable=false,length=300) private String routeDescription;
 @NotBlank @Pattern(regexp="^(SUBMITTED|UNDER_REVIEW|APPROVED|REJECTED|EXPIRED)$") @Column(nullable=false,length=20) private String status="SUBMITTED";
}