package com.fis.logging.config;
import com.fis.logging.core.*;
import com.fis.logging.filter.TraceIdFilter;
import org.springframework.context.annotation.*;

@Configuration
public class LoggingAutoConfiguration {
 @Bean public LoggingService loggingService(){return new LoggingServiceImpl();}
 @Bean public TraceIdFilter traceIdFilter(){return new TraceIdFilter();}
}