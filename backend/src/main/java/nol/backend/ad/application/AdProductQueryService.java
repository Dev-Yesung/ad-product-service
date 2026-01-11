package nol.backend.ad.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import nol.backend.ad.domain.repository.AdProductRepository;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class AdProductQueryService {

	private final AdProductRepository adProductRepository;

	public

}
