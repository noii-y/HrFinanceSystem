package com.noy.hr.finance.job;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DemoJob {

    private static final Logger log = LoggerFactory.getLogger(DemoJob.class);

    // 每 5 分钟执行一次的心跳任务（可按需调整为业务任务）
    @Scheduled(fixedRate = 300000)
    public void run() {
        log.info("DemoJob running - heartbeat task");
    }
}