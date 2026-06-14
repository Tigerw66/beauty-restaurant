package com.beauty.controller.admin;

import com.aliyun.oss.ClientException;
import com.beauty.result.Result;
import com.beauty.utils.ALIOSSUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Slf4j
@RestController
public class UploadController {

    @Autowired
    private ALIOSSUtils aliossUtils;

    /*
    * 上传文件保存到本地
    * */
    /*@PostMapping("/upload")
    public Result upload(MultipartFile image) throws IOException {
        //1.获取新的文件名
        String originalFilename = image.getOriginalFilename();
        String extname = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFileName = UUID.randomUUID().toString() + extname;
        //2.文件保存到本地
        image.transferTo(new File("D:\\person\\test\\picture\\"+ newFileName));
        return Result.success();
    }*/

    /*
    * 使用ALIOSS上传文件
    * */
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws IOException, ClientException, com.aliyuncs.exceptions.ClientException {
        // 上传文件
        log.info("上传的文件是：{}", file.getOriginalFilename());
        String url = aliossUtils.upload(file);

        return Result.success(url);
    }
}