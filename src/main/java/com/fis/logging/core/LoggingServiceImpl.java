package com.fis.logging.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of LoggingService using SLF4J (Log4j2 backend).
 */
public class LoggingServiceImpl implements LoggingService {

 private static final Logger log = LoggerFactory.getLogger(LoggingServiceImpl.class);

 @Override
 public void trace(String message) {
  log.trace(message);
 }

 @Override
 public void debug(String message) {
  log.debug(message);
 }

 @Override
 public void info(String message) {
  log.info(message);
 }

 @Override
 public void warn(String message) {
  log.warn(message);
 }

 @Override
 public void error(String message, Throwable t) {
  log.error(message, t);
 }

 /**
  * NOTE: SLF4J does NOT support FATAL directly.
  * We map FATAL → ERROR level.
  */
 @Override
 public void fatal(String message, Throwable t) {
  log.error("[FATAL] " + message, t);
 }
}