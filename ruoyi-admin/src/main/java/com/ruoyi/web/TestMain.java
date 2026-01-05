package com.ruoyi.web;

import javax.sound.midi.Soundbank;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.itextpdf.io.IOException;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;

/**
 * <p>Description: </p>
 * @date 2023/12/5
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
public class TestMain {

    public static void main(String[] args) throws Exception {

//        generateDict("105", "币种", "sys_currency", "人民币","美元", "日元","欧元", "港元");
//        generateDict("106", "单据状态", "sys_bill_status", "未提交","已提交", "审批通过", "反审");
//        generateDict("107", "贸易条款", "sys_trade_rule", "FOB","EXW", "CIF", "EXW-代付FOB费用");
//        generateDict("108", "付款方式", "sys_pay_type", "按单结算","月结", "次月结", "预付30%，出货前付清尾款", "预付50%，出货前付款尾款", "L/C");
//        generateDict("109", "客户类型", "sys_customer_type", "新客户","旧客户", "潜在客户", "临时客户");
//        generateDict("110", "客户级别", "sys_customer_grade", "A","B","C", "D","黑名单");

//        generateDict("111", "BOM表类型", "sys_bom_type", "包装BOM", "半成品BOM", "成品BOM", "销售BOM");
//        generateDict("112", "物料类型", "sys_material_type", "原材料", "半成品", "包装材料", "成品", "其他物料");

//        generateDict("113", "物料类别", "sys_material_category",   "花部","塑料","组合件","色方","包装BOM","成品","销售成品","布类","铁线类","泡沫类","化学类","粉片类","塑胶类","天然材料","胶管类","卷纸类","外订/外加工类","玻璃纤维、珠、片","电镀球类","饰品（饰珠）","植毛粉","盆类","麻绳、线类","杂类","胶卷类","临时编码","胶袋类","纸类","包装材料","纸箱(箱盒)");
//          generateDict("114", "分厂", "sys_branch_factory", "K厂", "A厂", "B厂", "C厂", "D厂", "E厂", "K厂外发厂", "A厂外发厂", "B厂外发厂", "C厂外发厂", "D厂外发厂", "E厂外发厂", "K厂外发点", "A厂外发点", "B厂外发点", "C厂外发点", "D厂外发点", "E厂外发点", "黄开斌(广西外发)");

//        generateDict("115", "基本单位", "sys_basic_unit", "啰", "磅", "罐", "公斤", "克", "码", "英寸", "英尺", "立方米", "打", "PC", "厘米", "斤", "米", "分米", "毫米", "盒", "扎", "公升", "CC", "瓶", "袋", "吨", "卷", "包", "套", "双", "圈", "毛磅", "净磅", "GKG", "NKG", "EA", "板", "张", "箱", "条", "台", "支", "把", "块", "个", "本", "盏", "对", "片", "件", "桶", "饼", "副", "盆", "只", "令", "节", "部", "颗", "平方米", "升", "寸", "小时", "网", "手", "啰手", "扇");
//        generateDict("116", "生产单位", "sys_prod_unit", "啰", "磅", "罐", "公斤", "克", "码", "英寸", "英尺", "立方米", "打", "PC", "厘米", "斤", "米", "分米", "毫米", "盒", "扎", "公升", "CC", "瓶", "袋", "吨", "卷", "包", "套", "双", "圈", "毛磅", "净磅", "GKG", "NKG", "EA", "板", "张", "箱", "条", "台", "支", "把", "块", "个", "本", "盏", "对", "片", "件", "桶", "饼", "副", "盆", "只", "令", "节", "部", "颗", "平方米", "升", "寸", "小时", "网", "手", "啰手", "扇");
//        generateDict("117", "重量单位", "sys_weight_unit", "公斤", "克", "斤", "磅");
//        generateDict("118", "贸易条款", "sys_trade_terms", "FOB", "EXW", "CIF", "EXW-代付FOB费用");
//        generateDict("119", "订单状态", "sys_order_status", "已下发", "未下发", "进行中");

//        generateDict("120", "工作中心", "sys_work_center", "冲床部", "染色部", "定型部", "啤机部", "射骨部",  "水口部", "效果部", "组装部", "包装部",  "铁线部", "丝印部", "彩印部", "外发部", "仓库部", "总厂人事部","船务部", "生产部", "采购、财务部", "开发部（样板间）");
//        generateDict("121", "任务状态", "sys_task_status", "新单", "发单",  "完成", "关闭");
//        generateDict("122", "使用状态", "sys_use_status", "是", "否");
//        generateDict("123", "模具类型", "sys_mould_type", "普通模", "无工模", "自动模", "综合自动模", "胶水瓶");
//        generateDict("124", "机器类型", "sys_machine_type", "手动机", "自动机");
//        generateDict("125", "出借状态", "sys_lend_status", "出借中", "已归还", "出借收货", "未提交");

//        generateDict("126", "工序名称", "sys_process_name",
//                 "包装","O-装盒子","P-装箱","串ZM0010-13A/50426包装片1片","J-订盒子","A-贴标签","D-打包装","E-打包装/装盒子","K-封内盒底","H-贴标签/打包装","I-插花头/打包装","B-贴、挂标签","C-贴胶袋标签","F-打包装/装胶袋","N-装胶袋","G-打包装/装胶袋/装盒子","Q-插盆/贴挂标签/打包装","R-打包装/装内盒/装大箱","S-打包装/装胶袋/装内盒/装大箱","串ZM0010-13A/50426包装片2片","贴标签/打包装/装胶袋","贴标签/打包装/装盒子","贴大箱标签","挂标签/打包装/装胶袋/装大箱","挂标签/打包装/装胶袋", "挂标签/打包装", "贴标签/挂标签/打包装", "贴标签/插花头/打包装","转印","打印","过DY浆","烤布色","印金","手动_布","手动_纸","手动_胶盖","手动_绒布","自动_布","自动_绒布","开布","手动_布（A厂）","手动_布（B厂）","手动_布（E厂）","手动-水纹","手动_干货","半自动_水纹","半自动_干货","全自动_干货","定型_压骨","全自动_水纹","定型_撕叶","啤机_手动","啤机_自动","啤机_驳枝","干货","水纹","蒸花","加硬","画线","煮色","射骨_手动","射骨_自动","射骨_撕叶","剪铁线","剪铁线/拉水口","机摘胶","拉水口","选水口","拉水口/剪铁线","机摘水口","拉水口/修胶陀","对板剪铁线","拉水口/剪铁线/修披锋","过浆-1","过浆-2","过浆-3","印网","印毛浆","剪布","串布","过色","过浆-背面","印网/过浆","绕麻绳枝","铡麻绳枝","裁卷纸","绕纸条铁线","铡纸条铁线","喷色","贴金箔","植毛","洒金粉","摇色","浸染","油金","喷光油","植其它","植泡泡/洒金","串类","贴类","卷类","粘类","外发","撕叶","包盆","塞盆/盆芯上色","串枝","插类","绑类","上枝","组装","画点","剪类","验盆（包括拆箱、封箱）","装盆胶袋","钻孔","烧类","贴花枝线标签","扫色", "塑胶调料", "H-贴大箱标签");

//        generateDict("127", "物料动作模式", "sys_material_action_mode", "对单生产", "减存生产", "车间减存生产");
//        generateDict("128", "子物料类别", "sys_sub_material_category", "浸染色方","临时色方","染色色方","丝印色方","塑胶色方","绒布","绒布/双层布","丝印布/双层布","不织布","潘治布","丝印布","哑沙丁布","油光布","毛布","丝布","银布","金布","雪纱布","皱布","样板布","毛巾布","工艺布","麻布","雪花布","网布","亮沙丁布","不织纸布","卡啡塔","白纸","包胶线-硬线/半硬线","包胶线-软线/半软线","包胶线-钢线","包胶线-六角软线","包胶线-六角硬线","圆形软线","圆形硬线","包纸线-镀锌","镀锌线","包纸线-光线","花枝线-镀锌","花枝线-光线","泡沫果","泡沫元柱","泡沫外套","盆泡沫芯","泡沫块","珍珠棉","发泡料","丝印光浆/固浆","玻璃胶","植毛浆","手感浆","哑浆","油墨","碳酸钙","贴叶胶水","冲淡水","发白水","助剂","黄胶","防粘剂","开油水","光油/哑油","开金水","上枝白胶","金银粉浆（金葱浆）","防腐剂","增稠剂","乳化剂","乳胶漆","酒精","酒精胶","甲苯","环己酮","高岭土","滑石粉","玉米淀粉","色浆","色粉","色精","钛粉","印花底浆","杀菌剂","313-扩散油（啤机调料用）","发泡浆","不干胶","胶管浆","C01-1醇酸清漆","水","金葱粉/金片","金银箔","金银粉","金银钻","EVA","PE","PMMA料","PVC","PP","塑胶顶盖","松果","藤南瓜","藤球","藤圈、牛角","盆景草","土伏藤","竹签","拉菲纸","拉菲纸（拉菲草本色）","芹菜仔","木糠","羽毛","玉米叶","拉菲草","胶管","收缩管","卷纸","塑胶","植毛","松针","外购成品/半成品","外加工丝印/彩印叶","裁剪","洋葱草","玻璃珠","玻璃片","亮光球","斑点球","菱形球","珠链球","哑光球","彩绘球","鹿角","DIY361玫瑰金色花芯","D-426","金珠","红珠","仿珍珠","透明珠","鳄鱼夹","水磨珠","十字铃铛","棉毛","尼龙毛","纸浆盆","客人提供花盆","麻绳","白缝线3X3","2#圆头白色线芯","短1#绿色线芯","金线","丝带","鱼丝线","河沙","白瓷砖","砂子","砂纸","铁圈挂钩","丝印菲林","丝印网板","PP胶袋","牛皮纸","卡纸","色卡纸","白扁线","防潮珠","包装片","尼龙扎带","铁通","透明胶","纸卡","装订扁铁线","字母扣","外箱","地盒","内箱","天盒");

//        generateDict("129", "去货国家", "sys_destination_country", "US", "GBR", "Japan", "Ita");
//        generateDict("130", "长度单位", "sys_length_unit", "英寸","英尺", "厘米", "米", "分米", "毫米");
//        generateDict("131", "纸质规格", "sys_paper_type", "B33","B=B", "A3A", "A=A", "B≡B", "K=K","双灰","A33","C3C","B=C","B3B","A3B加强","B3C","W3C","A5B", "A535B", "A=B");
//        generateDict("132", "物料组", "sys_material_group", "对单生产","车间减存生产", "减存生产");

//        generateDict("133", "纸箱排版样式", "sys_layout_style", "常规版唛头","超小箱唛头", "美国唛头", "墨西哥唛头", "意大利唛头");

//        generateDict("134", "供应商级别", "sys_supplier_level", "A","B","C");

          //generateDict("135", "岗位", "sys_work_position", "普通岗位", "管理岗位", "生产岗位");
//          generateDict("136", "出库仓库", "sys_out_warehouse", "原料仓", "半成品仓", "样品仓", "中控半成品仓", "啤机半成品仓", "成品仓", "不良品仓", "车间仓", "包装物料仓");
//        generateDict("137", "采购类型", "sys_purchase_type", "委外加工", "材料采购", "辅料采购", "其他采购");
//        generateDict("138", "单双色", "sys_double_color", "单色", "双色");
//        generateDict("139", "入库类型", "sys_stockin_type", "全部", "采购入库", "生产退料入库", "生产入库", "其他入库");

//        generateDict("140", "采购单位", "sys_purchase_unit", "啰", "扎", "斤", "包");

//        generateDict("141", "资产类型", "sys_asset_type", "工具","文具","五金耗材","机械","电器","电子工具","电子配件","耗材","印刷耗材","表单","劳保","日常用品","医药用品","其它","厨房","维修部");
//        generateDict("142", "出库类型", "sys_stockout_type", "全部", "采购退货", "生产领料", "其他出库", "销售出库");
//        generatePDF();
//          generateDict("143", "销售单位", "sys_sale_unit", "啰", "扎", "斤", "包");
//        generateDict("144", "QC类型", "sys_qc_type", "全检", "抽检");
//        generateDict("145", "付款类型", "sys_payment_type", "委外加工", "材料采购", "辅料采购", "其他采购", "其他费用");
//        generateDict("146", "付款用途", "sys_payment_purpose", "贷款", "定金", "其他费用", "运费");
//        generateDict("147", "扣款类型", "sys_deduction_type", "其他", "定金", "折扣");
//        generateDict("148", "体积单位", "sys_volume_unit", "立方米","升");
//        generateDict("149", "其他付款用途", "sys_other_payment_purpose", "办公用品", "过路费", "税费", "日常报销", "水电费", "加油费", "行政费用","借支", "其他");
//          generateDict("150", "费用类型", "sys_expense_type", "样板费", "运费", "其他费用");
//        generateDict("151", "收款状态", "sys_verification_status", "未收款", "部分收款", "收款完成");
//        generateDict("152", "打印模板类型", "sys_print_template_type", "采购订单", "采购订单-铁线", "IQC单", "物料发料单", "退货单", "收货入库单", "借模单", "还模单");
//        System.out.printf("complete");
//        restWord("d:/Temp/合同模版(散客).pdf");
//        fileZh("d:/Temp/111.pdf", "d:/Temp/222.pdf");
//        System.out.printf("complete");



    }




    /**
     * 去除第一行水印
     * @param filePath 原路径
     * @param filePathS 新路径
     */
    public static void fileZh(String filePath,String filePathS) throws Exception {

        //将文档输入input流
        InputStream is = new FileInputStream(filePath);
        XWPFDocument document = new XWPFDocument(is);
        //Spire的产品 生成的文件会自带同步警告信息，这里来删除Spire产品的的警告信息
        document.removeBodyElement(0);
        //将文件流put到新的文件中
        OutputStream os=new FileOutputStream(filePathS);
        try {
            document.write(os);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void restWord(String docFilePath) {
        try (FileInputStream in = new FileInputStream(docFilePath)) {
            XWPFDocument doc = new XWPFDocument(OPCPackage.open(in));
            List<XWPFParagraph> paragraphs = doc.getParagraphs();
            if (paragraphs.size() < 1) return;
            XWPFParagraph firstParagraph = paragraphs.get(0);
            if (firstParagraph.getText().contains("Spire.Doc")) {
                doc.removeBodyElement(doc.getPosOfParagraph(firstParagraph));
            }
            OutputStream out = new FileOutputStream(docFilePath);
            doc.write(out);
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * EXCEL转换为PDF
     * @throws Exception
     */
//    public static void generatePDF() throws Exception {
//        //Create a Workbook instance
//        Workbook workbook = new Workbook();
//        //Load an Excel file
//        workbook.loadFromFile("d:/Temp/合同模版(散客).xls");
//
//        //Get the first worksheet
//        Worksheet worksheet = workbook.getWorksheets().get(0);
//        //Fit the worksheet on one page (optional)
//        worksheet.getPageSetup().setAutoFirstPageNumber(true);
//
//        //Save the worksheet to PDF
//        worksheet.saveToPdf("d:/Temp/合同模版(散客).pdf");
//    }

    public static void generateByItext() throws Exception {
        try {
            //创建文件
            Document document = new Document();
            //设置字体
            BaseFont bfChinese = BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED);
            //PDF的目录
            String filePath = "/data/pdf/";
            String fileName = "itextPdf-" + System.currentTimeMillis();
            //创建PDF
            PdfWriter writer = PdfWriter.getInstance(document, new
                    FileOutputStream(filePath + fileName + ".pdf"));
            // 设置页面布局
            writer.setViewerPreferences(PdfWriter.PageLayoutOneColumn);
            //打开文件
            document.open();
            //段落的间距
            Paragraph paragraph = new Paragraph(15);
            //对齐方式     1 2 3代表中右左
            paragraph.setAlignment(3);
            //字体
            Font fontHeader = new Font(bfChinese);
            //字体大小
            fontHeader.setSize(10);
            //设置段落字体
            paragraph.setFont(fontHeader);
            Chunk chunk1 = new Chunk("xxxx内容xxxx");
            paragraph.add(chunk1);
            document.add(paragraph);
            //字体
            Font fontTable = new Font(bfChinese);
            //字体大小
            fontTable.setSize(8);
            // 创建一个table并指定列数
            PdfPTable table = new PdfPTable(16);
            table.setHorizontalAlignment(3);
            table.setWidthPercentage(100);
            // 创建单元格对象，单元格满列后自动换行
            PdfPCell cell = new PdfPCell(new Paragraph("单元格内容", fontTable));
            table.addCell(cell);
            //跨页处理
            table.setSplitLate(false);
            table.setSplitRows(true);
            // 表格添加到PDF文件中
            document.add(table);
            //关闭文档
            document.close();
            //关闭书写器
            writer.close();
        } catch (DocumentException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void generateDict(String id, String title, String dict, String... args) throws Exception{
        String delSql = "delete from sys_dict_type where dict_id = " + id +";" ;
        String sql = "INSERT INTO `sys_dict_type`(`dict_id`, `dict_name`, `dict_type`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)" +
                " VALUES (" + id + ", '" + title + "', '" + dict + "', '0', 'admin', now(), '', NULL, '" + title + "');";
        System.out.println(delSql);
        System.out.println(sql);

        String delDetailSql = "delete from sys_dict_data where dict_type = '" + dict + "';";
        System.out.println(delDetailSql);
        Set<String> filters = new HashSet<>();
        for(int i=0; i< args.length; i++) {
            String arg = args[i];
            if(filters.contains(arg)) {
                throw new Exception("存在重复值：" + arg);
            }else {
                filters.add(arg);
            }
            String argSql = "INSERT INTO `sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, " +
                    "`status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (" + id + fillZero(i+1)+", " + (i+1) +", '"+ arg+ "', '" + arg+"', '" + dict + "', '', '', '"+ (i==0?"Y":"N")+ "', '0', 'admin', now(), '', NULL, '"+ arg + "');";
            System.out.println(argSql);
        }

    }

    public static String fillZero(int id) {
        if(id < 10) {
            return "0" + id;
        }
        return id + "";
    }
}
