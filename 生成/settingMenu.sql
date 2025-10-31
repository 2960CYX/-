-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('站点配置(别名: conf)', '2000', '1', 'setting', 'blog/setting/index', 1, 0, 'C', '0', '0', 'blog:setting:list', '#', 'admin', sysdate(), '', null, '站点配置(别名: conf)菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('站点配置(别名: conf)查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'blog:setting:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('站点配置(别名: conf)新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'blog:setting:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('站点配置(别名: conf)修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'blog:setting:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('站点配置(别名: conf)删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'blog:setting:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('站点配置(别名: conf)导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'blog:setting:export',       '#', 'admin', sysdate(), '', null, '');