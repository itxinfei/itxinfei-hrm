package com.itxinfei.hrm.salarys.feign;

import com.itxinfei.hrm.common.entity.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;


//声明调用的微服务名称
@FeignClient("itxinfei-hrm-social-securitys")
public interface SocialSecurityFeignClient {

    /**
     * 调用社保模块的归档数据
     */
    @RequestMapping(value = "/social_securitys/historys/archiveDetail/{userId}/{yearMonth}", method = RequestMethod.GET)
    public Result getSocialInfo(@PathVariable("userId") String userId, @PathVariable("yearMonth") String yearMonth);
}
