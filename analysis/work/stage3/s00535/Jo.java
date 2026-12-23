package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

@aBN
public class Jo {
   private Aw.a style;
   private WJ switchTexture;
   private WJ backgroundTexture;
   private aCN switchColor;
   private aCN switchOutlineColor;
   private aCN backgroundColor;
   private aCN activeBackgroundColor;

   public Jo(Aw.a var1, WJ var2, WJ var3, aCN var4, aCN var5, aCN var6, aCN var7) {
      this.style = var1;
      this.switchTexture = var2;
      this.backgroundTexture = var3;
      this.switchColor = var4;
      this.switchOutlineColor = var5;
      this.backgroundColor = var6;
      this.activeBackgroundColor = var7;
   }

   public Aw.a Jx() {
      return this.style;
   }

   public WJ Jy() {
      return this.switchTexture;
   }

   public WJ Jc() {
      return this.backgroundTexture;
   }

   public aCN HQ() {
      return this.switchColor;
   }

   public aCN Jz() {
      return this.switchOutlineColor;
   }

   public aCN JA() {
      return this.activeBackgroundColor;
   }

   public aCN Ic() {
      return this.backgroundColor;
   }

   public List<String> oG() {
      ArrayList var1 = new ArrayList();
      var1.add("Toggle Style: " + this.style.name());
      var1.add("Toggle Switch Color: " + this.switchColor.brh());
      var1.add("Toggle Switch Outline Color: " + this.switchOutlineColor.brh());
      var1.add("Toggle BG Color: " + this.backgroundColor.brh());
      var1.add("Toggle Active Color: " + this.activeBackgroundColor.brh());
      return var1;
   }

   public Jo JB() {
      return new Jo(
         this.style, this.switchTexture, this.backgroundTexture, this.switchColor, this.switchOutlineColor, this.backgroundColor, this.activeBackgroundColor
      );
   }
}
