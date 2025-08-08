package com.TATA._STRIVE.TAKIP;

import com.TATA._STRIVE.TAKIP.Entity.CEO;
import com.TATA._STRIVE.TAKIP.Entity.Manager;
import com.TATA._STRIVE.TAKIP.Repository.CEORepository;
import com.TATA._STRIVE.TAKIP.Repository.ManagerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TakipApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(TakipApplication.class, args);
	}
	@Autowired
	private CEORepository ceoRepository;
	@Autowired
	private ManagerRepository managerRepository;

	@Override
	public void run(String... args) throws Exception {
		CEO ceo=new CEO();
		ceo.setId(1);
		ceo.setName("James Thompson");
		ceo.setEmail("james.thompson@bioworks.com");
		ceo=ceoRepository.save(ceo);

		Manager manager=new Manager();
		manager.setId(1);
		manager.setName("Emily Davis");
		manager.setEmail("emily.davis@amazon.com");
		manager.setCeo(ceo);
		manager=managerRepository.save(manager);


	}
}
