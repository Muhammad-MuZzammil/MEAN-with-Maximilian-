package com.corrtec.core.exception;

public class ExceptionUtil {

	   public static String parseExceptionContents(
			      final Throwable exception)
			   {
			      
		   		final StackTraceElement[] stackTrace = exception.getStackTrace();
			      int index = 0;
			      String exceptionMsgAll = "" ; 
			      for (StackTraceElement element : stackTrace)
			      {
			         exceptionMsgAll +=
			              "Exception thrown from " + element.getMethodName()
			            + " in class " + element.getClassName() + " [on line number "
			            + element.getLineNumber() + " of file " + element.getFileName() + "]";
			        
			      }
			      return exceptionMsgAll;
			   }
}
