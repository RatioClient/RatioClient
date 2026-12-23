package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

public class Qj extends PY {
   private String text;
   private final Ui<String> aHq;

   public Qj(Qa var1, int var2, int var3, @Nullable String var4, @Nullable Ui<String> var5) {
      super(var1, var2, var3);
      if (var4 == null) {
         var4 = "";
      }

      this.text = var4;
      this.aHq = var5;
   }

   public void dx(String var1) {
      this.text = var1;
      if (this.aHq != null) {
         this.aHq.onChange(var1);
      }
   }

   public String getText() {
      return this.text;
   }
}
