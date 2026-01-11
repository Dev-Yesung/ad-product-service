package nol.backend.company.presentation;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import nol.backend.company.application.CompanyQueryService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/company/v1")
public class CompanyQueryController {

	private final CompanyQueryService companyQueryService;

	@GetMapping("/companies/{companyId}")
	public void findCompany(@PathVariable String companyId) {
	}
}
