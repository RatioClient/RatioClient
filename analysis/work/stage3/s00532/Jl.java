package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

@aBN
public class Jl implements Cloneable {
   private Iq.b style;
   private WJ backgroundTexture;
   private aCN backgroundColor;
   private aCN sliderColor;
   private aCN outlineColor;
   private aCN progressColor;

   public Jl(aCN var1) {
      this(var1, new aCN(0));
   }

   public Jl(aCN var1, aCN var2) {
      this(Iq.b.ROUNDED, null, var1, var2);
   }

   public Jl(Iq.b var1, WJ var2, aCN var3, aCN var4) {
      this.style = var1;
      this.backgroundTexture = var2;
      this.backgroundColor = var3;
      this.sliderColor = new aCN(-1);
      this.outlineColor = var4;
   }

   public Jl(Iq.b var1, WJ var2, aCN var3, aCN var4, aCN var5) {
      this.style = var1;
      this.backgroundTexture = var2;
      this.backgroundColor = var3;
      this.sliderColor = new aCN(-1);
      this.outlineColor = var4;
      this.progressColor = var5;
   }

   public Iq.b Jb() {
      return this.style;
   }

   public WJ Jc() {
      return this.backgroundTexture;
   }

   public aCN Ic() {
      return this.backgroundColor;
   }

   public aCN HT() {
      return this.sliderColor;
   }

   public aCN Jd() {
      return this.outlineColor;
   }

   public aCN Je() {
      if (this.progressColor == null) {
         this.progressColor = new aCN();
      }

      return this.progressColor;
   }

   public List<String> oG() {
      ArrayList var1 = new ArrayList();
      var1.add("Slider Style: " + this.style.name());
      var1.add("Slider BG Color: " + this.backgroundColor.brh());
      var1.add("Slider color: " + this.sliderColor.brh());
      return var1;
   }

   public Jl Jf() {
      return new Jl(this.style, this.backgroundTexture, this.backgroundColor, this.outlineColor, this.progressColor);
   }
}
