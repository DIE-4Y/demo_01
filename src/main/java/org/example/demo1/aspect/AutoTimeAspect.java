package org.example.demo1.aspect;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.example.demo1.annotation.AutoTime;
import org.example.demo1.enumeration.OperationType;
import org.example.demo1.utils.AutoTimeConstants;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.time.LocalDateTime;

/**
 * @Author: DIE-4Y
 * @CreateTime: 2026-06-12
 * @Description: 自动装配时间Aop
 */

@Aspect
@Component
public class AutoTimeAspect {

    /**
     * 切点
     * @param
     * @return void
     * @author DIE-4Y
     * @date 2026/6/12
     **/
    @Pointcut("@annotation(org.example.demo1.annotation.AutoTime) && execution(* org.example.demo1..*.*(..))")
    public void autoTimePointCut() {
    }

    @Before("autoTimePointCut()")
    public void autoTime(JoinPoint joinPoint) {
        //获取注解的操作类型
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        AutoTime autoTime = signature.getMethod().getAnnotation(AutoTime.class);
        OperationType value = autoTime.value();

        Object[] args = joinPoint.getArgs();
        if (args == null || args.length == 0) {
            return;
        }

        Object arg = args[0];
        LocalDateTime now = LocalDateTime.now();
        if (value == OperationType.Create) {
            // 反射获取属性并赋值
            try {
                Method createMethod = arg.getClass().getDeclaredMethod(AutoTimeConstants.SET_CREATE_TIME, LocalDateTime.class);
                Method updateMethod = arg.getClass().getDeclaredMethod(AutoTimeConstants.SET_UPDATE_TIME, LocalDateTime.class);

                createMethod.invoke(arg, now);
                updateMethod.invoke(arg, now);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else if (value == OperationType.Update) {
            try {
                Method updateMethod = arg.getClass().getDeclaredMethod(AutoTimeConstants.SET_UPDATE_TIME, LocalDateTime.class);
                updateMethod.invoke(arg, now);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
