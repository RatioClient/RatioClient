package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.util.Objects;
import java.util.Map.Entry;
import net.badlion.a.VZ;
import net.badlion.a.Va;
import net.badlion.a.Vk;
import net.badlion.a.WJ;
import net.badlion.a.Wr;
import net.badlion.a.aBS;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fe;
import org.lwjgl.opengl.GL11;

public class r extends aiP {
   public static final WJ blm = db.jd.n("skyblockaddons", "lock.png");
   private int bln = -1;
   private int blo = -1;
   private boolean blp;
   private int blq = -1;
   private int blr = -1;

   public boolean aEZ() {
      return this.blp;
   }

   public void fg(boolean var1) {
      Va var2 = db.minecraft.UP().Zb();
      if (var2 != null && var2.ZT()) {
         this.blp = var1;
      } else {
         this.blp = false;
      }

      if (!this.blp) {
         this.blo = -1;
      }
   }

   public int aFa() {
      return this.blo;
   }

   public int aFb() {
      return this.bln;
   }

   public void fn(int var1) {
      this.bln = var1;
   }

   public void a(Vk var1) {
      Va var2 = db.minecraft.UP().Zb();
      if (this.blo != -1) {
         var1 = var2.cK(this.blo);
      }

      this.blq = var1 != null ? var1.getX() + 8 : -1;
      this.blr = var1 != null ? var1.getY() + 8 : -1;
   }

   public Integer a(int var1, ais var2) {
      return !aFc() ? null : var2.aDB().get(var1);
   }

   public void b(int var1, ais var2) {
      if (var2.aCF() && asw.isOnSkyblock() && aFc()) {
         if (this.a(var1, var2) != null) {
            Vk var3 = db.minecraft.UP().Zb().cK(var1);
            if (var3 == null) {
               return;
            }

            float var4 = var3.getX();
            float var5 = var3.getY();
            float var6 = var4 + 16.0F;
            float var7 = var5 + 16.0F;
            db.iW.aes();
            db.iW.aea();
            db.iW.aen();
            db.iW.adW();
            GL11.glEnable(2848);
            VZ var8 = db.jb;
            var8.p(1.5);
            var8.m(1, false);
            var8.a(var4, var5, 0.0F, var6, var5, 0.0F, 0.0F, 0.5F, 1.0F, 1.0F);
            var8.a(var6, var5, 0.0F, var6, var7, 0.0F, 0.0F, 0.5F, 1.0F, 1.0F);
            var8.a(var6, var7, 0.0F, var4, var7, 0.0F, 0.0F, 0.5F, 1.0F, 1.0F);
            var8.a(var4, var7, 0.0F, var4, var5, 0.0F, 0.0F, 0.5F, 1.0F, 1.0F);
            var8.RH();
            var8.p(1.0);
            GL11.glDisable(2848);
            db.iW.adV();
            db.iW.aem();
            db.iW.adZ();
            db.iW.aet();
         }
      }
   }

   @aiG
   private void a(fe var1) {
      if (aFc()) {
         if (this.bln != -1 && this.blq != -1 && this.blr != -1) {
            Va var2 = db.minecraft.UP().Zb();
            if (aiP.getSkyblockAddons().aCF()) {
               Integer var3 = this.a(this.bln, aiP.getSkyblockAddons());
               boolean var4 = var3 != null;
               boolean var5 = this.blo != -1 && this.blp;
               if (!var4 && !var5) {
                  return;
               }

               Vk var6 = var4 ? var2.cK(this.bln) : null;
               Vk var7 = var4 ? var2.cK(var3 - var2.ZU()) : null;
               if (var4 && var7 != null && var6 != null || var5) {
                  Wr var8 = db.minecraft.US();
                  float var9 = this.blq;
                  float var10 = this.blr;
                  float var11;
                  float var12;
                  if (!var4 || this.blp && this.blo != -1) {
                     int var13 = db.minecraft.kY() * db.minecraft.UJ() / db.minecraft.UH();
                     int var14 = db.minecraft.UK() - db.minecraft.kZ() * db.minecraft.UK() / db.minecraft.UI() - 1;
                     var11 = var13 - var8.getGuiLeft();
                     var12 = var14 - var8.afT();
                  } else {
                     var11 = var7.getX() + 8;
                     var12 = var7.getY() + 8;
                  }

                  db.iW.aes();
                  if (db.getInstance().fr().is1_16()) {
                     db.iW.s(-var8.getGuiLeft(), -var8.afT(), 0.0F);
                  } else if (db.getInstance().fr() != aBS.v1_12) {
                     db.iW.s(var8.getGuiLeft(), var8.afT(), 0.0F);
                  }

                  db.iW.adX();
                  db.iW.aen();
                  GL11.glEnable(2848);
                  VZ var15 = db.jb;
                  var15.p(2.5);
                  var15.m(1, false);
                  if (var4 && this.aEZ()) {
                     var15.a(var9, var10, 0.0F, var11, var12, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F);
                  } else {
                     var15.a(var9, var10, 0.0F, var11, var12, 0.0F, 0.0F, 0.5F, 1.0F, 1.0F);
                  }

                  var15.RH();
                  var15.p(1.0);
                  GL11.glDisable(2848);
                  db.iW.aem();
                  db.iW.adY();
                  db.iW.aet();
               }
            }
         }
      }
   }

   public void a(ais var1) {
      if (asw.isOnSkyblock() && aFc()) {
         if (!var1.aCD() || !var1.aDA().contains(this.bln)) {
            if (this.blo == -1 && this.a(this.bln, var1) != null) {
               this.c(this.bln, var1);
            } else if (this.blo == -1) {
               this.blo = this.bln;
            } else {
               if (this.blo != this.bln) {
                  boolean var2 = this.blo - 36 >= 0;
                  boolean var3 = this.bln - 36 >= 0;
                  int var4 = var2 ? this.bln : this.blo;
                  int var5 = (var2 ? this.blo : this.bln) - 36;
                  if (this.a(var4, var1) == null && (var2 || var3)) {
                     this.a(var4, var5, var1);
                  }
               }

               this.blo = -1;
            }
         }
      }
   }

   private void a(int var1, int var2, ais var3) {
      int var4 = var2 + 36;
      var3.aDB().put(var1, var4);
      var3.aDB().put(var4, var1);
   }

   private void c(int var1, ais var2) {
      Integer var3 = var2.aDB().remove(var1);
      if (var3 != null) {
         var2.aDB().remove(var3);

         for (Entry var5 : var2.aDB().entrySet()) {
            if (Objects.equals(var5.getValue(), var3)) {
               var2.aDB().put((Integer)var5.getValue(), (Integer)var5.getKey());
               return;
            }
         }
      }
   }

   private static boolean aFc() {
      Va var0 = db.minecraft.UP().Zb();
      return var0 != null && var0.ZT();
   }
}
