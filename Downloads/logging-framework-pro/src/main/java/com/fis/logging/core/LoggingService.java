package com.fis.logging.core;
public interface LoggingService {
 void debug(String m);
 void info(String m);
 void warn(String m);
 void error(String m, Throwable t);
}