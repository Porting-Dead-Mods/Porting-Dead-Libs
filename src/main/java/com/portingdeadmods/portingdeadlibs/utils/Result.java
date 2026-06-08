package com.portingdeadmods.portingdeadlibs.utils;

import javax.annotation.Nullable;
import java.util.function.Function;

public sealed interface Result<T, E> permits Result.Ok, Result.Err {
	record Ok<T, E>(T value) implements Result<T, E> {}
	record Err<T, E>(E error) implements Result<T, E> {}

	default @Nullable T value() {
		return null;
	}

	default @Nullable E error() {
		return null;
	}

	default <NE> Result<T, NE> mapError(Function<E, NE> mapperFunction) {
		E error = this.error();
		if (error != null) {
			return Result.err(mapperFunction.apply(error));
		}
		return Result.ok(this.value());
	}

	default <NT> Result<NT, E> mapValue(Function<T, NT> mapperFunction) {
		T value = this.value();
		if (value != null) {
			return Result.ok(mapperFunction.apply(value));
		}
		return Result.err(this.error());
	}

	static <T, E> Result.Ok<T, E> ok(T val) {
		return new Ok<>(val);
	}

	static <T, E> Result.Err<T, E> err(E exception) {
		return new Err<>(exception);
	}

	static <T> Result<T, Exception> err(String message) {
		return new Err<>(new Exception(message));
	}
}
