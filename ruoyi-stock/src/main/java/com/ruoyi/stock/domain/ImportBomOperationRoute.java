package com.ruoyi.stock.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.utils.StringUtils;
import lombok.Data;

/**
 * <p>Description: </p>
 * @date 2024/7/22
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Data
public class ImportBomOperationRoute extends BomOperationRoute {

    @Excel(name = "丝印旧模编号")
    private String silkOldToolingNumber;
    @Excel(name = "丝印工模名称")
    private String silkMoldName;
    @Excel(name = "丝印工模编号")
    private String silkMoldCode;

    @Excel(name = "冲床旧模编号")
    private String punchingOldToolingNumber;
    @Excel(name = "冲床工模名称")
    private String punchingMoldName;

    @Excel(name = "染色旧模编号")
    private String dyeingOldToolingNumber;
    @Excel(name = "染色工模名称")
    private String dyeingMoldName;
    @Excel(name = "染色工模编号")
    private String dyeingMoldCode;

    @Excel(name = "定型旧模编号")
    private String shapingOldToolingNumber;
    @Excel(name = "定型工模名称")
    private String shapingMoldName;
    @Excel(name = "定型工模编号")
    private String shapingMoldCode;

    @Excel(name = "啤机旧模编号")
    private String blowoutOldToolingNumber;
    @Excel(name = "啤机工模名称")
    private String blowoutMoldName;
    @Excel(name = "啤机工模编号")
    private String blowoutMoldCode;

    @Excel(name = "射骨旧模编号")
    private String boneOldToolingNumber;
    @Excel(name = "射骨工模名称")
    private String boneMoldName;
    @Excel(name = "射骨工模编号")
    private String boneMoldCode;

    @Excel(name = "水口旧模编号")
    private String waterOldToolingNumber;
    @Excel(name = "水口工模名称")
    private String waterMoldName;
    @Excel(name = "水口工模编号")
    private String waterMoldCode;


    public void updateMoldInfo() {
        if(!StringUtils.isEmpty(silkMoldCode)) {
            this.setOldToolingNumber(silkOldToolingNumber);
            this.setMoldName(silkMoldName);
            this.setMoldCode(silkMoldCode);
        }else if(!StringUtils.isEmpty(getPunchingNewToolingNumber())) {
            this.setOldToolingNumber(punchingOldToolingNumber);
            this.setMoldName(punchingMoldName);
            this.setMoldCode(getPunchingNewToolingNumber());
        }else if(!StringUtils.isEmpty(dyeingMoldCode)) {
            this.setOldToolingNumber(dyeingOldToolingNumber);
            this.setMoldName(dyeingMoldName);
            this.setMoldCode(dyeingMoldCode);
        }else if(!StringUtils.isEmpty(shapingMoldCode)) {
            this.setOldToolingNumber(shapingOldToolingNumber);
            this.setMoldName(shapingMoldName);
            this.setMoldCode(shapingMoldCode);
        }else if(!StringUtils.isEmpty(blowoutMoldCode)) {
            this.setOldToolingNumber(blowoutOldToolingNumber);
            this.setMoldName(blowoutMoldName);
            this.setMoldCode(blowoutMoldCode);
        }else if(!StringUtils.isEmpty(boneMoldCode)) {
            this.setOldToolingNumber(boneOldToolingNumber);
            this.setMoldName(boneMoldName);
            this.setMoldCode(boneMoldCode);
        }else if(!StringUtils.isEmpty(waterMoldCode)) {
            this.setOldToolingNumber(waterOldToolingNumber);
            this.setMoldName(waterMoldName);
            this.setMoldCode(waterMoldCode);
        }
    }


}
