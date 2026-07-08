package com.campus.lostfound.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("lost_info")
public class LostInfo {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private String title;
    private String category;
    private String lostLocation;
    private String lostTime;
    private String descr;
    private String imgUrl;
    private String contact;
    private Integer status;
    private LocalDateTime createTime;
}