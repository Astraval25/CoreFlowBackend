package com.astraval.coreflow.employee_module.salary;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.astraval.coreflow.employee_module.enums.SalaryPeriodStatus;

@ExtendWith(MockitoExtension.class)
class SalaryServiceTest {

    @Mock
    private EmployeeSalaryPeriodRepository salaryPeriodRepository;

    @Mock
    private EmployeeSalaryLineRepository salaryLineRepository;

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

    @Test
    void deleteSalaryPeriod_deletesDraftLinesAndPeriod() {
        EmployeeSalaryPeriod salaryPeriod = new EmployeeSalaryPeriod();
        salaryPeriod.setSalaryPeriodId(21L);
        salaryPeriod.setStatus(SalaryPeriodStatus.DRAFT);
        when(salaryPeriodRepository.findBySalaryPeriodIdAndCompanyCompanyId(21L, 7L))
                .thenReturn(Optional.of(salaryPeriod));

        salaryService.deleteSalaryPeriod(7L, 21L);

        verify(salaryLineRepository).deleteBySalaryPeriodSalaryPeriodId(21L);
        verify(salaryPeriodRepository).delete(salaryPeriod);
    }

    @Test
    void deleteSalaryPeriod_rejectsApprovedPeriod() {
        EmployeeSalaryPeriod salaryPeriod = new EmployeeSalaryPeriod();
        salaryPeriod.setSalaryPeriodId(21L);
        salaryPeriod.setStatus(SalaryPeriodStatus.APPROVED);
        when(salaryPeriodRepository.findBySalaryPeriodIdAndCompanyCompanyId(21L, 7L))
                .thenReturn(Optional.of(salaryPeriod));

        RuntimeException error = assertThrows(
                RuntimeException.class,
                () -> salaryService.deleteSalaryPeriod(7L, 21L));

        assertTrue(error.getMessage().contains("Only DRAFT"));
        verify(salaryLineRepository, never()).deleteBySalaryPeriodSalaryPeriodId(21L);
        verify(salaryPeriodRepository, never()).delete(salaryPeriod);
    }
}
