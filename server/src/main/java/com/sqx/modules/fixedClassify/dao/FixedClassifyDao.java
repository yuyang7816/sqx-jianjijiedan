package com.sqx.modules.fixedClassify.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.fixedClassify.entity.FixedClassify;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FixedClassifyDao extends BaseMapper<FixedClassify> {

    List<FixedClassify> selectFixedClassifyList(Long userId);

    List<FixedClassify> selectFixedClassifyListByUserId(Long userId);

    List<FixedClassify> selectAdminFixedClassifyListByUserId(Long userId,Integer type);

}
