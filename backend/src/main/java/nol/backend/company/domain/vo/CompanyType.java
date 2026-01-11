package nol.backend.company.domain.vo;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum CompanyType {

	UNCLASSIFIED("미분류"),
	HOTEL("호텔"),
	PENSION("펜션");

	private static final Map<String, CompanyType> VALUE_MAP = Arrays.stream(values())
		.collect(Collectors.toMap(CompanyType::getValue, Function.identity()));

	private final String value;

	public static CompanyType resolve(String value) {
		return VALUE_MAP.getOrDefault(value, UNCLASSIFIED);
	}
}
