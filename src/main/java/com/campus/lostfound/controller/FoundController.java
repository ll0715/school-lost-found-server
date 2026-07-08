package com.campus.lostfound.controller;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.campus.lostfound.entity.FoundInfo;
import com.campus.lostfound.service.FoundService;
import com.campus.lostfound.util.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;

@RestController
@RequestMapping("/found")
public class FoundController {
    @Resource
    private FoundService foundService;

    @PostMapping("/add")
    public Result<?> add(@RequestBody FoundInfo foundInfo){
        foundService.save(foundInfo);
        return Result.ok();
    }

    @GetMapping("/page")
    public Result<IPage<FoundInfo>> page(@RequestParam(defaultValue = "1") Long pageNum,
                                         @RequestParam(defaultValue = "10") Long pageSize){
        IPage<FoundInfo> page = new Page<>(pageNum, pageSize);
        IPage<FoundInfo> pageData = foundService.page(page);
        return Result.ok(pageData);
    }

    @GetMapping("/search")
    public Result<IPage<FoundInfo>> search(
            @RequestParam(defaultValue = "1") Long pageNum,
            @RequestParam(defaultValue = "10") Long pageSize,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String foundLocation,
            @RequestParam(required = false) String contact,
            @RequestParam(required = false) String category){
        LambdaQueryWrapper<FoundInfo> wrapper = new LambdaQueryWrapper<>();
        if(StringUtils.hasText(title)){
            wrapper.like(FoundInfo::getTitle, title);
        }
        if(StringUtils.hasText(foundLocation)){
            wrapper.like(FoundInfo::getFoundLocation, foundLocation);
        }
        if(StringUtils.hasText(contact)){
            wrapper.like(FoundInfo::getContact, contact);
        }
        if(StringUtils.hasText(category)){
            wrapper.eq(FoundInfo::getCategory, category);
        }
        wrapper.orderByDesc(FoundInfo::getCreateTime);
        IPage<FoundInfo> page = new Page<>(pageNum, pageSize);
        IPage<FoundInfo> pageData = foundService.page(page, wrapper);
        return Result.ok(pageData);
    }

    @DeleteMapping("/del/{id}")
    public Result<?> del(@PathVariable Long id){
        foundService.removeById(id);
        return Result.ok();
    }

    @PutMapping("/update")
    public Result<?> update(@RequestBody FoundInfo foundInfo){
        foundService.updateById(foundInfo);
        return Result.ok();
    }

    @GetMapping("/{id}")
    public Result<FoundInfo> getById(@PathVariable Long id){
        FoundInfo info = foundService.getById(id);
        return Result.ok(info);
    }
}
