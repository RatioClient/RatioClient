package net.badlion.clientcommon.cef;
import mc.*;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import net.badlion.a.aBO;
import net.badlion.a.aBP;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
@aBP
@aBO
public @interface JSCallback {
   m value();
}
