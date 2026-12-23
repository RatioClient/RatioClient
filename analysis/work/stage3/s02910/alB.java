package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class alB implements akU {
   private static final Logger LOGGER = LogManager.getLogger(alB.class);
   private final alw btG;
   private VH bvL;
   private final net.badlion.a.ama bvM;
   private final net.badlion.clientcommon.util.p bvN;
   private net.badlion.a.ama bvO = null;
   private long bvP;
   private int deaths;
   private int bvQ;
   private int bvR;
   private int bvS;
   private int bvT;
   private int bvU;
   private final ArrayList<alD> bvV;
   private akA btj;
   private int bvW = -1;
   private UUID uuid;
   private String username;
   private boolean bvX;
   private boolean bvY;
   private UP ri;
   private alH bvZ;
   private long bwa;
   private long bwb = 0L;
   private final ArrayList<alB.a> bwc = new ArrayList<>(600);
   private WJ bwd;

   public alB(VH var1, alw var2) {
      this.btG = var2;
      this.bvL = var1;
      this.bvM = new net.badlion.a.ama(100000.0, 100000.0, var2);
      this.bvN = new net.badlion.clientcommon.util.p(0.0, net.badlion.clientcommon.util.p.a.LINEAR);
      this.bvP = 0L;
      this.deaths = 0;
      this.bvR = -1;
      this.bvS = 1;
      this.bvT = 0;
      this.bvU = 0;
      this.bvV = new ArrayList<>();
      this.btj = null;
      this.uuid = null;
      this.username = null;
      this.bvX = false;
      this.bvY = false;
      this.ri = null;
      this.bvZ = null;
      this.bwa = System.currentTimeMillis();
   }

   public void tick() {
      this.aLh();
      alH var1 = this.aLj();
      if (var1 != this.bvZ) {
         this.bwa = System.currentTimeMillis();
         if (var1 != null) {
            var1.d(this);
         }
      }

      this.bvZ = var1;
      int var2 = (int)(System.currentTimeMillis() - this.btG.aLb()) / 100;
      alB.a var3 = new alB.a(this.getYaw(), this.aLl().aMa(), this.ri == null ? 0.0 : this.ri.lP(), this.aLl().aMb(), null);

      while (this.bwc.size() < var2) {
         this.bwc.add(var3);
      }
   }

   private void aLh() {
      if (db.minecraft.kA() != null) {
         if (this.lb()) {
            this.ri = db.minecraft.UP();
         } else {
            this.ri = db.minecraft.kA().eU(this.username);
         }
      }

      if (this.ri != null) {
         this.bwd = this.ri.Zu();
         if (this.uuid == null) {
            this.uuid = this.ri.WI();
         }

         this.bvY = this.ri.a(UU.HAT);
         this.a(this.ri.WG() + 180.0F, 50L);
         this.bvM.b(this.ri.lO(), 50L);
         this.bvM.c(this.ri.lQ(), 50L);
         this.bvP = System.currentTimeMillis();
      }
   }

   public void fr(boolean var1) {
      if (this.uuid != null) {
         db.jp.l(() -> {
            try {
               String var2 = db.iR.toJson(new aIN(this.uuid));
               LOGGER.info("Checking bettermap secrets request: '" + var2 + "'");
               String var3 = db.getInstance().getWrapper().getHypixelData(var2);
               LOGGER.info("Checking bettermap secrets response: '" + var3 + "'");
               aIO var4 = (aIO)db.iR.fromJson(var3, aIO.class);
               if (!var4.success) {
                  LOGGER.warn("Error loading bettermap secrets data");
               }

               int var5 = var4.data.totalSecrets;
               if (var1) {
                  this.bvR = var5;
                  this.bvS = var5;
                  return;
               }

               if (this.bvR == -1) {
                  this.bvR = var5;
               }

               this.bvS = var5;
            } catch (Exception var6) {
            }
         });
      }
   }

   public int aLi() {
      return this.bvS - this.bvR;
   }

   public void a(double var1, long var3) {
      double var5 = this.bvN.getValue();
      double var7 = var1 - var5;
      if (var7 > 180.0) {
         this.bvN.d(var5 + 360.0, 0L);
      }

      if (var7 < -180.0) {
         this.bvN.d(var5 - 360.0, 0L);
      }

      this.bvN.d(var1, var3);
   }

   private alH aLj() {
      return this.btG.br(this.bvM.aMc(), this.bvM.aMd());
   }

   public alH aLk() {
      return this.bvZ;
   }

   public net.badlion.a.ama aLl() {
      return this.bvM;
   }

   public net.badlion.a.ama aLm() {
      return this.bvO != null ? this.bvO : this.bvM;
   }

   public void h(String var1, String var2, String var3) {
      if (this.username == null || !this.username.equals(var1)) {
         this.ri = null;
      }

      this.username = var1;
      if (var2 != null && !var2.equals("EMPTY")) {
         this.bvX = var2.equals("DEAD");
         this.btj = akA.fromDisplayName(var2);
         if (var3 != null) {
            this.bvW = net.badlion.clientcommon.util.bZ.mF(var3);
         }
      }
   }

   public boolean isDead() {
      return this.bvX;
   }

   public void a(alj var1, double var2, double var4, akV var6, boolean var7) {
      this.a(var1, var2, var4, var6, var7, false);
   }

   public void a(alj var1, double var2, double var4, akV var6, boolean var7, boolean var8) {
      if (!this.bvX && var1.showHeads.getValue() != alt.OFF) {
         double var9 = var1.headScale.getValue();
         double var11 = var1.headBorderThickness.getValue();
         if (var1.showHeads.getValue() == alt.ICONS || var1.showHeads.getValue() == alt.SELF_ICON && this.lb()) {
            if (this.lb()) {
               db.iW.q(0.0F, 1.0F, 0.0F);
            }

            var6.a(alh.VANILLA_MAP_PLAYER, var2, var4, var9 * 5.0 / 2.0, var9 * 7.0 / 2.0, this.getYaw());
            db.iW.q(1.0F, 1.0F, 1.0F);
         } else {
            db.iW.aes();
            db.iW.z(var2 * var6.btY, var4 * var6.btY, 0.0);
            db.iW.A(this.aLp(), 0.0F, 0.0F, 1.0F);
            db.iW.z(-var2 * var6.btY, -var4 * var6.btY, 0.0);
            ale.aKu();
            var6.b(var2 - var9 - var11, var4 - var9 - var11, var9 * 2.0 + var11 * 2.0, var9 * 2.0 + var11 * 2.0, var1.b(this));
            ale.aKv();
            db.iW.adT();
            db.iW.adZ();
            db.iW.n(770, 771, 1, 0);
            db.minecraft.UM().q(this.aLn());
            var6.a(var2 - var9, var4 - var9, 8.0F, 8.0F, 8, 8, var9 * 2.0, var9 * 2.0, 64.0F, 64.0F);
            if (this.bvY) {
               var6.a(var2 - var9, var4 - var9, 40.0F, 8.0F, 8, 8, var9 * 2.0, var9 * 2.0, 64.0F, 64.0F);
            }

            db.iW.adS();
            db.iW.aea();
            db.iW.aet();
         }

         if (var7 && var1.aKB()) {
            GL11.glDisable(3089);
            db.iW.aes();
            db.iW.z(var2 * var6.btY, var4 * var6.btY, 0.0);
            if (var1.spinnyMap.isTrue() && this.btG.aKV() != null) {
               db.iW.A(this.btG.aKV().aLp(), 0.0F, 0.0F, 1.0F);
            }

            var6.a((var8 ? WY.RED : "") + this.fs(true), 0.0, var9 * 1.5 + var11 * 1.5, 0.5, alf.a.BORDER);
            db.iW.aet();
            GL11.glEnable(3089);
         }
      }
   }

   public void g(double var1, double var3, double var5, double var7) {
      db.minecraft.UM().q(this.aLn());
      db.iY.drawScaledCustomSizeModalRect(var1, var3, 8.0F, 8.0F, 8.0, 8.0, var5, var7, 64.0F, 64.0F);
      if (this.bvY) {
         db.iY.drawScaledCustomSizeModalRect(var1, var3, 40.0F, 8.0F, 8.0, 8.0, var5, var7, 64.0F, 64.0F);
      }
   }

   private WJ aLn() {
      return this.bwd != null ? this.bwd : this.bvL.acZ();
   }

   public double aLo() {
      if (this.bwb != 0L) {
         int var1 = (int)(this.bwb - this.btG.aLb()) / 100;
         double var2 = (this.bwb - this.btG.aLb()) % 100.0 / 100.0;
         if (this.bwc.size() <= var1) {
            return 0.0;
         } else {
            return this.bwc.size() == var1 + 1 ? this.bwc.get(var1).y : this.bwc.get(var1).y * (1.0 - var2) + this.bwc.get(var1 + 1).y * var2;
         }
      } else {
         return this.ri != null ? this.ri.lP() : 0.0;
      }
   }

   public float aLp() {
      if (this.bwb != 0L) {
         int var1 = (int)(this.bwb - this.btG.aLb()) / 100;
         double var2 = (this.bwb - this.btG.aLb()) % 100.0 / 100.0;
         if (this.bwc.size() <= var1) {
            return 0.0F;
         } else {
            return this.bwc.size() == var1 + 1
               ? (float)this.bwc.get(var1).yaw
               : (float)(this.bwc.get(var1).yaw * (1.0 - var2) + this.bwc.get(var1 + 1).yaw * var2);
         }
      } else {
         return this.getYaw();
      }
   }

   private float getYaw() {
      return this.ri != null ? this.ri.WG() + 180.0F : (float)this.bvN.getValue();
   }

   public long aLq() {
      return this.bvP;
   }

   public void c(VH var1) {
      this.bvL = var1;
   }

   @Override
   public List<String> aKl() {
      ArrayList var1 = new ArrayList();
      var1.add(this.fs(true));
      var1.add(WY.GRAY + "Class: " + (this.btj == null ? "???" : this.btj + (this.bvW == -1 ? "" : " " + this.bvW)));
      var1.add(WY.GRAY + "Secrets: " + String.format("%,.0f", (float)this.bvS));
      return var1;
   }

   public double aLr() {
      double var1 = 10.0;
      return var1 * var1 / 4.0;
   }

   public boolean aLs() {
      return System.currentTimeMillis() - this.bwa < 2000L;
   }

   public akA aJD() {
      return this.btj;
   }

   public int aLt() {
      return this.bvW;
   }

   public int aLu() {
      return this.bvQ;
   }

   public void fy(int var1) {
      this.bvQ = var1;
   }

   public boolean lb() {
      return this.btG.aKV() == this;
   }

   public String fs(boolean var1) {
      return var1 && this.lb() ? db.minecraft.UP().getName() : this.username;
   }

   public void M(long var1) {
      this.bwb = var1;
      if (var1 != 0L) {
         double var3 = 0.0;
         double var5 = 0.0;
         int var7 = (int)(var1 - this.btG.aLb()) / 100;
         double var8 = (var1 - this.btG.aLb()) % 100.0 / 100.0;
         if (this.bwc.size() == var7 + 1) {
            alB.a var10 = this.bwc.get(var7);
            var3 = var10.x;
            var5 = var10.z;
         } else if (this.bwc.size() > var7 + 1) {
            alB.a var12 = this.bwc.get(var7);
            alB.a var11 = this.bwc.get(var7 + 1);
            var3 = var12.x * (1.0 - var8) + var11.x * var8;
            var5 = var12.z * (1.0 - var8) + var11.z * var8;
         }

         if (this.bvO == null) {
            this.bvO = new net.badlion.a.ama(var3, var5, this.btG);
         } else {
            this.bvO.b(var3, 50L);
            this.bvO.c(var5, 50L);
         }
      } else {
         this.bvO = null;
      }
   }

   public void a(alD var1) {
      this.bvV.add(var1);
      this.bvU++;
      if (var1.aLz()) {
         this.bvT++;
      }
   }

   public Xl aLv() {
      StringBuilder var1 = new StringBuilder(WY.AQUA + "[BLC] " + WY.DARK_GREEN + this.fs(true));
      var1.append(WY.GRAY).append(" cleared ");
      var1.append(WY.GOLD).append(this.bvT).append("-").append(this.bvU).append(WY.GRAY).append(" rooms | ");
      var1.append(WY.GOLD).append(this.aLi()).append(WY.GRAY).append(" secrets");
      if (this.deaths > 0) {
         var1.append(" | ");
         var1.append(WY.RED).append(this.deaths).append(WY.GRAY).append(" death");
         if (this.deaths > 1) {
            var1.append("s");
         }
      }

      Xl var2 = net.badlion.clientcommon.util.ab.a(var1.toString(), WY.GRAY);
      StringBuilder var3 = new StringBuilder();
      boolean var4 = true;

      for (alD var6 : this.bvV) {
         if (!var4) {
            var3.append("\n");
         }

         var3.append(var6.c(this));
         var4 = false;
      }

      var2.c(var2.ajw().c(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mp(var3.toString())));
      return var2;
   }

   public void aLw() {
      this.deaths++;
      this.bvX = true;
   }

   public UUID aLx() {
      return this.uuid;
   }

   public void h(double var1, double var3, double var5, double var7) {
      this.a(var7, 500L);
      this.bvM.b(var1, 500L);
      this.bvM.c(var5, 500L);
   }

   public Optional<UP> aLy() {
      return this.ri != null && !this.ri.isDead() ? Optional.of(this.ri) : Optional.empty();
   }

   private static class a {
      final double yaw;
      final double x;
      final double y;
      final double z;

      private a(double var1, double var3, double var5, double var7) {
         this.yaw = var1;
         this.x = var3;
         this.y = var5;
         this.z = var7;
      }
   }
}
