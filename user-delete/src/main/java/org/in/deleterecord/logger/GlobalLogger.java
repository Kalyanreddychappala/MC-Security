package org.in.deleterecord.logger;




import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class GlobalLogger {
	
	
	private static final Logger LOGGER=LoggerFactory.getLogger(GlobalLogger.class);
	
	@Pointcut("execution(* org.in.deleterecord..*(..))")
	public void pointcut() {
		
	}
	@Around("pointcut()")
	public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
		LOGGER.info("start->>"+joinPoint.getSignature());
		Object obj=joinPoint.proceed();
		LOGGER.info("end->>"+joinPoint.getSignature());
		return obj;
	}
	
	@AfterThrowing(pointcut="pointcut()",throwing="error")
	public void afterThrowing(JoinPoint joinPoint,Exception error) {
		LOGGER.error(error.getMessage(),error);
		
	}
}
