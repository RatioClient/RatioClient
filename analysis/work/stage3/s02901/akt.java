package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.regex.Pattern;

public class akt extends akn {
   private static final Pattern brw = Pattern.compile("\\d:\\d\\d\\d");
   private static final aCN bro = new aCN(1.0F, 0.0F, 0.0F, 1.0F);
   private static final aCN brx = new aCN(0.39215687F, 0.39215687F, 0.39215687F, 1.0F);
   private static final aCN brp = new aCN(0.0F, 1.0F, 0.0F, 1.0F);
   private List<akt.a> boB = new ArrayList<>();
   private Xk lastPos = null;
   private WeakHashMap<UI, akt.a> bry = new WeakHashMap<>();
   private boolean enabled = false;

   public akt() {
      super(akp.MASTERY);
   }

   @Override
   public void aIo() {
      this.enabled = true;
   }

   @Override
   public void aIp() {
      this.boB.clear();
      this.bry.clear();
      this.lastPos = null;
      this.enabled = false;
   }

   @Override
   public void KO() {
      for (UI var2 : db.minecraft.kA().getEntities()) {
         if (var2.WL() && !this.bry.containsKey(var2) && brw.matcher(WY.getTextWithoutFormattingCodes(var2.getName()).trim()).matches()) {
            Xk var3 = db.minecraft.Vr().T((int)var2.lO(), (int)var2.lP() + 3, (int)var2.lQ());
            boolean var4 = false;

            for (akt.a var6 : this.boB) {
               if (var6.kB().equals(var3)) {
                  var4 = true;
                  var6.y(var2);
                  this.bry.put(var2, var6);
               }
            }

            if (!var4) {
               akt.a var10 = new akt.a(var3, var2);
               this.boB.add(var10);
               this.bry.put(var2, var10);
            }
         }
      }

      Iterator var7 = this.boB.iterator();

      while (var7.hasNext()) {
         akt.a var8 = (akt.a)var7.next();
         if (!var8.aIr()) {
            var7.remove();
            Xk var9 = var8.aIs();
            if (var9 != null) {
               this.lastPos = var9;
            }
         }
      }
   }

   @Override
   public void cM(float var1) {
      akt.a var2 = null;
      long var3 = 10000L;
      akt.a var5 = null;
      long var6 = 10000L;

      for (akt.a var9 : this.boB) {
         long var10 = var9.aIt();
         if (var10 < var3) {
            var6 = var3;
            var3 = var10;
            var5 = var2;
            var2 = var9;
         } else if (var10 < var6) {
            var6 = var10;
            var5 = var9;
         }
      }

      if (var2 != null) {
         Xk var12 = var2.aIs();
         if (var12 != null) {
            ais var13 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            boolean var14 = var13.dojoMasteryHelperGreen.isTrue() && net.badlion.clientcommon.mods.render.cJ.bgo() + 200 > var3;
            net.badlion.clientcommon.util.ci.a(var12, var14 ? brp : bro, 2.0F, false, false, var1);
            net.badlion.clientcommon.util.ci.a(
               var12.getX() + 0.5, var12.getY() - 0.5, var12.getZ() + 0.5, (var14 ? WY.GREEN : WY.RED) + var2.aIu(), false, true, false, false, 3.0F, var1
            );
            if (this.lastPos != null) {
               net.badlion.clientcommon.util.ci.a(
                  var12.getX() + 0.5,
                  var12.getY(),
                  var12.getZ() + 0.5,
                  this.lastPos.getX() + 0.5,
                  this.lastPos.getY(),
                  this.lastPos.getZ() + 0.5,
                  brx,
                  2.0F,
                  false,
                  var1
               );
            }

            if (var5 != null) {
               Xk var11 = var5.aIs();
               if (var11 != null) {
                  net.badlion.clientcommon.util.ci.a(
                     var12.getX() + 0.5, var12.getY(), var12.getZ() + 0.5, var11.getX() + 0.5, var11.getY(), var11.getZ() + 0.5, bro, 2.0F, false, var1
                  );
                  net.badlion.clientcommon.util.ci.a(
                     var11.getX() + 0.5, var11.getY() - 0.5, var11.getZ() + 0.5, WY.GRAY + var5.aIu(), false, true, false, false, 3.0F, var1
                  );
               }
            }
         }
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.dojoMasteryHelper.isTrue();
   }

   @Override
   public boolean x(UI var1) {
      return this.enabled && var1.WL();
   }

   public class a {
      private Xk qx;
      private Xk brz;
      private UI qw;

      public a(Xk var2, UI var3) {
         this.qx = var2;
         this.qw = var3;

         for (int var4 = 0; var4 < 5; var4++) {
            for (int var5 = 0; var5 < 5; var5++) {
               Xk var6 = db.minecraft.Vr().T(var2.getX() - (var4 - 2), var2.getY(), var2.getZ() - (var5 - 2));
               XW var7 = db.minecraft.kA().k(var6).alW();
               if (!var7.akK() && !var7.akp()) {
                  this.brz = var6;
               }
            }
         }
      }

      public boolean aIr() {
         if (this.brz == null) {
            return false;
         } else {
            XW var1 = db.minecraft.kA().k(this.brz).alW();
            return !var1.akK();
         }
      }

      public Xk kB() {
         return this.qx;
      }

      public Xk aIs() {
         return this.brz;
      }

      public long aIt() {
         String var1 = this.qw.WN();
         long var2 = 0L;
         if (var1.contains("a")) {
            var2 = 3000L;
         }

         if (var1.contains("c")) {
            var2 = -500L;
         }

         String[] var4 = WY.getTextWithoutFormattingCodes(var1).trim().split(":");
         long var5 = 10000L;

         try {
            var5 = Long.parseLong(var4[0]) * 1000L + Integer.parseInt(var4[1]);
         } catch (NumberFormatException var8) {
         }

         return var2 + var5;
      }

      public String aIu() {
         long var1 = this.aIt();
         if (var1 < 0L) {
            return "0.00";
         } else {
            int var3 = (int)(var1 % 1000L) / 10;
            String var4 = var3 + "";
            if (var3 < 10) {
               var4 = "0" + var4;
            }

            return (int)(var1 / 1000L) + "." + var4;
         }
      }

      public void y(UI var1) {
         this.qw = var1;
      }
   }
}
