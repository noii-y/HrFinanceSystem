package com.noy.hr.finance.dashboard.service;

import com.noy.hr.finance.dashboard.dto.DashboardOverviewDTO;
import com.noy.hr.finance.dashboard.dto.RecentActionDTO;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class DashboardService {

    // TODO: 后续注入 salary/social/finance 等模块的 Service 并做真实聚合

    public DashboardOverviewDTO getOverview() {
        DashboardOverviewDTO dto = new DashboardOverviewDTO();
        dto.setSalaryTotal(new BigDecimal("1234567.00"));
        dto.setInsuredEmployeeCount(156);
        dto.setPendingApprovalCount(8);
        dto.setVoucherCount(342);
        return dto;
    }

    public List<RecentActionDTO> getRecentActions(int limit) {
        List<RecentActionDTO> list = new ArrayList<>();

        RecentActionDTO a1 = new RecentActionDTO();
        a1.setId(1L);
        a1.setTitle("创建薪资方案");
        a1.setDescription("新建了\"2024年1月薪资方案\"");
        a1.setTime(Instant.now().minusSeconds(2 * 60 * 60));
        a1.setType("salary");
        list.add(a1);

        RecentActionDTO a2 = new RecentActionDTO();
        a2.setId(2L);
        a2.setTitle("审批社保申报");
        a2.setDescription("通过了\"12月社保缴费申报\"");
        a2.setTime(Instant.now().minusSeconds(4 * 60 * 60));
        a2.setType("social");
        list.add(a2);

        RecentActionDTO a3 = new RecentActionDTO();
        a3.setId(3L);
        a3.setTitle("生成财务凭证");
        a3.setDescription("自动生成了156条薪资发放凭证");
        a3.setTime(Instant.now().minusSeconds(24 * 60 * 60));
        a3.setType("finance");
        list.add(a3);

        RecentActionDTO a4 = new RecentActionDTO();
        a4.setId(4L);
        a4.setTitle("更新员工信息");
        a4.setDescription("批量导入了新员工档案");
        a4.setTime(Instant.now().minusSeconds(2 * 24 * 60 * 60));
        a4.setType("organization");
        list.add(a4);

        return list.subList(0, Math.min(limit, list.size()));
    }
}