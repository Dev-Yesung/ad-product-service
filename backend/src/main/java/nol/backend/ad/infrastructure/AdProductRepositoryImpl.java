package nol.backend.ad.infrastructure;

import org.springframework.stereotype.Repository;

import lombok.RequiredArgsConstructor;
import nol.backend.ad.domain.repository.AdProductRepository;

@RequiredArgsConstructor
@Repository
public class AdProductRepositoryImpl implements AdProductRepository {

	private final AdProductJpaRepository adProductJpaRepository;


}
