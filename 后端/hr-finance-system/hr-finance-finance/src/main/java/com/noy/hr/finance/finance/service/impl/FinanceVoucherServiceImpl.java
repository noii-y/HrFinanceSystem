package com.noy.hr.finance.finance.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.finance.entity.FinanceVoucher;
import com.noy.hr.finance.finance.mapper.FinanceVoucherMapper;
import com.noy.hr.finance.finance.service.FinanceVoucherService;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class FinanceVoucherServiceImpl extends ServiceImpl<FinanceVoucherMapper, FinanceVoucher> implements FinanceVoucherService {
    
    @Override
    public Boolean postVoucher(Long id) {
        log.info("凭证过账操作 - 凭证ID: {}", id);
        
        // TODO: 后续完善点：
        // 1. 验证凭证存在且状态为审核(1)
        // 2. 检查凭证借贷平衡
        // 3. 验证会计科目有效性
        // 4. 更新凭证状态为过账(2)
        // 5. 生成总账分录
        // 6. 更新科目余额
        // 7. 记录操作日志
        
        FinanceVoucher voucher = getById(id);
        if (voucher == null) {
            log.warn("凭证不存在 - ID: {}", id);
            throw new RuntimeException("凭证不存在");
        }
        
        if (voucher.getStatus() != 1) {
            log.warn("凭证状态不正确，无法过账 - ID: {}, 当前状态: {}", id, voucher.getStatus());
            throw new RuntimeException("凭证状态不正确，只有审核状态的凭证才能过账");
        }
        
        // 更新状态为过账(2)
        voucher.setStatus(2);
        boolean result = updateById(voucher);
        
        log.info("凭证过账完成 - 凭证ID: {}, 结果: {}", id, result);
        return result;
    }
    
    @Override
    public Boolean unpostVoucher(Long id) {
        log.info("凭证反过账操作 - 凭证ID: {}", id);
        
        // TODO: 后续完善点：
        // 1. 验证凭证存在且状态为过账(2)
        // 2. 检查是否存在后续业务依赖
        // 3. 撤销总账分录
        // 4. 回退科目余额
        // 5. 更新凭证状态为审核(1)
        // 6. 记录操作日志
        
        FinanceVoucher voucher = getById(id);
        if (voucher == null) {
            log.warn("凭证不存在 - ID: {}", id);
            throw new RuntimeException("凭证不存在");
        }
        
        if (voucher.getStatus() != 2) {
            log.warn("凭证状态不正确，无法反过账 - ID: {}, 当前状态: {}", id, voucher.getStatus());
            throw new RuntimeException("凭证状态不正确，只有过账状态的凭证才能反过账");
        }
        
        // 更新状态为审核(1)
        voucher.setStatus(1);
        boolean result = updateById(voucher);
        
        log.info("凭证反过账完成 - 凭证ID: {}, 结果: {}", id, result);
        return result;
    }
}