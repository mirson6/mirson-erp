alter table sales_carton_management add column `sales_main_id` INT NOT NULL COMMENT '销售合同ID' after  `id`;

alter table bom_operation_route modify column `blowout_per_output_count` DECIMAL(10,2) COMMENT '啤机出数';
alter table bom_operation_route modify column  `blowout_gross_weight` DECIMAL(10,2) COMMENT '啤机毛重';
alter table bom_operation_route modify column  `blowout_net_weight` DECIMAL(10,2) COMMENT '啤机净重';
alter table bom_operation_route modify column  `blowout_net_plastic` DECIMAL(10,2) COMMENT '啤机净塑胶';
alter table bom_operation_route modify column  `blowout_per_blow_time` DECIMAL(10,2) COMMENT '啤机每啤时间';

alter table `sales_packaging_material` add column `length` DECIMAL(10,2) COMMENT '长' after `basic_quantity`;
alter table `sales_packaging_material` add column `width` DECIMAL(10,2) COMMENT '宽' after `basic_quantity`;
alter table `sales_packaging_material` add column `height` DECIMAL(10,2) COMMENT '高' after `basic_quantity`;

alter table  `sales_packaging_material` add column `gross_weight_p` DECIMAL(10,2) COMMENT '毛重(P)' after `name`;
alter table  `sales_packaging_material` add column `net_weight_p` DECIMAL(10,2) COMMENT '净重(P)' after `name`;
alter table  sales_packaging_material add column `length_unit` VARCHAR(50) COMMENT '长度单位' after `net_weight_p`;

alter table sales_carton_management add column `customer_item_number` VARCHAR(50) COMMENT '客户货号' after layout_style;

-- 纸箱管理表
DROP TABLE IF EXISTS `sales_carton_management`;
CREATE TABLE `sales_carton_management` (
    `id` INT NOT NULL AUTO_INCREMENT COMMENT 'id',
    `sales_main_id` INT NOT NULL COMMENT '销售合同ID',
    `sales_detail_id` INT COMMENT '销售明细表ID',
    `layout_style` VARCHAR(255) COMMENT '排版样式',
    `customer_item_number` VARCHAR(50) COMMENT '客户货号',
    `customer_number` VARCHAR(50) COMMENT '客户编号',
    `contract_number` VARCHAR(50) COMMENT '合同编号',
    `product_item_number` VARCHAR(50) COMMENT '产品货号',
    `json_parameters` JSON COMMENT 'JSON参数值',
    `creator` VARCHAR(50) COMMENT '创建人',
    `creation_time` DATETIME COMMENT '创建时间',
    `approval_date` DATETIME COMMENT '审核时间',
    `approver` VARCHAR(50) COMMENT '审核人',
    `modifier` VARCHAR(50) COMMENT '修改人',
    `modification_time` DATETIME COMMENT '修改时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='纸箱管理表';

-- 去除菜单
DELETE
FROM
    sys_menu
WHERE
menu_id IN (
2030,2105,2129,2141,2106,2107,2108,2109,2110,2130,2131,2132,2133,2134,2142,2143,2144,2145,2146,2031, 2077, 2029, 2099, 2123, 2158, 2160,
2034, 2084, 2085, 2086, 2033, 2082, 2083
);

alter table  `customer` modify column  `sales_discount` DECIMAL(10,2) COMMENT '销售折扣';

alter table  quotation_details modify column `form_status` VARCHAR(10) COMMENT '表单状态';


delete from sys_dict_type where dict_id = 115;
INSERT INTO `wms-platform`.`sys_dict_type`(`dict_id`, `dict_name`, `dict_type`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (115, '基本单位', 'sys_basic_unit', '0', 'admin', now(), '', NULL, '基本单位');
delete from sys_dict_data where dict_type = 'sys_basic_unit';
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11501, 1, 'PC', 'PC', 'sys_basic_unit', '', '', 'Y', '0', 'admin', now(), '', NULL, 'PC');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11502, 2, '包', '包', 'sys_basic_unit', '', '', 'N', '0', 'admin', now(), '', NULL, '包');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11503, 3, '个', '个', 'sys_basic_unit', '', '', 'N', '0', 'admin', now(), '', NULL, '个');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11504, 4, '克', '克', 'sys_basic_unit', '', '', 'N', '0', 'admin', now(), '', NULL, '克');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11505, 5, '块', '块', 'sys_basic_unit', '', '', 'N', '0', 'admin', now(), '', NULL, '块');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11506, 6, '厘米', '厘米', 'sys_basic_unit', '', '', 'N', '0', 'admin', now(), '', NULL, '厘米');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11507, 7, '啰', '啰', 'sys_basic_unit', '', '', 'N', '0', 'admin', now(), '', NULL, '啰');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11508, 8, '码', '码', 'sys_basic_unit', '', '', 'N', '0', 'admin', now(), '', NULL, '码');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11509, 9, '米', '米', 'sys_basic_unit', '', '', 'N', '0', 'admin', now(), '', NULL, '米');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11510, 10, '平方米', '平方米', 'sys_basic_unit', '', '', 'N', '0', 'admin', now(), '', NULL, '平方米');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11511, 11, '套', '套', 'sys_basic_unit', '', '', 'N', '0', 'admin', now(), '', NULL, '套');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11512, 12, '条', '条', 'sys_basic_unit', '', '', 'N', '0', 'admin', now(), '', NULL, '条');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11513, 13, '张', '张', 'sys_basic_unit', '', '', 'N', '0', 'admin', now(), '', NULL, '张');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11514, 14, '英寸', '英寸', 'sys_basic_unit', '', '', 'N', '0', 'admin', now(), '', NULL, '英寸');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (11515, 15, '公斤', '公斤', 'sys_basic_unit', '', '', 'N', '0', 'admin', now(), '', NULL, '公斤');


delete from sys_dict_type where dict_id = 128;
INSERT INTO `wms-platform`.`sys_dict_type`(`dict_id`, `dict_name`, `dict_type`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128, '子物料类别', 'sys_sub_material_category', '0', 'admin', now(), '', NULL, '子物料类别');
delete from sys_dict_data where dict_type = 'sys_sub_material_category';
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12801, 1, 'DIY361玫瑰金色花芯', 'DIY361玫瑰金色花芯', 'sys_sub_material_category', '', '', 'Y', '0', 'admin', now(), '', NULL, 'DIY361玫瑰金色花芯');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12802, 2, '白扁线', '白扁线', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '白扁线');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12803, 3, '防潮珠', '防潮珠', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '防潮珠');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12804, 4, 'PP胶袋', 'PP胶袋', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, 'PP胶袋');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12805, 5, '灰卡纸', '灰卡纸', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '灰卡纸');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12806, 6, '塑胶顶盖', '塑胶顶盖', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '塑胶顶盖');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12807, 7, '珍珠棉', '珍珠棉', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '珍珠棉');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12808, 8, '外箱', '外箱', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '外箱');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12809, 9, '地盒', '地盒', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '地盒');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12810, 10, '内箱', '内箱', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '内箱');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12811, 11, '天盒', '天盒', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '天盒');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12812, 12, '浸染色方', '浸染色方', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '浸染色方');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12813, 13, '临时色方', '临时色方', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '临时色方');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12814, 14, '染色色方', '染色色方', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '染色色方');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12815, 15, '丝印色方', '丝印色方', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '丝印色方');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12816, 16, '塑胶色方', '塑胶色方', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '塑胶色方');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12817, 17, '密丝绒布', '密丝绒布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '密丝绒布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12818, 18, '不织布', '不织布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '不织布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12819, 19, '潘治布', '潘治布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '潘治布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12820, 20, '丝印布', '丝印布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '丝印布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12821, 21, '哑沙丁布', '哑沙丁布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '哑沙丁布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12822, 22, '油光布', '油光布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '油光布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12823, 23, '毛布', '毛布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '毛布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12824, 24, '丝布', '丝布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '丝布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12825, 25, '银布', '银布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '银布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12826, 26, '金布', '金布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '金布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12827, 27, '雪纱布', '雪纱布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '雪纱布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12828, 28, '毛巾布', '毛巾布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '毛巾布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12829, 29, '工艺布', '工艺布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '工艺布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12830, 30, '麻布', '麻布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '麻布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12831, 31, '网布', '网布', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '网布');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12832, 32, '包胶线-硬线', '包胶线-硬线', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '包胶线-硬线');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12833, 33, '包胶线-软线/半软线', '包胶线-软线/半软线', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '包胶线-软线/半软线');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12834, 34, '包胶线-钢线', '包胶线-钢线', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '包胶线-钢线');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12835, 35, '包纸线-镀锌', '包纸线-镀锌', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '包纸线-镀锌');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12836, 36, '花枝线-镀锌', '花枝线-镀锌', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '花枝线-镀锌');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12837, 37, '花枝线-光线', '花枝线-光线', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '花枝线-光线');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12838, 38, '泡沫果', '泡沫果', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '泡沫果');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12839, 39, '泡沫元柱', '泡沫元柱', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '泡沫元柱');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12840, 40, '泡沫外套', '泡沫外套', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '泡沫外套');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12841, 41, '盆泡沫芯', '盆泡沫芯', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '盆泡沫芯');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12842, 42, '泡沫块', '泡沫块', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '泡沫块');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12843, 43, '发泡料', '发泡料', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '发泡料');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12844, 44, '丝印光浆/固浆', '丝印光浆/固浆', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '丝印光浆/固浆');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12845, 45, '玻璃胶', '玻璃胶', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '玻璃胶');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12846, 46, '植毛浆', '植毛浆', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '植毛浆');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12847, 47, '手感胶', '手感胶', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '手感胶');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12848, 48, '贴叶胶水', '贴叶胶水', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '贴叶胶水');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12849, 49, '助剂', '助剂', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '助剂');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12850, 50, '黄胶', '黄胶', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '黄胶');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12851, 51, '防粘剂', '防粘剂', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '防粘剂');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12852, 52, '开油水', '开油水', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '开油水');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12853, 53, '光油/哑油', '光油/哑油', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '光油/哑油');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12854, 54, '开金水', '开金水', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '开金水');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12855, 55, '上枝白胶', '上枝白胶', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '上枝白胶');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12856, 56, '金银粉浆（金葱浆）', '金银粉浆（金葱浆）', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '金银粉浆（金葱浆）');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12857, 57, '防腐剂', '防腐剂', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '防腐剂');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12858, 58, '增稠剂', '增稠剂', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '增稠剂');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12859, 59, '乳化剂', '乳化剂', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '乳化剂');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12860, 60, '乳胶漆', '乳胶漆', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '乳胶漆');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12861, 61, '酒精', '酒精', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '酒精');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12862, 62, '酒精胶', '酒精胶', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '酒精胶');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12863, 63, '甲苯', '甲苯', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '甲苯');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12864, 64, '环乙铜', '环乙铜', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '环乙铜');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12865, 65, '高岭土', '高岭土', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '高岭土');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12866, 66, '滑石粉', '滑石粉', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '滑石粉');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12867, 67, '玉米淀粉', '玉米淀粉', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '玉米淀粉');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12868, 68, '色浆', '色浆', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '色浆');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12869, 69, '色粉、分散染料', '色粉、分散染料', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '色粉、分散染料');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12870, 70, '色精', '色精', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '色精');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12871, 71, '杀菌剂', '杀菌剂', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '杀菌剂');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12872, 72, '313-扩散油（啤机调料用）', '313-扩散油（啤机调料用）', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '313-扩散油（啤机调料用）');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12873, 73, '发泡浆', '发泡浆', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '发泡浆');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12874, 74, '不干胶', '不干胶', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '不干胶');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12875, 75, '金葱粉/金片', '金葱粉/金片', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '金葱粉/金片');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12876, 76, '金银箔', '金银箔', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '金银箔');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12877, 77, '金银粉', '金银粉', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '金银粉');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12878, 78, '金银钻', '金银钻', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '金银钻');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12879, 79, 'EVA', 'EVA', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, 'EVA');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12880, 80, 'PE', 'PE', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, 'PE');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12881, 81, 'PMMA料', 'PMMA料', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, 'PMMA料');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12882, 82, 'PVC', 'PVC', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, 'PVC');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12883, 83, '松果', '松果', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '松果');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12884, 84, '藤南瓜', '藤南瓜', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '藤南瓜');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12885, 85, '藤球', '藤球', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '藤球');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12886, 86, '藤圈、牛角', '藤圈、牛角', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '藤圈、牛角');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12887, 87, '盆景草', '盆景草', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '盆景草');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12888, 88, '土伏藤', '土伏藤', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '土伏藤');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12889, 89, '竹签', '竹签', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '竹签');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12890, 90, '拉菲草', '拉菲草', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '拉菲草');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12891, 91, '胶管', '胶管', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '胶管');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12892, 92, '收缩管', '收缩管', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '收缩管');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12893, 93, '卷纸', '卷纸', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '卷纸');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12894, 94, '塑胶', '塑胶', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '塑胶');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12895, 95, '植毛', '植毛', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '植毛');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12896, 96, '松针', '松针', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '松针');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12897, 97, '洋葱草', '洋葱草', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '洋葱草');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12898, 98, '玻璃珠', '玻璃珠', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '玻璃珠');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (12899, 99, '玻璃片', '玻璃片', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '玻璃片');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128100, 100, '亮光球', '亮光球', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '亮光球');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128101, 101, '斑点球', '斑点球', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '斑点球');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128102, 102, '菱形球', '菱形球', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '菱形球');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128103, 103, '珠链球', '珠链球', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '珠链球');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128104, 104, '哑光球', '哑光球', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '哑光球');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128105, 105, '彩绘球', '彩绘球', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '彩绘球');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128106, 106, '鹿角', '鹿角', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '鹿角');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128107, 107, 'D-426', 'D-426', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, 'D-426');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128108, 108, '金珠', '金珠', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '金珠');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128109, 109, '红珠', '红珠', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '红珠');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128110, 110, '水磨珠', '水磨珠', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '水磨珠');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128111, 111, '十字铃铛', '十字铃铛', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '十字铃铛');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128112, 112, '棉毛', '棉毛', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '棉毛');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128113, 113, '尼龙毛', '尼龙毛', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '尼龙毛');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128114, 114, '纸浆盆', '纸浆盆', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '纸浆盆');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128115, 115, '客人提供花盆', '客人提供花盆', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '客人提供花盆');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128116, 116, '麻绳', '麻绳', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '麻绳');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128117, 117, '白缝线3X3', '白缝线3X3', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '白缝线3X3');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128118, 118, '2#圆头白色线芯', '2#圆头白色线芯', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '2#圆头白色线芯');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128119, 119, '短1#绿色线芯', '短1#绿色线芯', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '短1#绿色线芯');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128120, 120, '河沙', '河沙', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '河沙');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128121, 121, '白瓷砖', '白瓷砖', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '白瓷砖');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128122, 122, '砂子', '砂子', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '砂子');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (128123, 123, '砂纸', '砂纸', 'sys_sub_material_category', '', '', 'N', '0', 'admin', now(), '', NULL, '砂纸');


ALTER table bom_operation_route add column   `assem_parts_name` VARCHAR(50) COMMENT '配件名称' after `assem_insertion_category`;
ALTER table bom_operation_route add column   `assem_opt_sequence` VARCHAR(50) COMMENT '操作工序' after `assem_insertion_category`;


DROP TABLE IF EXISTS `supplier_info`;
CREATE TABLE `supplier_info` (
    `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT 'id',
    `supplier_code` VARCHAR(50) COMMENT '供应商编码',
    `supplier_name` VARCHAR(255) COMMENT '供应商名称',
    `supplier_short_name` VARCHAR(100) COMMENT '供应商简称',
    `supplier_category` VARCHAR(100) COMMENT '供应商类别',
    `supplier_level` VARCHAR(100) COMMENT '供应商级别',
    `purchaser_id` LONG COMMENT '采购员ID',
    `purchaser` VARCHAR(255) COMMENT '采购员',
    `tax_rate` DECIMAL(10, 2) COMMENT '税率',
    `trade_terms` VARCHAR(100) COMMENT '贸易条款',
    `payment_method` VARCHAR(100) COMMENT '付款方式',
    `currency` VARCHAR(50) COMMENT '币种',
    `bank_of_deposit_primary` VARCHAR(255) COMMENT '开户银行(主)',
    `account_name_primary` VARCHAR(255) COMMENT '开户名称(主)',
    `account_number_primary` VARCHAR(50) COMMENT '开户账号(主)',
    `contact_person` VARCHAR(255) COMMENT '供应商联系人',
    `contact_position` VARCHAR(100) COMMENT '联系人岗位',
    `contact_phone` VARCHAR(50) COMMENT '联系人电话',
    `contact_email` VARCHAR(255) COMMENT '联系人邮箱',
    `contact_address` VARCHAR(255) COMMENT '联系地址',
    `other_contact_info` VARCHAR(255) COMMENT '其他联系方式',
    `remark` TEXT COMMENT '备注',
    `document_status` VARCHAR(50) COMMENT '单据状态',
    `approval_date` DATETIME COMMENT '审核时间',
    `approver` VARCHAR(50) COMMENT '审核人',
    `creator` VARCHAR(50) COMMENT '创建人',
    `creation_time` DATETIME COMMENT '创建时间',
    `modifier` VARCHAR(50) COMMENT '修改人',
    `modification_time` DATETIME COMMENT '修改时间',
    INDEX `idx_sup_supplier_code` (`supplier_code`),
    INDEX `idx_sup_supplier_name` (`supplier_name`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='供应商信息表';


delete from sys_dict_type where dict_id = 134;
INSERT INTO `wms-platform`.`sys_dict_type`(`dict_id`, `dict_name`, `dict_type`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (134, '供应商级别', 'sys_supplier_level', '0', 'admin', now(), '', NULL, '供应商级别');
delete from sys_dict_data where dict_type = 'sys_supplier_level';
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (13401, 1, 'A', 'A', 'sys_supplier_level', '', '', 'Y', '0', 'admin', now(), '', NULL, 'A');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (13402, 2, 'B', 'B', 'sys_supplier_level', '', '', 'N', '0', 'admin', now(), '', NULL, 'B');
INSERT INTO `wms-platform`.`sys_dict_data`(`dict_code`, `dict_sort`, `dict_label`, `dict_value`, `dict_type`, `css_class`, `list_class`, `is_default`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (13403, 3, 'C', 'C', 'sys_supplier_level', '', '', 'N', '0', 'admin', now(), '', NULL, 'C');


-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('供应商信息', '2169', '1', 'supplierInfo', 'stock/supplierInfo/index', 1, 0, 'C', '0', '0', 'stock:supplierInfo:list', '#', 'admin', sysdate(), '', null, '供应商信息菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('供应商信息查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'stock:supplierInfo:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('供应商信息新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'stock:supplierInfo:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('供应商信息修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'stock:supplierInfo:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('供应商信息删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'stock:supplierInfo:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('供应商信息导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'stock:supplierInfo:export',       '#', 'admin', sysdate(), '', null, '');


-- 删除不必要菜单
delete from sys_menu where menu_id in
(
2111,
2112,
2113,
2114,
2115,
2116,
2136,
2137,
2138,
2139,
2140,
2153,
2154,
2155,
2156,
2157,
2100,
2101,
2102,
2103,
2104,
2124,
2125,
2126,
2127,
2128,
2161,
2162,
2163,
2164,
2165
   )