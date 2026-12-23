package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class aqn extends aqh {
   private Map<String, List<aqo>> bOl = new HashMap<>();
   private Map<String, List<aqo>> bOm = new HashMap<>();
   private boolean bOn = false;
   private int hn = 0;
   private int ho = 0;

   public aqn(aqg var1) {
      super(var1);
   }

   @Override
   public void start() {
      this.bOl = this.bOm;
      this.bOm = new HashMap<>();
      if (!this.bOl.isEmpty()) {
         this.aWm().aWA();
      }
   }

   public void bx(int var1, int var2) {
      this.hn = var1;
      this.ho = var2;
   }

   public void c(String var1, int var2, int var3, int var4) {
      if (var4 <= 1) {
         this.bOn = true;
      }
   }

   public void d(String var1, int var2, int var3, int var4) {
      if (var4 <= 1) {
         if (this.bOn) {
            this.bOn = false;
            if (!this.bOm.containsKey(var1)) {
               this.bOm.put(var1, new ArrayList<>());
            }

            this.bOm.get(var1).add(new aqo(var2, var3, var4));
            this.aWo().ga(true);
         }
      }
   }

   public aqo B(int var1, int var2, int var3, int var4) {
      if (!this.aWd().bNU) {
         return null;
      } else if (!this.bOl.containsKey(this.aWh())) {
         return null;
      } else {
         Iterator var5 = this.bOl.get(this.aWh()).iterator();

         while (var5.hasNext()) {
            aqo var6 = (aqo)var5.next();
            if (var6.E(var1, var2, var3, var4) && this.aWj().by(var6.x, var6.y)) {
               var5.remove();
               return var6;
            }
         }

         return null;
      }
   }

   public boolean D(int var1, int var2, int var3, int var4) {
      return this.hn >= var1 && this.hn <= var1 + var3 && this.ho >= var2 && this.ho <= var2 + var4 && this.aWj().by(this.hn, this.ho);
   }

   public boolean mT() {
      return db.minecraft.cG(0) || db.minecraft.cG(1);
   }

   public int kY() {
      return this.hn;
   }

   public int kZ() {
      return this.ho;
   }
}
