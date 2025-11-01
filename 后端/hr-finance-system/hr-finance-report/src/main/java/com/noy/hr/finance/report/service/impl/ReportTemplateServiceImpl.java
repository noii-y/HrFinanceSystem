package com.noy.hr.finance.report.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.report.entity.ReportTemplate;
import com.noy.hr.finance.report.mapper.ReportTemplateMapper;
import com.noy.hr.finance.report.service.ReportTemplateService;
import org.springframework.stereotype.Service;

@Service
public class ReportTemplateServiceImpl extends ServiceImpl<ReportTemplateMapper, ReportTemplate> implements ReportTemplateService {
}