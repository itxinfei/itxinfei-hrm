package com.itxinfei.hrm.social.service;

import com.itxinfei.hrm.domain.social_security.CityPaymentItem;
import com.itxinfei.hrm.social.dao.CityPaymentItemDao;
import com.itxinfei.hrm.social.dao.PaymentItemDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentItemService {

    @Autowired
    private PaymentItemDao paymentItemDao;

    @Autowired
    private CityPaymentItemDao cityPaymentItemDao;

    //根据城市id获取缴费项目
    public List<CityPaymentItem> findAllByCityId(String id) {
        return cityPaymentItemDao.findAllByCityId(id);
    }
}
