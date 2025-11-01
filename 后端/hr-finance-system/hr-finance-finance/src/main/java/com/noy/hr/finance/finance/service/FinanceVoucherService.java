package com.noy.hr.finance.finance.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.noy.hr.finance.finance.entity.FinanceVoucher;

public interface FinanceVoucherService extends IService<FinanceVoucher> {
    
    /**
     * 凭证过账
     * 将凭证状态从审核(1)变更为过账(2)，并执行相关业务逻辑
     * @param id 凭证ID
     * @return 操作结果
     */
    Boolean postVoucher(Long id);
    
    /**
     * 凭证反过账
     * 将凭证状态从过账(2)回退为审核(1)，并撤销相关业务逻辑
     * @param id 凭证ID
     * @return 操作结果
     */
    Boolean unpostVoucher(Long id);
}