package com.campus.lostfound.service.impl;
import com.campus.lostfound.entity.LostInfo;
import com.campus.lostfound.mapper.LostMapper;
import com.campus.lostfound.service.LostService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class LostServiceImpl extends ServiceImpl<LostMapper, LostInfo> implements LostService {
}