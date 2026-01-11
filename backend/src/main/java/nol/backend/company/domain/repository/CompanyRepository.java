package nol.backend.company.domain.repository;

import java.util.Optional;

import nol.backend.company.domain.entity.Company;

public interface CompanyRepository {

	Optional<Company> findById(Long id);
}
