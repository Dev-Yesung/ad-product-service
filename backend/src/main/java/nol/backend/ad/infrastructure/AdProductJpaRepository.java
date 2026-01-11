package nol.backend.ad.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;

import nol.backend.ad.domain.entity.AdProductEntity;

public interface AdProductJpaRepository extends JpaRepository<AdProductEntity, Long> {
}
