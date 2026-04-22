package com.fis.logging.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * Implementation of LoggingService using SLF4J (Log4j2 backend)
 * with integrated masking support.
 */
public class LoggingServiceImpl implements LoggingService {

 private static final Logger log = LoggerFactory.getLogger(LoggingServiceImpl.class);

 // 🔥 New Masking Engine
 private final LogMasker logMasker = new LogMasker();

 // ---------------------------
 // STRING MASKING (existing)
 // ---------------------------
 private String mask(String message) {
  return logMasker.mask(message);
 }

 // ---------------------------
 // MAP MASKING (new feature)
 // ---------------------------
 private String mask(Map<String, String> data) {
  return logMasker.mask(data).toString();
 }

 @Override
 public void trace(String message) {
  log.trace(mask(message));
 }

 @Override
 public void debug(String message) {
  log.debug(mask(message));
 }

 @Override
 public void info(String message) {
  log.info(mask(message));
 }

 @Override
 public void warn(String message) {
  log.warn(mask(message));
 }

 @Override
 public void error(String message, Throwable t) {
  log.error(mask(message), t);
 }

 @Override
 public void fatal(String message, Throwable t) {
  log.error("[FATAL] " + mask(message), t);
 }

 // ---------------------------
 // 🔥 NEW METHOD (IMPORTANT)
 // ---------------------------
 public void info(String message, Map<String, String> data) {
  log.info("{} {}", mask(message), mask(data));
 }
}