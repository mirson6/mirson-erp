package com.ruoyi.system.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import com.ruoyi.common.core.domain.entity.MobileDictType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.domain.entity.SysDictData;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.system.mapper.SysDictDataMapper;
import com.ruoyi.system.service.ISysDictDataService;

/**
 * 字典 业务层处理
 * 
 * @author ruoyi
 */
@Service
public class SysDictDataServiceImpl implements ISysDictDataService
{
    @Autowired
    private SysDictDataMapper dictDataMapper;

    /**
     * 根据条件分页查询字典数据
     * 
     * @param dictData 字典数据信息
     * @return 字典数据集合信息
     */
    @Override
    public List<SysDictData> selectDictDataList(SysDictData dictData)
    {
        return dictDataMapper.selectDictDataList(dictData);
    }

    /**
     * 根据字典类型和字典键值查询字典数据信息
     * 
     * @param dictType 字典类型
     * @param dictValue 字典键值
     * @return 字典标签
     */
    @Override
    public String selectDictLabel(String dictType, String dictValue)
    {
        return dictDataMapper.selectDictLabel(dictType, dictValue);
    }


    /**
     * 查询所有字典
     * @return
     */
    @Override
    public List<MobileDictType> selectAllDictData() {
        List<MobileDictType> mobileDictTypeList = new ArrayList<>();
        List<SysDictData>  dictDataList = dictDataMapper.selectDictDataList(new SysDictData());
        if(null != dictDataList && dictDataList.size()> 0) {
            Map<String, List<SysDictData>> groupedDictData = dictDataList
                    .stream()
                    .collect(Collectors.groupingBy(SysDictData::getDictType));
            // 遍历groupedDictData, 根据dictSort排序
            Map<String, List<SysDictData>> sortedGroupedDictData = new TreeMap<>();
            groupedDictData.forEach((key, list) -> {
                sortedGroupedDictData.put(key, list.stream()
                        .sorted()
                        .collect(Collectors.toList()));
            });

            for(Map.Entry<String, List<SysDictData>> entry : sortedGroupedDictData.entrySet()) {
                List<SysDictData> sysDictDataList = entry.getValue();
                for(SysDictData sysDictData : sysDictDataList) {
                    MobileDictType mobileDictType = new MobileDictType();
                    mobileDictType.setDictType(sysDictData.getDictType());
                    mobileDictType.setValue(sysDictData.getDictValue());
                    mobileDictType.setLabel(sysDictData.getDictLabel());
                    mobileDictType.setLabelEn(sysDictData.getDictLabel());
                    mobileDictType.setColorType("default");
                    mobileDictType.setCssClass("");
                    mobileDictTypeList.add(mobileDictType);
                }
            }

        }
        return mobileDictTypeList;
    }


    /**
     * 根据字典数据ID查询信息
     * 
     * @param dictCode 字典数据ID
     * @return 字典数据
     */
    @Override
    public SysDictData selectDictDataById(Long dictCode)
    {
        return dictDataMapper.selectDictDataById(dictCode);
    }

    /**
     * 批量删除字典数据信息
     * 
     * @param dictCodes 需要删除的字典数据ID
     */
    @Override
    public void deleteDictDataByIds(Long[] dictCodes)
    {
        for (Long dictCode : dictCodes)
        {
            SysDictData data = selectDictDataById(dictCode);
            dictDataMapper.deleteDictDataById(dictCode);
            List<SysDictData> dictDatas = dictDataMapper.selectDictDataByType(data.getDictType());
            DictUtils.setDictCache(data.getDictType(), dictDatas);
        }
    }

    /**
     * 新增保存字典数据信息
     * 
     * @param data 字典数据信息
     * @return 结果
     */
    @Override
    public int insertDictData(SysDictData data)
    {
        int row = dictDataMapper.insertDictData(data);
        if (row > 0)
        {
            List<SysDictData> dictDatas = dictDataMapper.selectDictDataByType(data.getDictType());
            DictUtils.setDictCache(data.getDictType(), dictDatas);
        }
        return row;
    }

    /**
     * 修改保存字典数据信息
     * 
     * @param data 字典数据信息
     * @return 结果
     */
    @Override
    public int updateDictData(SysDictData data)
    {
        int row = dictDataMapper.updateDictData(data);
        if (row > 0)
        {
            List<SysDictData> dictDatas = dictDataMapper.selectDictDataByType(data.getDictType());
            DictUtils.setDictCache(data.getDictType(), dictDatas);
        }
        return row;
    }
}
