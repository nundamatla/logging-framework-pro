package com.fis.logging.filter;
import jakarta.servlet.*;import jakarta.servlet.http.*;
import org.slf4j.MDC;import java.io.IOException;import java.util.UUID;

public class TraceIdFilter implements Filter {
 public void doFilter(ServletRequest req,ServletResponse res,FilterChain chain)
 throws IOException,ServletException{
  HttpServletRequest r=(HttpServletRequest)req;
  HttpServletResponse s=(HttpServletResponse)res;
  String t=r.getHeader("api-trace-id");
  if(t==null) t=UUID.randomUUID().toString();
  MDC.put("traceId",t); s.setHeader("api-trace-id",t);
  try{chain.doFilter(req,res);}finally{MDC.clear();}
 }
}