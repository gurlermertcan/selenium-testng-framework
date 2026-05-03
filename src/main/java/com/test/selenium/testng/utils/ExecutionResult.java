package com.test.selenium.testng.utils;

import com.google.common.base.Optional;

public class ExecutionResult<T> {

	private final boolean success;
	private final T data;
	private final Throwable error;

	private ExecutionResult(boolean success, T data, Throwable error) {
		this.success = success;
		this.data = data;
		this.error = error;
	}

	public static <T> ExecutionResult<T> success() {
		return new ExecutionResult<>(true, null, null);
	}

	public static <T> ExecutionResult<T> success(T data) {
		return new ExecutionResult<>(true, data, null);
	}

	public static <T> ExecutionResult<T> failure(Throwable error) {
		return new ExecutionResult<>(false, null, error);
	}
	
	public static <T> ExecutionResult<T> failure(T data, Throwable error) {
		return new ExecutionResult<>(false, data, error);
	}

	public boolean isSuccess() {
		return success;
	}

	public Optional<T> getData() {
		return Optional.fromNullable(data);
	}

	public Throwable getError() {
		return error;
	}
}