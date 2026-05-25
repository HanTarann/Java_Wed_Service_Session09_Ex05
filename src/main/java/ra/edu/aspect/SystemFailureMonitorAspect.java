package ra.edu.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
@Slf4j
public class SystemFailureMonitorAspect {
    @AfterThrowing(pointcut = "execution(* ra.edu.service.OrderService.*(..))", throwing = "e")
    public void monitorSystemFailure(Exception e) {

        try {
            MDC.put(
                    "requestId",
                    UUID.randomUUID().toString()
            );

            log.error(
                    "System failure detected: {}",
                    e.getMessage(),
                    e
            );

        } finally {
            MDC.clear();
        }
    }
}