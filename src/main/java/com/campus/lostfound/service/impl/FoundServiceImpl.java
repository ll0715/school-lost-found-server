package com.campus.lostfound.service.impl;
import com.campus.lostfound.entity.FoundInfo;
import com.campus.lostfound.mapper.FoundMapper;
import com.campus.lostfound.service.FoundService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class FoundServiceImpl extends ServiceImpl<FoundMapper, FoundInfo> implements FoundService {
}