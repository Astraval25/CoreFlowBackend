package com.astraval.coreflow.main_modules.companies;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.astraval.coreflow.main_modules.companies.dto.CompanySummaryDto;

@Repository
public interface CompanyRepository extends JpaRepository<Companies, Long> {

    @Query("SELECT new com.astraval.coreflow.main_modules.companies.dto.CompanySummaryDto(" +
           "c.companyId, c.companyName, c.industry, c.shortName, c.isActive, c.fsId) " +
           "FROM Companies c " +
           "JOIN UserCompanyMap ucm ON c.companyId = ucm.company.companyId " +
           "WHERE ucm.user.userId = :userId " +
           "ORDER BY c.companyName")
    List<CompanySummaryDto> findCompaniesByUserId(@Param("userId") Long userId);

    @Query("SELECT new com.astraval.coreflow.main_modules.companies.dto.CompanySummaryDto(" +
           "c.companyId, c.companyName, c.industry, c.shortName, c.isActive, c.fsId) " +
           "FROM Companies c " +
           "JOIN UserCompanyMap ucm ON c.companyId = ucm.company.companyId " +
           "WHERE ucm.user.userId = :userId " +
           "AND c.isActive = true " +
           "ORDER BY c.companyName")
    List<CompanySummaryDto> findActiveCompaniesByUserId(@Param("userId") Long userId);

    @Query("""
           SELECT c
           FROM Companies c
           WHERE c.isActive = true
           ORDER BY c.companyName
           """)
    List<Companies> findMarketplaceCompanies();

    @Query(value = """
           SELECT c.*
           FROM companies c
           WHERE c.is_active = true
             AND (CAST(:excludeCompanyId AS BIGINT) IS NULL OR c.company_id <> :excludeCompanyId)
             AND (
               LOWER(c.company_name) LIKE LOWER(CONCAT('%', :query, '%'))
               OR LOWER(COALESCE(c.short_name, '')) LIKE LOWER(CONCAT('%', :query, '%'))
               OR RIGHT(REGEXP_REPLACE(COALESCE(c.contact_phone, ''), '[^0-9]', '', 'g'), 10) = :phoneKey
             )
           ORDER BY
             CASE
               WHEN CAST(:phoneKey AS TEXT) IS NOT NULL
                 AND RIGHT(REGEXP_REPLACE(COALESCE(c.contact_phone, ''), '[^0-9]', '', 'g'), 10) = :phoneKey THEN 0
               ELSE 1
             END,
             c.company_name
           """, nativeQuery = true)
    List<Companies> searchConnectionCandidates(
            @Param("query") String query,
            @Param("phoneKey") String phoneKey,
            @Param("excludeCompanyId") Long excludeCompanyId);
}
