package com.sangngo552004.processor;

import com.sangngo552004.annotation.CustomLog;
import com.sangngo552004.interceptor.MethodExecutionLogger;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.core.PriorityOrdered;

public class CustomLogBeanPostProcessor implements BeanPostProcessor, PriorityOrdered {

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        if (bean.getClass().isAnnotationPresent(CustomLog.class)) {

            ProxyFactory factory = new ProxyFactory(bean);

            factory.addAdvice(new MethodExecutionLogger(bean.getClass()));

            return factory.getProxy();
        }
        return bean;
    }

    @Override
    public int getOrder() {
        return PriorityOrdered.HIGHEST_PRECEDENCE;
    }
}
