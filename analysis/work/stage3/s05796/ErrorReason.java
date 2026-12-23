package net.hypixel.modapi.error;
import mc.*;

public interface ErrorReason {
   int getId();

   static ErrorReason getById(int var0) {
      BuiltinErrorReason var1 = BuiltinErrorReason.getById(var0);
      return (ErrorReason)(var1 != null ? var1 : new UnknownErrorReason(var0));
   }
}
