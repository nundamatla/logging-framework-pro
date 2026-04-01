package com.fis.logging.util;

/**
 * Utility class for masking sensitive information in log messages.
 *
 * <p>
 * This utility helps prevent leakage of sensitive data such as passwords,
 * tokens, or secrets in application logs by replacing them with masked values.
 * </p>
 *
 * <p>
 * Currently supports masking for:
 * <ul>
 *     <li>password parameters (e.g., password=****)</li>
 *     <li>token parameters (e.g., token=****)</li>
 * </ul>
 * </p>
 *
 * <p>
 * The masking is case-insensitive and works on common patterns found in
 * query strings or log messages.
 * </p>
 *
 * <p>
 * This utility should be used before logging any user input, request data,
 * or sensitive information to ensure compliance with security standards.
 * </p>
 */
public class MaskingUtil {

 /**
  * Masks sensitive fields such as password and token in the given string.
  *
  * <p>
  * Example:
  * <pre>
  * Input:  "username=admin&password=secret123&token=abc123"
  * Output: "username=admin&password=****&token=****"
  * </pre>
  * </p>
  *
  * <p>
  * If the input string is null, the method returns null.
  * </p>
  *
  * @param input the original string containing potential sensitive data
  * @return masked string with sensitive values replaced, or null if input is null
  */
 public static String mask(String input) {

  if (input == null) {
   return null;
  }

  return input
          .replaceAll("(?i)password=[^&\\s]+", "password=****")
          .replaceAll("(?i)token=[^&\\s]+", "token=****");
 }
}