package net.badlion.a;
import mc.*;

import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aAv {
   private static final Logger LOGGER = LogManager.getLogger(aAv.class);
   private static final int cqA = 20;
   private final Map<aAv.a, aAu> cqB = new LinkedHashMap<>();
   private final Map<Wa.a, aAw> cqC = new EnumMap<>(Wa.a.class);
   private final Map<Wa.a, aAw> cqD = new EnumMap<>(Wa.a.class);
   private final aAA cqE = new aAA(this);
   private final aBc cqF = new aBc();
   private final aBa cqG = new aBa();

   public aAv() {
      this.a(false, new aAU(), new aAS(), new aAK(), new aAO(), new aAW(), new aAY());
      this.a(true, new aAU(), new aAS(), new aAM(), new aAQ(), new aAW(), new aAY());
   }

   private void a(boolean var1, aAw... var2) {
      for (aAw var6 : var2) {
         if (var1) {
            this.cqD.put(var6.bps(), var6);
         } else {
            this.cqC.put(var6.bps(), var6);
         }
      }
   }

   public void update() {
      this.cqE.update();
      int var1 = 0;

      for (aAu var3 : this.cqB.values()) {
         if (var3.bpl()) {
            var1++;
         }
      }

      if (var1 >= 20) {
         this.bpn();
      }
   }

   public void invalidateAll() {
      this.cqG.bpD();
      this.cqB.clear();
      this.cqE.clear();
      LOGGER.debug("Cleared all skin overlays");
   }

   public void bpn() {
      this.cqG.bpD();
      this.cqE.clear();
      int var1 = this.cqB.size();
      Iterator var2 = this.cqB.values().iterator();

      while (var2.hasNext()) {
         aAu var3 = (aAu)var2.next();
         if (var3.bpk()) {
            var2.remove();
         } else {
            var3.clearIdentifiers();
         }
      }

      int var4 = this.cqB.size();
      LOGGER.debug("Cleared expired skin overlays: {}  -> {}", var1, var4);
   }

   public void JM() {
      abL var1 = db.getInstance().getActiveModProfile().getSkinsMod();
      if (var1.isEnabled() && this.cqG.isSupported()) {
         this.cqG.JM();
      }

      if (db.iV.isPresent()) {
         db.iV.get().Wf();
      }
   }

   public void a(UP var1, boolean var2, boolean var3, int var4, int var5) {
      Pa var6 = db.jA;
      boolean var7 = var6 != null && var6.ei();
      boolean var8 = db.iV.isPresent() && db.iV.get().Wa();
      if (!var7 && !var8) {
         Wa var9 = var1.Zw();
         aAu var10 = this.c(var1.Zu(), var2);
         if (var9 != null && var10 != null && var10.isCompleted()) {
            for (Wa.a var14 : Wa.a.BODY_PARTS) {
               if (abL.b(var14)) {
                  aAw var15 = this.a(var14, var2);
                  if (var15 != null || !var10.c(var14)) {
                     if (var3 && this.cqG.isSupported()) {
                        aAH var16 = var10.d(var14);
                        this.cqG.a(new aBf(var1, var16, var15, var5));
                     } else {
                        this.cqF.a(var1, var10, var15, var4, var5, false);
                     }
                  }
               }
            }
         }
      }
   }

   public void a(UP var1, boolean var2, int var3, int var4, boolean var5) {
      if (db.getInstance().getActiveModProfile().getSkinsMod().isEnabled()) {
         aAu var6 = this.c(var1.Zu(), var2);
         Wa var7 = var1.Zw();
         if (var7 != null && var6 != null && var6.isCompleted()) {
            for (Wa.a var11 : Wa.a.BODY_PARTS) {
               if (abL.b(var11)) {
                  aAw var12 = this.a(var11, var2);
                  if (var6.c(var11) && var7.a(var12.bps()).JV()) {
                     this.cqF.a(var1, var6, var12, var3, var4, false, var5);
                  }
               }
            }
         }
      }
   }

   public void b(boolean var1, int var2, int var3) {
      this.a(Wa.a.PLAYER_RIGHT_ARMWEAR, var1, var2, var3);
   }

   public void c(boolean var1, int var2, int var3) {
      this.a(Wa.a.PLAYER_LEFT_ARMWEAR, var1, var2, var3);
   }

   private void a(Wa.a var1, boolean var2, int var3, int var4) {
      if (abL.b(var1)) {
         UP var5 = db.minecraft.UP();
         Wa var6 = var5.Zw();
         aAu var7 = this.c(var5.Zu(), var2);
         aAw var8 = this.a(var1, var2);
         if (var6 != null && var7 != null && var7.isCompleted() && var7.c(var1) && var6.a(var8.bps()).JV()) {
            this.cqF.a(var5, var7, var8, var3, var4, true);
         }
      }
   }

   private aAu c(WJ var1, boolean var2) {
      if (var1.eE() == -1) {
         LOGGER.debug("Skin overlay texture not loaded: {}", var1.ais());
         return null;
      } else {
         aAv.a var3 = aAv.a.d(var1, var2);
         aAu var4 = this.cqB.get(var3);
         if (var4 == null) {
            try {
               aBo var5 = db.jj.x(var1);
               this.cqB.put(var3, var4 = new aAu());
               this.a(var4, var5, var2);
            } catch (aBp var6) {
               LOGGER.debug("Could not get image access: {}", var6.getMessage());
            } catch (Exception var7) {
               LOGGER.warn("Could not load skin overlay: {}", var7.getMessage());
            }
         } else {
            var4.bpm();
         }

         return var4;
      }
   }

   private void a(aAu var1, aBo var2, boolean var3) {
      aAy var4 = new aAy(var1, var3, var2);
      this.cqE.a(var4);
   }

   public aAw a(Wa.a var1, boolean var2) {
      return var2 ? this.cqD.get(var1) : this.cqC.get(var1);
   }

   private static class a {
      private final WJ aAK;
      private final int aaS;
      private final boolean cqH;

      private a(WJ var1, int var2, boolean var3) {
         this.aAK = var1;
         this.aaS = var2;
         this.cqH = var3;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            aAv.a var2 = (aAv.a)var1;
            return this.aaS == var2.aaS && this.cqH == var2.cqH && Objects.equals(this.aAK, var2.aAK);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.aAK, this.aaS, this.cqH);
      }

      public static aAv.a d(WJ var0, boolean var1) {
         return new aAv.a(var0, var0.eE(), var1);
      }
   }
}
