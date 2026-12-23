package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class aDl {
   private final aNZ cuJ;
   private List<aDl> subModels;
   private Map<String, aDl> extraModels;
   private aNH type;
   private List<aDC> cuK;
   private String cuL;

   public aDl(aNZ var1) {
      this.cuJ = var1;
   }

   public void e(aNH var1) {
      this.type = var1;
      this.cuK = new ArrayList<>();
      if (this.cuJ.bIA() == null) {
         this.cuK.add(new aDC(db.jd.dY(this.buk().get(0)), this.cuJ.bIy()));
      } else {
         for (String var3 : this.buk()) {
            this.cuK.add(new aDC(db.jd.dY(var3), this.cuJ.bIy()));
         }
      }

      String var9 = this.cuJ.bHI();
      List var10 = this.cuJ.buq();
      if (var10 != null) {
         this.subModels = new ArrayList<>();

         for (aNZ var5 : var10) {
            aDl var6 = new aDl(var5);
            var6.lz(this.cuL != null ? this.cuL : var9);
            var6.e(var1);
            this.subModels.add(var6);
         }
      }

      Map var11 = this.cuJ.bur();
      if (var11 != null) {
         this.extraModels = new HashMap<>();

         for (Entry var13 : var11.entrySet()) {
            aNZ var7 = (aNZ)var13.getValue();
            aDl var8 = new aDl(var7);
            var8.lz(this.cuL != null ? this.cuL : var9);
            var8.e(var1);
            this.extraModels.put((String)var13.getKey(), var8);
         }
      }
   }

   public List<String> buk() {
      aOb var1 = this.cuJ.bIA();
      boolean var2 = this.cuJ.bID();
      String var3 = this.cuJ.bHI();
      String var4 = this.type.getDirName() == null ? this.type.name().toLowerCase(Locale.US) : this.type.getDirName();
      List var5 = this.cuJ.buq();
      Map var6 = this.cuJ.bur();
      if (var1 == null) {
         String var9 = !var2 || var5 == null && var6 == null ? "" : var3 + "/";
         if (this.cuL != null && var2) {
            var9 = this.cuL + "/";
         }

         return Collections.singletonList("blc/textures/cosmetics/" + var4 + "/models/" + var9 + var3 + ".obj");
      } else {
         ArrayList var7 = new ArrayList();

         for (int var8 = 0; var8 < var1.btO(); var8++) {
            var7.add("blc/textures/cosmetics/" + var4 + "/models/" + (this.cuL != null && var2 ? this.cuL : var3) + "/" + var3 + "_" + var8 + ".obj");
         }

         return var7;
      }
   }

   public float bul() {
      Vector4f var1 = this.cuJ.bIx();
      Vector3f var2 = this.cuJ.bIu();
      if (var1 != null) {
         db.iW.A(var1.x, var1.y, var1.z, var1.w);
      }

      if (null != var2) {
         db.iW.s(var2.x, var2.y, var2.z);
      }

      if (this.type == aNH.TAIL || this.type == aNH.BELT) {
         db.iW.s(0.0F, -0.6F, -0.13F);
      }

      return this.cuJ.getScale();
   }

   public boolean bum() {
      if (this.cuK == null) {
         return false;
      } else {
         for (aDC var2 : this.cuK) {
            if (!var2.buO()) {
               return false;
            }
         }

         if (this.subModels != null) {
            for (aDl var5 : this.subModels) {
               if (!var5.bum()) {
                  return false;
               }
            }
         }

         if (this.extraModels != null) {
            for (aDl var6 : this.extraModels.values()) {
               if (!var6.bum()) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   public void bun() {
      this.hT(0);
   }

   public void hT(int var1) {
      this.t(var1, true);
   }

   public void L(aCN var1) {
      this.a(0, true, var1);
   }

   public void t(int var1, boolean var2) {
      aOb var3 = this.cuJ.bIA();
      if (this.cuK != null) {
         if (var3 != null) {
            int var4 = var3.btO();
            var1 = Math.min(var1, var4 - 1);
         } else {
            var1 = 0;
         }

         this.cuK.get(var1).aj(null);
      }

      if (var2) {
         this.hU(var1);
      }
   }

   public void a(int var1, boolean var2, aCN var3) {
      aOb var4 = this.cuJ.bIA();
      if (this.cuK != null) {
         if (var4 != null) {
            int var5 = var4.btO();
            var1 = Math.min(var1, var5 - 1);
         } else {
            var1 = 0;
         }

         this.cuK.get(var1).b(null, var3);
      }

      if (var2) {
         this.a(var1, var3);
      }
   }

   public void a(int var1, boolean var2, aCU var3) {
      aOb var4 = this.cuJ.bIA();
      if (this.cuK != null) {
         if (var4 != null) {
            int var5 = var4.btO();
            var1 = Math.min(var1, var5 - 1);
         } else {
            var1 = 0;
         }

         this.cuK.get(var1).aj(var3);
      }

      if (var2) {
         this.hU(var1);
      }
   }

   public void hU(int var1) {
      if (this.subModels != null) {
         for (aDl var3 : this.subModels) {
            var3.hT(var1);
         }
      }
   }

   public void a(int var1, aCN var2) {
      if (this.subModels != null) {
         for (aDl var4 : this.subModels) {
            var4.a(var1, true, var2);
         }
      }
   }

   public void buo() {
      if (this.cuK != null) {
         for (aDC var2 : this.cuK) {
            var2.buP();
         }
      }

      if (this.subModels != null) {
         for (aDl var4 : this.subModels) {
            var4.buo();
         }
      }
   }

   public aNZ bup() {
      return this.cuJ;
   }

   public List<aDl> buq() {
      return this.subModels;
   }

   public void a(aDl var1) {
      if (this.subModels == null) {
         this.subModels = new LinkedList<>();
      }

      this.subModels.add(var1);
   }

   public Map<String, aDl> bur() {
      return this.extraModels;
   }

   public aDl ly(String var1) {
      return this.extraModels.get(var1);
   }

   public List<aDC> bus() {
      return this.cuK;
   }

   public void lz(String var1) {
      this.cuL = var1;
   }
}
