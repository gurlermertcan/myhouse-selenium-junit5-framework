package com.mert.selenium.junit5.data;

import java.util.stream.Stream;

import org.junit.jupiter.params.provider.Arguments;
import org.openqa.selenium.Dimension;

public final class Viewports {

    public static final Dimension MOBILE = new Dimension(390, 844);
    public static final Dimension TABLET = new Dimension(768, 1024);
    public static final Dimension LAPTOP = new Dimension(1366, 768);
    public static final Dimension DESKTOP = new Dimension(1920, 1080);

    public static Stream<Arguments> all() {
        return Stream.of(
            Arguments.of(MOBILE),
            Arguments.of(TABLET),
            Arguments.of(LAPTOP),
            Arguments.of(DESKTOP)
        );
    }

    private Viewports() {}
}
