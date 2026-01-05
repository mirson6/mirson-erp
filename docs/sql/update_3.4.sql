alter table variation_sales_main modify column `variation_contract_number` varchar(50) default NULL;
alter table warehouse_inbound_detail modify column `purchase_quantity` decimal(10,2) DEFAULT NULL;
alter table warehouse_inbound modify column `purchase_quantity` decimal(10,2) DEFAULT NULL;
alter table warehouse_inbound modify column `total_quantity` decimal(10,2) DEFAULT NULL;


alter table sales_and_packaging add column
    `customer_item_number` VARCHAR(50) COMMENT '客户货号' after customer_name,
  add column    `customer_color` VARCHAR(50) COMMENT '客户颜色' after customer_item_number;


-- 删除生产计划管理生成的重复生产明细
DELETE t1
FROM production_task_detail t1
JOIN production_task_detail t2
  ON t1.production_plan_id = t2.production_plan_id
 AND t1.standard_order = t2.standard_order
 AND t1.production_order = t2.production_order
 AND t1.bom_route_name = t2.bom_route_name
WHERE t1.id < t2.id;



-- ==================== 生产任务生成的重复无效的生产任务清理分析 ====================

select * from production_task_detail where standard_order = '2506014B' and production_order = '20008274';


select * from production_task_detail where standard_order = '2503026E' and production_order = '20002179';


select * from production_plan_process_detail d where d.production_plan_id = 448  and production_order_no = '20008277';  -- 17969






create TEMPORARY table t1 as
select d.id, b.id, d.production_plan_id, d.standard_order, d.production_order from production_task_detail d left join production_plan_process_detail b on d.production_plan_id = b.production_plan_id and b.production_order_no= d.production_order
where b.id is null ;

select * from t1;
12488

12392
delete t1   from t1  t where EXISTS (select 1 from production_plan_packaging_route l where l.production_plan_id = t.production_plan_id and l.production_order_no = t.production_order);


select * from production_plan_packaging_route


delete t
FROM t1 t
WHERE EXISTS (
    SELECT 1
    FROM production_plan_packaging_route l
    WHERE l.production_plan_id = t.production_plan_id
      AND l.production_order_no = t.production_order
);


-- 13724
select count(*) from production_plan_process_detail
-- 14782
select * from production_task_detail where  production_order not in (select production_order_no from t3) order by modification_date desc


select * from  t3 where production_order_no = 'W0690523'

create TEMPORARY table t2 as
select distinct id from production_plan_management where order_status = 'COMPLETE'

select * from t2;

-- 13724
select count(*) from production_plan_process_detail where production_plan_id in (select id from t2);


create TEMPORARY table t3 as
select distinct production_order_no from production_plan_process_detail union select distinct production_order_no from production_plan_packaging_route


select bom_route_id, material_id, standard_order from production_task_detail where production_order in (select production_order_no from t3) group  by  bom_route_id, material_id, standard_order having count(1) > 1

select * from  production_task_detail where bom_route_id = 182422  and  material_id = 2138 and  standard_order = '2506121B'


select * from production_plan_management where order_status = 'COMPLETE' and form_status = '1'

delete t
FROM t1 t
WHERE EXISTS (
    SELECT 1
    FROM production_plan_packaging_route l
    WHERE l.production_plan_id = t.production_plan_id
      AND l.production_order_no = t.production_order
);

-- 修复已生成的工序单价
UPDATE production_task_detail d
    JOIN bom_process_price_maintenance p ON
    d.material_code = p.material_code
    AND d.factory = p.factory
    AND d.work_center = p.work_center
    AND d.bom_route_name = p.process_name
    SET d.unit_price = p.unit_price


-- 修复仓库库存的入库更新时间
update inventory_management t join (
select factory, material_id, max(modification_time) as mtime from warehouse_inbound_detail group by  factory, material_id
) p on t.branch_factory = p.factory and p.material_id = t.material_id
set t.modification_time = p.mtime

-- 修复工序已删除， 单价维护关联的工序ID
UPDATE bom_process_price_maintenance d
    JOIN bom_operation_route p ON
    d.material_code = p.material_code
    AND d.work_center = p.work_center
    AND d.process_name = p.process_name
    AND d.operation_process = p.assem_opt_sequence
    SET d.process_id =p.id
where d.process_id not in (select id from bom_operation_route) and d.form_status = '2'

-- 修复包装材料的长宽高(长宽高为空， 并且物料有长宽高的才刷）
update packaging_material p left join bom_main m on p.material_code = m.material_code
set p.length = m.length, p.width=m.width, p.height = m.height where (p.width is null  and m.width > 0);