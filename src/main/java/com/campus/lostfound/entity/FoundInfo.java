package com.campus.lostfound.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("found_info")
public class FoundInfo {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private String title;
    private String category;
    private String foundLocation;
    private String foundTime;
    private String descr;
    private String imgUrl;
    private String contact;
    private Integer status;
    private LocalDateTime createTime;
}