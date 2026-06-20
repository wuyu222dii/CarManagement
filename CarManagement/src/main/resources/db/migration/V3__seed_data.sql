-- 初始种子数据（仅当表为空时插入）

INSERT INTO t_admin (name, username, password, img, phone)
SELECT '管理员', 'admin', '96e79218965eb72c92a549dd6a330726', NULL, NULL
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM t_admin WHERE username = 'admin');

INSERT INTO t_subsidy (money)
SELECT 12000.0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM t_subsidy);
