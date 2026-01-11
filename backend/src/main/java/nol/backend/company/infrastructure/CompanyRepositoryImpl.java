package nol.backend.company.infrastructure;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import lombok.RequiredArgsConstructor;
import nol.backend.company.domain.entity.Company;
import nol.backend.company.domain.repository.CompanyRepository;

@RequiredArgsConstructor
@Repository
public class CompanyRepositoryImpl implements CompanyRepository {

	private final CompanyJpaRepository companyJpaRepository;

	@Override
	public Optional<Company> findById(Long id) {
		return companyJpaRepository.findById(id);
	}
}
