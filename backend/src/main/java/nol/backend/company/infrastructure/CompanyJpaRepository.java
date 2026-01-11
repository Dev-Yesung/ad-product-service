package nol.backend.company.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;

import nol.backend.company.domain.entity.Company;

interface CompanyJpaRepository extends JpaRepository<Company, Long> {
}
