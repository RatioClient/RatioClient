package net.badlion.a;
import mc.*;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface aBX {
   String bpW();

   String bpX() default "";
}
