package com.wfit.carmanagement.annotate;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.TYPE}) // 可以作用于方法或类上
@Retention(RetentionPolicy.RUNTIME) // 在运行时保留
public @interface SkipLoginValidation {
}
