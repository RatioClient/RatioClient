package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class aue {
   public static final int cgM = 120;
   @aBP
   private List<aud> boxLines = null;
   @aBP
   private int widthOffset = 0;
   @aBP
   private int currentWidth = -1;
   @aBP
   private int currentHeight = -1;
   @aBP
   private boolean lastState = false;
   private transient ArrayList<aud> cgN = new ArrayList<>();
   private transient int cgO = 2;
   private transient int cgP = 8;
   private transient int cgQ = 8;
   private transient int[][] cgR = (int[][])null;
   private transient aue cgS = null;
   private transient int cgT = 0;
   private transient boolean cgU = false;
   private transient net.badlion.clientcommon.mods.render.bF cgV;

   public aud bhM() {
      aud var1 = new aud();
      this.cgN.add(var1);
      return var1;
   }

   public aud bhN() {
      aud var1 = new aud();
      this.boxLines.add(var1);
      return var1;
   }

   public aud bhO() {
      return this.boxLines.get(this.bhP());
   }

   public int bhP() {
      return this.boxLines.size() - 1;
   }

   public void bhQ() {
      if (this.cgU && this.bia()) {
         List var1 = this.bhV();
         this.aD(var1);

         for (aud var3 : var1) {
            for (auc var5 : var3.getBoxes()) {
               aCN var6 = var5.getModColor();
               if (var6 != null) {
                  var6.awq();
               }
            }
         }
      }
   }

   public void aD(List<aud> var1) {
      int var2 = this.cgO + this.cgT;
      if (this.cgT > 0) {
         var2 += this.cgO;
      }

      int var3 = 0;
      if (this.cgR == null || var1.size() != this.cgR.length) {
         this.cgR = new int[var1.size()][];
      }

      for (int var4 = 0; var4 < var1.size(); var4++) {
         aud var5 = (aud)var1.get(var4);
         int var6 = 0;
         var2 += this.cgQ + this.cgO;
         this.cgR[var4] = new int[var5.getBoxes().size()];

         for (int var7 = 0; var7 < var5.getBoxes().size(); var7++) {
            auc var8 = var5.getBoxes().get(var7);
            String var9 = var8.bhK();
            int var10 = -1;
            if (!this.cgV.getGraphicModeSettings().iG().getValue()) {
               String var11 = var9.replace('❘', '!');
               this.cgR[var4][var7] = db.minecraft.UO().cq(var11);
               if (var8.bhI() && var8.bhJ().getLongestProbableString() != null) {
                  var11 = var8.bhJ().getLongestProbableString().replace('❘', '!');
                  var10 = db.minecraft.UO().cq(var11);
               }
            } else {
               float var16 = 2.0F * (float)this.cgV.getScaleY();
               this.cgR[var4][var7] = (int)(db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 10.0F * var16, var9) / var16);
               if (var8.bhI() && var8.bhJ().getLongestProbableString() != null) {
                  var10 = (int)(db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 10.0F * var16, var8.bhJ().getLongestProbableString()) / var16);
               }
            }

            if (var10 != -1) {
               var6 += var10;
            } else {
               var6 += this.cgR[var4][var7];
            }
         }

         if (var6 > 0) {
            var6 += this.cgP * 2;
         }

         if (var6 > var3) {
            var3 = var6;
         }
      }

      if (var1.size() == 0 || var3 == 0) {
         var3 = this.cgP * 2;
         var2 = this.cgQ + this.cgO * 2;
      }

      if (var3 < 1) {
         var3 = 1;
      }

      if (var2 < 1) {
         var2 = 1;
      }

      var3 *= 2;
      var2 *= 2;
      var3 += this.widthOffset;
      if (this.currentWidth != var3 || this.currentHeight != var2) {
         this.currentWidth = var3;
         this.currentHeight = var2;
      }
   }

   public void init() {
      if (this.bia()) {
         f var1 = this.cgV.aDS();
         if (this.currentWidth == -1) {
            this.currentWidth = (int)var1.getWidth();
         }

         if (this.currentHeight == -1) {
            this.currentHeight = (int)var1.getHeight();
         }
      }

      if (this.cgN != null) {
         this.cgN.clear();
      }
   }

   public void bhR() {
      if (this.boxLines != null) {
         this.lastState = yY();
      } else {
         this.lastState = false;
      }

      if (!this.cgU && this.bia()) {
         this.cgU = true;
         this.lastState = true;
         this.aD(this.bhV());
      } else if (this.cgU && !this.bia()) {
         this.cgU = false;
         this.lastState = false;
      }
   }

   public void a(auh var1, boolean var2, int var3, int var4) {
      List var5 = this.bhV();
      this.bhR();
      if (this.cgR == null || this.isEditing()) {
         this.aD(var5);
      }

      var1.c(0.0F, 0.0F, this.currentWidth, this.currentHeight, this.cgV.getGraphicModeSettings().jg());
      int var6 = this.cgO + this.cgT;
      if (this.cgT > 0) {
         var6 += this.cgO;
      }

      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);

      for (int var7 = 0; var7 < var5.size(); var7++) {
         aud var8 = (aud)var5.get(var7);
         int var9 = this.cgP;

         for (int var10 = 0; var10 < var8.getBoxes().size(); var10++) {
            auc var11 = var8.getBoxes().get(var10);
            String var12 = var11.bhK();
            aCN var13 = var11.getModColor();
            if (var13 == null) {
               aCN var14 = new aCN(-1);
               var11.G(var14);
               var13 = var14;
            }

            boolean var17 = this.cgV.getGraphicModeSettings().jp().getValue();
            boolean var15 = this.cgV.getGraphicModeSettings().iG().getValue();
            if (var12 != null) {
               if (!var15) {
                  if (!var2 && db.jn.Mm()) {
                     db.jn.a(var11.getRenderStringId(), var12, var9 + var3, var6 + var4, var13, var17);
                  } else {
                     db.minecraft.UO().a(var12, var9 + var3, var6 + var4, var13, var17, false);
                  }
               } else {
                  float var16 = 2.0F * (float)this.cgV.getScaleY();
                  net.badlion.clientcommon.util.aF.glPushMatrix();
                  net.badlion.clientcommon.util.aF.glScalef(1.0F / var16, 1.0F / var16, 1.0F);
                  db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (var9 + var3) * var16, (var6 - 2 + var4) * var16, 10.0F * var16, var12, var13, var17);
                  net.badlion.clientcommon.util.aF.glPopMatrix();
               }
            }

            if (var7 < this.cgR.length && var10 < this.cgR[var7].length) {
               var9 += this.cgR[var7][var10];
            }
         }

         var6 += this.cgQ + this.cgO;
      }

      net.badlion.clientcommon.util.aF.glPopMatrix();
   }

   public void a(auh var1, boolean var2) {
      this.a(var1, var2, 0, 0);
   }

   public int bhS() {
      return this.currentHeight;
   }

   public int bhT() {
      return this.currentWidth;
   }

   public void a(aue var1) {
      if (var1 != null) {
         this.cgS = new aue().b(var1);
      } else {
         this.cgS = null;
      }
   }

   public aue b(aue var1) {
      this.currentWidth = var1.currentWidth;
      this.currentHeight = var1.currentHeight;
      this.cgN = var1.cgN;
      this.widthOffset = var1.widthOffset;
      if (var1.boxLines != null) {
         ArrayList var2 = new ArrayList();

         for (aud var4 : var1.boxLines) {
            aud var5 = new aud();

            for (auc var7 : var4.getBoxes()) {
               auc var8;
               if (var7.bhH()) {
                  var8 = new auc(var7.getText());
               } else {
                  var8 = new auc(var7.bhJ());
               }

               if (var7.getModColor() != null) {
                  aCN var9 = new aCN(-1);
                  var9.K(var7.getModColor());
                  var8.G(var9);
               }

               var5.getBoxes().add(var8);
            }

            var2.add(var5);
         }

         this.boxLines = var2;
      } else {
         this.boxLines = null;
      }

      return this;
   }

   public void bhU() {
      this.widthOffset = 0;
      ArrayList var1 = new ArrayList();

      for (aud var3 : this.cgN) {
         aud var4 = new aud();

         for (auc var6 : var3.getBoxes()) {
            auc var7;
            if (var6.bhH()) {
               var7 = new auc(var6.getText());
            } else {
               var7 = new auc(var6.bhJ());
            }

            if (var6.getModColor() != null) {
               aCN var8 = new aCN(-1);
               var8.K(var6.getModColor());
               var7.G(var8);
            }

            var4.getBoxes().add(var7);
         }

         var1.add(var4);
      }

      this.boxLines = var1;
   }

   public List<aud> bhV() {
      Object var1 = this.boxLines;
      if (var1 == null || !yY()) {
         var1 = this.cgN;
      }

      return (List<aud>)var1;
   }

   public int gA(boolean var1) {
      int var2 = 0;
      int var3 = 0;

      for (aud var5 : this.bhV()) {
         if (var3++ != 0) {
            var2++;
         }

         for (auc var7 : var5.getBoxes()) {
            if (!var1 || !var7.bhI()) {
               var2 += var7.bhK().length();
            } else if (var7.bhJ().getLongestProbableString() == null) {
               var2 += var7.bhK().length();
            } else {
               var2 += var7.bhJ().getLongestProbableString().length();
            }
         }
      }

      return var2;
   }

   public boolean bhW() {
      return this.gA(true) >= 120;
   }

   public aue bhX() {
      return this.cgS;
   }

   @Override
   public int hashCode() {
      List var1 = this.bhV();
      return Objects.hash(this.widthOffset, var1, var1.size());
   }

   public boolean bhY() {
      return this.hashCode() == Objects.hash(0, this.cgN, this.cgN.size());
   }

   public void bhZ() {
      if (this.boxLines == null) {
         this.bhU();
      }
   }

   public boolean bia() {
      if (this.isEditing()) {
         return true;
      } else {
         if (this.boxLines != null) {
            if (yY() && !this.lastState) {
               return false;
            }

            if (!yY() && this.lastState) {
               return true;
            }
         }

         return !this.bhY() && yY();
      }
   }

   public boolean bib() {
      return this.boxLines == null ? false : !this.bhY();
   }

   public void aE(List<aud> var1) {
      this.boxLines = var1;
   }

   public ArrayList<aud> bic() {
      return this.cgN;
   }

   public List<aud> bid() {
      return this.boxLines;
   }

   public static boolean yY() {
      return db.getInstance().getWrapper().getPermissions().contains("insider");
   }

   public boolean bie() {
      return this.cgU;
   }

   public void hf(int var1) {
      this.cgT = var1;
   }

   public int bif() {
      return this.widthOffset;
   }

   public void hg(int var1) {
      this.widthOffset = var1;
   }

   public boolean isEditing() {
      return this.cgS != null;
   }

   public boolean big() {
      return this.cgS.bid() != null;
   }

   public void b(net.badlion.clientcommon.mods.render.bF var1) {
      this.cgV = var1;
      this.init();
   }

   public int[][] bih() {
      return this.cgR;
   }

   public int bii() {
      return this.cgP;
   }
}
