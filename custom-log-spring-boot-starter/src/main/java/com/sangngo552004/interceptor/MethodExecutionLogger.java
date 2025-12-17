package com.sangngo552004.interceptor;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MethodExecutionLogger implements MethodInterceptor {

    private final Logger logger;

    public MethodExecutionLogger(Class<?> targetClass) {
        this.logger = LoggerFactory.getLogger(targetClass);
    }

    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {
        String className = logger.getName();
        String methodName = invocation.getMethod().getName();

        logger.info(">>> START: {}.{}()", className, methodName);

        try {
            Object result = invocation.proceed();

            logger.info("<<< END: {}.{}() - Result: {}", className, methodName, result != null ? result.getClass().getSimpleName() : "void/null");
            return result;
        }catch(Throwable t) {
            logger.error("!!! EXCEPTION in {}.{}(): {}", className, methodName, t.getMessage());
            throw t;
        }
    }
}
