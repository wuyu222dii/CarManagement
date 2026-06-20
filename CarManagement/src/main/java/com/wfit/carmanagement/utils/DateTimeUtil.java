package com.wfit.carmanagement.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTimeUtil {

    public static String getCurrentTime() {
        return System.currentTimeMillis() + "";
    }

    public static String dateTimeParse(Date date,String format) {
        // 创建一个SimpleDateFormat对象，定义日期和时间格式
        SimpleDateFormat formatter = new SimpleDateFormat(format);
        return formatter.format(date);
    }
}
