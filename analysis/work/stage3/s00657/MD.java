package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class MD {
   private MC ayo;
   private MC ayp;
   private final List<MC> ayq = new ArrayList<>();
   private final List<MC> ayr = new ArrayList<>();
   private final Map<Class<?>, Map<String, List<MC>>> ays = new LinkedHashMap<>();
   private List<MC> ayt = new ArrayList<>();
   private List<MC> ayu = new ArrayList<>();
   private boolean ayv = false;
   private boolean ayw = false;
   private boolean ayx = false;
   private boolean ayy = false;
   private final net.badlion.clientcommon.util.S ayz;
   private final net.badlion.clientcommon.util.S ayA;
   private final net.badlion.clientcommon.util.S ayB;
   private final Mx awJ;
   private int ayC = 0;

   public MD(Mx var1) {
      this.awJ = var1;
      db.iW.dh(33986);
      this.ayz = new net.badlion.clientcommon.util.S(new net.badlion.clientcommon.util.cr(64, 64, 64));
      db.iW.dh(33986);
      this.ayB = new net.badlion.clientcommon.util.S(new net.badlion.clientcommon.util.cr(32, 64, 64), new Vector4i(0, 0, 64, 16));
      db.iW.dh(33989);
      this.ayA = new net.badlion.clientcommon.util.S(new net.badlion.clientcommon.util.cr(32, 64, 32));
      db.iW.dh(33984);
   }

   public MC a(Class<?> var1, UI var2, String var3, boolean var4, int var5, Vector4f var6, boolean var7, float var8) {
      this.OZ();
      MC var9;
      if (this.ayw) {
         var9 = this.ayo.OE();
         if (var9 == null) {
            Map var10 = this.awJ.Ol();
            Mx.b var11 = (Mx.b)((Map)var10.get(var1)).get(var3);
            var9 = this.ayo.b(var11, var3);
         }
      } else if (this.ayx) {
         var9 = this.ayo.OF();
         if (var9 == null) {
            Map var12 = this.awJ.Ol();
            Mx.b var16 = (Mx.b)((Map)var12.get(var1)).get(var3);
            var9 = this.ayo.c(var16, var3);
         }
      } else if (var4) {
         var9 = this.ayo.bS(var5);
         if (var9 == null) {
            Map var13 = this.awJ.Ol();
            Mx.b var17 = (Mx.b)((Map)var13.get(var1)).get(var3);
            var9 = this.ayo.a(var5, var17, var3);
         }
      } else {
         var9 = this.c(var2);
         if (var9 == null) {
            Map var14 = this.awJ.Ol();
            Mx.b var18 = (Mx.b)((Map)var14.get(var1)).get(var3);
            var9 = new MC(var18, var2, var3);
            var2.b(var9);
         }
      }

      Mx.b var15;
      if (var9.Oz().axi == var1 && var9.getTexture() == var3) {
         var15 = var9.Oz();
      } else {
         Map var19 = this.awJ.Ol();
         var15 = (Mx.b)((Map)var19.get(var1)).get(var3);
      }

      if (var2 != null) {
         this.ayo = var9;
      }

      this.ayp = var9;
      var9.a(var15, var3);
      var9.a(var6, var7, var8);
      return var9;
   }

   public void OY() {
      this.OZ();
      this.ayo.finish();
      if (this.ayo.OB()) {
         boolean var1 = true;
         if (this.ayo.kw() instanceof UP) {
            int var2 = this.de(this.ayo.OM());
            var1 = var2 != -1;
            this.ayo.bY(var2);
         }

         if (var1) {
            this.a(this.ayo);
         }
      }
   }

   public void OZ() {
      if (this.ayp != null && this.ayp.kw() == null) {
         MC var1 = this.ayp;
         this.ayp = null;
         var1.finish();
         if (!var1.OB()) {
            return;
         }

         String var2 = var1.ON();
         boolean var3 = true;
         if (var2 != null) {
            int var4 = this.dg(var1.ON());
            var3 = var4 != -1;
            var1.bY(var4);
         }

         if (var3) {
            this.a(var1);
         }
      }
   }

   public void ca(int var1) {
      Matrix4f var2 = net.badlion.clientcommon.util.aF.getMatrix(5888);
      MC var3 = this.ayv ? this.ayo : this.ayp;
      Mx.b var4 = var3.Oz();
      int var5 = var1 - var4.axb;
      if (var5 >= 0 && var5 < var4.On()) {
         var3.a(var5, var2);
      } else {
         Mx.b var6 = this.awJ.bN(var1);
         throw new net.badlion.clientcommon.util.cw(
            "Render instance is using incorrect model currentModel=" + var4 + " wantedModel=" + var6 + " renderinstance=" + var3
         );
      }
   }

   public void a(MC var1) {
      this.ayt.add(var1);
      this.ayC++;
      var1.OD();
      UI var2 = var1.kw();
      if (var2 instanceof UP) {
         UP var3 = (UP)var2;
         if (var3.Zv().hashCode() == "slim".hashCode()) {
            this.ayr.add(var1);
         } else {
            this.ayq.add(var1);
         }

         String var4 = var1.Ow();
         if (var4 != null) {
            long var5 = var1.OH();
            int var7 = var1.Oz().axh;
            if ((var5 >>> var7 & 1L) == 1L) {
               var1.bX(this.df(var4));
            }
         }
      } else {
         List var9 = var1.OW();
         if (var9 != null) {
            var9.add(var1);
         } else {
            Mx.b var10 = var1.Oz();
            Class var11 = var10.axi;
            Object var6 = this.ays.get(var11);
            if (var6 == null) {
               var6 = new HashMap();
               this.ays.put(var11, (Map<String, List<MC>>)var6);
            }

            String var12 = var1.getTexture();
            Object var8 = (List)var6.get(var12);
            if (var8 == null) {
               var8 = new ArrayList();
               var6.put(var12, var8);
            }

            var8.add(var1);
            var1.A((List<MC>)var8);
         }
      }
   }

   public void reset() {
      this.ayu = this.ayt;
      this.ayq.clear();
      this.ayr.clear();

      for (Map var2 : this.ays.values()) {
         for (List var4 : var2.values()) {
            var4.clear();
         }
      }

      this.ayt = new ArrayList<>(this.ayt.size());
      this.ayz.clear();
      this.ayA.clear();
      this.ayB.clear();
      this.ayp = null;
      this.ayo = null;
      this.ayC = 0;
   }

   public void cb(int var1) {
      if (this.ayx) {
         this.ayo.bU(var1);
      } else if (this.ayw) {
         this.ayo.bT(var1);
      }
   }

   public boolean cc(int var1) {
      if (this.ayw) {
         return this.ayo.OQ() && this.ayo.OS() == var1;
      } else {
         return !this.ayx ? false : this.ayo.OR() && this.ayo.OT() == var1;
      }
   }

   public Matrix4f a(Matrix4f var1) {
      if (this.ayw) {
         if (this.ayo.OQ()) {
            float var2 = db.minecraft.UR().ake();
            this.ayo.c(var2, var1);
            return var1;
         }
      } else if (this.ayx && this.ayo.OR()) {
         float var3 = db.minecraft.UR().ake();
         this.ayo.d(var3, var1);
         return var1;
      }

      return null;
   }

   public void dg(boolean var1) {
      this.ayv = var1;
   }

   public void dh(boolean var1) {
      this.ayw = var1;
   }

   public void di(boolean var1) {
      this.ayx = var1;
   }

   public boolean Pa() {
      return this.ayw;
   }

   public boolean Pb() {
      return this.ayx;
   }

   public void dj(boolean var1) {
      this.ayy = var1;
   }

   public boolean Pc() {
      return this.ayy;
   }

   public MC c(UI var1) {
      return var1.XG() != null ? var1.XG() : null;
   }

   public int de(String var1) {
      int var2 = db.minecraft.UM().b(db.jd.dY(var1), false);
      return var2 == -1 ? -1 : this.ayz.ih(var2);
   }

   public int df(String var1) {
      int var2 = db.minecraft.UM().b(db.jd.dY(var1), false);
      return var2 == -1 ? -1 : this.ayA.ih(var2);
   }

   public int dg(String var1) {
      int var2 = db.minecraft.UM().b(db.jd.dY(var1), false);
      return var2 == -1 ? -1 : this.ayB.ih(var2);
   }

   public void a(ME var1) {
      int var2 = 0;

      for (int var3 = this.ayu.size(); var2 < var3; var2++) {
         MC var4 = this.ayu.get(var2);
         if (!var4.OC()) {
            ME.a var5 = var4.OV();
            if (var5 != null) {
               var1.c(var5);
               var4.a(null);
            }
         }
      }
   }

   public List<MC> Pd() {
      return this.ayq;
   }

   public List<MC> Pe() {
      return this.ayr;
   }

   public Map<Class<?>, Map<String, List<MC>>> Pf() {
      return this.ays;
   }

   public boolean isEmpty() {
      return this.ayC == 0;
   }

   public MC Pg() {
      return this.ayp;
   }

   public MC Ph() {
      return this.ayo;
   }

   public void Pi() {
      this.ayz.Ot().bind();
   }

   public void Pj() {
      this.ayA.Ot().bind();
   }

   public void Pk() {
      this.ayB.Ot().bind();
   }
}
