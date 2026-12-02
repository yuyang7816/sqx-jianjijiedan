package com.sqx.modules.fixedClassify.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.fixedClassify.entity.FixedClassify;

import java.util.List;

public interface FixedClassifyService extends IService<FixedClassify> {
    Result addClassify(FixedClassify fixedClassify);

    List<FixedClassify> getTreeClassifyList(FixedClassify fixedClassify);

    List<FixedClassify> selectAdminFixedClassifyListByUserId(FixedClassify fixedClassify);

    Result deleteClassify(Long classifyId);

    Result updateClassify(FixedClassify fixedClassify);

    List<FixedClassify> getClassifyList(FixedClassify fixedClassify);

    List<FixedClassify> getClassifyListByUserId(Long userId);

}
