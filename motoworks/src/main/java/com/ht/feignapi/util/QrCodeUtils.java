package com.ht.feignapi.util;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import sun.misc.BASE64Encoder;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Hashtable;

/**
 * 生成二维码qrCode工具类
 *
 * @author suyangyu
 * @since 2020-06-09
 */
public class QrCodeUtils {

    public static Integer scopeImgTypeFlagInt = 0;

    public static String creatRrCode(String contents, int width, int height) {
        String binary = null;
        Hashtable hints = new Hashtable();
        hints.put(EncodeHintType.CHARACTER_SET, "utf-8");
        int random = random();
        Integer imgTypeFlagInt=scopeImgTypeFlagInt % 2;
        Integer randomFlagInt=random % 2;
        if (imgTypeFlagInt == 0){
            if (randomFlagInt==0){
                System.out.println("H");
                hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            }else {
                System.out.println("M");
                hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
            }
        }else {
            if (randomFlagInt==0){
                System.out.println("L");
                hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
            }else {
                System.out.println("Q");
                hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.Q);
            }
        }


        String imgType = "png";

        try {
            BitMatrix bitMatrix = new MultiFormatWriter().encode(
                    contents, BarcodeFormat.QR_CODE, width, height, hints);
            // 1、读取文件转换为字节数组
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            BufferedImage image = toBufferedImage(bitMatrix);
            //转换成png格式的IO流
            ImageIO.write(image, imgType, out);
            byte[] bytes = out.toByteArray();

            // 2、将字节数组转为二进制
            BASE64Encoder encoder = new BASE64Encoder();
            binary = encoder.encodeBuffer(bytes).trim();
        } catch (WriterException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (scopeImgTypeFlagInt==10000000) {
            scopeImgTypeFlagInt = 0;
        }else {
            scopeImgTypeFlagInt = scopeImgTypeFlagInt + 1;
        }
        return "data:image/"+imgType+";base64," + binary;
    }

    /**
     * image流数据处理
     *
     * @author ianly
     */
    public static BufferedImage toBufferedImage(BitMatrix matrix) {
        int width = matrix.getWidth();
        int height = matrix.getHeight();
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                image.setRGB(x, y, matrix.get(x, y) ? 0xFF000000 : 0xFFFFFFFF);
            }
        }
        return image;
    }


    public static void main(String[] args) {
        String binary = QrCodeUtils.creatRrCode("1000000049497", 200, 200);
        System.out.println(binary);
//        int random = random();
//        System.out.println(random);
//        Integer integer=random % 2;
//        System.out.println(integer);
    }

    private static int random(){
        int random = (int) (Math.random() * 10);
        return random;
    }


}
