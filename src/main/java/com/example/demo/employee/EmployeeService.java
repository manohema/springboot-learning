package com.example.demo.employee;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.domain.EmployeeDomain;
import com.example.demo.entity.EmployeeEntity;

import jakarta.transaction.Transactional;


@Service
@Transactional(rollbackOn = { Exception.class, DataIntegrityViolationException.class})
public class EmployeeService {
   

    @Autowired
    EmployeeRepository employeeRepository;

    

   

    
    public static final Logger LOGGER = LoggerFactory.getLogger(EmployeeService.class);

   

    public void validateEmployeeCode(String employeeCode) throws Exception {
	int count = employeeRepository.countByEmployeeCode(employeeCode);
	if (count > 0) {
	    
	}
    }

    public boolean validateEmployeeName(String empName) throws Exception {
	Optional<EmployeeEntity> optEmployeeEnty = employeeRepository.findByName(empName);
	boolean dataAvailabilityFlag = false;
	if (optEmployeeEnty.isPresent()) {
	    dataAvailabilityFlag = true;
	}
	return dataAvailabilityFlag;
    }



    

  
   

   

   

	

   

  
  



    public void updateUserDeviceAccessCode(Integer employeeId, String accessCode) throws Exception {
	/*
	 * Optional<EmployeeEntity> optEmployeeEntyIn =
	 * employeeRepository.findById(employeeId); if (optEmployeeEntyIn.isPresent() &&
	 * !optEmployeeEntyIn.get().getResignationDisable().equals(StringConstantsUtil.
	 * STATUS_DISABLE)) {
	 * optEmployeeEntyIn.get().setUserDeviceAccessToken(accessCode);
	 * employeeRepository.save(optEmployeeEntyIn.get()); }
	 */
	try {
	    Date date = new Date();
	    employeeRepository.updateUserAccessCode(accessCode, employeeId, date);
	} catch (Exception ex) {
	    ex.printStackTrace();
	}
    }


   

   
    // Delete

    public void deleteById(int id) {

	employeeRepository.deleteById(id);
	
    }

    public EmployeeDomain getById(int id) throws Exception {
	Optional<EmployeeEntity> optEmployeeEnty = employeeRepository.findById(id);
	EmployeeDomain employeeOut = null;
	if (optEmployeeEnty.isPresent()) {
	    employeeOut = optEmployeeEnty.get().getEmployeeDomain();
	} else { 
	   
	}
	return employeeOut;
    }

   
    @Cacheable(cacheNames = "getEmpByIdWOStatusCache", value = "getEmpByIdWOStatusCache", keyGenerator = "customKeyGenerator")
    public EmployeeDomain getByIdWOStatus(int id) {
	Optional<EmployeeEntity> optEmployeeEntity = employeeRepository.findById(id);
	EmployeeDomain employeeOut = null;
	if (optEmployeeEntity.isPresent()) {
	    employeeOut = optEmployeeEntity.get().getEmployeeDomain();
	}
	return employeeOut;
    }

  

   

    public List<EmployeeDomain> getEmployeeByDOB(String queryDate) throws Exception {
	// DATE_FORMAT_MM_DD
	List<Object[]> objArrayList = employeeRepository.searchByDOB(queryDate, "Disable");
	List<EmployeeDomain> employeeDetailsList = new ArrayList<EmployeeDomain>();
	if (objArrayList != null && objArrayList.size() > 0) {
	    for (Object[] objArr : objArrayList) {
		EmployeeDomain employeeDetails = new EmployeeDomain();
		employeeDetails.setName(objArr[0] != null ? objArr[0].toString() : "NA");
		employeeDetails.setMobile(objArr[1] != null ? objArr[1].toString() : "NA");
		employeeDetails.setUserDeviceAccessToken(objArr[2] != null ? objArr[2].toString() : null);
		employeeDetailsList.add(employeeDetails);
	    }
	}
	return employeeDetailsList;
    }

    
   

    
   
}
