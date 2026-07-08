package com.campus.lostfound.mapper;
import com.campus.lostfound.entity.LostInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LostMapper extends BaseMapper<LostInfo> {
}