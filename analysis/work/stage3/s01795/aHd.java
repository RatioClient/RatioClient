package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aHd {
   private final net.badlion.clientcommon.util.az czU = new net.badlion.clientcommon.util.az(false);
   private final MutableBoolean czV = new MutableBoolean(false);
   private aCU czW;
   private aCU czX;
   private String czY;

   public void refresh() {
      net.badlion.clientcommon.type.cosmetics.response.a var1 = db.getInstance().eY().bsc();
      if (var1 != null) {
         var1.i(aNH.INSIDER_NAMETAG_MESSAGE).stream().findFirst().ifPresent(var1x -> this.czX = var1x);
         var1.i(aNH.INSIDER_NAMETAG_BORDER).stream().findFirst().ifPresent(var1x -> this.czW = var1x);
      }

      if (this.czX == null) {
         this.czX = new aCU(2, aNH.INSIDER_NAMETAG_MESSAGE, new JsonObject());
      }

      if (this.czW == null) {
         this.czW = new aCU(1, aNH.INSIDER_NAMETAG_BORDER, new JsonObject());
      }

      this.czU.setValue(this.czX.isActive());
      this.czV.setValue(this.czW.isActive());
      JsonObject var2 = this.czX.brw();
      JsonElement var3;
      if (var2 != null && (var3 = var2.get("message")) != null) {
         this.czY = var3.getAsString().replace('§', '&');
      }
   }

   public String bxT() {
      return this.czY == null ? "" : this.czY;
   }

   public void a(String var1, net.badlion.clientcommon.util.ac<net.badlion.clientcommon.type.cosmetics.response.f> var2) {
      String var3 = this.bxT();
      if (this.czX.brw() == null) {
         this.czX.p(new JsonObject());
      }

      this.czX.setMessage(var1);
      db.getInstance().eY().c(this.czX, var4 -> {
         if (!var4.isSuccess()) {
            if (this.czX.brw() == null) {
               this.czX.p(new JsonObject());
            }

            this.czX.setMessage(var3);
         } else {
            this.czY = var1;
         }

         if (var2 != null) {
            var2.accept(var4);
         }
      });
   }

   public void bxU() {
      if (this.czU.booleanValue()) {
         db.getInstance().eY().O(this.czX);
      } else {
         db.getInstance().eY().N(this.czX);
      }
   }

   public void bxV() {
      if (this.czV.booleanValue()) {
         db.getInstance().eY().O(this.czW);
      } else {
         db.getInstance().eY().N(this.czW);
      }
   }

   public MutableBoolean bxW() {
      return this.czV;
   }

   public MutableBoolean bxX() {
      return this.czU;
   }

   public aCU bxY() {
      return this.czW;
   }
}
