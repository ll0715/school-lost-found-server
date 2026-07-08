package com.campus.lostfound.util;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.util.UUID;

public class FileUtil {
    // 文件上传工具
    public static String upload(MultipartFile file, String path) throws Exception{
        File dir = new File(path);
        if(!dir.exists()) dir.mkdirs();
        String originalName = file.getOriginalFilename();
        String suffix = originalName.substring(originalName.lastIndexOf("."));
        String fileName = UUID.randomUUID() + suffix;
        File target = new File(path + File.separator + fileName);
        file.transferTo(target);
        return fileName;
    }
}