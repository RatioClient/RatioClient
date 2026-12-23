package net.badlion.clientcommon.cef;
import mc.*;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import net.badlion.a.aBO;
import net.badlion.a.aBP;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
@aBP
@aBO
public @interface Param {
   String value();

   boolean nullable() default false;
}
