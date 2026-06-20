package com.wfit.carmanagement.service;

import com.wfit.carmanagement.domain.vo.BuyVO;

public interface OrderApplicationService {

    void buy(BuyVO buyVO, Long userId);

    boolean changeStatus(Long orderId, String newStatus);

    boolean userChangeStatus(Long orderId, String newStatus, Long userId);
}
