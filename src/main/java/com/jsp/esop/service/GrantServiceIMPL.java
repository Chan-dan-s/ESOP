package com.jsp.esop.service;


import lombok.RequiredArgsConstructor;
import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDto;
import com.jsp.esop.entity.GrantEntity;
import com.jsp.esop.repository.GrantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GrantServiceIMPL implements GrantService {

    @Autowired
    private final GrantRepository grantRepository;

    @Override
    public AppResponseDTO processUploadGrant(List<GrantDto> grantDTOList) {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList =
                    grantDTOList.stream()
                            .map(GrantEntity::new)
                            .collect(Collectors.toList());
            grantEntityList = grantRepository.saveAll(grantEntityList);
            appResponseDTO = new AppResponseDTO("200", "SUCCESS", null, grantEntityList);
        } catch (Exception exception) {
            appResponseDTO = new AppResponseDTO("200", "ERROE", exception.getMessage(), null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO getAllRecords(List<GrantDto> grantDtoList) {
        return null;
    }

    @Override
    public AppResponseDTO getGrantById(BigInteger altKey) {
        return null;
    }

    @Override
    public AppResponseDTO processGetGrants() {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList=
                    grantRepository.findAll();
            grantEntityList = grantRepository.saveAll(grantEntityList);
            appResponseDTO = new AppResponseDTO("200", "SUCCESS", null, grantEntityList);
        } catch (Exception exception) {
            appResponseDTO = new AppResponseDTO("200", "ERROE", exception.getMessage(), null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processGrantById(BigInteger altkey) {
        AppResponseDTO appResponseDTO = null;
        try {
            Optional<GrantEntity> grantEntityOptional=
                    grantRepository.findById(altkey);
            //BigInteger empId =  grantEntityOptional.get().getEmpId();

            appResponseDTO = new AppResponseDTO("200", "SUCCESS", null, grantEntityOptional.get());
        } catch (Exception exception) {
            appResponseDTO = new AppResponseDTO("200", "ERROR", exception.getMessage(), null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processGetGrantById(BigInteger altKey) {
        return null;
    }

    @Override
    public AppResponseDTO processGetGrantByPlanId(BigInteger planId) {
        return null;
    }

    @Override
    public AppResponseDTO getGrantsByPlanIdAndGrantStatusAndalloctionStatus(BigInteger planId, BigInteger grantStaus, BigInteger allocationStatus) {
        return null;
    }

    @Override
    public AppResponseDTO processGrantsByPlanId(BigInteger planId) {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList=
                    grantRepository.getGrantsByPlanId(planId);
            appResponseDTO = new AppResponseDTO("200", "SUCCESS", null, grantEntityList);
        } catch (Exception exception) {
            appResponseDTO = new AppResponseDTO("500", "ERROR", exception.getMessage(), null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processgetGrantByPlanIdAndGrantStatusAndAllocationStatus(BigInteger planId, String grantStatus, String allocationStatus) {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList=
                    grantRepository.processgetGrantByPlanIdAndGrantStatusAndAllocationStatus(grantStatus,planId,allocationStatus);
            appResponseDTO = new AppResponseDTO("200", "SUCCESS", null, grantEntityList);
        } catch (Exception exception) {
            appResponseDTO = new AppResponseDTO("500", "ERROR", exception.getMessage(), null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO updateGrantsByAltKey(String grantStatus, Date grantDate) {
        return null;
    }

    @Override
    public AppResponseDTO updateIsAcceptedByAltKey(String grantStatus, Date grantDate) {
        return null;
    }

    @Override
    public AppResponseDTO processApproveGrant(List<BigInteger> altKeyLists) {
        AppResponseDTO appResponseDTO = null;
        try {
                    grantRepository.updateGrantStatusByAltKey("APPROVED",new Date(),altKeyLists);
            appResponseDTO = new AppResponseDTO("200", "SUCCESS", null, altKeyLists);
        } catch (Exception exception) {
            appResponseDTO = new AppResponseDTO("500", "ERROR", exception.getMessage(), null);
        }
        return appResponseDTO;
    }


}
