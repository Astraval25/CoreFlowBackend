package com.astraval.coreflow.main_modules.companies;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;

import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.repository.Query;

class CompanyRepositoryQueryTest {

    @Test
    void connectionCandidateSearchUsesNativeSqlForPostgresPhoneNormalization() throws Exception {
        Method method = CompanyRepository.class.getMethod(
                "searchConnectionCandidates", String.class, String.class, Long.class);
        Query query = method.getAnnotation(Query.class);

        assertTrue(query.nativeQuery(),
                "REGEXP_REPLACE with PostgreSQL's global flag must not be parsed as JPQL/HQL");
    }
}
