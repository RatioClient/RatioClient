package net.badlion.a;
import mc.*;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.badlion.clientcommon.event.Event;

public class asZ {
   private static final int bYq = 255141457;
   private asQ survival;

   public void c(asQ var1) {
      this.survival = var1;
   }

   public mh bbX() {
      return new asZ.a();
   }

   public void c(eS var1) {
      if (var1.kI() != 2) {
         this.c((Event)var1);
      }
   }

   public void a(eT var1) {
      this.c(var1);
   }

   public void b(fW var1) {
      this.c(var1);
   }

   private void c(Event var1) {
      if (this.survival.a(asV.ANTI_BREAKING_TOOL)) {
         UP var2 = db.minecraft.UP();
         if (var2.Zs() != XV.CREATIVE) {
            Vg var3 = var2.a(UF.MAINHAND);
            if (var3.isEmpty() || !var3.kC().aal()) {
               var3 = var2.a(UF.OFFHAND);
               if (var3.isEmpty()) {
                  return;
               }
            }

            Ve var4 = var3.kC();
            if (var4.aal()) {
               asY var5 = this.e(var4);
               if (var5.isEnabled()) {
                  int var6 = var5.aSk();
                  int var7 = var3.aaH() - var3.aaI();
                  if (!db.getInstance().fr().is1_14AndUp()) {
                     var6--;
                  }

                  if (var7 <= var6) {
                     var1.setCancelled(true);
                     Xl var8 = net.badlion.clientcommon.util.ab.a(LC.b("Your tool has reached minimum durability!"), WY.RED);
                     Uv var9 = db.jd.a(255141457, var8);
                     var9.Wl();
                  }
               }
            }
         }
      }
   }

   private int d(Ve var1) {
      String var2 = bca();
      Map var3 = this.survival.bbC().get(var2);
      if (var3 == null) {
         return 0;
      } else {
         asY var4 = (asY)var3.get(var1.getName());
         return var4 != null && var4.isEnabled() ? var4.aSk() : 0;
      }
   }

   private int f(aeN var1) {
      return this.d(var1.BB().kC());
   }

   private asY e(Ve var1) {
      Map var2 = this.bbY();
      String var3 = var1.getName();
      asY var4 = (asY)var2.get(var3);
      if (var4 == null) {
         var4 = asY.bbW();
         var2.put(var3, var4);
      }

      return var4;
   }

   private asY g(aeN var1) {
      return this.e(var1.BB().kC());
   }

   private Map<String, asY> bbY() {
      String var1 = bca();
      Map var2 = this.survival.bbC();
      Object var3 = (Map)var2.get(var1);
      if (var3 == null) {
         var2.put(var1, var3 = new HashMap());
      }

      return (Map<String, asY>)var3;
   }

   private Collection<aeN> bbZ() {
      ArrayList var1 = Lists.newArrayList(Iterables.transform(Iterables.filter(db.minecraft.UW().aaE(), new atb(this)), new ata(this)));
      Collections.sort(var1, new atc(this));
      return var1;
   }

   private static String bca() {
      Us var0 = db.minecraft;
      String var1 = var0.VK();
      if (var1 != null) {
         return var1;
      } else {
         String var2 = var0.Vy();
         return var2 == null ? "singleplayer" : var2;
      }
   }

   private class a extends mh {
      a() {
         super(asZ.this.bbZ());
      }

      @Override
      protected EN<?> rv() {
         EN var1 = super.rv();
         var1.bT("survival-search-field");
         return var1;
      }

      @Override
      protected zJ a(aeN var1) {
         zJ var2 = super.a(var1);
         var2.bT("survival-stack-rounded");
         var2.BC().bT("survival-item-stack");
         asY var3 = asZ.this.g(var1);
         if (var3.isEnabled()) {
            var2.bT("survival-stack-active");
         }

         var2.a(new atd(this, var3, var2, var1));
         zJ.b var4 = var2.BF();
         var2.a(new atf(this, var4, var3));
         return var2;
      }
   }
}
