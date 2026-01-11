package nol.backend.company.domain.converter;

import java.util.Objects;

import org.springframework.util.StringUtils;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import nol.backend.company.domain.vo.CompanyType;

@Converter
public class CompanyTypeConverter implements AttributeConverter<CompanyType, String> {

	@Override
	public String convertToDatabaseColumn(CompanyType attribute) {
		return Objects.nonNull(attribute) ? attribute.getValue() : CompanyType.UNCLASSIFIED.getValue();
	}

	@Override
	public CompanyType convertToEntityAttribute(String dbData) {
		return StringUtils.hasText(dbData) ? CompanyType.resolve(dbData) : CompanyType.UNCLASSIFIED;
	}
}
