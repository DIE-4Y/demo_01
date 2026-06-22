package org.example.demo1.annotation;

import org.example.demo1.enumeration.OperationType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自动填充时间注解
 * @author DIE-4Y
 * @date 2026/6/12
 **/
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface AutoTime {
    OperationType value();
}
