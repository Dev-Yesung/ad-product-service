package nol.backend.company.domain.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import nol.backend.company.domain.converter.CompanyTypeConverter;
import nol.backend.company.domain.vo.CompanyType;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(
	name = "companies",
	indexes = {
		@Index(name = "idx_company_type", columnList = "company_type")
	}
)
@Entity
public class Company {

	@Id
	@Column(name = "company_id", length = 10)
	private String companyId;

	@Column(name = "company_name", length = 100, nullable = false)
	private String companyName;

	@Convert(converter = CompanyTypeConverter.class)
	@Column(name = "company_type", length = 20, nullable = false)
	private CompanyType companyType;

	@Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
}
