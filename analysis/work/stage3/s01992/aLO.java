package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class aLO extends aMd {
   private final aMe<aLS.a> cPn = new aMe<>();
   private final aMe<Map<WJ, WJ>> cPo = new aMe<>();
   private final aMe<aMl> cPp = new aMe<>();
   private final aMe<List<String>> cMM = new aMe<>();
   private final aMe<aMj> cMN = new aMe<>();
   private final aMe<Boolean> cPq = new aMe<>();
   private final aMe<Boolean> cPr = new aMe<>();
   private final aMe<Boolean> cPs = new aMe<>();
   private final aMe<Boolean> cPt = new aMe<>();
   private final aMe<aMj> cPu = new aMe<>();
   private final aMe<List<aLS.b>> cPv = new aMe<>();
   private final aMe<List<XU>> cPw = new aMe<>();
   private final aMe<aMr> cPx = new aMe<>();
   private final aMe<aMh> cPy = new aMe<>();
   private String cPz;

   private Map<WJ, WJ> b(aMb.a var1) {
      HashMap var2 = new HashMap();
      Map var3 = var1.getProperties();
      String var4 = (String)var3.get("texture");
      if (var4 != null) {
         WJ var5 = this.bGa();
         WJ var6 = this.mS(var4);
         if (var5 != null && var6 != null) {
            var2.put(var5, var6);
         }
      }

      String var14 = "texture.";

      for (String var8 : var3.keySet()) {
         if (var8.startsWith(var14)) {
            String var9 = var8.substring(var14.length());
            var9 = var9.replace('\\', '/');
            if (var9.startsWith("/")) {
               var9 = var9.substring(1);
            }

            if (var9.endsWith(".png")) {
               var9 = var9.substring(0, var9.length() - 4);
            }

            String var10 = "textures/gui/" + var9 + ".png";
            String var11 = (String)var3.get(var8);
            WJ var12 = db.jd.dY(var10);
            WJ var13 = this.mS(var11);
            var2.put(var12, var13);
         }
      }

      return var2;
   }

   private WJ mS(@NotNull String var1) {
      String var2 = var1.trim();
      String var3 = this.bGb();

      assert var3 != null;

      String var4 = aKE.ai(var2, var3);
      if (!var4.endsWith(".png")) {
         var4 = var4 + ".png";
      }

      return db.jd.dY(var3 + "/" + var4);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Nullable
   private WJ bGa() {
      aLS.a var1 = this.cPn.get();
      if (var1 == null) {
         return null;
      } else {
         switch (var1) {
            case ANVIL:
               return WN.aMA;
            case BEACON:
               return WN.aMB;
            case BREWING_STAND:
               return WN.aMC;
            case CHEST:
               return WN.aMD;
            case CRAFTING:
               return WN.aME;
            case HORSE:
               return WN.aMF;
            case DISPENSER:
               return WN.aMG;
            case ENCHANTMENT:
               return WN.aMH;
            case FURNACE:
               return WN.aMI;
            case HOPPER:
               return WN.aMJ;
            case INVENTORY:
               return WN.aMK;
            case SHULKER_BOX:
               return WN.aML;
            case VILLAGER:
               return WN.aMM;
            default:
               return null;
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean a(aLS.a var1, Xk var2, Yc var3, Wr var4) {
      if (!this.a(var1, var2, var3)) {
         return false;
      } else {
         aMl var5 = this.cPp.get();
         if (var5 != null) {
            String var6 = var4.afX();
            return var5.matches(var6);
         } else {
            switch (var1) {
               case BEACON:
                  return this.f(var3, var2);
               case CHEST:
                  return this.e(var3, var2);
               case DISPENSER:
                  return this.d(var3, var2);
               case SHULKER_BOX:
                  return this.c(var3, var2);
               default:
                  return true;
            }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean a(aLS.a var1, UI var2, Yc var3) {
      if (!this.a(var1, new XH((int)var2.lO(), (int)var2.lP(), (int)var2.lQ()), var3)) {
         return false;
      } else {
         aMl var4 = this.cPp.get();
         if (var4 != null) {
            String var5 = var2.WI().toString();
            return var4.matches(var5);
         } else {
            switch (var1) {
               case HORSE:
                  return this.an(var2);
               case VILLAGER:
                  return this.am(var2);
               default:
                  return true;
            }
         }
      }
   }

   private boolean am(UI var1) {
      aMr var2 = this.cPx.get();
      return var2 != null ? var2.ap(var1) : false;
   }

   private boolean an(UI var1) {
      aMh var2 = this.cPy.get();
      return var2 != null ? var2.ap(var1) : false;
   }

   private boolean a(aLS.a var1, Xk var2, Yc var3) {
      if (this.cPn.get() != var1) {
         return false;
      } else {
         String var4 = var3.S(var2.getX(), var2.getY(), var2.getZ());
         List var5 = this.cMM.get();
         if (var5 != null && !var5.contains(var4)) {
            return false;
         } else {
            aMj var6 = this.cMN.get();
            return var6 == null || var6.aa(var2.getY());
         }
      }
   }

   private boolean c(Yc var1, Xk var2) {
      XX var3 = var1.k(var2);
      if (!var3.amu()) {
         return false;
      } else {
         List var4 = this.cPw.get();
         if (var4 != null) {
            XU var5 = var3.amv();
            return var4.contains(var5);
         } else {
            return true;
         }
      }
   }

   private boolean d(Yc var1, Xk var2) {
      XX var3 = var1.k(var2);
      if (!var3.amt()) {
         return false;
      } else {
         List var4 = this.cPv.get();
         if (var4 != null) {
            aLS.b var5 = var3.aas() ? aLS.b.DROPPER : aLS.b.DISPENSER;
            return var4.contains(var5);
         } else {
            return true;
         }
      }
   }

   private boolean e(Yc var1, Xk var2) {
      XX var3 = var1.k(var2);
      if (var3.amx()) {
         WS var4 = var3.amz();
         boolean var5 = var4 != WS.SINGLE;
         boolean var6 = var3.amy();
         boolean var7 = aLS.cPD;
         boolean var8 = false;
         return this.d(var5, var6, var7, var8);
      } else {
         return var3.amw() ? this.d(false, false, false, true) : false;
      }
   }

   private boolean d(boolean var1, boolean var2, boolean var3, boolean var4) {
      Boolean var5 = this.cPq.get();
      Boolean var6 = this.cPr.get();
      Boolean var7 = this.cPs.get();
      Boolean var8 = this.cPt.get();
      if (var5 != null && var5 != var1) {
         return false;
      } else if (var6 != null && var6 != var2) {
         return false;
      } else {
         return var7 != null && var7 != var3 ? false : var8 == null || var8 == var4;
      }
   }

   private boolean f(Yc var1, Xk var2) {
      XX var3 = var1.k(var2);
      XW var4 = var3.alW();
      if (var3.alW() != null && var4.aax()) {
         aMj var5 = this.cPu.get();
         return var5 != null ? var5.aa(var3.h(var2)) : true;
      } else {
         return false;
      }
   }

   public WJ C(WJ var1) {
      Map var2 = this.cPo.get();
      if (var2 == null) {
         return var1;
      } else {
         WJ var3 = (WJ)var2.get(var1);
         return var3 == null ? var1 : var3;
      }
   }

   @Override
   protected void bEC() {
      this.a("container", this.cPn, aMp.q(aLS.a.values()));
      this.a("biomes", this.cMM, aMp.a(aMp.cQr));
      this.a("heights", this.cMN, aMp.cQu);
      this.a("levels", this.cPu, aMp.cQu);
      this.a("nbtName", this.cPp, aMp.cQy);
      this.a("variants", this.cPv, new aLP(this));
      this.a("texture", this.cPo, new aLQ(this));
      this.a("large", this.cPq, aMp.cQn);
      this.a("trapped", this.cPr, aMp.cQn);
      this.a("christmas", this.cPs, aMp.cQn);
      this.a("ender", this.cPt, aMp.cQn);
      this.a("colors", this.cPw, aMp.a(aMp.q(XU.values())));
      this.a("professions", this.cPx, aMp.cQB);
      this.a("variants", this.cPy, aMp.cQC);
   }

   private aLS.b[] a(aLS.a var1) {
      aLS.a var2 = this.cPn.get();
      if (var2 == aLS.a.HORSE) {
         return new aLS.b[]{aLS.b.HORSE, aLS.b.DONKEY, aLS.b.MULE, aLS.b.LLAMA};
      } else {
         return var1 == aLS.a.DISPENSER ? new aLS.b[]{aLS.b.DISPENSER, aLS.b.DROPPER} : new aLS.b[0];
      }
   }

   private String bGb() {
      if (this.cPz == null) {
         String var1 = "optifine/" + this.bGr().bGp();
         int var2 = var1.lastIndexOf(47);
         this.cPz = var2 < 0 ? "" : var1.substring(0, var2);
      }

      return this.cPz;
   }
}
