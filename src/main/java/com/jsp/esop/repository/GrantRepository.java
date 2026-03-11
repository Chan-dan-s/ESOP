package com.jsp.esop.repository;

import com.jsp.esop.entity.GrantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

@Repository
public interface GrantRepository extends JpaRepository<GrantEntity, BigInteger> {

    @Query(value = "from GrantEntity where planId=:planId")
    List<GrantEntity> getGrantsByPlanId(BigInteger planID);

    @Query("""
       from GrantEntity g
       where g.planId = :planId
       and g.grantStatus = :grantStatus
       and g.allocationStatus = :allocationStatus
       """)
    List<GrantEntity> processgetGrantByPlanIdAndGrantStatusAndAllocationStatus(
            @Param("grantStatus") String grantStatus,
            @Param("planId") BigInteger planId,
            @Param("allocationStatus") String allocationStatus);

    @Transactional
    @Modifying
    @Query(value = "update GrantEntity set grantStatus=: grantStatus, grantDate=:grantDate where altKey in:altKeyList")
    void updateGrantStatusByAltKey (@Param("grantStatus") String grantStatus,
                                    @Param("grantDate") Date grantDate, List<BigInteger>altKeyList);

    @Query(value = "update GrantEntity set grantStatus=: grantStatus, grantDate=:grantDate where altKey in:altKeyList")
    void updateIsAcceptedByAltKey(String acceptedValue,
                                  Date acceptedDate,
                                  List<BigInteger> altKeyLists);


}