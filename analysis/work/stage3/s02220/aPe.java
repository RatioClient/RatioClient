package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.FutureCallback;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class aPe implements FutureCallback<Object> {
   aPe(aPd var1, Runnable var2) {
      this.cUT = var1;
      this.cUS = var2;
   }

   public void onSuccess(@Nullable Object var1) {
      if (this.cUS != null) {
         this.cUS.run();
      }
   }

   public void onFailure(@NotNull Throwable var1) {
   }
}
