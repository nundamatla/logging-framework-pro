package com.fis.logging.config;

import com.fis.logging.core.LoggingService;
import com.fis.logging.core.LoggingServiceImpl;
import com.fis.logging.filter.TraceIdFilter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.web.servlet.FilterRegistrationBean;

/**
 * Auto-configuration class for the centralized logging framework.
 *
 * <p>
 * This configuration enables:
 * <ul>
 *     <li>Registration of {@link LoggingService} as a Spring Bean</li>
 *     <li>Automatic injection of logging capabilities across the application</li>
 *     <li>Registration of {@link TraceIdFilter} to ensure traceId propagation</li>
 * </ul>
 *
 * <p>
 * The TraceIdFilter ensures that every incoming request is assigned a unique
 * correlation identifier (traceId), which is stored in MDC and included in all logs.
 *
 * <p>
 * This configuration is designed to be reusable across multiple applications
 * by simply adding the logging framework as a dependency.
 */
@Configuration
public class LoggingAutoConfiguration {

 /**
  * Creates and registers the {@link LoggingService} bean.
  *
  * <p>
  * This service acts as a centralized abstraction over the underlying
  * logging framework (Log4j2 via SLF4J), enabling consistent logging
  * across the application.
  *
  * @return instance of {@link LoggingService}
  */
 @Bean
 public LoggingService loggingService() {
  return new LoggingServiceImpl();
 }

 /**
  * Registers the {@link TraceIdFilter} as a servlet filter.
  *
  * <p>
  * This filter:
  * <ul>
  *     <li>Extracts traceId from incoming request headers (if present)</li>
  *     <li>Generates a new traceId if not provided</li>
  *     <li>Stores traceId in MDC for log correlation</li>
  *     <li>Propagates traceId in response headers</li>
  * </ul>
  *
  * <p>
  * The filter is applied to all incoming requests ("/*") and is executed
  * early in the filter chain to ensure traceId is available throughout
  * the request lifecycle.
  *
  * @return configured {@link FilterRegistrationBean} for {@link TraceIdFilter}
  */
 @Bean
 public FilterRegistrationBean<TraceIdFilter> traceIdFilter() {

  FilterRegistrationBean<TraceIdFilter> registration = new FilterRegistrationBean<>();

  registration.setFilter(new TraceIdFilter());
  registration.addUrlPatterns("/*");
  registration.setOrder(1); // Ensures filter executes early

  return registration;
 }
}