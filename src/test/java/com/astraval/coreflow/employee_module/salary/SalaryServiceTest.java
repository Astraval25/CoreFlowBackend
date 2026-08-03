package com.astraval.coreflow.employee_module.salary;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SalaryServiceTest {

    @Mock
    private EmployeeSalaryPeriodRepository salaryPeriodRepository;

    @InjectMocks
    private SalaryService salaryService;

    @Test
    void getSalaryPeriods_withoutPeriodReturnsEveryCompanySalaryRun() {
        when(salaryPeriodRepository.findByCompanyCompanyIdOrderByFromDateDesc(7L))
                .thenReturn(List.of());

        assertTrue(salaryService.getSalaryPeriods(7L, (String) null).isEmpty());

        verify(salaryPeriodRepository).findByCompanyCompanyIdOrderByFromDateDesc(7L);
        verify(salaryPeriodRepository, never())
                .findByCompanyCompanyIdAndPeriodOrderByEmployeeEmployeeName(7L, null);
    }

    @Test
    void getEmployeeSalaryPeriods_withoutPeriodReturnsEveryEmployeeSalaryRun() {
        when(salaryPeriodRepository
                .findByCompanyCompanyIdAndEmployeeEmployeeIdOrderByFromDateDesc(7L, 11L))
                .thenReturn(List.of());

        assertTrue(salaryService.getSalaryPeriods(7L, 11L, (String) null).isEmpty());

        verify(salaryPeriodRepository)
                .findByCompanyCompanyIdAndEmployeeEmployeeIdOrderByFromDateDesc(7L, 11L);
        verify(salaryPeriodRepository, never())
                .findByCompanyCompanyIdAndEmployeeEmployeeIdAndPeriodOrderByFromDateDesc(7L, 11L, null);
    }

    @Test
    void getSalaryPeriods_withPeriodKeepsTheExistingFilter() {
        when(salaryPeriodRepository
                .findByCompanyCompanyIdAndPeriodOrderByEmployeeEmployeeName(7L, "202608"))
                .thenReturn(List.of());

        assertTrue(salaryService.getSalaryPeriods(7L, "202608").isEmpty());

        verify(salaryPeriodRepository)
                .findByCompanyCompanyIdAndPeriodOrderByEmployeeEmployeeName(7L, "202608");
        verify(salaryPeriodRepository, never()).findByCompanyCompanyIdOrderByFromDateDesc(7L);
    }
}
