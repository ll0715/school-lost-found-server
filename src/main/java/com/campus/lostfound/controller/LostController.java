package com.campus.lostfound.controller;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.campus.lostfound.entity.LostInfo;
import com.campus.lostfound.service.LostService;
import com.campus.lostfound.util.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;

@RestController
@RequestMapping("/lost")
public class LostController {
    @Resource
    private LostService lostService;

    @PostMapping("/add")
    public Result<?> add(@RequestBody LostInfo lostInfo){
        lostService.save(lostInfo);
        return Result.ok();
    }

    @GetMapping("/page")
    public Result<IPage<LostInfo>> page(@RequestParam(defaultValue = "1") Long pageNum,
                                        @RequestParam(defaultValue = "10") Long pageSize){
        IPage<LostInfo> page = new Page<>(pageNum, pageSize);
        IPage<LostInfo> pageData = lostService.page(page);
        return Result.ok(pageData);
    }

    @GetMapping("/search")
    public Result<IPage<LostInfo>> search(
            @RequestParam(defaultValue = "1") Long pageNum,
            @RequestParam(defaultValue = "10") Long pageSize,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String lostLocation,
            @RequestParam(required = false) String contact,
            @RequestParam(required = false) String category){
        LambdaQueryWrapper<LostInfo> wrapper = new LambdaQueryWrapper<>();
        if(StringUtils.hasText(title)){
            wrapper.like(LostInfo::getTitle, title);
        }
        if(StringUtils.hasText(lostLocation)){
            wrapper.like(LostInfo::getLostLocation, lostLocation);
        }
        if(StringUtils.hasText(contact)){
            wrapper.like(LostInfo::getContact, contact);
        }
        if(StringUtils.hasText(category)){
            wrapper.eq(LostInfo::getCategory, category);
        }
        wrapper.orderByDesc(LostInfo::getCreateTime);
        IPage<LostInfo> page = new Page<>(pageNum, pageSize);
        IPage<LostInfo> pageData = lostService.page(page, wrapper);
        return Result.ok(pageData);
    }

    @DeleteMapping("/del/{id}")
    public Result<?> del(@PathVariable Long id){
        lostService.removeById(id);
        return Result.ok();
    }

    @PutMapping("/update")
    public Result<?> update(@RequestBody LostInfo lostInfo){
        lostService.updateById(lostInfo);
        return Result.ok();
    }

    @GetMapping("/{id}")
    public Result<LostInfo> getById(@PathVariable Long id){
        LostInfo info = lostService.getById(id);
        return Result.ok(info);
    }
}
