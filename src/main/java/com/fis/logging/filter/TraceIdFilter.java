package com.fis.logging.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.slf4j.MDC;

import java.io.IOException;
import java.util.UUID;

/**
 * Servlet filter responsible for managing request trace identifiers (traceId).
 *
 * <p>
 * This filter ensures that every incoming HTTP request has a unique traceId
 * for end-to-end request tracing and log correlation.
 * </p>
 *
 * <p>
 * Behavior:
 * <ul>
 *     <li>Reads traceId from request header <b>"api-trace-id"</b></li>
 *     <li>If not present, generates a new UUID-based traceId</li>
 *     <li>Stores traceId in MDC (Mapped Diagnostic Context)</li>
 *     <li>Adds traceId to the response header for propagation</li>
 *     <li>Ensures cleanup of MDC after request completion</li>
 * </ul>
 * </p>
 *
 * <p>
 * This enables consistent tracing across logs and downstream services,
 * supporting observability and debugging in distributed systems.
 * </p>
 */
public class TraceIdFilter implements Filter {

 /**
  * Intercepts incoming HTTP requests to manage traceId lifecycle.
  *
  * <p>
  * Steps:
  * <ol>
  *     <li>Extract traceId from request header</li>
  *     <li>Generate new traceId if not available</li>
  *     <li>Store traceId in MDC for logging</li>
  *     <li>Attach traceId to response header</li>
  *     <li>Proceed with filter chain</li>
  *     <li>Clear MDC after request completion</li>
  * </ol>
  * </p>
  *
  * @param req   incoming {@link ServletRequest}
  * @param res   outgoing {@link ServletResponse}
  * @param chain filter chain to pass control to next filter
  * @throws IOException      if input/output error occurs
  * @throws ServletException if request processing fails
  */
 @Override
 public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
         throws IOException, ServletException {

  HttpServletRequest r = (HttpServletRequest) req;
  HttpServletResponse s = (HttpServletResponse) res;

  // Extract traceId from request header
  String traceId = r.getHeader("api-trace-id");

  // Generate new traceId if not present
  if (traceId == null) {
   traceId = UUID.randomUUID().toString();
  }

  // Store traceId in MDC for log correlation
  MDC.put("traceId", traceId);

  // Propagate traceId to response header
  s.setHeader("api-trace-id", traceId);

  try {
   // Continue filter chain
   chain.doFilter(req, res);
  } finally {
   // Clear MDC to avoid leakage across requests
   MDC.clear();
  }
 }
}