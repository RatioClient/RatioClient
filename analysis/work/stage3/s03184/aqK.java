package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Math;

public class aqK extends ait {
   public static final Map<akB, aqK.a> bPV = new HashMap<>();
   private final transient akC bPW;
   private final transient MutableInt[] bHL = new MutableInt[15];
   private transient ais skyblockAddons;
   private transient int bPX;
   private transient int bPY;
   private transient int bPZ;
   private transient int bQa;
   private transient int bQb;
   private transient int adj;
   private transient boolean bQc = false;
   private transient int bQd = 0;
   private transient boolean bQe = false;
   private transient boolean bQf = false;
   private transient boolean bQg = false;
   private transient boolean bQh = false;
   private transient long bQi = 0L;

   public aqK() {
      super("DungeonScoreCalculator", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.BOTTOM_RIGHT, 1.0F, 1.0F, 300.0F, 400.0F, 1920, 1080));
      this.bPW = ais.bhD;

      for (int var1 = 0; var1 < this.bHL.length; var1++) {
         this.bHL[var1] = new MutableInt(-1);
      }
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.ENTITY_DEATH);
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public boolean isEnabled() {
      if (this.skyblockAddons == null) {
         this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
      }

      return asw.getCurrentLocation() == asw.DUNGEON_HUB && db.getInstance().fD().isOpen() || asw.isInDungeon() && this.skyblockAddons.isEnabled();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableDungeonScoreCalculator.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Dungeon Score Calculator");
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         boolean var2 = this.skyblockAddons.enableDungeonScoreCalculator.isTrue();
         if (var1 instanceof fC && var2) {
            int var9;
            if (db.getInstance().fD().isOpen()) {
               var9 = 999;
            } else {
               var9 = this.bPX;
            }

            akF var10 = this.gF(var9);
            if (var10 == null) {
               return;
            }

            this.aDY();
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.adZ();
            db.jl.c(var10.getTexture());
            net.badlion.clientcommon.util.aF.glScaled(0.5, 0.5, 0.0);
            if (this.skyblockAddons.scoreCalculatorRenderMode == aqK.b.FULL) {
               db.iY.b(45, -5, 0.0F, 0.0F, 200, 200, 200.0F, 200.0F);
            }

            net.badlion.clientcommon.util.aF.glPopMatrix();
            byte var11 = 3;
            int var6 = 0;

            for (Xl var8 : this.aSy()) {
               this.a(
                  0,
                  var11,
                  new net.badlion.clientcommon.util.cq[]{
                     new net.badlion.clientcommon.util.cq(this.bHL[var6++], var8, 1.5F, this.skyblockAddons.dungeonScoreCalculatorColor)
                  }
               );
               var11 += 11;
            }

            this.aDZ();
         } else if (var1 instanceof fT && asw.isInDungeon() && this.bPW.isStarted()) {
            if (this.bPW.aJt()) {
               if (this.adj > 0) {
                  this.adj = 0;
               }

               return;
            }

            if (this.adj % 5 == 0) {
               this.bPX = this.aXj();
            }

            this.aXi();
            if (this.adj == 20) {
               this.adj = 0;
            }

            this.adj++;
         } else if (var1 instanceof eX) {
            eX var3 = (eX)var1;
            UI var4 = var3.kw();
            if (var4.Xf() && var4.XD()) {
               akB var5 = this.bPW.aJe();
               if (var5 != null && var5.ordinal() >= akB.FLOOR_IV.ordinal()) {
                  this.bQc = true;
               }
            }
         }
      }
   }

   private void aXi() {
      int var1 = 0;
      Object var2 = new ArrayList();
      UP var3 = db.minecraft.UP();
      if (var3 != null && var3.YV() != null) {
         var2 = var3.YV().agj();
      }

      String var4 = "";

      for (int var5 = 0; var5 < var2.size(); var5++) {
         var4 = (String)var2.get(var5);
         if (var4.contains("Cleared:")) {
            break;
         }
      }

      if (!var4.isEmpty()) {
         String[] var10 = var4.split(" ");
         if (var10.length > 1) {
            String var6 = var10[var10.length - 1];

            try {
               if (this.jx(var6)) {
                  var1 = Integer.parseInt(var10[var10.length - 1]);
               }
            } catch (NumberFormatException var9) {
               var1 = -1;
            }
         }
      }

      if (var1 != this.bQd || System.currentTimeMillis() - this.bQi >= 11000L) {
         akB var11 = this.bPW.aJe();
         if (var11 != null) {
            boolean var12 = false;
            if (ais.bhL.a(net.badlion.a.amy.c.EZPZ)) {
               this.bQe = true;
            } else if ("jerry".equals(ais.bhL.aNg())) {
               var12 = true;
            } else {
               this.bQe = false;
            }

            aqK.a var7 = bPV.get(var11);
            if (System.currentTimeMillis() - this.bQi >= 11000L) {
               this.bQi += 10000L;
            } else {
               this.bQi = System.currentTimeMillis();
            }

            this.bQd = var1;
            if (this.bPW.aJj() == -1L) {
               int var8 = this.a(var7, this.bPW.aJy());
               if ((var8 + 10 == var1 || var8 + 13 == var1 || var8 + 12 == var1 || var8 + 11 == var1) && !this.bQe && var12) {
                  var8 += 10;
                  this.bQe = true;
               }

               if ((var8 + 3 == var1 || var8 + 2 == var1) && !this.bQc && this.bPW.aJe().ordinal() >= akB.FLOOR_VI.ordinal()) {
                  var8 += 2;
                  this.bQc = true;
               }

               if (var8 + 1 == var1 && !this.bQf && this.bPW.aIJ() > 0) {
                  var8++;
                  this.bQf = true;
               }

               if ((var8 - 10 == var1 || var8 - 11 == var1 && this.bQf || var8 - 12 == var1 && this.bQc || var8 - 13 == var1 && this.bQc && this.bQf)
                  && this.bQe
                  && var12) {
                  var8 -= 10;
                  this.bQe = false;
               }

               if ((var8 - 2 == var1 || var8 - 1 == var1 && this.bQf) && this.bQc) {
                  var8 -= 2;
                  this.bQc = false;
               }

               if (var8 - 1 == var1 && this.bQf) {
                  var8--;
                  this.bQf = false;
               }

               this.bPX = this.aXj();
            }
         }
      }
   }

   private List<Xl> aSy() {
      boolean var1 = db.getInstance().fD().isOpen();
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      if (this.skyblockAddons.scoreCalculatorRenderMode == aqK.b.FULL) {
         var3.add(WY.GRAY + LC.b("Score: {0}", "§r" + (var1 ? 999 : this.bPX)));
         var3.add(WY.GRAY + LC.b("SK: {0} E: {1}", "§r" + (var1 ? 99 : this.bPY) + "§7", "§r" + (var1 ? 99 : this.bPZ) + "§r"));
         var3.add(WY.GRAY + LC.b("Speed: {0}", "§r" + (var1 ? 99 : this.bQa)));
         var3.add(WY.GRAY + LC.b("Crypts: {0}/{1}", "§r" + (var1 ? 5 : this.bPW.aJv()) + "§7", "§r5"));
         var3.add(WY.GRAY + LC.b("Bonus: {0}", "§r" + (var1 ? 15 : this.bQb) + "§7"));
      } else {
         var3.add(WY.RESET.toString() + (var1 ? 999 : this.bPX));
         if (this.skyblockAddons.scoreCalculatorRenderMode != aqK.b.REDUCED) {
            var2.addAll(net.badlion.clientcommon.util.ab.aP(var3));
            return var2;
         }

         var3.add(WY.GRAY + "(" + (var1 ? 99 : this.bPY) + " " + (var1 ? 99 : this.bPZ) + " " + (var1 ? 99 : this.bQa) + " " + (var1 ? 99 : this.bQb) + ")");
      }

      akB var4 = this.bPW.aJe();
      if (var4 == null) {
         return var2;
      } else {
         aqK.a var5 = bPV.get(var4);
         int var6 = this.bPW.aJy() ? var5.aXx() : var5.getSeconds();
         if (var1 || this.bPW.aJm() >= var6 * 1000L) {
            var3.add("§c⚠ " + LC.b("Time Penalty") + " ⚠");
         }

         var2.addAll(net.badlion.clientcommon.util.ab.aP(var3));
         return var2;
      }
   }

   private int aXj() {
      if (System.currentTimeMillis() - this.bPW.aJg() < 5000L) {
         return this.bPX;
      } else if (System.currentTimeMillis() - this.bPW.aJh() < 5000L) {
         return this.bPX;
      } else {
         akB var1 = this.bPW.aJe();
         if (var1 == null) {
            return -1;
         } else {
            aqK.a var2 = bPV.get(var1);
            this.c(var2, this.bPW.aJy());
            this.aXk();
            this.aXl();
            this.b(var2, this.bPW.aJy());
            int var3 = this.bPY + this.bPZ + this.bQa + this.bQb;
            if (!this.bQg && var3 >= 270) {
               this.bQg = true;
               if (this.skyblockAddons.send270ScoreAlert.isTrue()) {
                  ais.bha.a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u.a.DUNGEON_270_REACHED, System.currentTimeMillis());
               }

               if (this.skyblockAddons.send270ScoreChat.isTrue()) {
                  String var4 = this.skyblockAddons.send270ScoreChatMessage;
                  db.minecraft.UP().dP("/pc " + var4);
               }
            }

            if (!this.bQh && var3 >= 300 && this.skyblockAddons.send300ScoreAlert.isTrue()) {
               this.bQh = true;
               if (this.skyblockAddons.send270ScoreAlert.isTrue()) {
                  ais.bha.a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u.a.DUNGEON_300_REACHED, System.currentTimeMillis());
               }

               if (this.skyblockAddons.send300ScoreChat.isTrue()) {
                  String var5 = this.skyblockAddons.send300ScoreChatMessage;
                  db.minecraft.UP().dP("/pc " + var5);
               }
            }

            return var3;
         }
      }
   }

   private int a(aqK.a var1, boolean var2) {
      double var3 = var2 ? 1.0 : var1.aXw();
      int var5 = (int)(this.bPW.aIW() * 100.0);
      var5 += this.bQa - 100;
      int var6 = this.aXv();
      int var7 = this.bPW.aJo();
      int var8 = this.bPW.fm(false);
      int var9 = 10 * (var7 + var8);
      int var10 = (int)Math.max(0.0, this.bPW.aIW() * 80.0 - var6 - var9);
      if (this.bPW.aJh() != -1L) {
         var10 += 20;
      }

      int var11 = (int)(this.bPW.fo(false) / (this.bPW.aIW() * 100.0) * 100.0);
      int var12 = 0;
      if (var11 >= 1) {
         var12 = 60 * this.bPW.fo(false) / var11;
      }

      int var13 = (int)(40.0 * this.bPW.aIV() / var3 / 100.0);
      int var14 = var12 + XG.O(var13, 0, 40);
      int var15 = 0;
      var15 += XG.O(this.bPW.aJv(), 0, 5);
      if (this.bQc) {
         var15 += 2;
      }

      if (this.bQe) {
         var15 += 10;
      }

      return var5 + var10 + var14 + var15;
   }

   private boolean jx(String var1) {
      return var1.matches("-?\\d+(\\.\\d+)?");
   }

   private void aXk() {
      int var1 = this.aXv();
      int var2 = this.bPW.aJo();
      int var3 = this.bPW.fm(true);
      int var4 = 10 * (var2 + var3);
      double var5 = 0.0;
      if (this.bPW.aJx() != 0) {
         var5 = (double)this.bPW.fo(true) / this.bPW.aJx();
      }

      this.bPY = XG.O(20 + (int)(var5 * 80.0) - var1 - var4, 20, 100);
   }

   private void b(aqK.a var1, boolean var2) {
      double var3 = var2 ? 1.0 : var1.aXw();
      int var5 = 0;
      if (this.bPW.fo(true) > 0 && this.bPW.aJx() > 0) {
         var5 = 60 * this.bPW.fo(true) / this.bPW.aJx();
      }

      int var6 = (int)(40.0 * this.bPW.aIV() / var3 / 100.0);
      this.bPZ = var5 + XG.O(var6, 0, 40);
   }

   private void c(aqK.a var1, boolean var2) {
      int var3 = var2 ? var1.aXx() : var1.getSeconds();
      int var4 = (int)this.bPW.aJm() / 1000;
      int var5 = (var4 - var3) * 600 / var3;
      if (var5 < 0) {
         this.bQa = 100;
      } else if (var5 < 120) {
         this.bQa = (int)Math.ceil(100 - var5 / 12);
      } else if (var5 < 432) {
         this.bQa = (int)Math.ceil(95 - var5 / 24);
      } else if (var5 < 1008) {
         this.bQa = (int)Math.ceil(89 - var5 / 36);
      } else if (var5 < 3570) {
         this.bQa = (int)Math.ceil(85 - var5 / 42);
      } else {
         this.bQa = 0;
      }
   }

   private void aXl() {
      int var1 = 0;
      if (this.bQe) {
         var1 += 10;
      }

      var1 += XG.O(this.bPW.aJv(), 0, 5);
      if (this.bQc) {
         var1 += 2;
      }

      this.bQb = var1;
   }

   public void aXm() {
      this.bPX = 0;
      this.bQa = 0;
      this.bPY = 0;
      this.bPZ = 0;
      this.bQb = 0;
      this.adj = 0;
      this.bQd = 0;
      this.bQe = false;
      this.bQf = false;
      this.bQc = false;
      this.bQg = false;
      this.bQh = false;
   }

   private akF gF(int var1) {
      if (var1 <= 99) {
         return akF.D;
      } else if (var1 <= 159) {
         return akF.C;
      } else if (var1 <= 229) {
         return akF.B;
      } else if (var1 <= 269) {
         return akF.A;
      } else {
         return var1 <= 299 ? akF.S : akF.S_PLUS;
      }
   }

   public int aXn() {
      return this.bQa;
   }

   public int aXo() {
      return this.bPX;
   }

   public void h(UUID var1, String var2) {
      byte var4 = -1;
      switch (var2.hashCode()) {
         case -2092994634:
            if (var2.equals("BLAZE_PUZZLE_FINISHED")) {
               var4 = 0;
            }
         default:
            switch (var4) {
               case 0:
                  if (this.bPW != null) {
                     this.bPW.aJB();
                  }
            }
      }
   }

   public void aXp() {
      if (this.bPW != null) {
         this.bPW.aJB();
      }

      OG var1 = db.getInstance().fl();
      boolean var2 = var1.Ru() != null && var1.Rv() != null;
      if (var2) {
         var1.Rx().a(var1.Rv(), new aHY("dungeon-score-calculator", "BLAZE_PUZZLE_FINISHED"));
      }
   }

   public boolean aXq() {
      return this.bQc;
   }

   public int aXr() {
      return this.bPY;
   }

   public int aXs() {
      return this.bPZ;
   }

   public int aXt() {
      return this.bQb;
   }

   public int aXu() {
      akB var1 = this.bPW.aJe();
      if (var1 == null) {
         return -1;
      } else {
         aqK.a var2 = bPV.get(var1);
         return (int)Math.ceil(this.bPW.aIU() * var2.aXw() * ((40.0 - this.aXt() + this.aXv()) / 40.0));
      }
   }

   public int aXv() {
      int var1 = 2 * this.bPW.aIJ();
      if (this.bQf) {
         var1--;
      }

      return var1;
   }

   static {
      bPV.put(akB.FLOOR_0, new aqK.a(600, 480, 0.3));
      bPV.put(akB.FLOOR_I, new aqK.a(600, 480, 0.3));
      bPV.put(akB.FLOOR_II, new aqK.a(600, 480, 0.4));
      bPV.put(akB.FLOOR_III, new aqK.a(600, 480, 0.5));
      bPV.put(akB.FLOOR_IV, new aqK.a(720, 480, 0.6));
      bPV.put(akB.FLOOR_V, new aqK.a(600, 480, 0.7));
      bPV.put(akB.FLOOR_VI, new aqK.a(720, 600, 0.85));
      bPV.put(akB.FLOOR_VII, new aqK.a(840, 840, 1.0));
   }

   private static class a {
      private final int bCB;
      private final int bQj;
      private final double bQk;

      public a(int var1, int var2, double var3) {
         this.bCB = var1;
         this.bQk = var3;
         this.bQj = var2;
      }

      public double aXw() {
         return this.bQk;
      }

      public int getSeconds() {
         return this.bCB;
      }

      public int aXx() {
         return this.bQj;
      }
   }

   public static enum b {
      FULL,
      REDUCED,
      SIMPLE;
   }
}
