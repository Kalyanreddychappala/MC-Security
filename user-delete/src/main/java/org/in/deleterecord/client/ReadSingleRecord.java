package org.in.deleterecord.client;

import org.in.deleterecord.dto.EmployeeDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="user-read-single-record",url="http://host.docker.internal:9091")
public interface ReadSingleRecord {
	@GetMapping("/employee/{id}")
	EmployeeDto readEmployee(@PathVariable int id);

}
