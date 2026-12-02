package com.sqx.modules.app.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.modules.app.entity.Address;
import com.sqx.modules.app.entity.App;

import java.util.List;

/**
 * 地址
 *
 */
public interface AddressService extends IService<Address> {

    int updateAddressIsDefault(Long userId);


}
