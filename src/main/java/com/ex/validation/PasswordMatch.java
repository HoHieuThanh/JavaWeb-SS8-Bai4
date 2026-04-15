package com.ex.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PasswordMatchValidator.class)
@Target({ElementType.TYPE}) // 🔥 CLASS LEVEL
@Retention(RetentionPolicy.RUNTIME)
public @interface PasswordMatch {

    String message() default "Mật khẩu không khớp";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
