package com.accenture.liq.nacha.old_classes;

import java.lang.annotation.Documented;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Documented
@Inherited
@Retention(RetentionPolicy.RUNTIME)
public @interface FixedWidth {

    int offset() default 0;

    int width() default 0;

    boolean numeric() default false;

    boolean date() default false;

    TrimType trimType() default TrimType.NONE;

    Justify justify() default Justify.NONE;

    char charToPadWith() default LoanIqConstants.SPACE;

}
