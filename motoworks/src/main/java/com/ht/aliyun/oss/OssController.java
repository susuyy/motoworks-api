package com.ht.aliyun.oss;

import com.ht.aliyun.oss.entity.OssVo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * @author: zheng weiguang
 * @Date: 2020/8/3 15:26
 */
@RestController
@RequestMapping("/oss")
public class OssController {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @PostMapping("/publicBucket")
    public String saveToPublicBucket(@RequestParam MultipartFile file) throws IOException {
        return OssUtil.saveFile(System.currentTimeMillis() + file.getOriginalFilename(), file.getInputStream());
    }


    @PostMapping("/buckets/{bucketName}")
    public String saveToPrivateBucket(
            @PathVariable("bucketName") String bucketName,
            @RequestParam MultipartFile file) throws IOException {
        return OssUtil.saveFileToBucket(System.currentTimeMillis() + file.getOriginalFilename(), file.getInputStream(), bucketName);
    }

    @PostMapping("/privateBucket/{bucketName}")
    public OssVo saveToPrivate(
            @PathVariable("bucketName") String bucketName,
            @RequestParam MultipartFile file) throws IOException {
        String objectName = System.currentTimeMillis() + file.getOriginalFilename();
        OssUtil.saveFileToBucket(objectName, file.getInputStream(), bucketName);
        OssVo ossVo = new OssVo();
        ossVo.setBucketName(bucketName);
        ossVo.setObjectName(objectName);
        return ossVo;
    }

    @PostMapping("/imgSignedUrl/{bucketName}")
    public String getImgSignedUrl(@PathVariable("bucketName") String bucketName,
                                  @RequestBody OssVo ossVo) {
        return OssUtil.signedUrl(bucketName, ossVo.getObjectName());
    }
}
