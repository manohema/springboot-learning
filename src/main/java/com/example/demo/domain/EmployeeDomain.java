package com.example.demo.domain;
import java.util.Date;
import java.util.List;


import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString
@NoArgsConstructor
public class EmployeeDomain extends BaseDomain {

    @NotEmpty
    private String name;
    private String fatherName;
    private String gender;
    private Date dateOfBirth;
    @NotEmpty
    private String mobile;
    private String alterMobile;
    private String email;
    private String alterEmail;
    @NotEmpty
    private Date dateOfJoin;
    private Date dateOfResign;
    private String proofNumber;
    private String emergencyMobile;
    private int bloodGroupId;
    private String bloodGroupName;
    @NotEmpty
    private int shiftId;
    private String shiftName;

    private String employeeCode;

    private String resignationDisable;

    private int isDeptHead;

    private byte[] profilePicture;

    @NotEmpty
    private int designationId;
    private String designationName;

    private int deptId;
    private String deptName;
    private String profPicture;
    private String userId;
    private String esiRefNo;
    private String pfUANNo;
    private String seqNum;
    private int reportsTo;
    private String reportsToName;
    private int isWFHEnabled;
    private String imageUrl;

    private int branchCordinatorId;
    private String branchCordinatorName; 
    
    private double avgFeedbackScore;

    private String maritalStatus;

    private String userDeviceAccessToken;

    private String highestQualification;

    private int isMobileAppInstalled;

    private String appCurrentVersion;

    private int noOfLoginAttempts;

    private Date mobileAppInstalledDate;

    private Date lastLoginDate;

    private String appOs;

    private double avgAppUsageDuration;

    private Integer isDeploymentSpock;

   

}
