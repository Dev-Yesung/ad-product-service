package nol.backend.company.application;

import org.springframework.modulith.ApplicationModule;

@ApplicationModule(type = ApplicationModule.Type.OPEN)
public interface CompanyClient {

	void getCompany(Long companyId);
}
