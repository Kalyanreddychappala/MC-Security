package org.in.deleterecord.serviceImpl;

import org.in.deleterecord.client.ReadSingleRecord;
import org.in.deleterecord.dto.EmployeeDto;
import org.in.deleterecord.repo.EmployeeRepo;
import org.in.deleterecord.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired	
	private EmployeeRepo repo;
	/*
	 * @Autowired private RestTemplate restTemplate;
	 */
	@Autowired
	private ReadSingleRecord readSingleRecord;
	

	@Override
	public void delete(int id) {
		try {
		//EmployeeDto dto=restTemplate.getForObject("http://host.docker.internal:9091/getemployee/"+id, EmployeeDto.class);
		EmployeeDto dto=readSingleRecord.readEmployee(id);
			if(dto!=null) {
			repo.deleteById(id);
		}
		}catch(Exception e) {
			e.printStackTrace();
			throw new RuntimeException("No employee Existed by given id: "+id);
		}

	}

}
