package com.accenture.liq.beans.data.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

import com.accenture.liq.beans.data.requirements.FieldType;

@Documented
@Inherited
@Retention(RetentionPolicy.RUNTIME)
public @interface FieldFormat {

    FieldType fieldType();// default FieldType.CHARACTER;

    double width() default 8;

    boolean setDefault() default false;

}
