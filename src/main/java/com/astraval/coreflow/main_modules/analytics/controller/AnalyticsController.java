package com.astraval.coreflow.main_modules.analytics.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.astraval.coreflow.common.util.ApiResponse;
import com.astraval.coreflow.common.util.ApiResponseFactory;
import com.astraval.coreflow.main_modules.analytics.dto.BusinessGrowthDto;
import com.astraval.coreflow.main_modules.analytics.dto.CashFlowDto;
import com.astraval.coreflow.main_modules.analytics.dto.DashboardKpiDto;
import com.astraval.coreflow.main_modules.analytics.dto.EmployeeAnalyticsOverviewDto;
import com.astraval.coreflow.main_modules.analytics.dto.EmployeeDailyAnalyticsDto;
import com.astraval.coreflow.main_modules.analytics.dto.ExpenseAnalyticsReportDto;
import com.astraval.coreflow.main_modules.analytics.dto.ItemFrequencyDto;
import com.astraval.coreflow.main_modules.analytics.dto.LeaveAnalyticsReportDto;
import com.astraval.coreflow.main_modules.analytics.dto.MonthlyTrendDto;
import com.astraval.coreflow.main_modules.analytics.dto.OrderHistoryDto;
import com.astraval.coreflow.main_modules.analytics.dto.PartyOrderPaymentTrendDto;
import com.astraval.coreflow.main_modules.analytics.dto.PartyItemReportDto;
import com.astraval.coreflow.main_modules.analytics.dto.PaymentHistoryDto;
import com.astraval.coreflow.main_modules.analytics.dto.OrderFrequencyDto;
import com.astraval.coreflow.main_modules.analytics.dto.PaymentFrequencyDto;
import com.astraval.coreflow.main_modules.analytics.dto.PaymentModeDistributionDto;
import com.astraval.coreflow.main_modules.analytics.dto.ProfitByItemDto;
import com.astraval.coreflow.main_modules.analytics.dto.RevenueExpenseDto;
import com.astraval.coreflow.main_modules.analytics.dto.RunningAmountDto;
import com.astraval.coreflow.main_modules.analytics.dto.SalesPurchaseByItemDto;
import com.astraval.coreflow.main_modules.analytics.dto.SalesPurchaseByPartyDto;
import com.astraval.coreflow.main_modules.analytics.dto.SalesPurchaseSummaryDto;
import com.astraval.coreflow.main_modules.analytics.dto.SalaryAnalyticsReportDto;
import com.astraval.coreflow.main_modules.analytics.dto.TopItemDto;
import com.astraval.coreflow.main_modules.analytics.dto.WorkItemAnalyticsReportDto;
import com.astraval.coreflow.main_modules.analytics.dto.WorkLogAnalyticsReportDto;
import com.astraval.coreflow.main_modules.analytics.service.AnalyticsService;

@RestController
@RequestMapping("/api/companies")
public class AnalyticsController {

    private static final int DEFAULT_PERIOD_YEARS = 1;

    @Autowired
    private AnalyticsService analyticsService;

    private LocalDate defaultStart(LocalDate startDate) {
        return startDate != null ? startDate : LocalDate.now().minusYears(DEFAULT_PERIOD_YEARS);
    }

    private LocalDate defaultEnd(LocalDate endDate) {
        return endDate != null ? endDate : LocalDate.now();
    }

    // ========================
    // Section 1: Order Frequency
    // ========================

    @GetMapping("/{companyId}/analytics/sales/order-frequency")
    public ApiResponse<List<OrderFrequencyDto>> salesOrderFrequency(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getSalesOrderFrequency(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Sales order frequency retrieved");
    }

    @GetMapping("/{companyId}/analytics/purchase/order-frequency")
    public ApiResponse<List<OrderFrequencyDto>> purchaseOrderFrequency(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getPurchaseOrderFrequency(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Purchase order frequency retrieved");
    }

    // ========================
    // Section 1: Payment Frequency
    // ========================

    @GetMapping("/{companyId}/analytics/sales/payment-frequency")
    public ApiResponse<List<PaymentFrequencyDto>> salesPaymentFrequency(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getSalesPaymentFrequency(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Sales payment frequency retrieved");
    }

    @GetMapping("/{companyId}/analytics/purchase/payment-frequency")
    public ApiResponse<List<PaymentFrequencyDto>> purchasePaymentFrequency(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getPurchasePaymentFrequency(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Purchase payment frequency retrieved");
    }

    // ========================
    // Section 1: Item Frequency
    // ========================

    @GetMapping("/{companyId}/analytics/sales/item-frequency")
    public ApiResponse<List<ItemFrequencyDto>> salesItemFrequency(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getSalesItemFrequency(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Sales item frequency retrieved");
    }

    @GetMapping("/{companyId}/analytics/purchase/item-frequency")
    public ApiResponse<List<ItemFrequencyDto>> purchaseItemFrequency(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getPurchaseItemFrequency(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Purchase item frequency retrieved");
    }

    // ========================
    // Section 1: Running Order Amount
    // ========================

    @GetMapping("/{companyId}/analytics/sales/running-order-amount")
    public ApiResponse<List<RunningAmountDto>> salesRunningOrderAmount(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getSalesRunningOrderAmount(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Sales running order amount retrieved");
    }

    @GetMapping("/{companyId}/analytics/purchase/running-order-amount")
    public ApiResponse<List<RunningAmountDto>> purchaseRunningOrderAmount(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getPurchaseRunningOrderAmount(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Purchase running order amount retrieved");
    }

    // ========================
    // Section 1: Running Payment Amount
    // ========================

    @GetMapping("/{companyId}/analytics/sales/running-payment-amount")
    public ApiResponse<List<RunningAmountDto>> salesRunningPaymentAmount(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getSalesRunningPaymentAmount(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Sales running payment amount retrieved");
    }

    @GetMapping("/{companyId}/analytics/purchase/running-payment-amount")
    public ApiResponse<List<RunningAmountDto>> purchaseRunningPaymentAmount(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getPurchaseRunningPaymentAmount(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Purchase running payment amount retrieved");
    }

    // ========================
    // Section 2: Sales/Purchase by Party
    // ========================

    @GetMapping("/{companyId}/analytics/sales/by-customer")
    public ApiResponse<List<SalesPurchaseByPartyDto>> salesByCustomer(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getSalesByCustomer(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Sales by customer retrieved");
    }

    @GetMapping("/{companyId}/analytics/purchase/by-vendor")
    public ApiResponse<List<SalesPurchaseByPartyDto>> purchaseByVendor(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getPurchaseByVendor(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Purchase by vendor retrieved");
    }

    @GetMapping("/{companyId}/analytics/customers/{customerId}/order-payment-trend")
    public ApiResponse<List<PartyOrderPaymentTrendDto>> customerOrderPaymentTrend(
            @PathVariable Long companyId,
            @PathVariable Long customerId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(
                analyticsService.getCustomerOrderPaymentTrend(
                        companyId,
                        customerId,
                        defaultStart(startDate),
                        defaultEnd(endDate)),
                "Customer order-payment trend retrieved");
    }

    @GetMapping("/{companyId}/analytics/vendors/{vendorId}/order-payment-trend")
    public ApiResponse<List<PartyOrderPaymentTrendDto>> vendorOrderPaymentTrend(
            @PathVariable Long companyId,
            @PathVariable Long vendorId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(
                analyticsService.getVendorOrderPaymentTrend(
                        companyId,
                        vendorId,
                        defaultStart(startDate),
                        defaultEnd(endDate)),
                "Vendor order-payment trend retrieved");
    }

    @GetMapping("/{companyId}/analytics/employees/overview")
    public ApiResponse<List<EmployeeAnalyticsOverviewDto>> employeeAnalyticsOverview(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(
                analyticsService.getEmployeeAnalyticsOverview(
                        companyId,
                        defaultStart(startDate),
                        defaultEnd(endDate)),
                "Employee analytics overview retrieved");
    }

    @GetMapping("/{companyId}/analytics/employees/{employeeId}/daily")
    public ApiResponse<List<EmployeeDailyAnalyticsDto>> employeeDailyAnalytics(
            @PathVariable Long companyId,
            @PathVariable Long employeeId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(
                analyticsService.getEmployeeDailyAnalytics(
                        companyId,
                        employeeId,
                        defaultStart(startDate),
                        defaultEnd(endDate)),
                "Employee daily analytics retrieved");
    }

    // ========================
    // Section 2: Sales/Purchase by Item
    // ========================

    @GetMapping("/{companyId}/analytics/sales/by-item")
    public ApiResponse<List<SalesPurchaseByItemDto>> salesByItem(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getSalesByItem(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Sales by item retrieved");
    }

    @GetMapping("/{companyId}/analytics/purchase/by-item")
    public ApiResponse<List<SalesPurchaseByItemDto>> purchaseByItem(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getPurchaseByItem(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Purchase by item retrieved");
    }

    // ========================
    // Section 2: Sales/Purchase Summary
    // ========================

    @GetMapping("/{companyId}/analytics/sales/summary")
    public ApiResponse<SalesPurchaseSummaryDto> salesSummary(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getSalesSummary(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Sales summary retrieved");
    }

    @GetMapping("/{companyId}/analytics/purchase/summary")
    public ApiResponse<SalesPurchaseSummaryDto> purchaseSummary(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getPurchaseSummary(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Purchase summary retrieved");
    }

    // ========================
    // Section 2: Profit by Item
    // ========================

    @GetMapping("/{companyId}/analytics/profit/by-item")
    public ApiResponse<List<ProfitByItemDto>> profitByItem(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getProfitByItem(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Profit by item retrieved");
    }

    // ========================
    // Section 3: Cash Flow
    // ========================

    @GetMapping("/{companyId}/analytics/dashboard/cash-flow")
    public ApiResponse<List<CashFlowDto>> cashFlow(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getCashFlow(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Cash flow retrieved");
    }

    // ========================
    // Section 3: Revenue vs Expense
    // ========================

    @GetMapping("/{companyId}/analytics/dashboard/revenue-expense")
    public ApiResponse<List<RevenueExpenseDto>> revenueVsExpense(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getRevenueVsExpense(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Revenue vs expense retrieved");
    }

    // ========================
    // Section 3: Top Selling Items
    // ========================

    @GetMapping("/{companyId}/analytics/dashboard/top-selling-items")
    public ApiResponse<List<TopItemDto>> topSellingItems(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(defaultValue = "10") int limit) {
        return ApiResponseFactory.ok(analyticsService.getTopSellingItems(companyId, defaultStart(startDate), defaultEnd(endDate), limit),
                "Top selling items retrieved");
    }

    // ========================
    // Section 3: Top Profitable Items
    // ========================

    @GetMapping("/{companyId}/analytics/dashboard/top-profitable-items")
    public ApiResponse<List<TopItemDto>> topProfitableItems(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(defaultValue = "10") int limit) {
        return ApiResponseFactory.ok(analyticsService.getTopProfitableItems(companyId, defaultStart(startDate), defaultEnd(endDate), limit),
                "Top profitable items retrieved");
    }

    // ========================
    // Section 3: Payment Mode Distribution
    // ========================

    @GetMapping("/{companyId}/analytics/dashboard/payment-mode-distribution")
    public ApiResponse<List<PaymentModeDistributionDto>> paymentModeDistribution(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getPaymentModeDistribution(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Payment mode distribution retrieved");
    }

    // ========================
    // Section 3: Business Growth
    // ========================

    @GetMapping("/{companyId}/analytics/dashboard/business-growth")
    public ApiResponse<List<BusinessGrowthDto>> businessGrowth(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getBusinessGrowth(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Business growth retrieved");
    }

    // ========================
    // Section 3: Dashboard KPI
    // ========================

    @GetMapping("/{companyId}/analytics/dashboard/kpi")
    public ApiResponse<DashboardKpiDto> dashboardKpi(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getDashboardKpi(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Dashboard KPI retrieved");
    }

    // ========================
    // Section 3: Monthly Trend
    // ========================

    @GetMapping("/{companyId}/analytics/dashboard/monthly-trend")
    public ApiResponse<List<MonthlyTrendDto>> monthlyTrend(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponseFactory.ok(analyticsService.getMonthlyTrend(companyId, defaultStart(startDate), defaultEnd(endDate)),
                "Monthly trend retrieved");
    }

    @GetMapping("/{companyId}/analytics/history/orders")
    public ApiResponse<List<OrderHistoryDto>> orderHistory(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false, defaultValue = "ALL") String orderType,
            @RequestParam(required = false, defaultValue = "ALL") String paidState,
            @RequestParam(required = false) String statuses) {
        return ApiResponseFactory.ok(
                analyticsService.getOrderHistory(
                        companyId,
                        defaultStart(startDate),
                        defaultEnd(endDate),
                        orderType,
                        paidState,
                        statuses),
                "Order history retrieved");
    }

    @GetMapping("/{companyId}/analytics/history/payments")
    public ApiResponse<List<PaymentHistoryDto>> paymentHistory(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false, defaultValue = "ALL") String paymentType,
            @RequestParam(required = false) String statuses) {
        return ApiResponseFactory.ok(
                analyticsService.getPaymentHistory(
                        companyId,
                        defaultStart(startDate),
                        defaultEnd(endDate),
                        paymentType,
                        statuses),
                "Payment history retrieved");
    }

    @GetMapping("/{companyId}/analytics/reports/sales/customer-items")
    public ApiResponse<List<PartyItemReportDto>> customerItemSalesReport(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) Long customerId,
            @RequestParam(required = false) Long itemId) {
        return ApiResponseFactory.ok(
                analyticsService.getCustomerItemSalesReport(
                        companyId, defaultStart(startDate), defaultEnd(endDate), customerId, itemId),
                "Customer item sales report retrieved");
    }

    @GetMapping("/{companyId}/analytics/reports/purchase/vendor-items")
    public ApiResponse<List<PartyItemReportDto>> vendorItemPurchaseReport(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) Long vendorId,
            @RequestParam(required = false) Long itemId) {
        return ApiResponseFactory.ok(
                analyticsService.getVendorItemPurchaseReport(
                        companyId, defaultStart(startDate), defaultEnd(endDate), vendorId, itemId),
                "Vendor item purchase report retrieved");
    }

    @GetMapping("/{companyId}/analytics/reports/employees/salary")
    public ApiResponse<List<SalaryAnalyticsReportDto>> salaryReport(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) String status) {
        return ApiResponseFactory.ok(
                analyticsService.getSalaryReport(
                        companyId, defaultStart(startDate), defaultEnd(endDate), employeeId, status),
                "Salary report retrieved");
    }

    @GetMapping("/{companyId}/analytics/reports/employees/leaves")
    public ApiResponse<List<LeaveAnalyticsReportDto>> leaveReport(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) String status) {
        return ApiResponseFactory.ok(
                analyticsService.getLeaveReport(
                        companyId, defaultStart(startDate), defaultEnd(endDate), employeeId, status),
                "Leave report retrieved");
    }

    @GetMapping("/{companyId}/analytics/reports/employees/work-items")
    public ApiResponse<List<WorkItemAnalyticsReportDto>> workItemReport(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) Long workDefinitionId,
            @RequestParam(required = false) String status) {
        return ApiResponseFactory.ok(
                analyticsService.getWorkItemReport(
                        companyId, defaultStart(startDate), defaultEnd(endDate), employeeId, workDefinitionId, status),
                "Work item report retrieved");
    }

    @GetMapping("/{companyId}/analytics/reports/employees/work-logs")
    public ApiResponse<List<WorkLogAnalyticsReportDto>> workLogReport(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) Long workDefinitionId,
            @RequestParam(required = false) String status) {
        return ApiResponseFactory.ok(
                analyticsService.getWorkLogReport(
                        companyId, defaultStart(startDate), defaultEnd(endDate), employeeId, workDefinitionId, status),
                "Work log report retrieved");
    }

    @GetMapping("/{companyId}/analytics/reports/expenses")
    public ApiResponse<List<ExpenseAnalyticsReportDto>> expenseReport(
            @PathVariable Long companyId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) Long customerId,
            @RequestParam(required = false) Long vendorId,
            @RequestParam(required = false) Long accountId,
            @RequestParam(required = false) String accountType) {
        return ApiResponseFactory.ok(
                analyticsService.getExpenseReport(
                        companyId, defaultStart(startDate), defaultEnd(endDate),
                        customerId, vendorId, accountId, accountType),
                "Expense and savings report retrieved");
    }
}
