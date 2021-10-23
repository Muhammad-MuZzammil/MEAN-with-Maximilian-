package com.corrtec.core.exception;

//import static org.springframework.http.HttpStatus.NOT_FOUND;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

import java.util.Date;
import java.util.Locale;

import org.hibernate.StaleObjectStateException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.core.env.Environment;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.corrtec.core.ResourceEnums;
import com.corrtec.corrrisk.daa.common.ActorLimitsNotDefinedException;

import lombok.extern.slf4j.Slf4j;

@Order(Ordered.HIGHEST_PRECEDENCE)
@ControllerAdvice(basePackages = "com.corrtec")
@Slf4j
public class RestExceptionHandler extends ResponseEntityExceptionHandler {
	private static final Logger logger = LoggerFactory.getLogger(RestExceptionHandler.class);

	@Autowired
	private Environment env;

	private static final Logger appExceptionLogger = LoggerFactory.getLogger("corrteccore");
	private final MessageSource messageSource;
	private final LocaleResolver defaultlocale;

	@Autowired
	public RestExceptionHandler(MessageSource messageSource, LocaleResolver defaultLocale) {
		this.messageSource = messageSource;
		this.defaultlocale = defaultLocale;
	}

	@ExceptionHandler(CorrCustomException.class)
	public ResponseEntity<Object> handleCorrCustomException(CorrCustomException ex, Locale locale) {
		// String errorMessage = messageSource.getMessage(ex.getCode(), ex.getArgs(),
		// locale);
		// String errorMessageNotDefined =
		// messageSource.getMessage("gen.buss.UnhandledException", null, locale);
		System.out.println("CorrCustomException: error code: " + ex.getCode());
		String errorMessageNotDefined = "Business error occurred, but not defined in resource file.";
		String errorMessage = messageSource.getMessage(ex.getCode(), ex.getArgs(), errorMessageNotDefined, locale);

		// ToDo: We need to look at appropriate Markers to be used while logging custom
		// exceptions
		appExceptionLogger.error(errorMessage);

		// Todo - need to review for proper HttpStatus code.
		// Mapping of exception code with HttpStatus code would be done later.
		
		if(ex.getErrorCode() != null) {
			ApiError error = new ApiError(HttpStatus.INTERNAL_SERVER_ERROR, errorMessage, ex.getUnderlyingExceptionIfAny());
			error.addSubError(new ApiSubError(ex.getErrorCode()));
			return buildResponseEntity(error);
		}
		
		return buildResponseEntity(
				new ApiError(HttpStatus.INTERNAL_SERVER_ERROR, errorMessage, ex.getUnderlyingExceptionIfAny()));
	}

	@ExceptionHandler(ActorLimitsNotDefinedException.class)
	public ResponseEntity<Object> handleCorrCustomException(ActorLimitsNotDefinedException ex, Locale locale) {

		String errorMessage = "";
		String errorMessageNotDefined = "Business error occurred, but not defined in resource file.";
		for (ActorLimitsNotDefinedException row : ex.getInnerExceptions()) {
			errorMessage += messageSource.getMessage("daa.limitsNotDefinedForLimitType",
					new String[] { row.getLimitTypeName(), row.getActorTypeName(), row.getActorCode() },
					errorMessageNotDefined, locale) + "\r\n";
		}
		appExceptionLogger.error(errorMessage);
		return buildResponseEntity(new ApiError(HttpStatus.INTERNAL_SERVER_ERROR, errorMessage));
	}

	// ExpiredJwtException
	/**
	 * Handle io.jsonwebtoken.ExpiredJwtException
	 * 
	 * @param ex An exception object of the type io.jsonwebtoken.ExpiredJwtException
	 * @return A response entity object with exception details.
	 * @see io.jsonwebtoken.ExpiredJwtException
	 */
	@ExceptionHandler(io.jsonwebtoken.ExpiredJwtException.class)
	protected ResponseEntity<Object> handleExpiredJwtException(io.jsonwebtoken.ExpiredJwtException ex) {
		appExceptionLogger.error(ex.getMessage());
		getUnhandledExceptionMessage(ex);
		return buildResponseEntity(new ApiError(HttpStatus.UNAUTHORIZED, ex));
	}

	/**
	 * Handle MissingServletRequestParameterException. Triggered when a 'required'
	 * request parameter is missing.
	 *
	 * @param ex      MissingServletRequestParameterException
	 * @param headers HttpHeaders
	 * @param status  HttpStatus
	 * @param request WebRequest
	 * @return the ApiError object
	 */

	@Override
	protected ResponseEntity<Object> handleMissingServletRequestParameter(MissingServletRequestParameterException ex,
			HttpHeaders headers, HttpStatus status, WebRequest request) {
		String error = ex.getParameterName() + " parameter is missing";

		appExceptionLogger.error(error);
		getUnhandledExceptionMessage(ex);
		return buildResponseEntity(new ApiError(BAD_REQUEST, error, ex));
	}

	/**
	 * Handle HttpMediaTypeNotSupportedException. This one triggers when JSON is
	 * invalid as well.
	 *
	 * @param ex      HttpMediaTypeNotSupportedException
	 * @param headers HttpHeaders
	 * @param status  HttpStatus
	 * @param request WebRequest
	 * @return the ApiError object
	 */
	@Override
	protected ResponseEntity<Object> handleHttpMediaTypeNotSupported(HttpMediaTypeNotSupportedException ex,
			HttpHeaders headers, HttpStatus status, WebRequest request) {
		StringBuilder builder = new StringBuilder();
		builder.append(ex.getContentType());
		builder.append(" media type is not supported. Supported media types are ");
		ex.getSupportedMediaTypes().forEach(t -> builder.append(t).append(", "));

		appExceptionLogger.error(builder.substring(0, builder.length() - 2));
		getUnhandledExceptionMessage(ex);
		return buildResponseEntity(
				new ApiError(HttpStatus.UNSUPPORTED_MEDIA_TYPE, builder.substring(0, builder.length() - 2), ex));
	}

	/**
	 * Handle MethodArgumentNotValidException. Triggered when an object fails @Valid
	 * validation.
	 *
	 * @param ex      the MethodArgumentNotValidException that is thrown when @Valid
	 *                validation fails
	 * @param headers HttpHeaders
	 * @param status  HttpStatus
	 * @param request WebRequest
	 * @return the ApiError object
	 */
	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
			HttpHeaders headers, HttpStatus status, WebRequest request) {
		ApiError apiError = new ApiError(BAD_REQUEST);
//		apiError.setMessage("Validation error");
		apiError.addValidationErrors(ex.getBindingResult().getFieldErrors());
		apiError.addValidationError(ex.getBindingResult().getGlobalErrors());
		getUnhandledExceptionMessage(ex);
		return buildResponseEntity(apiError);
	}

	/**
	 * Handles javax.validation.ConstraintViolationException. Thrown when @Validated
	 * fails.
	 * 
	 * @param ex the ConstraintViolationException
	 * @return the ApiError object
	 */
	@ExceptionHandler(javax.validation.ConstraintViolationException.class)
	protected ResponseEntity<Object> handleConstraintViolation(javax.validation.ConstraintViolationException ex) {
		ApiError apiError = new ApiError(BAD_REQUEST);
//		apiError.setMessage("Validation error");
		apiError.addValidationErrors(ex.getConstraintViolations());
		getUnhandledExceptionMessage(ex);
		return buildResponseEntity(apiError);
	}

	/**
	 * Handles the following two exceptions for concurrency violations.
	 * org.hibernate.StaleObjectStateException and
	 * org.springframework.orm.ObjectOptimisticLockingFailureException. These
	 * exceptions are thrown when a record to be persisted (updated) has been
	 * updated / changed by another user (Another user has modified... exception)
	 * 
	 * @author Asad Sheikh
	 * @param ex The exception object
	 * @return ApiError object
	 */
	@ExceptionHandler({ StaleObjectStateException.class, ObjectOptimisticLockingFailureException.class })
	protected ResponseEntity<Object> handleConcurrencyException(RuntimeException ex) {

		// TODO: Current Locale.ENGLISH has been used (as default).
		// It needs to be changed to User's locale (based on the WebRequest object)
		String errorMessage = messageSource.getMessage("generic.ConcurrencyException", null, Locale.ENGLISH);

		getUnhandledExceptionMessage(errorMessage, ex);
		return buildResponseEntity(new ApiError(HttpStatus.CONFLICT, errorMessage));

	}

	/**
	 * Handles the org.springframework.security.access.AccessDeniedException which
	 * is thrown, when Method Level Security fails (i.e. Authorization Failures)
	 * 
	 * @author Asad Sheikh
	 * @param ex      The exception object.
	 * @param request Web request (HTTP Request) object.
	 * @return
	 */
	@ExceptionHandler({ AccessDeniedException.class })
	public ResponseEntity<Object> handleAccessDeniedException(Exception ex, WebRequest request) {

		// TODO: Current Locale.ENGLISH has been used (as default).
		// It needs to be changed to User's locale (based on the WebRequest object)
		String errorMessage = messageSource.getMessage("genric.AuthorizeFailure", null, Locale.ENGLISH);

		getUnhandledExceptionMessage(errorMessage, ex);
		return buildResponseEntity(new ApiError(HttpStatus.FORBIDDEN, errorMessage));
	}

	/**
	 * Handles EntityNotFoundException. Created to encapsulate errors with more
	 * detail than javax.persistence.EntityNotFoundException.
	 *
	 * @param ex the EntityNotFoundException
	 * @return The ApiError object
	 */

	@ExceptionHandler(com.corrtec.core.exception.EntityNotFoundException.class)
	protected ResponseEntity<Object> handleEntityNotFound(com.corrtec.core.exception.EntityNotFoundException ex) {
		ApiError apiError = new ApiError(NOT_FOUND);
//		apiError.setMessage(ex.getMessage());

		getUnhandledExceptionMessage(ex);
		return buildResponseEntity(apiError);
	}

	/**
	 * Handle HttpMessageNotReadableException. Happens when request JSON is
	 * malformed.
	 *
	 * @param ex      HttpMessageNotReadableException
	 * @param headers HttpHeaders
	 * @param status  HttpStatus
	 * @param request WebRequest
	 * @return the ApiError object
	 */
	@Override
	protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException ex,
			HttpHeaders headers, HttpStatus status, WebRequest request) {
		ServletWebRequest servletWebRequest = (ServletWebRequest) request;
//		log.info("{} to {}", servletWebRequest.getHttpMethod(), servletWebRequest.getRequest().getServletPath());
		String error = "Malformed JSON request";

		appExceptionLogger.error(error);

		getUnhandledExceptionMessage(ex);
		return buildResponseEntity(new ApiError(HttpStatus.BAD_REQUEST, error, ex));
	}

	/**
	 * Handle HttpMessageNotWritableException.
	 *
	 * @param ex      HttpMessageNotWritableException
	 * @param headers HttpHeaders
	 * @param status  HttpStatus
	 * @param request WebRequest
	 * @return the ApiError object
	 */
	@Override
	protected ResponseEntity<Object> handleHttpMessageNotWritable(HttpMessageNotWritableException ex,
			HttpHeaders headers, HttpStatus status, WebRequest request) {
		String error = "Error writing JSON output";

		appExceptionLogger.error(error);

		getUnhandledExceptionMessage(ex);
		return buildResponseEntity(new ApiError(HttpStatus.INTERNAL_SERVER_ERROR, error, ex));
	}

	/**
	 * Handle javax.persistence.EntityNotFoundException
	 */
	@ExceptionHandler(javax.persistence.EntityNotFoundException.class)
	protected ResponseEntity<Object> handleEntityNotFound(javax.persistence.EntityNotFoundException ex) {

		appExceptionLogger.error(ex.getMessage());
		getUnhandledExceptionMessage(ex);
		return buildResponseEntity(new ApiError(HttpStatus.NOT_FOUND, ex));
	}

	/**
	 * Handle DataIntegrityViolationException, inspects the cause for different DB
	 * causes.
	 * 
	 * @param request A WebRequest object
	 * @param ex      the DataIntegrityViolationException
	 * @return the ApiError object
	 */
	@ExceptionHandler(DataIntegrityViolationException.class)
	protected ResponseEntity<Object> handleDataIntegrityViolation(DataIntegrityViolationException ex,
			WebRequest request) {
		if (ex.getCause() instanceof org.hibernate.exception.ConstraintViolationException) {
			String constraintName = ((org.hibernate.exception.ConstraintViolationException) ex.getCause())
					.getConstraintName();
			String errorMessage = messageSource.getMessage(constraintName, null, request.getLocale());
//			String errorMessage = messageSource.getMessage("CRSETUPADMIN.MSG_UN", null, request.getLocale());			
			if (errorMessage == null) {
				return buildResponseEntity(new ApiError(HttpStatus.CONFLICT, "Database error", ex.getCause()));
			} else {
				getUnhandledExceptionMessage(errorMessage, ex);
				return buildResponseEntity(new ApiError(HttpStatus.INTERNAL_SERVER_ERROR, errorMessage));
			}
			
		}

		appExceptionLogger.error("Database error: Cause: " + ex.getCause() + ": Message" + ex.getMessage());
		getUnhandledExceptionMessage(ex);
		return buildResponseEntity(new ApiError(HttpStatus.INTERNAL_SERVER_ERROR, ex));
	}

	/**
	 * Handle Exception, handle generic Exception.class
	 *
	 * @param ex      the Exception
	 * @param request A web Request object
	 * @return the ApiError object
	 */
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	protected ResponseEntity<Object> handleMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException ex,
			WebRequest request) {
		ApiError apiError = new ApiError(BAD_REQUEST);
//		apiError.setMessage(String.format("The parameter '%s' of value '%s' could not be converted to type '%s'",
//				ex.getName(), ex.getValue(), ex.getRequiredType().getSimpleName()));
//		apiError.setDebugMessage(ex.getMessage());
		getUnhandledExceptionMessage(ex);
		return buildResponseEntity(apiError);
	}

	private ResponseEntity<Object> buildResponseEntity(ApiError apiError) {
		// return new ResponseEntity<>(apiError, null);
		return new ResponseEntity<>(apiError, apiError.getStatus());
	}

	@ExceptionHandler({ Exception.class })
	public ResponseEntity<Object> handleAll(Exception ex, Locale locale) {
		String errorMessage = messageSource.getMessage(ResourceEnums.GeneralEnums.UnhandledException.toString(), null,
				locale);
		String isShowTechnicalErrorMessage = env.getProperty("exception.isShowTechnicalErrorMessage");
		ApiError apiError;
		getUnhandledExceptionMessage(errorMessage, ex);
		if(isShowTechnicalErrorMessage.equals("true"))
		{
			 apiError = new ApiError(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage() + "", ex);
		}
		else
		{
			 apiError = new ApiError(HttpStatus.INTERNAL_SERVER_ERROR, errorMessage, ex);

		}
		
		// return new ResponseEntity<Object>(apiError, new HttpHeaders(), null);		
		return new ResponseEntity<Object>(apiError, new HttpHeaders(), apiError.getStatus());

	}
	
	void getUnhandledExceptionMessage(String errorMessage, Exception ex)
	{
			System.out.println("1=================================");
			logger.info("ExceptionMessage: " + errorMessage);
			logger.info("Date:  " + new java.util.Date() + " " + "ExceptionError: " + ex);
			logger.info("Date:  " + new java.util.Date() + " " + "ExceptionStacktrace: " + ex.getStackTrace(), ex);
			System.out.println("2=================================");
			appExceptionLogger.error("ExceptionMessage: " + errorMessage);
			appExceptionLogger.error("Date:  " + new java.util.Date() + " " + "ExceptionError: " + ex);
			appExceptionLogger.error("Date:  " + new java.util.Date() + " " + "ExceptionStacktrace: " + ex.getStackTrace(), ex);
			System.out.println("3=================================");		
	}	
	void getUnhandledExceptionMessage(Exception ex)
	{
			System.out.println("1=================================");
			logger.info("Date:  " + new java.util.Date() + " " + "ExceptionError: " + ex);
			logger.info("Date:  " + new java.util.Date() + " " + "ExceptionStacktrace: " + ex.getStackTrace(), ex);
			System.out.println("2=================================");
			appExceptionLogger.error("Date:  " + new java.util.Date() + " " + "ExceptionError: " + ex);
			appExceptionLogger.error("Date:  " + new java.util.Date() + " " + "ExceptionStacktrace: " + ex.getStackTrace(), ex);
			System.out.println("3=================================");		
	}
}
