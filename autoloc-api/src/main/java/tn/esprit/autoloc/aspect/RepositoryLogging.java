package tn.esprit.autoloc.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.logging.Level;
import java.util.logging.Logger;

@Aspect
@Component
public class RepositoryLogging {

    private final Logger logger = Logger.getLogger(getClass().getName());

    @Before("execution(* tn.esprit.autoloc.repository.*.*(..))")
    public void logBeforeRepositoryMethod(JoinPoint joinPoint) {
        if (logger.isLoggable(Level.INFO)) {
            String className = joinPoint.getTarget().getClass().getSimpleName();
            String methodName = joinPoint.getSignature().getName();
            logger.info(String.format("Début de l'exécution de %s.%s()", className, methodName));
        }
    }

    @After("execution(* tn.esprit.autoloc.repository.*.*(..))")
    public void logAfterRepositoryMethod(JoinPoint joinPoint) {
        if (logger.isLoggable(Level.INFO)) {
            String className = joinPoint.getTarget().getClass().getSimpleName();
            String methodName = joinPoint.getSignature().getName();
            logger.info(String.format("Fin de l'exécution de %s.%s()", className, methodName));
        }
    }
}