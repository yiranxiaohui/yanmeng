drop table if exists t_user;
create table t_user (
    id bigint(64) primary key comment '用户ID',
    username varchar(32) comment '用户名',
    password varchar(65) comment '密码',
    salt varchar(32) comment '盐加密',
    nickname varchar(32) comment '昵称',
    sex char(2) default '男' comment '性别',
    avatar varchar(128) default '' comment '头像路径',
    phone varchar(32) comment '电话',
    email varchar(32) comment '邮箱',
    status boolean default true comment '账号状态（1启用、0停用）',
    del_flag boolean default false comment '删除标志（0存在、1删除）',
    last_login_ip varchar(128) default '' comment '最后登录IP',
    last_login_time datetime comment '最后登录时间',
    create_time datetime comment '创建时间',
    create_by bigint(64) comment '创建者ID',
    remark varchar(500) default null comment '备注'
) engine InnoDB default charset = utf8mb4 comment '用户表';

insert into t_user values (45714692509696,'xiaoming','fcd92f52d5134f33bb60f6032255c5f8$aae7ed27d74de818a26d6e4f571fdbd3','fcd92f52d5134f33bb60f6032255c5f8','小明','男','http://yanmeng.huinao.top:19000/yanmeng/avatar/45714692509696.jpg','18133428421','', true , false,'',now(), now(),  111, '小辉666');
insert into t_user values (33493272689250304,'admin','fcd92f52d5134f33bb60f6032255c5f8$aae7ed27d74de818a26d6e4f571fdbd3','fcd92f52d5134f33bb60f6032255c5f8','管理员','男','','18133428421','', true , false,'',now(),'2024-03-03 22:20:28',111,'小辉666');

drop table if exists t_role;
create table t_role (
    id bigint(64) not null primary key comment '角色ID',
    name varchar(32) comment '角色名称',
    code varchar(32) comment '角色编码',
    status char(1) default '0' comment '角色状态（0正常、1停用）',
    del_flag char(1) default '0' comment '删除标志（0存在、1删除）',
    create_time datetime comment '创建时间',
    create_by bigint(64) comment '创建者ID',
    remark varchar(500) default null comment '备注'
) engine InnoDB default charset = utf8mb4 comment '角色表';

insert into t_role values (1, '管理员', 'ADMIN', '0', '0', now(), 1001, '小辉创建的');
insert into t_role values (2, '用户','USER', '0', '0', now(), 1001, '小辉创建的');

drop table if exists t_perm;
create table t_perm (
    perm_id int not null auto_increment primary key comment '权限ID',
    perm_name varchar(64) comment '权限名称',
    path varchar(64) comment '路径',
    level int comment '权限级别',
    status char(1) default '0' comment '路径状态（0正常、1停用）',
    del_flag char(1) default '0' comment '删除标志（0存在、1删除）',
    create_time datetime comment '创建时间',
    create_by bigint(64) comment '创建者ID',
    remark varchar(500) default null comment '备注'
) engine InnoDB default charset = utf8mb4 comment '角色表';

insert into t_perm values (null, 'user:info', '/user/info', 3, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'ping', '/ping', 2,'0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'user:list', '/user/list', 3, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'auth:info', '/auth/info', 3, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'auth:logout', '/auth/logout', 3, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'community:list', '/community/list', 3, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'community:label:list', '/community/label/list', 4, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'community:article:list', '/community/article/list', 4, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'community:info', '/community/info', 3, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'seat:lately', '/seat/lately', 3, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'st:list', '/st/list', 3, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'st', '/st', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'admin:system:menu:list', '/admin/system/menu/list', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'upload:avatar', '/upload/avatar', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'chat:quiz', '/chat/quiz', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'system:menu:route:list', '/system/menu/route/list', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'user:page', '/user/page', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'course:list', '/course/list', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'system:user:edit', '/system/user/edit', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'system:user:reset_pwd', '/system/user/reset_pwd', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'user:password', '/user/password', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'system:role:options', '/system/role/options', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'question:list', '/question/list', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'question:tag:list', '/question/tag/list', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'school:search', '/school/search', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'school:list', '/school/list', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'user:school', '/user/school', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'user:sex', '/user/sex', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'user:nickname', '/user/nickname', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'subject:list', '/subject/list', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'subject', '/subject', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'user:phone', '/user/phone', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'question:error:add', '/question/error/add', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'school:graduate:list', '/school/graduate/list', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'school:info', '/school/info', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'schools:bySpecialty', '/schools/bySpecialty', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'community:add', '/community/add', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'school:page', '/school/page', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'community:article:edit', '/community/article/edit', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'menu:edit', '/menu/edit', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'chat', '/chat', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'auth:logout', '/auth/logout', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'system:dict:sex:options', '/system/dict/sex/options', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'system:user:delete', '/system/user/delete', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'auth:logout', '/auth/logout', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'school:badge', '/school/badge', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'school:predict', '/school/predict', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'school:head', '/school/head', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'version', '/version', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'ai', '/ai', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'question', '/question', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'article', '/article', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'community', '/community', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'crawler', '/crawler', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'user:search', '/user/search', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'user:follow', '/user/follow', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'upload/image', '/upload/image', 2, '0', '0', now(), 1001, '小辉创建的');
insert into t_perm values (null, 'article', '/article', 2, '0', '0', now(), 1001, '小辉创建的');

drop table if exists t_role_perm;
create table t_role_perm (
    id int not null auto_increment primary key,
    role_id bigint(64) comment '角色ID',
    perm_id int comment '权限ID'
) engine InnoDB default charset = utf8mb4 comment '角色权限表';

insert into t_role_perm values (null, 1, 1);
insert into t_role_perm values (null, 1, 2);
insert into t_role_perm values (null, 1, 3);
insert into t_role_perm values (null, 1, 4);
insert into t_role_perm values (null, 2, 1);
insert into t_role_perm values (null, 2, 4);
insert into t_role_perm values (null, 2, 5);
insert into t_role_perm values (null, 2, 6);
insert into t_role_perm values (null, 2, 7);
insert into t_role_perm values (null, 2, 8);
insert into t_role_perm values (null, 2, 9);
insert into t_role_perm values (null, 2, 10);
insert into t_role_perm values (null, 2, 11);
insert into t_role_perm values (null, 2, 12);
insert into t_role_perm values (null, 1, 13);
insert into t_role_perm values (null, 2, 14);
insert into t_role_perm values (null, 2, 15);
insert into t_role_perm values (null, 1, 16);
insert into t_role_perm values (null, 1, 17);
insert into t_role_perm values (null, 2, 18);
insert into t_role_perm values (null, 1, 19);
insert into t_role_perm values (null, 1, 20);
insert into t_role_perm values (null, 1, 21);
insert into t_role_perm values (null, 1, 22);
insert into t_role_perm values (null, 2, 23);
insert into t_role_perm values (null, 2, 24);
insert into t_role_perm values (null, 2, 25);
insert into t_role_perm values (null, 2, 26);
insert into t_role_perm values (null, 2, 27);
insert into t_role_perm values (null, 2, 28);
insert into t_role_perm values (null, 2, 29);
insert into t_role_perm values (null, 2, 30);
insert into t_role_perm values (null, 2, 31);
insert into t_role_perm values (null, 2, 32);
insert into t_role_perm values (null, 2, 33);
insert into t_role_perm values (null, 2, 34);
insert into t_role_perm values (null, 2, 35);
insert into t_role_perm values (null, 2, 36);
insert into t_role_perm values (null, 2, 37);
insert into t_role_perm values (null, 2, 38);
insert into t_role_perm values (null, 2, 39);
insert into t_role_perm values (null, 1, 40);
insert into t_role_perm values (null, 1, 41);
insert into t_role_perm values (null, 2, 42);
insert into t_role_perm values (null, 1, 43);
insert into t_role_perm values (null, 1, 44);
insert into t_role_perm values (null, 2, 45);
insert into t_role_perm values (null, 2, 46);
insert into t_role_perm values (null, 2, 50);
insert into t_role_perm values (null, 2, 51);
insert into t_role_perm values (null, 2, 52);
insert into t_role_perm values (null, 2, 53);
insert into t_role_perm values (null, 2, 54);
insert into t_role_perm values (null, 2, 55);
insert into t_role_perm values (null, 2, 56);
insert into t_role_perm values (null, 2, 57);
insert into t_role_perm values (null, 2, 58);
insert into t_role_perm values (null, 2, 59);
insert into t_role_perm values (null, 2, 59);
insert into t_role_perm values (null, 2, 62);

drop table if exists t_user_perm;
create table t_user_perm (
    id int not null auto_increment primary key comment 'ID',
    user_id bigint(64) comment '用户ID',
    perm_id int comment '权限ID'
) engine InnoDB default charset = utf8mb4 comment '用户权限表';

insert into t_user_perm values (null, 45714692509696, 1);
insert into t_user_perm values (null, 45714692509696, 2);
insert into t_user_perm values (null, 45714692509696, 3);
insert into t_user_perm values (null, 33493272689250304, 1);
insert into t_user_perm values (null, 33493272689250304, 2);
insert into t_user_perm values (null, 33493272689250304, 3);

drop table if exists t_user_role;
create table t_user_role (
    id int not null auto_increment primary key,
    user_id bigint(64) comment '用户ID',
    role_id bigint(64) comment '角色ID'
) engine InnoDB default charset = utf8mb4 comment '用户角色表';

insert into t_user_role values (null, 33493272689250304, 1);
insert into t_user_role values (null, 45714692509696, 2);

drop table if exists t_reservation_log;
create table t_reservation_log (
    re_id int not null auto_increment primary key comment 'ID',
    seat_id int comment '座位ID',
    location varchar(255) comment '位置',
    time datetime comment '预约时间',
    is_used varchar(1) comment '是否使用(1：使用，0：未使用，-1：已取消)'
) engine InnoDB default charset = utf8mb4 comment '预约记录表';

insert into  t_reservation_log values (null, 1, '图书馆-五楼501-计算机类图书阅览室', now(), '0');
insert into  t_reservation_log values (null, 1, '图书馆-五楼503-综合类图书阅览室', now(), '0');
insert into  t_reservation_log values (null, 1, '图书馆-五楼503-综合类图书阅览室', now(), '0');
insert into  t_reservation_log values (null, 1, '图书馆-五楼503-综合类图书阅览室', now(), '0');

drop table if exists t_user_reservation;
create table t_user_reservation (
    id int not null auto_increment primary key comment 'ID',
    user_id bigint(64) comment '用户ID',
    reservation_id int comment '预约记录ID'
) engine InnoDB default charset = utf8mb4 comment '用户预约记录表';

insert into  t_user_reservation values (null, 1001, 1);
insert into  t_user_reservation values (null, 1002, 2);
insert into  t_user_reservation values (null, 45714692509696, 3);
insert into  t_user_reservation values (null, 45714692509696, 4);

drop table if exists t_study_room;
create table t_study_room (
    st_id int not null auto_increment primary key comment '自习室ID',
    building varchar(255) comment '建筑物名称',
    floor varchar(64) comment '楼层信息',
    room_num varchar(64) comment '房间号码',
    purpose varchar(255) comment '房间',
    open_time time comment '开放时间',
    close_time time comment '关闭时间',
    seat_total int comment '座位总数'
) engine InnoDB default charset = utf8mb4 comment '自习室表';

insert into t_study_room values (null, '图书馆', '二楼', '207室', '学生共享空间', '07:00:00', '22:30:00', 223);
insert into t_study_room values (null, '图书馆', '三楼', '301室', '文学类图书浏览室', '07:00:00', '22:30:00', 64);
insert into t_study_room values (null, '图书馆', '四楼', '401室', '经济管理类图书阅览室(一)', '07:00:00', '22:30:00', 156);

drop table if exists t_user_community;
create table t_user_community (
    id int not null auto_increment primary key comment 'ID',
    user_id bigint not null comment '用户ID',
    community_id bigint not null comment '社区ID'
) engine InnoDB default charset = utf8mb4 comment '用户社区表';

insert into t_user_community values (null, 45714692509696, 1);
insert into t_user_community values (null, 45714692509696, 2);
insert into t_user_community values (null, 45714692509696, 3);

drop table if exists t_community;
create table t_community (
    id bigint not null primary key comment '社区ID',
    name varchar(255) not null comment '社区名',
    image varchar(255) comment '社区图片地址',
    del_flag boolean default 0 comment '删除标志（0存在、1删除）',
    create_time datetime comment '创建时间',
#     create_by bigint(64) comment '创建者ID',
    remark varchar(500) default null comment '备注'
) engine InnoDB default charset = utf8mb4 comment '社区表';

insert into t_community values (1, '高数一考研地', '/static/log.png', '0', now(), '好');
insert into t_community values (2, '英语一考研地', '/static/log.png', '0', now(), '好');
insert into t_community values (3, '政治一考研地', '/static/log.png', '0', now(), '好');

drop table if exists t_community_label;
create table t_community_label (
    id bigint not null primary key comment 'ID',
    community_id bigint not null comment '社区ID',
    label_id bigint not null comment '标签ID'
) engine InnoDB default charset = utf8mb4 comment '社区标签表';

insert into t_community_label values (1000, 1, 100001);
insert into t_community_label values (1001, 1, 100002);
insert into t_community_label values (1002, 1, 100003);
insert into t_community_label values (1003, 1, 100004);
insert into t_community_label values (1004, 1, 100005);
insert into t_community_label values (1005, 1, 100006);
insert into t_community_label values (1006, 1, 100007);
insert into t_community_label values (1007, 1, 100008);
insert into t_community_label values (1008, 1, 100009);

drop table if exists t_article;
create table t_article (
    id bigint(64) not null primary key comment '文章ID',
#     author bigint(64) not null comment '作者ID',
    theme varchar(255) comment '文章主题',
    content longtext comment '文章内容',
    create_time datetime not null comment '创建时间',
    last_time datetime not null comment '最后编辑时间'
) engine InnoDB default charset = utf8mb4 comment '文章表';

insert into t_article values (123456, '世界，你好1！', 'Flexbox布局也叫Flex布局，弹性盒子布局。它的目标是提供一个更有效地布局、对齐方式，并且能够使父元素在子元素的大小未知或动态变化情况下仍然能够分配好子元素之间的间隙。主要思想是使父元素能够调整子元素的宽度、高度、排列方式，从而更好的适应可用的布局空间。设定为flex布局的元素能够放大子元素使之尽可能填充可用空间，也可以收缩子元素使之不溢出。\nFlex布局更适合小规模的布局，可以简便、完整、响应式的实现各种页面布局。但是，设为Flex布局以后，其子元素的float、clear和vertical-align属性将失效。Flex弹性盒模型的优势在于只需声明布局应该具有的⾏为，⽽不需要给出具体的实现⽅式，浏览器负责完成实际布局，当布局涉及到不定宽度，分布对⻬的场景时，就要优先考虑弹性盒布局。\nFlex布局是一个完整的模块，它包括了一套完整的属性。其中采用 Flex 布局的元素，称为 Flex 容器，简称"容器"。它的所有子元素就是容器成员，称为 Flex 项目，简称"项目"。', now(), now());
insert into t_article values (1234567, '世界，你好2！', 'Flexbox布局也叫Flex布局，弹性盒子布局。它的目标是提供一个更有效地布局、对齐方式，并且能够使父元素在子元素的大小未知或动态变化情况下仍然能够分配好子元素之间的间隙。主要思想是使父元素能够调整子元素的宽度、高度、排列方式，从而更好的适应可用的布局空间。设定为flex布局的元素能够放大子元素使之尽可能填充可用空间，也可以收缩子元素使之不溢出。\nFlex布局更适合小规模的布局，可以简便、完整、响应式的实现各种页面布局。但是，设为Flex布局以后，其子元素的float、clear和vertical-align属性将失效。Flex弹性盒模型的优势在于只需声明布局应该具有的⾏为，⽽不需要给出具体的实现⽅式，浏览器负责完成实际布局，当布局涉及到不定宽度，分布对⻬的场景时，就要优先考虑弹性盒布局。\nFlex布局是一个完整的模块，它包括了一套完整的属性。其中采用 Flex 布局的元素，称为 Flex 容器，简称"容器"。它的所有子元素就是容器成员，称为 Flex 项目，简称"项目"。', now(), now());
insert into t_article values (1234568, '世界，你好3！', 'Flexbox布局也叫Flex布局，弹性盒子布局。它的目标是提供一个更有效地布局、对齐方式，并且能够使父元素在子元素的大小未知或动态变化情况下仍然能够分配好子元素之间的间隙。主要思想是使父元素能够调整子元素的宽度、高度、排列方式，从而更好的适应可用的布局空间。设定为flex布局的元素能够放大子元素使之尽可能填充可用空间，也可以收缩子元素使之不溢出。\nFlex布局更适合小规模的布局，可以简便、完整、响应式的实现各种页面布局。但是，设为Flex布局以后，其子元素的float、clear和vertical-align属性将失效。Flex弹性盒模型的优势在于只需声明布局应该具有的⾏为，⽽不需要给出具体的实现⽅式，浏览器负责完成实际布局，当布局涉及到不定宽度，分布对⻬的场景时，就要优先考虑弹性盒布局。\nFlex布局是一个完整的模块，它包括了一套完整的属性。其中采用 Flex 布局的元素，称为 Flex 容器，简称"容器"。它的所有子元素就是容器成员，称为 Flex 项目，简称"项目"。', now(), now());
# insert into t_article values (1234569, 45714692509696, '世界，你好4！', 'Flexbox布局也叫Flex布局，弹性盒子布局。它的目标是提供一个更有效地布局、对齐方式，并且能够使父元素在子元素的大小未知或动态变化情况下仍然能够分配好子元素之间的间隙。主要思想是使父元素能够调整子元素的宽度、高度、排列方式，从而更好的适应可用的布局空间。设定为flex布局的元素能够放大子元素使之尽可能填充可用空间，也可以收缩子元素使之不溢出。\nFlex布局更适合小规模的布局，可以简便、完整、响应式的实现各种页面布局。但是，设为Flex布局以后，其子元素的float、clear和vertical-align属性将失效。Flex弹性盒模型的优势在于只需声明布局应该具有的⾏为，⽽不需要给出具体的实现⽅式，浏览器负责完成实际布局，当布局涉及到不定宽度，分布对⻬的场景时，就要优先考虑弹性盒布局。\nFlex布局是一个完整的模块，它包括了一套完整的属性。其中采用 Flex 布局的元素，称为 Flex 容器，简称"容器"。它的所有子元素就是容器成员，称为 Flex 项目，简称"项目"。', now(), now());

drop table if exists t_user_article;
create table t_user_article (
    id bigint primary key comment 'ID',
    user_id bigint comment '用户ID',
    article_id bigint comment '文章ID'
) engine = InnoDB default charset = utf8mb4 comment '用户文章表';

drop table if exists t_article_like;
create table t_article_like (
    id bigint not null primary key comment 'ID',
    article_id bigint not null comment '文章ID',
    liker bigint not null comment '点赞者ID'
) engine = InnoDB default charset = utf8mb4 comment '文章点赞表';

drop table if exists t_article_label;
create table t_article_label (
    id int not null auto_increment primary key comment 'ID',
    article_id bigint not null comment '文章ID',
    label_id bigint not null comment '标签ID'
) engine InnoDB default charset = utf8mb4 comment '文章标签表';

insert into t_article_label values (null, 123456, 100001);
insert into t_article_label values (null, 1234567, 100001);
insert into t_article_label values (null, 1234568, 100001);
insert into t_article_label values (null, 1234569, 100001);
insert into t_article_label values (null, 123456, 100002);
insert into t_article_label values (null, 1234567, 100002);
insert into t_article_label values (null, 123456, 100003);
insert into t_article_label values (null, 1234567, 100003);
insert into t_article_label values (null, 123456, 100004);
insert into t_article_label values (null, 1234567, 100004);
insert into t_article_label values (null, 123456, 100005);
insert into t_article_label values (null, 1234567, 100005);

drop table if exists t_label;
create table t_label (
    id bigint not null primary key comment '标签ID',
    type varchar(255) not null comment '标签类型',
    is_default boolean default false not null comment '是否默认有',
    name varchar(255) not null comment '标签名'
) engine InnoDB default charset = utf8mb4 comment '标签表';

insert into t_label  values (100001, 'Community', true, '最新');
insert into t_label  values (100002, 'Community', true, '最热');
insert into t_label  values (100003, 'Community', true, '推荐');
insert into t_label  values (100004, 'Community', true, '蓝星计划');
insert into t_label  values (100005, 'Community', true, '只看星主');
insert into t_label values (100006, 'Community', true, '问答');
insert into t_label  values (100007, 'Community', true, '打卡');
insert into t_label  values (100008, 'Community', true, '文件');
insert into t_label  values (100009, 'Community', true, '图片');

drop table if exists t_user_article;
create table t_user_article (
    id int not null auto_increment primary key comment 'ID',
    user_id bigint not null comment '用户ID',
    article_id bigint not null comment '文章ID'
) engine InnoDB default charset = utf8mb4 comment '用户文章表';

# insert into t_user_article values (null, 45714692509696, 123456);

# drop table if exists t_community_article;
# create table t_community_article (
#                                      id int not null auto_increment primary key comment 'ID',
#                                      community_id bigint not null comment '社区ID',
#                                      article_id bigint not null  comment '文章ID'
#
#
#
# ) engine InnoDB default charset = utf8mb4 comment '社区文章表';
# insert into t_community_article values (null, 1, 123456);

drop table if exists t_community_article;
create table t_community_article (
    id int not null auto_increment primary key comment 'ID',
    community_id bigint not null key comment '社区ID',
    article_id bigint not null key comment '文章ID'
) engine InnoDB default charset = utf8mb4 comment '社区文章表';

insert into t_community_article values (null, 1, 123456);

drop table if exists t_community_label_article;
create table t_community_label_article (
    id bigint not null auto_increment primary key comment 'ID',
    community_id bigint not null comment '社区ID',
    label_id bigint not null comment '标签ID',
    article_id bigint not null comment '文章ID'
) engine InnoDB default charset = utf8mb4 comment '社区文章表';

drop table if exists t_menu;
create table t_menu (
    id bigint not null primary key comment '菜单ID',
    parent_id bigint comment '父菜单ID',
    name varchar(32) not null comment '菜单名称',
    type varchar(32) comment '菜单类型',
    path varchar(64) comment '菜单路径',
    component varchar(64) not null comment '组件路径',
    sort int comment '菜单次序',
    hidden boolean comment '菜单是否隐藏',
    icon varchar(255) not null comment '图标',
    redirect varchar(64) comment '跳转路径',
    perm varchar(64) comment '按钮权限标识'
) engine = InnoDB charset = utf8mb4 comment '菜单表';

insert into t_menu values (1, 0, '系统管理', 'CATALOG', '/system', 'Layout', 1, false, 'system', '/system/user', null);
insert into t_menu values (2, 1, '用户管理', 'Menu', 'user', 'system/user/index', 1, false, 'user', null, null);

drop table if exists t_menu_role;
create table t_menu_role (
    id bigint primary key auto_increment comment 'ID',
    menu_id bigint not null comment '菜单ID',
    role_id bigint not null comment '角色ID'
) engine = InnoDB charset = utf8mb4 comment '菜单角色表';

insert into t_menu_role values (null, 1, 1);
insert into t_menu_role values (null, 2, 1);


drop table if exists t_course;
create table t_course (
    id bigint not null primary key comment '课程ID',
    title varchar(64) comment '课程标题',
    picture varchar(255) comment '课程图片',
    description varchar(255) comment '课程简介',
    cover varchar(255) comment '视频封面地址',
    url varchar(255) comment '课程地址',
    upload_time datetime comment '上传时间',
    update_time datetime comment '最后更新时间'
) engine = InnoDB charset = utf8mb4 comment '课程表';

insert into t_course values (1, '高等数学（一）_同济大学_中国大学MOOC(慕课)','', '很好', 'http://yanmeng.huinao.top:19000/yanmeng/video/cover/psc.jpg', 'http://yanmeng.huinao.top:19000/yanmeng/video/111111.mp4', now(), now());
insert into t_course values (2, '高等数学（一）_同济大学_中国大学MOOC(慕课)','', '很好', 'http://yanmeng.huinao.top:19000/yanmeng/video/cover/psc.jpg', 'http://yanmeng.huinao.top:19000/yanmeng/video/111111.mp4', now(), now());
insert into t_course values (3, '高等数学（一）_同济大学_中国大学MOOC(慕课)','', '很好', 'http://yanmeng.huinao.top:19000/yanmeng/video/cover/psc.jpg', 'http://yanmeng.huinao.top:19000/yanmeng/video/111111.mp4', now(), now());
insert into t_course values (4, '高等数学（一）_同济大学_中国大学MOOC(慕课)','', '很好', 'http://yanmeng.huinao.top:19000/yanmeng/video/cover/psc.jpg', 'http://yanmeng.huinao.top:19000/yanmeng/video/111111.mp4', now(), now());

drop table if exists t_user_course;
create table t_user_course (
    id bigint not null primary key auto_increment comment 'ID',
    user_id bigint not null comment '用户ID',
    course_id bigint not null comment '课程ID'
) engine = InnoDB charset = utf8mb4 comment '用户课程表';

insert into t_user_course values (null, 45714692509696, 1);

drop table if exists t_question;
create table t_question (
    id bigint not null primary key comment '题目ID',
    content text not null comment '题目内容',
    upload_time datetime comment '上传时间',
    update_time datetime comment '最后更新时间'
) engine = InnoDB charset = utf8mb4 comment '题目表';

insert into t_question values (1, '世界上最大的洲是什么？', now(), now());
insert into t_question values (2, '计算机编程语言Python的创始人是谁', now(), now());

drop table if exists t_subject;
create table t_subject (
    id bigint not null primary key comment '题单ID',
    name varchar(64) not null comment '题单名',
    level int not null comment '级别',
    parent_id bigint comment '父题单ID',
    picture varchar(255) comment '图片链接'
) engine = InnoDB charset = utf8mb4 comment '题单表';

drop table if exists t_subject_question;
create table t_subject_question (
    id bigint primary key auto_increment comment 'ID',
    subject_id bigint not null comment '题单ID',
    question_id bigint not null comment '问题ID'
) engine = InnoDB charset = utf8mb4 comment '题单问题表';

drop table if exists t_user_question_error;
create table t_user_question_error (
    id bigint not null primary key auto_increment comment 'ID',
    user_id bigint not null comment '用户ID',
    question_id bigint not null comment '题目ID',
    option_id bigint not null comment '选项ID',
    time datetime not null comment '日期时间'
) engine = InnoDB charset = utf8mb4 comment '用户错题本';

drop table if exists t_tag;
create table t_tag (
    id bigint not null primary key comment '标签ID',
    name varchar(64) not null comment '标签名'
) engine = InnoDB charset = utf8mb4 comment '标签表';

insert into t_tag values (100, '常识题');
insert into t_tag values (101, '计算机组成原理题');
insert into t_tag values (102, '计算机网络题');
insert into t_tag values (103, '考研英语题');

drop table if exists t_tag_question;
create table t_tag_question (
    id bigint not null primary key auto_increment comment 'ID',
    tag_id bigint not null comment '标签ID',
    question_id bigint not null comment '题目ID'
) engine = InnoDB charset = utf8mb4 comment '标签题目表';

insert into t_tag_question values (null, 100, 1);
insert into t_tag_question values (null, 100, 2);
insert into t_tag_question values (null, 101, 1);
insert into t_tag_question values (null, 101, 2);
insert into t_tag_question values (null, 102, 1);
insert into t_tag_question values (null, 102, 2);
insert into t_tag_question values (null, 103, 1);
insert into t_tag_question values (null, 103, 2);

drop table if exists t_question_option;
create table t_question_option (
    id bigint not null primary key comment '选项ID',
    question_id bigint not null comment '题目ID',
    content varchar(255) not null comment '选项内容',
    is_correct boolean not null comment '是否为正确答案'
) engine = InnoDB charset = utf8mb4 comment '题目选项表';

insert into t_question_option values (1, 1, '亚洲', true);
insert into t_question_option values (2, 1, '非洲', false);
insert into t_question_option values (3, 1, '南美洲', false);
insert into t_question_option values (4, 1, '北美洲', false);
insert into t_question_option values (5, 2, 'Guido van Rossum', TRUE);
insert into t_question_option values (6, 2, 'Brendan Eich', FALSE);
insert into t_question_option values (7, 2, 'Dennis Ritchie', FALSE);
insert into t_question_option values (8, 2, 'James Gosling', FALSE);

drop table if exists t_school;
create table t_school (
    id bigint not null primary key comment '学校ID',
    name varchar(64) not null comment '学校名',
    introduction text comment '介绍',
    scholarship text comment '奖学金',
    level int default 0 comment '排序',
    type varchar(16) comment '类型',
    alpha varchar(2) comment '首字母',
    province varchar(16) comment '所在地',
    is_graduate_school boolean comment '是否是考研院校',
    badge_url varchar(255) comment '校徽路径',
    is_985 boolean comment '是否是985',
    is_211 boolean comment '是否是211',
    is_good boolean comment '是否是双一流'
) engine = InnoDB charset = utf8mb4 comment '学校表';

# alter table t_school add column province varchar(255) comment '所在地';
# alter table t_school add column badge_url varchar(255) comment '校徽路径';
# alter table t_school add column is_985 boolean comment '是否是985';
# alter table t_school add column is_211 boolean comment '是否是211';
# alter table t_school add column is_good boolean comment '是否是双一流';
# alter table t_school add column is_graduate_school boolean comment '是否是考研院校';
# alter table t_school add column introduction text comment '介绍';
# alter table t_school add column scholarship text comment '奖学金';

drop table if exists t_user_school;
create table t_user_school (
    user_id bigint not null primary key comment '用户ID',
    school_id bigint not null comment '学校ID'
) engine = InnoDB charset = utf8mb4 comment '用户学校表';

drop table if exists t_dict;
create table t_dict (
    id bigint not null primary key comment '字典ID',
    label varchar(64) not null comment '字典名',
    value varchar(64) not null comment '字典值'
) engine = InnoDB charset = utf8mb4 comment '字典表';
insert into t_dict values (1001, 'sex', '男');
insert into t_dict values (1002, 'sex', '女');
insert into t_dict values (1003, 'sex', '未知');

drop table if exists t_app_version;
create table t_app_version (
    id bigint primary key comment '版本ID',
    version varchar(64) not null comment '版本号',
    content text not null comment '更新内容',
    upload_time datetime comment '上传时间'
) comment 'APP版本表';

drop table if exists t_user_follow;
create table t_user_follow (
    id bigint primary key auto_increment comment 'ID',
    user_id bigint comment '用户ID',
    followee bigint comment '被关注者ID',
    is_del boolean default false comment '是否删除'
) engine = InnoDB charset = utf8mb4 comment '关注表';

drop table if exists t_chat_session;
create table t_chat_session (
    session_id bigint primary key comment '会话ID',
    user_id bigint comment '用户ID',
    opposite_id bigint comment '对方ID'
) engine = InnoDB charset = utf8mb4 comment '聊天会话表';

drop table if exists t_session_message;
create table t_session_message (
    id bigint primary key comment '消息ID',
    session_id bigint comment '会话ID',
    sender bigint comment '发送人',
    content text comment '消息内容',
    send_time datetime comment '发送时间',
    is_del boolean comment '是否删除'
) engine = InnoDB charset = utf8mb4 comment '会话消息表';

drop table if exists t_question_search;
create table t_question_search
(
    id           bigint        not null comment '用户id',
    question_url varchar(1024) not null comment '图片地址',
    answer       varchar(4096) null,
    question     varchar(1024) null,
    create_time  timestamp     null comment '创建时间'
)comment '搜题记录';

drop table if exists t_ai_search;
create table t_ai_search
(
    id           bigint        not null comment '用户id',
    question     varchar(1024) null,
    answer       varchar(4096) null,
    create_time  timestamp     null comment '创建时间'
)comment 'ai搜索记录';
INSERT INTO t_perm (perm_name, path, level, status, del_flag, create_time, create_by, remark) VALUES ('upload:image', '/upload/image', 2, '0', '0', null, 1001, '小辉创建的');
INSERT INTO t_role_perm (role_id, perm_id) VALUES (2, 60);

drop table if exists t_review;
create table t_review (
    id bigint primary key comment '评论ID',
    content text comment '内容',
    time datetime comment '时间',
    is_del boolean comment '是否删除'
) engine = InnoDB charset = utf8mb4 comment '评论表';

drop table if exists t_article_review;
create table t_article_review (
    id bigint primary key comment 'ID',
    article_id bigint comment '文章ID',
    user_id bigint comment '用户ID',
    review_id bigint comment '评论ID'
) engine = InnoDB charset = utf8mb4 comment '文章评论表';
