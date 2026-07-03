package com.example.demo.employee;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.EmployeeEntity;



@Repository
public interface EmployeeRepository extends CrudRepository<EmployeeEntity, Integer> {

    Page<EmployeeEntity> findAll(Specification<EmployeeEntity> specification, Pageable pageable);

    List<EmployeeEntity> findAll(Specification<EmployeeEntity> specification);

    List<EmployeeEntity> findByEmployeeCodeContaining(String employeeCode);

    List<EmployeeEntity> findByNameAndMobile(String name, String mobile);

    List<EmployeeEntity> findByNameContaining(String name);

    List<EmployeeEntity> findByMobileContaining(String mobile);

    Optional<EmployeeEntity> findByName(String name);

    Optional<EmployeeEntity> findByEmployeeCode(String empCode);

    @Query(nativeQuery = true, value = "select count(id) from employee where employee_code=?1 ; ")
    int countByEmployeeCode(String employeeCode);

    @Query(nativeQuery = true, value = "select count(id) from employee where employee_code=?1 and id<>?2 ; ")
    int countByEmployeeCodeAndId(String employeeCode, Integer id);

    @Query(nativeQuery = true, value = "select count(id) from employee where mobile=?1 ; ")
    int countByMobileNumber(String mobileNumber);

    @Query(nativeQuery = true, value = "select count(id) from employee where mobile=?1 and id<>?2 ; ")
    int countByMobileNumberAndId(String mobileNumber, Integer id);

    @Query(nativeQuery = true, value = "SELECT name,mobile,user_device_access_token FROM employee where date_of_birth is not null and DATE_FORMAT(date_of_birth ,'%m-%d') = ?1 and resignation_disable != ?2 ")
    List<Object[]> searchByDOB(String queryDate, String status);

    @Query(nativeQuery = true, value = "select id, name, employee_code, resignation_disable from employee WHERE name LIKE %?1%  ")
    List<Object[]> getEmployeeAutoSearchDataByName(String empName);

    @Query(nativeQuery = true, value = "select id, name, employee_code, resignation_disable from employee WHERE employee_code LIKE %?1%  ")
    List<Object[]> getEmployeeAutoSearchDataByCode(String empcode);

   

    List<EmployeeEntity> findByIdInAndUserDeviceAccessTokenNotNull(List<Integer> ids);

    List<EmployeeEntity> findByIsDeploymentSpockAndUserDeviceAccessTokenNotNull(int isDeploymentSpock);

    @Modifying
    @Query(nativeQuery = true, value = "update employee set employee.user_device_access_token = ?1,updated_at=?3 where employee.id = ?2 ")
    void updateUserAccessCode(String accessCode, int id, Date dateWithTime);

    @Query(nativeQuery = true, value = "select name,employee.id employee_id,employee.employee_code,"
	    + "employee.user_device_access_token,employee.mobile,employee.email,employee.active from users,employee where employee.id = users.employee_id and users.id = ?1")
    List<Object[]> getBasicEmpDetailsByLoginId(int userId);

    @Modifying
    @Query("update EmployeeEntity u set u.isMobileAppInstalled = ?1, u.noOfLoginAttempts = ?2, u.mobileAppInstalledDate = ?3,u.lastLoginDate = ?4,u.appOs = ?5,u.appCurrentVersion = ?6 where u.id = ?7 ")
    int updateAppUsageDetails(int isMobileAppInstalled, int noOfLoginAttempts, Date mobileAppInstalledDate,
	    Date lastLoginDate, String appOs, String appCurrentVersion, int customerId);

}
