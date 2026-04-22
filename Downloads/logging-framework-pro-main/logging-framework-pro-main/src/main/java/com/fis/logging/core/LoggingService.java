package com.fis.logging.core;

/**
 * Centralized Logging Service Interface.
 * Supports all standard log levels including TRACE and FATAL.
 */
public interface LoggingService {

 /**
  * Very detailed logs for deep debugging (lowest level).
  */
 void trace(String message);

 /**
  * Debug-level logs for development and troubleshooting.
  */
 void debug(String message);

 /**
  * Informational logs for normal application flow.
  */
 void info(String message);

 /**
  * Warning logs for unexpected but non-breaking issues.
  */
 void warn(String message);

 /**
  * Error logs for failures and exceptions.
  */
 void error(String message, Throwable t);

 /**
  * Fatal logs for critical system failures (highest severity).
  */
 void fatal(String message, Throwable t);
}