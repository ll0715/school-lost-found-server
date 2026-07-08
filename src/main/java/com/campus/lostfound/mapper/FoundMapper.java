package com.campus.lostfound.mapper;
import com.campus.lostfound.entity.FoundInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FoundMapper extends BaseMapper<FoundInfo> {
}