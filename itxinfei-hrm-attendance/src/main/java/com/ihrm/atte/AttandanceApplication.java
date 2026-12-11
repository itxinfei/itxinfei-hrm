package com.itxinfei.hrm.atte;

import com.itxinfei.hrm.common.utils.IdWorker;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

//1.配置springboot的包扫描
@SpringBootApplication(scanBasePackages = "com.itxinfei.hrm")
//2.配置jpa注解的扫描
@EntityScan(value = "com.itxinfei.hrm.domain")
@EnableEurekaClient
@EnableDiscoveryClient
@EnableFeignClients
public class AttandanceApplication {
    /**
     * 启动方法
     */
    public static void main(String[] args) {
        SpringApplication.run(AttandanceApplication.class, args);
    }

    @Bean
    public IdWorker idWorker() {
        return new IdWorker();
    }
}
