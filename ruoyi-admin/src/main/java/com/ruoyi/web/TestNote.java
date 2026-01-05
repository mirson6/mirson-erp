package com.ruoyi.web;

import java.io.*;
import java.util.regex.Pattern;

/**
 * <p>Description: </p>
 * @date 2024/8/18
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
public class TestNote {

    public static void main(String[] arg){
        File file = new File("D:\\temp\\ruoyi-admin");
        try {
            readeFile(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    static Pattern pattern = Pattern.compile("(\r\n)*", Pattern.DOTALL);
    private static void readeFile(File file) throws IOException {
        if(file.exists()){
            for(File fileson : file.listFiles()){
                if(fileson.isFile() ) {
                    if (fileson.getName().endsWith(".java")){
                        //对java文件逐行读取修改注释
                        BufferedReader reader = null;
                        try {
                            reader = new BufferedReader(new FileReader(fileson));
                        } catch (FileNotFoundException e) {
                            e.printStackTrace();
                        }
                        StringBuilder content = new StringBuilder();
                        String tmp = null;
                        while ((tmp = reader.readLine()) != null) {
                            if (tmp.indexOf("//") >= 0) {
                                tmp = tmp.replace(tmp.substring(tmp.indexOf("//"), tmp.length()), "");
                            }
                            //删除已空格开始，以空格结尾的行
                            if (tmp.matches("^\t+$")) {
                                continue;
                            }

                            //删除空行
                            tmp = tmp.replaceAll("((\r\n)|\n)[\\s\t ]*(\\1)+", "$1");
                            if ("".equals(tmp) || null == tmp || "\t".equals(tmp) || "".equals(tmp.trim())) {
                                continue;
                            }
                            content.append(tmp);
                            content.append("\n");
                        }
                        String target = content.toString();
                        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileson)));
                        out.write(target);
                        out.flush();
                        out.close();
                    }
                } else {
                    System.out.println(fileson.getName());
                    readeFile(fileson);
                }
            }
        }
    }
}
