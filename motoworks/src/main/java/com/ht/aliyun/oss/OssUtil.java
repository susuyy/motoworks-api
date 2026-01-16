package com.ht.aliyun.oss;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.ObjectAcl;
import com.aliyun.oss.model.PutObjectRequest;
import com.aliyun.oss.model.PutObjectResult;
import com.ht.aliyun.oss.excption.UploadException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.Date;

/**
 * @author: zheng weiguang
 * @Date: 2020/8/3 15:26
 */
@Component
public class OssUtil {

    public static String ACCESS_KEY;

    @Value("${alibaba.oss.access-key}")
    public void setAccessKey(String accessKey) {
        ACCESS_KEY = accessKey;
    }

    public static String ACCESS_SECRET;

    @Value("${alibaba.oss.access-secret}")
    public void setAccessSecret(String accessSecret) {
        ACCESS_SECRET = accessSecret;
    }

    public static String defaultBucket;

    @Value("${alibaba.oss.defaultBucket}")
    public void setDefaultBucket(String defaultBucket) {
        OssUtil.defaultBucket = defaultBucket;
    }

    public static String endPoints;

    @Value("${alibaba.oss.endPoints}")
    public void setEndPoints(String endPoints) {
        OssUtil.endPoints = endPoints;
    }

    private final static Logger logger = LoggerFactory.getLogger(OssUtil.class);
    /**
     *
     * @param objectName 上传文件到OSS时需要指定包含文件后缀在内的完整路径，例如abc/efg/123.jpg。
     */
    public static String saveFile(String objectName, InputStream stream){
        try{
            // Endpoint以杭州为例，其它Region请按实际情况填写。
// 阿里云主账号AccessKey拥有所有API的访问权限，风险很高。强烈建议您创建并使用RAM账号进行API访问或日常运维，请登录RAM控制台创建RAM账号。


// 创建OSSClient实例。
            OSS ossClient = new OSSClientBuilder().build(endPoints, ACCESS_KEY, ACCESS_SECRET);

// 上传文件到指定的存储空间（bucketName）并将其保存为指定的文件名称（objectName）。
            PutObjectRequest request = new PutObjectRequest(defaultBucket,objectName,stream);
            PutObjectResult result = ossClient.putObject(request);
// 关闭OSSClient。
            ossClient.shutdown();
            Date expiration = new Date(System.currentTimeMillis() + 3600l * 1000 * 24 * 365 * 10);
            String url = ossClient.generatePresignedUrl(defaultBucket, objectName, expiration).toString();
            logger.info("********************objectName:*******************" + objectName);
            logger.info("**********************输出地址*********************" + url);
            return url;
        }catch (Exception e){
            logger.error(e.getMessage());
            throw new UploadException(e.getMessage());
        }
    }

    public static String saveFileToBucket(String objectName, InputStream stream, String bucketName) throws IOException {
        try{
            // Endpoint以杭州为例，其它Region请按实际情况填写。
            logger.info("*******************OBJECT-NAME:*******************"+objectName);

// 阿里云主账号AccessKey拥有所有API的访问权限，风险很高。强烈建议您创建并使用RAM账号进行API访问或日常运维，请登录RAM控制台创建RAM账号。

// 创建OSSClient实例。
            OSS ossClient = new OSSClientBuilder().build(endPoints, ACCESS_KEY, ACCESS_SECRET);

// 上传文件到指定的存储空间（bucketName）并将其保存为指定的文件名称（objectName）。
            PutObjectRequest request = new PutObjectRequest(bucketName,objectName,stream);
            PutObjectResult result = ossClient.putObject(request);
// 关闭OSSClient。
            ossClient.shutdown();
            Date expiration = new Date(System.currentTimeMillis() + 3600l * 1000 * 24 * 365 * 10);
            String url = ossClient.generatePresignedUrl(bucketName, objectName, expiration).toString();
            logger.info("**********************输出地址*********************" + url);
            return url;
        }catch (Exception e){
            logger.error("***********阿里云保存图片接口*************：",e);
            throw new UploadException(e.getMessage());
        }
    }

    public static String getObjectAcl(String bucketName,String objectName){
        OSS ossClient = new OSSClientBuilder().build(endPoints, ACCESS_KEY, ACCESS_SECRET);

        // 获取文件的访问权限。
        ObjectAcl objectAcl = ossClient.getObjectAcl(bucketName, objectName);
        System.out.println(objectAcl.getPermission().toString());
        return objectAcl.getPermission().toString();
    }

    public static String signedUrl(String bucketName, String objectName) {
        OSS ossClient = new OSSClientBuilder().build(endPoints, ACCESS_KEY, ACCESS_SECRET);
        //一天有效期
        Date expiration = new Date(System.currentTimeMillis() + 3600l * 1000 * 24);
        String url = ossClient.generatePresignedUrl(bucketName, objectName, expiration).toString();
        logger.info("**********************输出地址*********************" + url);
        return url;
    }
}
