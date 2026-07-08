package com.campus.lostfound.controller;
import com.campus.lostfound.entity.Notice;
import com.campus.lostfound.service.NoticeService;
import com.campus.lostfound.util.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;

@RestController
@RequestMapping("/notice")
public class NoticeController {
    @Resource
    private NoticeService noticeService;

    @PostMapping("/add")
    public Result<?> add(@RequestBody Notice notice){
        noticeService.save(notice);
        return Result.ok();
    }
    @GetMapping("/page")
    public Result<IPage<Notice>> page(@RequestParam(defaultValue = "1") Long pageNum,
                                      @RequestParam(defaultValue = "10") Long pageSize){
        IPage<Notice> page = new Page<>(pageNum, pageSize);
        IPage<Notice> pageData = noticeService.page(page);
        return Result.ok(pageData);
    }
    @DeleteMapping("/del/{id}")
    public Result<?> del(@PathVariable Long id){
        noticeService.removeById(id);
        return Result.ok();
    }
    @PutMapping("/update")
    public Result<?> update(@RequestBody Notice notice){
        noticeService.updateById(notice);
        return Result.ok();
    }
    @GetMapping("/{id}")
    public Result<Notice> getById(@PathVariable Long id){
        Notice notice = noticeService.getById(id);
        return Result.ok(notice);
    }
}