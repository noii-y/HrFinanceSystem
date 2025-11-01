package com.noy.hr.finance.social.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.social.entity.SocialStatement;
import com.noy.hr.finance.social.mapper.SocialStatementMapper;
import com.noy.hr.finance.social.service.SocialStatementService;
import org.springframework.stereotype.Service;

@Service
public class SocialStatementServiceImpl extends ServiceImpl<SocialStatementMapper, SocialStatement> implements SocialStatementService {
}