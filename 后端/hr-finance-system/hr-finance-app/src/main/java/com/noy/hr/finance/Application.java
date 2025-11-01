package com.noy.hr.finance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@ComponentScan(
        basePackages = "com.noy.hr.finance",
        excludeFilters = {
                @ComponentScan.Filter(type = FilterType.ANNOTATION, classes = SpringBootApplication.class),
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "com\\.noy\\.hr\\.finance\\..*\\.config\\..*")
        }
)
@MapperScan(basePackages = {
        "com.noy.hr.finance.finance.mapper",
        "com.noy.hr.finance.social.mapper",
        "com.noy.hr.finance.salary.mapper",
        "com.noy.hr.finance.organization.mapper",
        "com.noy.hr.finance.report.mapper"
})
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}