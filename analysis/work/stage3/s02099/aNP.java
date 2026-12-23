package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.List;

@aNJ
public class aNP {
   public static final aNU DEFAULT_ANIM = new aNU(aNV.POSE_SWITCH, 0);
   public static final aNP DEFAULT = new aNP(true, true, true, DEFAULT_ANIM, Collections.emptyList());
   private boolean lighting;
   private boolean smooth;
   private boolean culled;
   private aNU petAnimationData;
   private List<aNS> emotes;
   private boolean onHead;

   public aNP(boolean var1, boolean var2, boolean var3, aNU var4, List<aNS> var5) {
      this(var1, var2, var3, var4, var5, false);
   }

   public aNP(boolean var1, boolean var2, boolean var3, aNU var4, List<aNS> var5, boolean var6) {
      this.lighting = var1;
      this.smooth = var2;
      this.culled = var3;
      this.petAnimationData = var4;
      this.emotes = var5;
      this.onHead = var6;
   }

   public aNU bIa() {
      return this.petAnimationData == null ? DEFAULT_ANIM : this.petAnimationData;
   }

   public boolean bIb() {
      return this.lighting;
   }

   public boolean bHU() {
      return this.smooth;
   }

   public boolean bIc() {
      return this.culled;
   }

   public List<aNS> bId() {
      return this.emotes;
   }

   public boolean bIe() {
      return this.onHead;
   }

   public void hS(boolean var1) {
      this.lighting = var1;
   }

   public void hQ(boolean var1) {
      this.smooth = var1;
   }

   public void hT(boolean var1) {
      this.culled = var1;
   }

   public void a(aNU var1) {
      this.petAnimationData = var1;
   }

   public void aR(List<aNS> var1) {
      this.emotes = var1;
   }

   public void hU(boolean var1) {
      this.onHead = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aNP)) {
         return false;
      } else {
         aNP var2 = (aNP)var1;
         if (!var2.G(this)) {
            return false;
         } else if (this.bIb() != var2.bIb()) {
            return false;
         } else if (this.bHU() != var2.bHU()) {
            return false;
         } else if (this.bIc() != var2.bIc()) {
            return false;
         } else if (this.bIe() != var2.bIe()) {
            return false;
         } else {
            aNU var3 = this.bIa();
            aNU var4 = var2.bIa();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               List var5 = this.bId();
               List var6 = var2.bId();
               return var5 == null ? var6 == null : var5.equals(var6);
            } else {
               return false;
            }
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aNP;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + (this.bIb() ? 79 : 97);
      var2 = var2 * 59 + (this.bHU() ? 79 : 97);
      var2 = var2 * 59 + (this.bIc() ? 79 : 97);
      var2 = var2 * 59 + (this.bIe() ? 79 : 97);
      aNU var3 = this.bIa();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      List var4 = this.bId();
      return var2 * 59 + (var4 == null ? 43 : var4.hashCode());
   }

   @Override
   public String toString() {
      return "CosmeticPetData(lighting="
         + this.bIb()
         + ", smooth="
         + this.bHU()
         + ", culled="
         + this.bIc()
         + ", petAnimationData="
         + this.bIa()
         + ", emotes="
         + this.bId()
         + ", onHead="
         + this.bIe()
         + ")";
   }
}
