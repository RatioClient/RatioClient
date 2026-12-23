package net.badlion.clientcommon.util;
import mc.*;

import com.google.common.base.Function;
import net.badlion.a.Xl;
import net.badlion.a.afn;
import net.badlion.a.afo;
import net.badlion.a.db;

public class ao<T> {
   private final Function<T, Xl> cEU;
   private T cEV;
   private Xl cEW;
   private boolean state;
   private int counter;
   private int width = -1;
   private String cEX;
   private String cEY;
   private boolean cEZ;

   public ao(Function<T, Xl> var1) {
      this.cEU = var1;
   }

   public void set(T var1) {
      if (this.cEV != var1) {
         this.cEV = (T)var1;
         this.cEW = null;
      }
   }

   public boolean O(T var1) {
      this.set((T)var1);
      return this.bBi();
   }

   public T bBg() {
      Xl var1 = this.cEW;
      return (T)(var1 == null ? null : var1.ajt());
   }

   public Xl bBh() {
      return this.cEW;
   }

   public boolean bBi() {
      boolean var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().booleanValue();
      if (var1 != this.cEZ) {
         this.width = -1;
         this.cEZ = var1;
      }

      afo var2 = afn.nickManager;
      boolean var3 = var2.isActive();
      boolean var4 = false;
      if (this.state != var3) {
         this.state = var3;
         this.cEW = null;
         this.invalidate();
         var4 = true;
      }

      if (!var3) {
         if (this.cEW == null) {
            this.cEW = (Xl)this.cEU.apply(this.cEV);
            this.invalidate();
            var4 = true;
         }

         return var4;
      } else {
         int var5 = this.counter;
         int var6 = var2.axo();
         if (var5 != var6) {
            this.counter = var6;
            this.cEW = null;
            this.invalidate();
            var4 = true;
         }

         Object var7 = this.cEV;
         if (var7 == null) {
            if (this.cEW != null) {
               this.cEW = null;
               this.invalidate();
               var4 = true;
            }
         } else if (this.cEW == null) {
            this.cEW = var2.apply((Xl)this.cEU.apply(var7));
            this.invalidate();
            var4 = true;
         }

         return var4;
      }
   }

   public String bBj() {
      String var1 = this.cEX;
      if (var1 == null) {
         Xl var2 = this.cEW;
         return this.cEX = var2 == null ? "" : var2.ajp();
      } else {
         return var1;
      }
   }

   public String bBk() {
      String var1 = this.cEY;
      if (var1 == null) {
         Xl var2 = this.cEW;
         return this.cEY = var2 == null ? "" : var2.ajq();
      } else {
         return var1;
      }
   }

   public int getWidth() {
      int var1 = this.width;
      return var1 == -1 ? (this.width = db.minecraft.UO().cq(this.bBk())) : var1;
   }

   private void invalidate() {
      this.cEX = null;
      this.cEY = null;
      this.width = -1;
   }
}
