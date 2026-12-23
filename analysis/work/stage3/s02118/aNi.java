package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class aNi extends aMd {
   public static final aMo<WJ> cSe = (var0, var1) -> {
      String[] var2 = var0.split(":");
      if (var2.length == 1) {
         return aMp.na("shaders/").parse(var0, var1);
      } else {
         var0 = var0.substring(var0.indexOf(":") + 1);
         return db.jd.n("minecraft", var0);
      }
   };
   private static final aMo<Map<String, aNm>> cSf = (var0, var1) -> {
      HashMap var2 = new HashMap();

      for (Entry var4 : var1.getProperties().entrySet()) {
         String var5 = (String)var4.getKey();
         String var6 = (String)var4.getValue();
         if (var5.startsWith(var0)) {
            String var7 = var5.replace("program.", "").replace(".enabled", "");
            aNm var8 = new aNm(var7, aNm.a.BOOL, var6);
            var2.put(var7, var8);
         }
      }

      return var2;
   };
   private static final aMo<Map<String, aNm>> cSg = (var0, var1) -> {
      HashMap var2 = new HashMap();

      for (Entry var4 : var1.getProperties().entrySet()) {
         String var5 = (String)var4.getKey();
         if (var5.startsWith(var0)) {
            aNm var6 = aNm.cNx.parse(var5, var1);
            var2.put(var6.name, var6);
         }
      }

      return var2;
   };
   public final aMe<String> cSh = new aMe<>();
   public final aMe<Boolean> cSi = new aMe<>();
   public final aMe<Boolean> cSj = new aMe<>();
   public final aMe<Boolean> cSk = new aMe<>();
   public final aMe<Boolean> cSl = new aMe<>();
   public final aMe<Boolean> cSm = new aMe<>();
   public final aMe<Boolean> cSn = new aMe<>();
   public final aMe<Boolean> cSo = new aMe<>();
   public final aMe<Boolean> cSp = new aMe<>();
   public final aMe<Boolean> cSq = new aMe<>();
   public final aMe<Boolean> cSr = new aMe<>();
   public final aMe<Boolean> cSs = new aMe<>();
   public final aMe<Boolean> cSt = new aMe<>();
   public final aMe<Boolean> cSu = new aMe<>();
   public final aMe<Boolean> cSv = new aMe<>();
   public final aMe<Boolean> cSw = new aMe<>();
   public final aMe<Boolean> cSx = new aMe<>();
   public final aMe<Boolean> cSy = new aMe<>();
   public final aMe<Boolean> cSz = new aMe<>();
   public final aMe<Boolean> cSA = new aMe<>();
   public final aMe<Boolean> cSB = new aMe<>();
   public final aMe<Boolean> cSC = new aMe<>();
   public final aMe<Map<String, aNk>> cSD = new aMe<>();
   public final aMe<Map<String, aNk>> cSE = new aMe<>();
   public final aMe<Map<String, aNk>> cSF = new aMe<>();
   public final aMe<aNk> cSG = new aMe<>();
   public final aMe<aNn> cSH = new aMe<>();
   public final aMe<Map<String, aNm>> cSI = new aMe<>();
   public final aMe<Map<String, aNm>> cSJ = new aMe<>();
   public final aMe<Map<String, aNm>> cSK = new aMe<>();

   public aNi(String var1, List<String> var2) {
      this.c(aMb.a.d(var1, var2));
      this.bEC();
      this.bGm();
   }

   @Override
   protected void bEC() {
      this.a("clouds", this.cSh, aMp.cQr);
      this.a("oldHandLight", this.cSi, aMp.cQn);
      this.a("dynamicHandLight", this.cSj, aMp.cQn);
      this.a("oldLighting", this.cSk, aMp.cQn);
      this.a("shadowTerrain", this.cSl, aMp.cQn);
      this.a("shadowTranslucent", this.cSm, aMp.cQn);
      this.a("shadowEntities", this.cSn, aMp.cQn);
      this.a("shadowBlockEntities", this.cSo, aMp.cQn);
      this.a("underwaterOverlay", this.cSp, aMp.cQn);
      this.a("sun", this.cSq, aMp.cQn);
      this.a("moon", this.cSr, aMp.cQn);
      this.a("vignette", this.cSs, aMp.cQn);
      this.a("backFace.solid", this.cSt, aMp.cQn);
      this.a("backFace.cutout", this.cSu, aMp.cQn);
      this.a("backFace.cutoutMipped", this.cSv, aMp.cQn);
      this.a("backFace.translucent", this.cSw, aMp.cQn);
      this.a("rain.depth", this.cSx, aMp.cQn);
      this.a("beacon.beam.depth", this.cSy, aMp.cQn);
      this.a("separateAo", this.cSz, aMp.cQn);
      this.a("frustum.culling", this.cSA, aMp.cQn);
      this.a("shadow.culling", this.cSB, aMp.cQn);
      this.a("particles.before.deferred", this.cSC, aMp.cQn);
      this.a("texture.gbuffers.", this.cSD, aMp.c(aNk.cNx));
      this.a("texture.deferred.", this.cSE, aMp.c(aNk.cNx));
      this.a("texture.composite.", this.cSF, aMp.c(aNk.cNx));
      this.a("texture.noise", this.cSG, aNk.cNx);
      this.a(".", this.cSH, aNn.cNx);
      this.a("uniform.", this.cSI, cSg);
      this.a("variable.", this.cSJ, cSg);
      this.a("program.", this.cSK, cSf);
   }
}
