package com.jsp.esop.controller;

import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDto;
import com.jsp.esop.dto.GrantDto;
import com.jsp.esop.repository.GrantRepository;
import com.jsp.esop.service.GrantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/grant")
public class GrantController {

    @Autowired
    private GrantService grantService;

    @Autowired
    private GrantRepository grantRepository;

    @RequestMapping(value = "/uploadGrants")
    public AppResponseDTO processuploadGrant(@RequestBody List<GrantDto> dtoList) {
        return grantService.processUploadGrant(dtoList);
    }

    @RequestMapping(value = "/getGrants")
    public AppResponseDTO getGrants() {
        return grantService.processGetGrants();

    }

    @RequestMapping("/getGrantbyId/{altKey}")
    public AppResponseDTO getGrantById(@PathVariable BigInteger altKey){
        return grantService.processGrantById(altKey);
    }

    @RequestMapping("getGrantsByPlanId/{planId}")
    public AppResponseDTO getGrantsByPlanId(@PathVariable("planId") BigInteger planId){
        return null;
    }

    @RequestMapping("getGrantsByPlanId/{planId}/{grantStaus}/{allocationStatus}")
    public AppResponseDTO getGrantsByPlanIdAndGrantStatusAndalloctionStatus(
            @PathVariable("planId") BigInteger planId,
            @PathVariable("grantStaus") BigInteger grantStaus,
            @PathVariable("allocationStatus") BigInteger allocationStatus)
    {
        return null;
    }

    @RequestMapping("approveGrant")
    public AppResponseDTO updateGrantsByAltKey(
            @PathVariable("grantStaus") BigInteger grantStaus,
            @PathVariable("grantDate") Date grantDate)
    {
        return null;
    }

    @RequestMapping("accessGrant")
    public AppResponseDTO updateIsAcceptedByAltKey(
            @PathVariable("grantStaus") BigInteger grantStaus,
            @PathVariable("grantDate") Date grantDate)
    {
        return null;
    }
}
