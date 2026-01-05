package com.ruoyi.common.utils.poi;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

import javax.imageio.ImageIO;

public class ImageExcelUtils {
    /**
     * 读取jpg图片
     * @param path 图片文件路径
     * @return BufferedImage
     */
    public static BufferedImage readBufferedImage(String path) {
        BufferedImage originImage = null;
        BufferedImage result = null;
        try {
            File file = new File(path);
            originImage = ImageIO.read(file);
            // 确保图片颜色只有RGB，没有alpha透明度
            result = new BufferedImage(
                    originImage.getWidth(),
                    originImage.getHeight(),
                    BufferedImage.TYPE_INT_RGB
            );
            result.getGraphics().drawImage(originImage, 0, 0, null);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return result;
    }


    /**
     * 设置excel文件的图片
     * @param workbook 工作簿
     * @param sheet sheet页
     * @param imgFilePath 图片文件路径
     * @param row1 图片起始的行
     * @param col1 图片起始的列
     * @param tempFilePath 临时文件路径
     */
    public static void setExcelImg(Workbook workbook, Sheet sheet, String imgFilePath,
                                   int row1, int col1, int width, int height, String tempFilePath) {
        File file = new File(imgFilePath);
        if (!file.exists()) {
            return;
        }
        // 临时文件
        File tempFile = new File(tempFilePath);
        if (tempFile.exists()) {
            tempFile.delete();
        }

        FileInputStream inputStream = null;
        boolean isClose = false;
        try {
            BufferedImage bufferedImage = readBufferedImage(imgFilePath);
            int imageWidth = bufferedImage.getWidth();
            int imageHeight = bufferedImage.getHeight();
            ImageIO.write(bufferedImage, "png", tempFile);

            inputStream = new FileInputStream(tempFile);
            //利用POI提供的工具类把文件流转化成二进制数据
            byte[] bytes = IOUtils.toByteArray(inputStream);
            //向POI内存中添加一张图片，返回图片在图片集合中的索引
            int pictureIndex = workbook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);//参数一：图片的二进制数据，参数二：图片类型
            //从Workbook中得到绘制图片的工具类
            CreationHelper helper = workbook.getCreationHelper();
            //创建锚点，设置图片坐标
            ClientAnchor clientAnchor = helper.createClientAnchor();
            clientAnchor.setAnchorType(ClientAnchor.AnchorType.DONT_MOVE_AND_RESIZE);
            clientAnchor.setRow1(row1); // 设置起始行
            clientAnchor.setCol1(col1); // 设置起始列

            //从sheet对象中得到一个绘图对象
            Drawing<?> drawingPatriarch = sheet.createDrawingPatriarch();
            //绘制图片，锚点，图片在内存中的位置
            Picture picture = drawingPatriarch.createPicture(clientAnchor, pictureIndex);

            // 使用固定的长宽比例系数
            double scaleX = 1.0;
            double scaleY = 1.0;
            if (imageWidth <= width && imageHeight <= height) {
                scaleX = 1.0;
                scaleY = 1.0;
            } else {
                scaleX = (double) width / (double) imageWidth;
                scaleY = (double) height / (double) imageHeight;
                double min = Math.min(scaleX, scaleY);
                scaleX = scaleY = min;
            }
            picture.resize(scaleX, scaleY);//自适应渲染图片
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (inputStream != null && !isClose) {
                    inputStream.close();
                }
                tempFile.delete();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


}

