package com.jsp.esop.service;

import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDto;
import com.jsp.esop.entity.GrantEntity;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

public interface GrantService {

    AppResponseDTO getAllRecords(List<GrantDto> grantDtoList);
    AppResponseDTO getGrantById(BigInteger altKey);

    AppResponseDTO processUploadGrant(List<GrantDto> dtoList);

    AppResponseDTO processGetGrants();

    AppResponseDTO processGrantById(BigInteger altKey);

    public AppResponseDTO processGetGrantById(BigInteger altKey);
    public AppResponseDTO processGetGrantByPlanId(BigInteger planId);

    public AppResponseDTO getGrantsByPlanIdAndGrantStatusAndalloctionStatus(
            @PathVariable("planId") BigInteger planId,
            @PathVariable("grantStaus") BigInteger grantStaus,
            @PathVariable("allocationStatus") BigInteger allocationStatus);

    AppResponseDTO processGrantsByPlanId(BigInteger planId);

    AppResponseDTO processgetGrantByPlanIdAndGrantStatusAndAllocationStatus(BigInteger planId, String grantStatus, String allocationStatus);

    AppResponseDTO updateGrantsByAltKey(String grantStatus, Date grantDate);
    AppResponseDTO updateIsAcceptedByAltKey(String grantStatus, Date grantDate);

    public AppResponseDTO processApproveGrant(
            List<BigInteger> altKeyLists
    );
}

