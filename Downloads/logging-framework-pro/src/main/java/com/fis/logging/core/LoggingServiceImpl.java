package com.fis.logging.core;
import org.slf4j.*;
public class LoggingServiceImpl implements LoggingService {
 private static final Logger log=LoggerFactory.getLogger("APP_LOGGER");
 public void debug(String m){log.debug(m);}
 public void info(String m){log.info(m);}
 public void warn(String m){log.warn(m);}
 public void error(String m,Throwable t){log.error(m,t);}
}