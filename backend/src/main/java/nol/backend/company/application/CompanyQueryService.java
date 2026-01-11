package nol.backend.company.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import nol.backend.company.domain.entity.Company;
import nol.backend.company.domain.repository.CompanyRepository;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class CompanyQueryService {

	private final CompanyRepository companyRepository;

	public void getCompanyInfo(Long companyId) {
		Company company = companyRepository.findById(companyId)
			.orElseThrow(() ->);

	}
}
