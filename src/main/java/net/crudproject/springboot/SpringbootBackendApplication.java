package net.crudproject.springboot;

import net.crudproject.springboot.model.Employee;
import net.crudproject.springboot.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class SpringbootBackendApplication implements CommandLineRunner {

	private static final Logger logger = LoggerFactory.getLogger(SpringbootBackendApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(SpringbootBackendApplication.class, args);
	}

	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public void run(String... args) throws Exception {

		logger.info("Application started successfully.");
		if (employeeRepository.count() == 0) {
			logger.debug("Inserting default employees...");

			if (employeeRepository.count() == 0) {
				Employee employee = new Employee();
				employee.setFirstName("Aaditya");
				employee.setLastName("Singh");
				employee.setEmailId("aaditya@gmail.com");
				employeeRepository.save(employee);

				Employee employee1 = new Employee();
				employee1.setFirstName("John");
				employee1.setLastName("Lupert");
				employee1.setEmailId("john@gmail.com");
				employeeRepository.save(employee1);

				logger.info("Default employees added.");
			}
		}
	}
}

