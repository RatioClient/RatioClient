package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.joml.Vector3f;
import org.joml.Vector4f;

@aNJ
public class aNZ {
   private static final Vector3f EMPTY_VEC3 = new Vector3f();
   protected String modelName;
   protected Vector4f rotation;
   protected Vector3f translation;
   protected float scale;
   protected boolean flipUVs;
   protected boolean applyChroma;
   protected List<aNZ> subModels;
   protected Map<String, aNZ> extraModels;
   protected aOb animationData;
   protected aOc animationProperties;
   protected boolean md5format;
   protected boolean subModelTexture;
   protected boolean useSubFolder = true;
   private aOa sizingData;
   protected aOg shieldModelData;
   private transient aNH type;

   public aNZ(String var1) {
      this.modelName = var1;
   }

   public aNZ(String var1, Vector4f var2, Vector3f var3, float var4) {
      this.modelName = var1;
      this.rotation = var2;
      this.translation = var3;
      this.scale = var4;
   }

   public Vector3f bIu() {
      return this.translation != null ? this.translation : EMPTY_VEC3;
   }

   public aOc bIv() {
      return this.animationProperties == null ? aOc.DEFAULT : this.animationProperties;
   }

   public aOa bHy() {
      return this.sizingData == null ? aOa.DEFAULT : this.sizingData;
   }

   public aOg bIw() {
      return this.shieldModelData == null ? aOg.DEFAULT : this.shieldModelData;
   }

   public void a(aNZ var1) {
      if (this.subModels == null) {
         this.subModels = new LinkedList<>();
      }

      this.subModels.add(var1);
   }

   public void b(aNZ var1) {
      if (this.extraModels == null) {
         this.extraModels = new HashMap<>();
      }

      this.extraModels.put(var1.bHI(), var1);
   }

   public aNZ np(String var1) {
      return this.extraModels != null ? this.extraModels.get(var1) : null;
   }

   public String bHI() {
      return this.modelName;
   }

   public Vector4f bIx() {
      return this.rotation;
   }

   public float getScale() {
      return this.scale;
   }

   public boolean bIy() {
      return this.flipUVs;
   }

   public boolean bIz() {
      return this.applyChroma;
   }

   public List<aNZ> buq() {
      return this.subModels;
   }

   public Map<String, aNZ> bur() {
      return this.extraModels;
   }

   public aOb bIA() {
      return this.animationData;
   }

   public boolean bIB() {
      return this.md5format;
   }

   public boolean bIC() {
      return this.subModelTexture;
   }

   public boolean bID() {
      return this.useSubFolder;
   }

   public aNH buI() {
      return this.type;
   }

   public void nl(String var1) {
      this.modelName = var1;
   }

   public void g(Vector4f var1) {
      this.rotation = var1;
   }

   public void i(Vector3f var1) {
      this.translation = var1;
   }

   public void setScale(float var1) {
      this.scale = var1;
   }

   public void hX(boolean var1) {
      this.flipUVs = var1;
   }

   public void hY(boolean var1) {
      this.applyChroma = var1;
   }

   public void aT(List<aNZ> var1) {
      this.subModels = var1;
   }

   public void D(Map<String, aNZ> var1) {
      this.extraModels = var1;
   }

   public void a(aOb var1) {
      this.animationData = var1;
   }

   public void a(aOc var1) {
      this.animationProperties = var1;
   }

   public void hZ(boolean var1) {
      this.md5format = var1;
   }

   public void ia(boolean var1) {
      this.subModelTexture = var1;
   }

   public void ib(boolean var1) {
      this.useSubFolder = var1;
   }

   public void a(aOa var1) {
      this.sizingData = var1;
   }

   public void a(aOg var1) {
      this.shieldModelData = var1;
   }

   public void l(aNH var1) {
      this.type = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aNZ)) {
         return false;
      } else {
         aNZ var2 = (aNZ)var1;
         if (!var2.G(this)) {
            return false;
         } else if (Float.compare(this.getScale(), var2.getScale()) != 0) {
            return false;
         } else if (this.bIy() != var2.bIy()) {
            return false;
         } else if (this.bIz() != var2.bIz()) {
            return false;
         } else if (this.bIB() != var2.bIB()) {
            return false;
         } else if (this.bIC() != var2.bIC()) {
            return false;
         } else if (this.bID() != var2.bID()) {
            return false;
         } else {
            String var3 = this.bHI();
            String var4 = var2.bHI();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               Vector4f var5 = this.bIx();
               Vector4f var6 = var2.bIx();
               if (var5 == null ? var6 == null : var5.equals(var6)) {
                  Vector3f var7 = this.bIu();
                  Vector3f var8 = var2.bIu();
                  if (var7 == null ? var8 == null : var7.equals(var8)) {
                     List var9 = this.buq();
                     List var10 = var2.buq();
                     if (var9 == null ? var10 == null : var9.equals(var10)) {
                        Map var11 = this.bur();
                        Map var12 = var2.bur();
                        if (var11 == null ? var12 == null : var11.equals(var12)) {
                           aOb var13 = this.bIA();
                           aOb var14 = var2.bIA();
                           if (var13 == null ? var14 == null : var13.equals(var14)) {
                              aOc var15 = this.bIv();
                              aOc var16 = var2.bIv();
                              if (var15 == null ? var16 == null : var15.equals(var16)) {
                                 aOa var17 = this.bHy();
                                 aOa var18 = var2.bHy();
                                 if (var17 == null ? var18 == null : var17.equals(var18)) {
                                    aOg var19 = this.bIw();
                                    aOg var20 = var2.bIw();
                                    return var19 == null ? var20 == null : var19.equals(var20);
                                 } else {
                                    return false;
                                 }
                              } else {
                                 return false;
                              }
                           } else {
                              return false;
                           }
                        } else {
                           return false;
                        }
                     } else {
                        return false;
                     }
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aNZ;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + Float.floatToIntBits(this.getScale());
      var2 = var2 * 59 + (this.bIy() ? 79 : 97);
      var2 = var2 * 59 + (this.bIz() ? 79 : 97);
      var2 = var2 * 59 + (this.bIB() ? 79 : 97);
      var2 = var2 * 59 + (this.bIC() ? 79 : 97);
      var2 = var2 * 59 + (this.bID() ? 79 : 97);
      String var3 = this.bHI();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      Vector4f var4 = this.bIx();
      var2 = var2 * 59 + (var4 == null ? 43 : var4.hashCode());
      Vector3f var5 = this.bIu();
      var2 = var2 * 59 + (var5 == null ? 43 : var5.hashCode());
      List var6 = this.buq();
      var2 = var2 * 59 + (var6 == null ? 43 : var6.hashCode());
      Map var7 = this.bur();
      var2 = var2 * 59 + (var7 == null ? 43 : var7.hashCode());
      aOb var8 = this.bIA();
      var2 = var2 * 59 + (var8 == null ? 43 : var8.hashCode());
      aOc var9 = this.bIv();
      var2 = var2 * 59 + (var9 == null ? 43 : var9.hashCode());
      aOa var10 = this.bHy();
      var2 = var2 * 59 + (var10 == null ? 43 : var10.hashCode());
      aOg var11 = this.bIw();
      return var2 * 59 + (var11 == null ? 43 : var11.hashCode());
   }

   @Override
   public String toString() {
      return "CosmeticModelData(modelName="
         + this.bHI()
         + ", rotation="
         + this.bIx()
         + ", translation="
         + this.bIu()
         + ", scale="
         + this.getScale()
         + ", flipUVs="
         + this.bIy()
         + ", applyChroma="
         + this.bIz()
         + ", subModels="
         + this.buq()
         + ", extraModels="
         + this.bur()
         + ", animationData="
         + this.bIA()
         + ", animationProperties="
         + this.bIv()
         + ", md5format="
         + this.bIB()
         + ", subModelTexture="
         + this.bIC()
         + ", useSubFolder="
         + this.bID()
         + ", sizingData="
         + this.bHy()
         + ", shieldModelData="
         + this.bIw()
         + ", type="
         + this.buI()
         + ")";
   }
}
