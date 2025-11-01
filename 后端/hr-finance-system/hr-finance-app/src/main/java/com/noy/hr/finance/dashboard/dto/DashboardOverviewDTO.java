package com.noy.hr.finance.dashboard.dto;

import java.math.BigDecimal;

public class DashboardOverviewDTO {
    private BigDecimal salaryTotal;
    private Integer insuredEmployeeCount;
    private Integer pendingApprovalCount;
    private Integer voucherCount;

    public BigDecimal getSalaryTotal() { return salaryTotal; }
    public void setSalaryTotal(BigDecimal salaryTotal) { this.salaryTotal = salaryTotal; }

    public Integer getInsuredEmployeeCount() { return insuredEmployeeCount; }
    public void setInsuredEmployeeCount(Integer insuredEmployeeCount) { this.insuredEmployeeCount = insuredEmployeeCount; }

    public Integer getPendingApprovalCount() { return pendingApprovalCount; }
    public void setPendingApprovalCount(Integer pendingApprovalCount) { this.pendingApprovalCount = pendingApprovalCount; }

    public Integer getVoucherCount() { return voucherCount; }
    public void setVoucherCount(Integer voucherCount) { this.voucherCount = voucherCount; }
}