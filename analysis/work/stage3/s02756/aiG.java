package net.badlion.a;
import mc.*;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.FIELD})
public @interface aiG {
   aiG.a aDQ() default aiG.a.MEDIUM;

   boolean aDR() default false;

   public static enum a {
      HIGH,
      MEDIUM,
      LOW;

      public static aiG.a[] VALUES = values();
   }
}
