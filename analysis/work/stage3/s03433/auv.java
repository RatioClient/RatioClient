package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.io.File;

public abstract class auv<T extends Enum<?>> {
   private final transient String apiName;
   protected transient String[] chR;
   protected transient String[] chS;
   protected transient auq chT;
   protected transient int acc;
   protected transient JsonObject chU;
   protected transient File chV;
   @aBP
   protected T lastGameMode;
   @aBP
   protected boolean autoGameMode = false;

   public auv(String var1) {
      this.apiName = var1;
      this.chR = this.biq();
      this.chS = this.bir();
   }

   public abstract String[] biq();

   public abstract String[] bir();

   public abstract void a(auD var1, boolean var2, aCN var3);

   public abstract void ahU();

   public abstract void b(YQ var1);

   public abstract void c(YQ var1);

   public abstract void kQ(String var1);

   public abstract String getPrefix();

   public String getSuffix() {
      return "";
   }

   public abstract String a(T var1);

   public abstract boolean hh(int var1);

   public String getApiName() {
      return this.apiName;
   }

   public String[] biB() {
      return this.chR;
   }

   public String[] biC() {
      return this.chS;
   }

   public JsonObject biD() {
      return this.chU;
   }

   public void o(JsonObject var1) {
      this.chU = var1;
   }

   public T biE() {
      return this.lastGameMode;
   }

   public void b(T var1) {
      this.lastGameMode = (T)var1;
   }

   public void gE(boolean var1) {
      this.autoGameMode = var1;
   }

   public boolean biF() {
      return this.autoGameMode;
   }
}
