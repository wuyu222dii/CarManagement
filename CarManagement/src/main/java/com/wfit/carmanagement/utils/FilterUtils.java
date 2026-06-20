package com.wfit.carmanagement.utils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.stream.Collectors;

public class FilterUtils {

    /**
     * 通用筛选方法
     *
     * @param sourceList 源数据列表
     * @param filterObject 筛选条件对象
     * @param <T> 数据类型
     * @return 过滤后的列表
     */
    public static <T> List<T> filterByNonNullFields(List<T> sourceList, T filterObject) {
        if (filterObject == null || sourceList == null) {
            return sourceList;
        }

        return sourceList.stream()
                .filter(item -> {
                    try {
                        for (Field field : filterObject.getClass().getDeclaredFields()) {
                            field.setAccessible(true); // 允许访问私有字段
                            Object filterValue = field.get(filterObject); // 获取筛选条件的字段值
                            if (filterValue != null) {
                                if(filterValue.equals(""))
                                    return true;
                                Object itemValue = field.get(item); // 获取当前列表项的字段值
                                if (!filterValue.equals(itemValue) ) {
                                    return false; // 如果不匹配，直接过滤掉
                                }
                            }
                        }
                        return true; // 所有非空字段匹配
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e); // 捕获异常
                    }
                })
                .collect(Collectors.toList());
    }
}
