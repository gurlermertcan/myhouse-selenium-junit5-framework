package com.mert.selenium.junit5.naming;

import java.lang.reflect.Method;

import org.junit.jupiter.api.DisplayNameGenerator;

public class TestDisplayNameGenerator implements DisplayNameGenerator {

    @Override
    public String generateDisplayNameForClass(Class<?> testClass) {
        return testClass.getSimpleName();
    }

    @Override
    public String generateDisplayNameForNestedClass(Class<?> nestedClass) {
        return nestedClass.getSimpleName();
    }

	@Override
	public String generateDisplayNameForMethod(Class<?> testClass, Method testMethod) {
		return null;
	}
}