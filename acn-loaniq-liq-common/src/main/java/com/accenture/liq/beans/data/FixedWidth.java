package com.accenture.liq.beans.data.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

import com.accenture.liq.constants.LoanIqConstants;
import com.accenture.liq.enums.Justify;
import com.accenture.liq.enums.TrimType;

//TODO: review this annotation, probably is not used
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
