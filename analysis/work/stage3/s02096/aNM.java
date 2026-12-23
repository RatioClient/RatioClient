package net.badlion.a;
import mc.*;

@aNJ
public class aNM {
   protected int cosmeticId;
   protected String name;
   private aNK animationData;
   protected String modelName;
   protected boolean hasModel = true;
   private aOh cloakParticleData;
   private aOa sizingData;
   private aNR wingData;
   private aNO itemData;
   private aNP petData;
   private aNN iconData;
   private aNL defaultColor;
   private boolean allowChroma = false;
   private boolean allowSaturation = false;
   private boolean multiLayer = false;
   private int multiLayerColoredIndex = 1;
   private boolean glow = false;
   private boolean transparent = false;
   private String particleSupplier = null;
   private int particleSpawnRate = 1;
   private aNT filtering;
   private boolean renderPlayerHead = false;
   private transient aNH type;
   private transient String extraData;

   public aNM() {
   }

   public aNM(int var1, String var2, aNK var3, String var4, aOh var5) {
      this.cosmeticId = var1;
      this.name = var2;
      this.animationData = var3;
      this.modelName = var4;
      this.cloakParticleData = var5;
   }

   public void k(aNH var1) {
      this.type = var1;
   }

   public aOa bHy() {
      return this.sizingData == null ? aOa.DEFAULT : this.sizingData;
   }

   public aNR bHz() {
      return this.wingData == null ? aNR.DEFAULT : this.wingData;
   }

   public aNO bHA() {
      return this.itemData == null ? aNO.DEFAULT : this.itemData;
   }

   public aNP bHB() {
      return this.petData == null ? aNP.DEFAULT : this.petData;
   }

   public aNN bHC() {
      return this.iconData == null ? aNN.DEFAULT : this.iconData;
   }

   public boolean bHD() {
      return this.defaultColor != null;
   }

   public aNT bHE() {
      return this.filtering == null ? aNT.NEAREST : this.filtering;
   }

   public boolean bHF() {
      return this.renderPlayerHead;
   }

   public boolean bHG() {
      return this.hasModel;
   }

   public int bru() {
      return this.cosmeticId;
   }

   public String getName() {
      return this.name;
   }

   public aNK bHH() {
      return this.animationData;
   }

   public String bHI() {
      return this.modelName;
   }

   public boolean bHJ() {
      return this.hasModel;
   }

   public aOh bHK() {
      return this.cloakParticleData;
   }

   public aNL bHL() {
      return this.defaultColor;
   }

   public boolean bHM() {
      return this.allowChroma;
   }

   public boolean bHN() {
      return this.allowSaturation;
   }

   public boolean bHO() {
      return this.multiLayer;
   }

   public int bHP() {
      return this.multiLayerColoredIndex;
   }

   public boolean bHQ() {
      return this.glow;
   }

   public boolean bHR() {
      return this.transparent;
   }

   public String bHS() {
      return this.particleSupplier;
   }

   public int bHT() {
      return this.particleSpawnRate;
   }

   public aNH buI() {
      return this.type;
   }

   public String bxu() {
      return this.extraData;
   }

   public void jp(int var1) {
      this.cosmeticId = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void a(aNK var1) {
      this.animationData = var1;
   }

   public void nl(String var1) {
      this.modelName = var1;
   }

   public void hK(boolean var1) {
      this.hasModel = var1;
   }

   public void a(aOh var1) {
      this.cloakParticleData = var1;
   }

   public void a(aOa var1) {
      this.sizingData = var1;
   }

   public void a(aNR var1) {
      this.wingData = var1;
   }

   public void a(aNO var1) {
      this.itemData = var1;
   }

   public void b(aNP var1) {
      this.petData = var1;
   }

   public void a(aNN var1) {
      this.iconData = var1;
   }

   public void a(aNL var1) {
      this.defaultColor = var1;
   }

   public void hL(boolean var1) {
      this.allowChroma = var1;
   }

   public void hM(boolean var1) {
      this.allowSaturation = var1;
   }

   public void hN(boolean var1) {
      this.multiLayer = var1;
   }

   public void jq(int var1) {
      this.multiLayerColoredIndex = var1;
   }

   public void hO(boolean var1) {
      this.glow = var1;
   }

   public void setTransparent(boolean var1) {
      this.transparent = var1;
   }

   public void nm(String var1) {
      this.particleSupplier = var1;
   }

   public void jr(int var1) {
      this.particleSpawnRate = var1;
   }

   public void a(aNT var1) {
      this.filtering = var1;
   }

   public void hP(boolean var1) {
      this.renderPlayerHead = var1;
   }

   public void l(aNH var1) {
      this.type = var1;
   }

   public void nn(String var1) {
      this.extraData = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aNM)) {
         return false;
      } else {
         aNM var2 = (aNM)var1;
         if (!var2.G(this)) {
            return false;
         } else if (this.bru() != var2.bru()) {
            return false;
         } else if (this.bHJ() != var2.bHJ()) {
            return false;
         } else if (this.bHM() != var2.bHM()) {
            return false;
         } else if (this.bHN() != var2.bHN()) {
            return false;
         } else if (this.bHO() != var2.bHO()) {
            return false;
         } else if (this.bHP() != var2.bHP()) {
            return false;
         } else if (this.bHQ() != var2.bHQ()) {
            return false;
         } else if (this.bHR() != var2.bHR()) {
            return false;
         } else if (this.bHT() != var2.bHT()) {
            return false;
         } else if (this.bHF() != var2.bHF()) {
            return false;
         } else {
            String var3 = this.getName();
            String var4 = var2.getName();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               aNK var5 = this.bHH();
               aNK var6 = var2.bHH();
               if (var5 == null ? var6 == null : var5.equals(var6)) {
                  String var7 = this.bHI();
                  String var8 = var2.bHI();
                  if (var7 == null ? var8 == null : var7.equals(var8)) {
                     aOh var9 = this.bHK();
                     aOh var10 = var2.bHK();
                     if (var9 == null ? var10 == null : var9.equals(var10)) {
                        aOa var11 = this.bHy();
                        aOa var12 = var2.bHy();
                        if (var11 == null ? var12 == null : var11.equals(var12)) {
                           aNR var13 = this.bHz();
                           aNR var14 = var2.bHz();
                           if (var13 == null ? var14 == null : var13.equals(var14)) {
                              aNO var15 = this.bHA();
                              aNO var16 = var2.bHA();
                              if (var15 == null ? var16 == null : var15.equals(var16)) {
                                 aNP var17 = this.bHB();
                                 aNP var18 = var2.bHB();
                                 if (var17 == null ? var18 == null : var17.equals(var18)) {
                                    aNN var19 = this.bHC();
                                    aNN var20 = var2.bHC();
                                    if (var19 == null ? var20 == null : var19.equals(var20)) {
                                       aNL var21 = this.bHL();
                                       aNL var22 = var2.bHL();
                                       if (var21 == null ? var22 == null : var21.equals(var22)) {
                                          String var23 = this.bHS();
                                          String var24 = var2.bHS();
                                          if (var23 == null ? var24 == null : var23.equals(var24)) {
                                             aNT var25 = this.bHE();
                                             aNT var26 = var2.bHE();
                                             return var25 == null ? var26 == null : var25.equals(var26);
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
      return var1 instanceof aNM;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + this.bru();
      var2 = var2 * 59 + (this.bHJ() ? 79 : 97);
      var2 = var2 * 59 + (this.bHM() ? 79 : 97);
      var2 = var2 * 59 + (this.bHN() ? 79 : 97);
      var2 = var2 * 59 + (this.bHO() ? 79 : 97);
      var2 = var2 * 59 + this.bHP();
      var2 = var2 * 59 + (this.bHQ() ? 79 : 97);
      var2 = var2 * 59 + (this.bHR() ? 79 : 97);
      var2 = var2 * 59 + this.bHT();
      var2 = var2 * 59 + (this.bHF() ? 79 : 97);
      String var3 = this.getName();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      aNK var4 = this.bHH();
      var2 = var2 * 59 + (var4 == null ? 43 : var4.hashCode());
      String var5 = this.bHI();
      var2 = var2 * 59 + (var5 == null ? 43 : var5.hashCode());
      aOh var6 = this.bHK();
      var2 = var2 * 59 + (var6 == null ? 43 : var6.hashCode());
      aOa var7 = this.bHy();
      var2 = var2 * 59 + (var7 == null ? 43 : var7.hashCode());
      aNR var8 = this.bHz();
      var2 = var2 * 59 + (var8 == null ? 43 : var8.hashCode());
      aNO var9 = this.bHA();
      var2 = var2 * 59 + (var9 == null ? 43 : var9.hashCode());
      aNP var10 = this.bHB();
      var2 = var2 * 59 + (var10 == null ? 43 : var10.hashCode());
      aNN var11 = this.bHC();
      var2 = var2 * 59 + (var11 == null ? 43 : var11.hashCode());
      aNL var12 = this.bHL();
      var2 = var2 * 59 + (var12 == null ? 43 : var12.hashCode());
      String var13 = this.bHS();
      var2 = var2 * 59 + (var13 == null ? 43 : var13.hashCode());
      aNT var14 = this.bHE();
      return var2 * 59 + (var14 == null ? 43 : var14.hashCode());
   }

   @Override
   public String toString() {
      return "CosmeticData(cosmeticId="
         + this.bru()
         + ", name="
         + this.getName()
         + ", animationData="
         + this.bHH()
         + ", modelName="
         + this.bHI()
         + ", hasModel="
         + this.bHJ()
         + ", cloakParticleData="
         + this.bHK()
         + ", sizingData="
         + this.bHy()
         + ", wingData="
         + this.bHz()
         + ", itemData="
         + this.bHA()
         + ", petData="
         + this.bHB()
         + ", iconData="
         + this.bHC()
         + ", defaultColor="
         + this.bHL()
         + ", allowChroma="
         + this.bHM()
         + ", allowSaturation="
         + this.bHN()
         + ", multiLayer="
         + this.bHO()
         + ", multiLayerColoredIndex="
         + this.bHP()
         + ", glow="
         + this.bHQ()
         + ", transparent="
         + this.bHR()
         + ", particleSupplier="
         + this.bHS()
         + ", particleSpawnRate="
         + this.bHT()
         + ", filtering="
         + this.bHE()
         + ", renderPlayerHead="
         + this.bHF()
         + ", type="
         + this.buI()
         + ", extraData="
         + this.bxu()
         + ")";
   }
}
