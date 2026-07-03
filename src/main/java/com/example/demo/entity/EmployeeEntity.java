package com.example.demo.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.annotations.BatchSize;

import com.example.demo.domain.EmployeeDomain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*CREATE TABLE `employee` (
  `dup_id` varchar(45) DEFAULT NULL,
  `testing` varchar(45) DEFAULT NULL,
  `id` varchar(45) NOT NULL,
  `name` varchar(250) DEFAULT NULL,
  `father_name` varchar(250) DEFAULT NULL,
  `gender` varchar(45) DEFAULT NULL,
  `date_of_birth` date DEFAULT NULL,
  `mobile` varchar(45) DEFAULT NULL,
  `alter_mobile` varchar(45) DEFAULT NULL,
  `email` varchar(250) DEFAULT NULL,
  `alter_email` varchar(245) DEFAULT NULL,
  `branch` json DEFAULT NULL,
  `designation` varchar(45) DEFAULT NULL,
  `date_of_join` date DEFAULT NULL,
  `date_of_resign` date DEFAULT NULL,
  `statutory_details` text,
  `proof_number` varchar(250) DEFAULT NULL,
  `emergency_mobile` varchar(250) DEFAULT NULL,
  `blood_group` varchar(45) DEFAULT NULL,
  `shift` varchar(45) DEFAULT NULL,
  `active` tinyint(4) DEFAULT '1',
  `created_at` date DEFAULT NULL,
  `updated_at` date DEFAULT NULL,
  `deleted_at` date DEFAULT NULL,
  `updated_by` varchar(45) DEFAULT NULL,
  `created_by` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

*/
@Getter
@Setter
@Entity
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeEntity extends BaseEntity {

    @Column(name = "seq_num", unique = true, nullable = false)
    private String seqNum;

    
    @Column(name = "name")
    private String name;

    @Column(name = "father_name")
    private String fatherName;

    @Column(name = "gender")
    private String gender;

    @Column(name = "date_of_birth")
    private Date dateOfBirth;

    @Column(name = "mobile", unique = true, nullable = false)
    private String mobile;

    @Column(name = "alter_mobile")
    private String alterMobile;

    @Column(name = "email")
    private String email;

    @Column(name = "alter_email")
    private String alterEmail;

    @Column(name = "date_of_join")
    private Date dateOfJoin;

    @Column(name = "date_of_resign")
    private Date dateOfResign;

    @jakarta.persistence.Column(name = "proof_number")
    private String proofNumber;

    @Column(name = "emergency_mobile")
    private String emergencyMobile;

    @Column(name = "employee_code", unique = true)
    private String employeeCode;

    @Column(name = "esi_no")
    private String esiRefNo;

    @Column(name = "pf_uan")
    private String pfUANNo;

    @Column(name = "resignation_disable")
    private String resignationDisable;

    @Column(name = "is_dept_head", nullable = false, columnDefinition = "INT NOT NULL DEFAULT 1")
    private int isDeptHead;

    @Column(name = "is_wfh_enabled", nullable = false, columnDefinition = "INT NOT NULL DEFAULT 0")
    private int isWFHEnabled;

    @Column(name = "is_deployment_spock")
    private Integer isDeploymentSpock;

    @Column(name = "profile_picture_url", columnDefinition = "MEDIUMBLOB")
    private String profilePictureUrl;  

    @Column(name = "reports_to", columnDefinition = "INT")
    private int reportsTo;

    @Column(name = "reports_to_name", columnDefinition = "varchar(255)")
    private String reportsToName;

    @Column(name = "branch_cordinator_id", columnDefinition = "INT DEFAULT 0")
    private int branchCordinatorId;

    @Column(name = "branch_cordinator_name")
    private String branchCordinatorName;

    
    @Column(name = "marital_status")
    private String maritalStatus;

    @Column(name = "highest_qualification")
    private String highestQualification;

    @Column(name = "user_device_access_token")
    private String userDeviceAccessToken;

    @Column(name = "is_mobile_app_installed", columnDefinition = "integer default 0")
    private int isMobileAppInstalled;

    @Column(name = "app_current_version")
    private String appCurrentVersion;

    @Column(name = "no_of_login_count", columnDefinition = "integer default 0")
    private int noOfLoginAttempts;

    @Column(name = "app_install_date", columnDefinition = "datetime")
    private Date mobileAppInstalledDate;

    @Column(name = "last_login_date", columnDefinition = "datetime")
    private Date lastLoginDate;

    @Column(name = "app_os")
    private String appOs;

    @Column(name = "avg_app_usage_time", columnDefinition = "double DEFAULT 0")
    private double avgAppUsageDuration;

    public EmployeeEntity(EmployeeDomain domain) {
	super();
	this.id = domain.getId();
	this.active = domain.getActive();
	this.name = domain.getName();
	this.fatherName = domain.getFatherName();
	this.gender = domain.getGender();
	this.dateOfBirth = domain.getDateOfBirth();
	this.mobile = domain.getMobile();
	this.alterMobile = domain.getAlterMobile();
	this.email = domain.getEmail();
	this.alterEmail = domain.getAlterEmail();
	this.dateOfJoin = domain.getDateOfJoin();
	this.dateOfResign = domain.getDateOfResign();
	this.proofNumber = domain.getProofNumber();
	this.emergencyMobile = domain.getEmergencyMobile();
	this.employeeCode = domain.getEmployeeCode();
	this.resignationDisable = domain.getResignationDisable();
	this.isDeptHead = domain.getIsDeptHead();
	this.seqNum = domain.getSeqNum();
	this.reportsTo = domain.getReportsTo();
	this.reportsToName = domain.getReportsToName();
	this.branchCordinatorId = domain.getBranchCordinatorId();
	this.branchCordinatorName = domain.getBranchCordinatorName();
	this.pfUANNo = domain.getPfUANNo();
	this.esiRefNo = domain.getEsiRefNo();
	this.isWFHEnabled = domain.getIsWFHEnabled();
	this.maritalStatus = domain.getMaritalStatus();
	this.highestQualification = domain.getHighestQualification();
	this.userDeviceAccessToken = domain.getUserDeviceAccessToken();
	this.appCurrentVersion = domain.getAppCurrentVersion();
	this.isMobileAppInstalled = domain.getIsMobileAppInstalled();
	this.noOfLoginAttempts = domain.getNoOfLoginAttempts();
	this.mobileAppInstalledDate = domain.getMobileAppInstalledDate();
	this.lastLoginDate = domain.getLastLoginDate();
	this.appOs = domain.getAppOs();
	this.avgAppUsageDuration = domain.getAvgAppUsageDuration();
	this.isDeploymentSpock = domain.getIsDeploymentSpock();
    }


    public EmployeeDomain getEmployeeDomain() {

	

	


	EmployeeDomain employeeDomain = new EmployeeDomain();

	employeeDomain.setId(this.getId());
	employeeDomain.setActive(this.getActive());
	employeeDomain.setName(this.getName() == null ? "NA" : this.getName());
	employeeDomain.setFatherName(
		this.getFatherName() == null ? "NA" : this.getFatherName());
	employeeDomain
		.setGender(this.getGender() == null ? "NA" : this.getGender());
	
	employeeDomain
		.setMobile(this.getMobile() == null ? "NA" : this.getMobile());
	employeeDomain.setAlterMobile(
		this.getAlterMobile() == null ? "NA" : this.getAlterMobile());
	employeeDomain.setEmail(this.getEmail() == null ? "NA" : this.getEmail());
	employeeDomain.setAlterEmail(
		this.getAlterEmail() == null ? "NA" : this.getAlterEmail());
	employeeDomain.setProofNumber(
		this.getProofNumber() == null ? "NA" : this.getProofNumber());
	employeeDomain.setEmergencyMobile(this.getEmergencyMobile() == null ? "NA"
		: this.getEmergencyMobile());
	employeeDomain
		.setSeqNum(this.getSeqNum() == null ? "NA" : this.getSeqNum());

	
	
	employeeDomain.setIsWFHEnabled(this.getIsWFHEnabled());
	employeeDomain.setEmployeeCode(
		this.getEmployeeCode() == null ? "NA" : this.getEmployeeCode());
	employeeDomain
		.setResignationDisable(this.getResignationDisable() == null ? "NA"
			: this.getResignationDisable());
	employeeDomain.setIsDeptHead(this.getIsDeptHead());
	employeeDomain.setProfPicture(this.getProfilePictureUrl());
	
	
	employeeDomain.setEsiRefNo(this.getEsiRefNo());
	employeeDomain.setPfUANNo(this.getPfUANNo());
	employeeDomain.setReportsTo(this.getReportsTo());
	employeeDomain.setReportsToName(this.getReportsToName());
	employeeDomain.setBranchCordinatorId(this.getBranchCordinatorId());
	employeeDomain.setBranchCordinatorName(this.getBranchCordinatorName());
	employeeDomain.setMaritalStatus(
		this.getMaritalStatus() == null ? "NA" : this.getMaritalStatus());
	employeeDomain.setHighestQualification(
		this.getHighestQualification() == null ? "NA"
			: this.getHighestQualification());
	employeeDomain.setAppOs(this.getAppOs());
	employeeDomain.setIsMobileAppInstalled(this.getIsMobileAppInstalled());
	employeeDomain.setLastLoginDate(this.getLastLoginDate());
	employeeDomain.setMobileAppInstalledDate(this.getMobileAppInstalledDate());
	employeeDomain.setNoOfLoginAttempts(this.getNoOfLoginAttempts());
	employeeDomain.setIsWFHEnabled(this.getIsWFHEnabled());
	employeeDomain.setAppCurrentVersion(this.getAppCurrentVersion());
	employeeDomain.setIsDeploymentSpock(this.getIsDeploymentSpock());
	return employeeDomain;



  
	
	
    }

    }