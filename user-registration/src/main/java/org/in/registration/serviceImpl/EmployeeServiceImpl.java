package org.in.registration.serviceImpl;

import org.in.registration.dto.EmployeeDto;
import org.in.registration.repo.EmployeeRepo;
import org.in.registration.service.EmployeeService;
import org.in.registration.util.EmployeeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class EmployeeServiceImpl implements EmployeeService {
		@Autowired
		private EmployeeRepo repo;
	
	@Override
	public EmployeeDto add(EmployeeDto dto) {
		if(repo.findById(dto.getId()).isPresent()) {
			throw new RuntimeException("Employee Details Already Existed: "+dto.getId());
		}
		return EmployeeUtil.convertToDto(repo.save(EmployeeUtil.convertToEntity(dto)));
	}

}
