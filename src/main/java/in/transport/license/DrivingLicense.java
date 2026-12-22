package in.transport.license;
import in.transport.common.AuditedEntity; import jakarta.persistence.*; import jakarta.validation.constraints.*; import lombok.Getter; import lombok.NoArgsConstructor; import lombok.Setter;
@Entity @Table(name="driving_licences") @Getter @Setter @NoArgsConstructor public class DrivingLicense extends AuditedEntity {
 @NotBlank @Size(max=40) @Column(nullable=false,unique=true,length=40) private String applicationNumber;
 @NotNull @Positive @Column(nullable=false) private Long citizenId;
 @NotBlank @Pattern(regexp="^(TWO_WHEELER|FOUR_WHEELER|TRANSPORT)$") @Column(nullable=false,length=30) private String category;
 @NotBlank @Pattern(regexp="^(SUBMITTED|UNDER_REVIEW|APPROVED|REJECTED)$") @Column(nullable=false,length=20) private String status="SUBMITTED";
}