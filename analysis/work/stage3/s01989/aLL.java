package net.badlion.a;
import mc.*;

import java.io.File;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class aLL {
   private static final Logger LOGGER = LogManager.getLogger(aLL.class);
   private Xz cOJ;
   private aLJ cOK;
   private volatile boolean active = false;
   private final Map<String, List<aLD>> cOL = new ConcurrentHashMap<>();
   private aLD cOM;
   private aLD cON;
   private aLD cOO;
   private aLD cOP;
   private aLD cOQ;
   private aLD cOR;
   private aLD cOS;
   private aLD cOT;
   private aLD cOU;
   private aLD cOV;
   private aLD cOW;
   private aLD cOX;
   private aLD cOY;
   private aLD cOZ;
   private aLD cPa;
   private aLD cPb;
   @Nullable
   private aLN[] cPc;
   private int cPd = 0;

   public void bFO() {
      this.cOK = aMb.b("color.properties", aLJ.class);
   }

   public void update(boolean var1) {
      this.cOJ = db.jd.abT();
      this.hG(db.getInstance().fK().q("ofCustomColors", true));
      if (var1) {
         this.bFP();
      }

      for (Yf var3 : Yf.aPR) {
         db.minecraft.a(var3, var3.aRc);
      }

      for (XU var5 : XU.values()) {
         db.minecraft.a(var5, null);
      }

      Map var12 = this.cOK != null && this.isActive() ? this.cOK.cOl.get() : null;
      if (var12 != null) {
         for (Yf var16 : var12.keySet()) {
            net.badlion.clientcommon.util.U var18 = (net.badlion.clientcommon.util.U)var12.get(var16);
            Integer var6 = this.e(var18);
            if (var6 != null) {
               db.minecraft.a(var16, var6);
            }
         }
      }

      Map var15 = this.cOK != null && this.isActive() ? this.cOK.cOo.get() : null;
      if (var15 != null) {
         for (XU var19 : var15.keySet()) {
            net.badlion.clientcommon.util.U var20 = (net.badlion.clientcommon.util.U)var15.get(var19);
            int var7 = var20.getRed();
            int var8 = var20.getGreen();
            int var9 = var20.getBlue();
            float[] var10 = new float[]{var7 / 255.0F, var8 / 255.0F, var9 / 255.0F};
            db.minecraft.a(var19, var10);
         }
      }
   }

   public void hG(boolean var1) {
      this.active = var1;
   }

   private void bFP() {
      List var1 = aMb.mW("colormap");
      this.cOM = this.b(var1, "redstone", "redstonecolor");
      this.cON = this.b(var1, "pumpkinstem");
      this.cOO = this.b(var1, "melonstem");
      this.cOP = this.b(var1, "lavadrop");
      this.cOQ = this.b(var1, "myceliumparticle", "myceliumparticlecolor");
      this.cOR = this.b(var1, "xporb");
      this.cOS = this.b(var1, "durability");
      this.cOT = this.b(var1, "swampgrass", "swampgrasscolor");
      this.cOU = this.b(var1, "swampfoliage", "swampfoliagecolor");
      this.cOV = this.b(var1, "pine", "pinecolor");
      this.cOW = this.b(var1, "birch", "birchcolor");
      this.cOX = this.b(var1, "water", "watercolor");
      this.cOY = this.b(var1, "underwater", "underwatercolor");
      this.cOZ = this.b(var1, "underlava", "underlavacolor");
      this.cPa = this.b(var1, "fog0", "fogcolor0");
      this.cPb = this.b(var1, "sky0", "skycolor0");
      this.cOL.clear();
      HashSet var2 = new HashSet();
      if (this.cOK != null) {
         Map var3 = this.cOK.cOz.get();
         if (var3 != null) {
            for (String var5 : var3.keySet()) {
               List var6 = (List)var3.get(var5);
               if (var6 != null) {
                  String var7 = var5.replace(".png", ".properties");
                  var7 = aMb.aj("minecraft/optifine/", var7);
                  var7 = aMb.mX(var7);
                  var2.add(var7);
                  aMb.a var8 = aMb.a.mZ(var7);
                  aLD var9 = this.a(var8);
                  var9.cNV.Y(var6);
                  this.c(var9);
               }
            }
         }
      }

      HashSet var12 = new HashSet();
      var12.addAll(aMb.a("colormap/custom", true, null));
      var12.addAll(aMb.a("colormap/blocks", true, null));

      for (aMb.a var15 : var12) {
         aLD var17 = aMb.a(var15, aLD.class);
         this.c(var17);
      }

      for (Pair var16 : var1) {
         Path var18 = (Path)var16.getA();
         Path var21 = (Path)var16.getB();
         if (var21.toString().endsWith(".png")) {
            String var22 = var18.toString().replace(File.separator, "/");

            while (var22.endsWith("/")) {
               var22 = var22.substring(0, var22.length() - 1);
            }

            if (var22.endsWith("optifine/colormap/custom") || var22.endsWith("optifine/colormap/blocks")) {
               String var23 = "colormap/" + var18.relativize(var21).toString().toLowerCase(Locale.ROOT).replace(File.separator, "/");
               String var10 = "~/" + var23.replace(".png", ".properties");
               var10 = aMb.aj("minecraft/optifine/", var10);
               var10 = aMb.mX(var10);
               if (!var2.contains(var10)) {
                  aMb.a var11 = aMb.a.mZ(var23.replace(".png", ".properties"));
                  if (!var12.contains(var11)) {
                     this.c(this.a(var11));
                  }
               }
            }
         }
      }

      this.bFQ();
   }

   private void bFQ() {
      HashMap var1 = new HashMap();
      this.C(var1);
      Integer[] var2 = var1.keySet().toArray(new Integer[0]);
      if (var2.length == 0) {
         this.cPc = null;
      } else {
         Arrays.sort((Object[])var2);
         int var3 = var2[0];
         int var4 = var2[var2.length - 1];
         int var5 = var4 - var3 + 1;
         aLD[] var6 = new aLD[var5];

         for (Integer var10 : var2) {
            String var11 = (String)var1.get(var10);
            aLD var12 = new aLD();
            var12.bFI().Y(db.jd.dY(var11));
            var12.bFG();
            int var13 = var12.width();
            if (var13 < 16) {
               LOGGER.info("Invalid lightmap width {}, path {}", var13, var11);
            } else {
               int var14 = var10 - var3;
               var6[var14] = var12;
            }
         }

         aLN[] var20 = new aLN[var6.length];

         for (int var21 = 0; var21 < var6.length; var21++) {
            aLD var22 = var6[var21];
            if (var22 != null) {
               String var23 = var22.bFI().get().ais();
               aLD var24 = new aLD();
               WJ var25 = db.jd.dY(var23.replace(".png", "_rain.png"));
               var24.bFI().Y(var25);
               boolean var26 = db.minecraft.UZ().p(var25);
               if (var26) {
                  var24.bFG();
               }

               aLD var27 = new aLD();
               WJ var15 = db.jd.dY(var23.replace(".png", "_thunder.png"));
               var27.bFI().Y(var15);
               boolean var16 = db.minecraft.UZ().p(var15);
               if (var16) {
                  var27.bFG();
               }

               aLM var17 = new aLM(var22);
               aLM var18 = var26 ? new aLM(var24) : null;
               aLM var19 = var16 ? new aLM(var27) : null;
               var20[var21] = new aLN(var17, var18, var19);
            }
         }

         this.cPc = var20;
         this.cPd = var3;
         net.badlion.clientcommon.hooks.j.aoP = true;
         net.badlion.clientcommon.hooks.j.aoQ = false;
      }
   }

   private void C(Map<Integer, String> var1) {
      for (Pair var4 : aMb.mW("lightmap")) {
         String var5 = ((Path)var4.getB()).toString();
         if (var5.endsWith(".png")) {
            String var6 = var5.replace(((Path)var4.getA()).toString() + File.separator + "world", "").replace(".png", "");

            try {
               int var2 = Integer.parseInt(var6);
               var1.put(var2, var5.replace(File.separator, "/").replace("assets/minecraft/", ""));
            } catch (Exception var8) {
               LOGGER.info("Invalid dimension path: {}", var5);
            }
         }
      }
   }

   private aLD b(List<Pair<Path, Path>> var1, String... var2) {
      for (Pair var4 : var1) {
         Path var5 = (Path)var4.getA();
         Path var6 = (Path)var4.getB();
         if (var6.toString().endsWith(".png")) {
            String var7 = var5.toString().replace(File.separator, "/");

            while (var7.endsWith("/")) {
               var7 = var7.substring(0, var7.length() - 1);
            }

            if (var7.endsWith("optifine/colormap")) {
               String var8 = var5.relativize(var6).toString().toLowerCase(Locale.ROOT).replace(File.separator, "/");
               var8 = aMb.mX(var8);
               if (!var8.contains("/")) {
                  var8 = "colormap/" + var8;
                  aMb.a var9 = aMb.a.mZ(var8.replace(".png", ".properties"));

                  for (String var13 : var2) {
                     if (var9.getFileName().equals(var13)) {
                        return this.a(var9);
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   private aLD a(aMb.a var1) {
      aLD var2 = new aLD();
      var2.c(var1);
      var2.bEC();
      var2.bFG();
      return var2;
   }

   private void c(aLD var1) {
      if (var1 != null) {
         for (aMf var3 : var1.cNV.get()) {
            Object var4 = this.cOL.get(var3.cQj);
            if (var4 == null) {
               this.cOL.put(var3.cQj, (List<aLD>)(var4 = new CopyOnWriteArrayList()));
            }

            if (!var4.contains(var1)) {
               var4.add(var1);
            }

            var1.bFG();
         }
      }
   }

   public Integer a(XX var1, Xk var2, Xj var3) {
      XW var4 = var1.alW();
      if (var4.aae() && "upper".equals(var1.getPropertyValue("half"))) {
         var2 = var2.a(Xe.DOWN, 1);
         var1 = var3.d(var2);
      }

      int var5 = db.minecraft.getGameSettings().ahF();
      List var6 = this.cOL.get(var4.akY());
      if (var6 != null) {
         for (aLD var8 : var6) {
            if (var8.k(var1)) {
               net.badlion.clientcommon.util.U var9 = var8.a(var3, var2, var5);
               if (var9 != null) {
                  return this.e(var9);
               }
            }
         }
      }

      if (var4.akr()) {
         return this.a(this.cOX, var3, var2, var5);
      } else if (var4.alH()) {
         return this.a(this.cOV, var3, var2, var5);
      } else if (var4.alI()) {
         return this.a(this.cOW, var3, var2, var5);
      } else if (var4.alC() && this.cOK != null) {
         net.badlion.clientcommon.util.U var11 = this.cOK.cOh.get();
         return var11 == null ? null : this.e(var11);
      } else {
         aLC var10 = new aLC();
         var3.a(var10, var2.getX(), var2.getY(), var2.getZ());
         if ("swamp".equals(var10.cNP)) {
            if (var4.alG()) {
               return this.a(this.cOU, var3, var2, var5);
            }

            if (var4.alm()) {
               return this.a(this.cOT, var3, var2, var5);
            }

            if (var4.alB()) {
               return this.a(this.cOU, var3, var2, var5);
            }
         }

         if (var4.alD()) {
            if (this.cOM == null) {
               return null;
            } else {
               Integer var14 = var1.eS("power");
               return var14 == null ? null : this.jb(var14);
            }
         } else if (var4.alF()) {
            if (this.cON == null) {
               return null;
            } else {
               Integer var13 = var1.eS("age");
               return var13 == null ? null : this.cON.iW(var13);
            }
         } else if (var4.alE()) {
            if (this.cOO == null) {
               return null;
            } else {
               Integer var12 = var1.eS("age");
               return var12 == null ? null : this.cOO.iW(var12);
            }
         } else {
            return null;
         }
      }
   }

   private Integer a(aLD var1, Xj var2, Xk var3, int var4) {
      return var1 == null ? null : this.e(var1.a(var2, var3, var4));
   }

   public net.badlion.clientcommon.util.U e(Yc var1, UI var2) {
      return this.cOY == null ? null : this.cOY.a(var1.ank(), this.al(var2), 3);
   }

   public net.badlion.clientcommon.util.U f(Yc var1, UI var2) {
      return this.cOZ == null ? null : this.cOZ.a(var1.ank(), this.al(var2), 3);
   }

   public Integer ah(float var1, float var2) {
      if (this.cOS == null) {
         return null;
      } else {
         int var3 = (int)(var1 / var2 * (this.cOS.size() - 1));
         return this.cOS.iW(var3);
      }
   }

   public Integer eh(float var1) {
      return this.cOR == null ? null : this.cOR.iW((int)(var1 % this.cOR.size()));
   }

   public Integer bFR() {
      return this.cOK == null ? null : this.e(this.cOK.cOc.get());
   }

   public Integer bFS() {
      if (this.cOK != null && this.cOJ != null) {
         net.badlion.clientcommon.util.U var1 = this.cOK.cOd.get();
         if (var1 == null) {
            return null;
         } else {
            int var2 = var1.getRed();
            int var3 = var1.getGreen();
            int var4 = var1.getBlue();
            float var5 = 0.4F + this.cOJ.nextInt(1000) / 999.0F * 0.6F;
            var2 = (int)(var2 * var5);
            var3 = (int)(var3 * var5);
            var4 = (int)(var4 * var5);
            return var2 << 16 | var3 << 8 | var4;
         }
      } else {
         return null;
      }
   }

   public Integer bFT() {
      return this.cOQ == null ? null : this.cOQ.bFF();
   }

   public Integer iX(int var1) {
      return this.cOP == null ? null : this.cOP.iW(var1);
   }

   public Integer jb(int var1) {
      return this.cOM == null ? null : this.cOM.iW(var1);
   }

   public net.badlion.clientcommon.util.U g(Yc var1, UI var2) {
      if (var1.ani() == XT.NETHER) {
         return this.cOK == null ? null : this.cOK.cOe.get();
      } else if (var1.ani() == XT.END) {
         return this.cOK == null ? null : this.cOK.cOf.get();
      } else {
         return var1.ani() == XT.OVERWORLD && this.cPa != null ? this.cPa.a(var1.ank(), this.al(var2), 3) : null;
      }
   }

   public net.badlion.clientcommon.util.U h(Yc var1, UI var2) {
      if (var1.ani() == XT.END) {
         return this.cOK == null ? null : this.cOK.cOg.get();
      } else {
         return var1.ani() == XT.OVERWORLD && this.cPb != null ? this.cPb.a(var1.ank(), this.al(var2), 3) : null;
      }
   }

   private Xk al(UI var1) {
      return db.minecraft.Vr().T((int)var1.lO(), (int)var1.lP(), (int)var1.lQ());
   }

   public Integer mR(String var1) {
      if (this.cOK == null) {
         return null;
      } else {
         if (var1 == null) {
            var1 = "water";
         }

         return this.e(this.b(this.cOK.cOi.get(), var1));
      }
   }

   public net.badlion.clientcommon.util.U N(String var1, int var2) {
      if (this.cOK == null) {
         return null;
      } else {
         Map var3 = (var2 == 0 ? this.cOK.cOj : this.cOK.cOk).get();
         net.badlion.clientcommon.util.U var4 = this.b(var3, var1);
         if (var4 == null) {
            var4 = this.b(var3, "minecraft:" + var1);
         }

         return var4;
      }
   }

   public Integer a(aLJ.c var1, int var2) {
      if (this.cOK != null && this.isActive()) {
         net.badlion.clientcommon.util.U var3 = this.cOK.a(var1);
         return var3 == null ? var2 : net.badlion.clientcommon.util.W.c(var3);
      } else {
         return var2;
      }
   }

   public net.badlion.clientcommon.util.U e(XU var1) {
      return this.cOK == null ? null : this.b(this.cOK.cOm.get(), var1);
   }

   public net.badlion.clientcommon.util.U f(XU var1) {
      return this.cOK == null ? null : this.b(this.cOK.cOn.get(), var1);
   }

   public float ei(float var1) {
      if (this.cOK == null) {
         return var1;
      } else {
         Integer var2 = this.cOK.cOx.get();
         return var2 == null ? var1 : 628.0F / var2.intValue() * var1;
      }
   }

   public Integer bFU() {
      return this.cOK == null ? null : this.e(this.cOK.cOp.get());
   }

   public Integer bFV() {
      return this.cOK == null ? null : this.e(this.cOK.cOq.get());
   }

   public Integer bFW() {
      return this.cOK == null ? null : this.e(this.cOK.cOr.get());
   }

   public void bFX() {
      if (this.cOK != null && this.isActive()) {
         this.cOK.bFN();
      }
   }

   private <K, V> V b(Map<K, V> var1, K var2) {
      return (V)(var1 != null && var2 != null ? var1.get(var2) : null);
   }

   public Integer e(net.badlion.clientcommon.util.U var1) {
      if (var1 == null) {
         return null;
      } else {
         int var2 = var1.getRed();
         int var3 = var1.getGreen();
         int var4 = var1.getBlue();
         return var2 << 16 | var3 << 8 | var4;
      }
   }

   public boolean isActive() {
      return this.active;
   }

   @Nullable
   public aLN[] bFY() {
      return this.cPc;
   }

   public int bFZ() {
      return this.cPd;
   }
}
