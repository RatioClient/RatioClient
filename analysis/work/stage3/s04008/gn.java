package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

public class gn {
   private final String category;
   private final String name;
   private final gm rU;
   private final Function<Boolean, Boolean> rV;
   private boolean rW;
   private boolean rX;
   private boolean rY = true;

   public gn(String var1, String var2, gm var3, Function<Boolean, Boolean> var4) {
      this(var1, var2, var3, var4, true, false);
   }

   public gn(String var1, String var2, gm var3, Function<Boolean, Boolean> var4, boolean var5) {
      this(var1, var2, var3, var4, var5, false);
   }

   public gn(String var1, String var2, gm var3, Function<Boolean, Boolean> var4, boolean var5, boolean var6) {
      this.category = var1;
      this.name = var2;
      this.rU = var3;
      this.rV = var4;
      this.rW = var5;
      this.rX = var6;
   }

   public String mq() {
      return this.category;
   }

   public String getName() {
      return this.name;
   }

   public gm mr() {
      return this.rU;
   }

   public Function<Boolean, Boolean> ms() {
      return this.rV;
   }

   public boolean mt() {
      return this.rW;
   }

   public boolean mu() {
      return this.rX;
   }

   public boolean mv() {
      return this.rY;
   }

   public void I(boolean var1) {
      this.rY = var1;
   }
}
