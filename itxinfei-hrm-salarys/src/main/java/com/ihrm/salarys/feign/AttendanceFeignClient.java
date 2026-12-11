package com.itxinfei.hrm.salarys.feign;

import com.itxinfei.hrm.common.entity.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;


//声明调用的微服务名称
@FeignClient("itxinfei-hrm-attendance")
public interface AttendanceFeignClient {
    /**
     * 调用考勤模块的归档明细
     */
    @RequestMapping(value = "/attendances/archive/{userId}/{yearMonth}", method = RequestMethod.GET)
    Result atteStatisMonthly(@PathVariable("userId") String userId, @PathVariable("yearMonth") String yearMonth);
}
