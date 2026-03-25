package com.fis.logging.util;
public class MaskingUtil {
 public static String mask(String s){
  if(s==null)return null;
  return s.replaceAll("(?i)password=[^&\\s]+","password=****")
          .replaceAll("(?i)token=[^&\\s]+","token=****");
 }
}