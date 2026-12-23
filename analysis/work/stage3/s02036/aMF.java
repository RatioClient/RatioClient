package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.clientcommon.util.Pair;

public class aMF extends aMd {
   private static final Function<Map<Integer, Set<String>>, Map<Integer, Set<String>>> cQV = new aMG();
   public final aMe<Map<Integer, aMj>> cQW = new aMe<>();
   public final aMe<Map<Integer, aMj>> cQX = new aMe<>();
   public final aMe<Map<Integer, aMt>> cMW = new aMe<>();
   public final aMe<Map<Integer, Set<String>>> cMM = new aMe<>();
   public final aMe<Map<Integer, aMj>> cMN = new aMe<>();
   private final aMe<Map<Integer, Integer>> cMO = new aMe<>();
   private final aMe<Map<Integer, Integer>> cMP = new aMe<>();
   public final aMe<Map<Integer, aMl>> cQY = new aMe<>();
   public final aMe<Map<Integer, aMr>> cQZ = new aMe<>();
   public final aMe<Map<Integer, Set<XU>>> cRa = new aMe<>();
   private final aMe<Map<Integer, Set<XU>>> cOn = new aMe<>();
   public final aMe<Map<Integer, Boolean>> cRb = new aMe<>();
   public final aMe<Map<Integer, aMm>> cRc = new aMe<>();
   public final aMe<Map<Integer, aMj>> cRd = new aMe<>();
   public final aMe<Map<Integer, aMj>> cRe = new aMe<>();
   public final aMe<Map<Integer, Set<String>>> cRf = new aMe<>();
   public final aMe<Map<Integer, aMj>> cRg = new aMe<>();
   private int cRh = -1;
   private final Map<Integer, List<WJ>> cRi = new HashMap<>();

   @Override
   protected void bEC() {
      this.a("textures.", this.cQW, aMp.b(aMp.cQo, aMp.cQu));
      this.a("skins.", this.cQX, aMp.b(aMp.cQo, aMp.cQu));
      this.a("weights.", this.cMW, aMp.b(aMp.cQo, aMp.cQD));
      this.a("biomes.", this.cMM, aMp.a(aMp.b(aMp.cQo, aMp.b(aMp.cQr)), cQV));
      this.cMN.w(new aMH(this));
      this.a("heights.", this.cMN, aMp.b(aMp.cQo, aMp.cQu));
      this.a("minHeight.", this.cMO, aMp.b(aMp.cQo, aMp.cQo));
      this.a("maxHeight.", this.cMP, aMp.b(aMp.cQo, aMp.cQo));
      this.a("name.", this.cQY, aMp.b(aMp.cQo, aMp.cQy));
      this.a("professions.", this.cQZ, aMp.b(aMp.cQo, aMp.cQB));
      this.cRa.w(new aMI(this));
      this.a("colors.", this.cRa, aMp.b(aMp.cQo, aMp.b(aMp.q(XU.values()))));
      this.a("collarColors.", this.cOn, aMp.b(aMp.cQo, aMp.b(aMp.q(XU.values()))));
      this.a("baby.", this.cRb, aMp.b(aMp.cQo, aMp.cQn));
      this.a("health.", this.cRc, aMp.b(aMp.cQo, aMp.cQv));
      this.a("moonPhase.", this.cRd, aMp.b(aMp.cQo, aMp.cQu));
      this.a("dayTime.", this.cRe, aMp.b(aMp.cQo, aMp.cQu));
      this.a("weather.", this.cRf, aMp.b(aMp.cQo, aMp.b(aMp.cQr)));
      this.a("sizes.", this.cRg, aMp.b(aMp.cQo, aMp.cQu));
   }

   WJ a(int var1, aMD var2) {
      List var3 = this.je(var1);
      if (var3.isEmpty()) {
         return null;
      } else {
         Set var4 = this.a(this.cMM, var1);
         if (var4 != null && !var4.contains(var2.cQN)) {
            return null;
         } else {
            aMj var5 = this.a(this.cMN, var1);
            if (var5 != null && !var5.aa(var2.y)) {
               return null;
            } else {
               aMl var6 = this.a(this.cQY, var1);
               if (var6 != null && !var6.matches(var2.qw.WN())) {
                  return null;
               } else {
                  aMr var7 = this.a(this.cQZ, var1);
                  if (var7 != null && !var7.ap(var2.qw)) {
                     return null;
                  } else {
                     Set var8 = this.a(this.cRa, var1);
                     if (var8 != null) {
                        XU var9 = db.minecraft.e(var2.qw);
                        if (var9 == null && !var8.isEmpty() || var9 != null && !var8.contains(var9)) {
                           return null;
                        }
                     }

                     UO var17 = var2.qw instanceof UO ? (UO)var2.qw : null;
                     Boolean var10 = this.a(this.cRb, var1);
                     if (var10 != null && var17 != null && var10 != var17.YC()) {
                        return null;
                     } else {
                        aMm var11 = this.a(this.cRc, var1);
                        if (var11 != null && var17 != null && !var11.ai(var17.Xs(), var17.YB())) {
                           return null;
                        } else {
                           aMj var12 = this.a(this.cRd, var1);
                           if (var12 != null && !var12.aa(var2.qw.kA().eo())) {
                              return null;
                           } else {
                              aMj var13 = this.a(this.cRe, var1);
                              if (var13 != null && !var13.aa((int)(var2.qw.kA().anc() % 24000L))) {
                                 return null;
                              } else {
                                 Set var14 = this.a(this.cRf, var1);
                                 if (var14 != null) {
                                    int var15 = var2.qw.kA().anj();
                                    String var16 = var15 == 2 ? "thunder" : (var15 == 1 ? "rain" : "clear");
                                    if (!var14.contains(var16)) {
                                       return null;
                                    }
                                 }

                                 aMj var18 = this.a(this.cRg, var1);
                                 if (var18 != null && var2.qw.WP() != 0 && !var18.aa(var2.qw.WP())) {
                                    return null;
                                 } else {
                                    aMt var19 = this.a(this.cMW, var1);
                                    var2.cQQ = var1;
                                    return var2.a(var3, var19);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private <V> V a(aMe<Map<Integer, V>> var1, int var2) {
      Map var3 = (Map)var1.get();
      return (V)(var3 == null ? null : var3.get(var2));
   }

   private List<WJ> je(int var1) {
      Object var2 = this.cRi.get(var1);
      if (var2 == null) {
         this.cRi.put(var1, (List<WJ>)(var2 = new ArrayList()));
         aMj var3 = this.a(this.cQW, var1);
         if (var3 == null) {
            var3 = this.a(this.cQX, var1);
         }

         if (var3 == null) {
            return (List<WJ>)var2;
         }

         for (Pair var5 : var3.ranges) {
            int var6 = (Integer)var5.getA();
            int var7 = (Integer)var5.getB();

            for (int var8 = var6; var8 <= var7; var8++) {
               WJ var9 = aMb.ak("minecraft/optifine", this.bGr().bGp() + this.bGr().getFileName() + var8 + ".png");
               if (db.jT.D(var9)) {
                  var2.add(var9);
               } else {
                  var2.add(null);
               }
            }
         }
      }

      return (List<WJ>)var2;
   }

   public int bGx() {
      int var1 = this.cRh;
      if (var1 == -1) {
         for (aMe var3 : this.bGq().values()) {
            Object var4 = var3.get();
            if (var4 instanceof Map) {
               Map var5 = (Map)var4;

               for (Object var7 : var5.keySet()) {
                  if (var7 instanceof Integer) {
                     var1 = Math.max(var1, (Integer)var7);
                  }
               }
            }
         }

         this.cRh = var1;
      }

      if (var1 == -1) {
         var1 = this.cRh = 0;
      }

      return var1;
   }
}
