package com.wfit.carmanagement.utils;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.lang.reflect.Field;

public final class QueryHelper {

    private QueryHelper() {
    }

    /**
     * 将筛选对象中非空字段转为 MyBatis-Plus 等值条件（替代全表拉取后 FilterUtils 过滤）
     */
    public static <T> QueryWrapper<T> buildWrapper(T filter, Class<T> clazz) {
        QueryWrapper<T> wrapper = new QueryWrapper<>();
        if (filter == null) {
            return wrapper;
        }
        try {
            for (Field field : clazz.getDeclaredFields()) {
                field.setAccessible(true);
                Object value = field.get(filter);
                if (value != null && !"".equals(value)) {
                    wrapper.eq(camelToUnderline(field.getName()), value);
                }
            }
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        return wrapper;
    }

    public static <T> IPage<T> page(int pageNum, int pageSize) {
        int current = pageNum <= 0 ? 1 : pageNum;
        int size = pageSize <= 0 ? 10 : pageSize;
        return new Page<>(current, size);
    }

    private static String camelToUnderline(String camel) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < camel.length(); i++) {
            char c = camel.charAt(i);
            if (Character.isUpperCase(c)) {
                sb.append('_').append(Character.toLowerCase(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
