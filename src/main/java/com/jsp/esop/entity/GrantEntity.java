package com.jsp.esop.entity;

import com.jsp.esop.dto.GrantDto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.math.BigInteger;
import java.util.Date;
@Data
@Entity
@Table(name = "grant_master")
public class GrantEntity {
    @Id
    @Column(name = "alt_key")
    private BigInteger altKey;

    @Column(name = " emp_id")
    private BigInteger empId;

    @Column(name = "grant_number")
    private Long grantNumber;

    @Column(name = "grant_price")
    private Double grantPrice;

    private String grantStatus = "PENDING";


    //private String alloctionStatus = "PENDING";

    @Column(name = "is_accepted")
    private String isAccepted = "NO";

    @Column(name = "accepted_date")
    private Date acceptedDate;

    @Column(name = "frequency")
    private Long frequency;

    @Column(name = "plan_id")
    private BigInteger planId;

    @Column(name = "create_date")
    private Date createDate = new Date();

    @Column(name = "modifiedd_date")
    private Date modifiedDate;

    @Column(name = "grant_date")
    private Date grantDate;

    @Column(name="alloction_status")
    private String allocationStatus;

    public GrantEntity(GrantDto grantDto) {
        this.grantNumber = grantDto.getGrantNumber();
        this.grantPrice = grantDto.getPrice();
        this.frequency = grantDto.getFrequency();
        this.planId = grantDto.getPlanId();
        this.empId=grantDto.getEmpId();
    }

    public GrantEntity() {

    }
}