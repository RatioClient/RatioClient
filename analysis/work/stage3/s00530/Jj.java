package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;

@aBN
public class Jj implements Cloneable {
   private final aCN scrollbarColor;
   private final aCN scrollSliderColor;
   private final Jj.a renderer;
   private final transient boolean rounding;
   private transient JX margin;
   private transient boolean alwaysShowScroll = true;
   private transient boolean alwaysIncludeScrollbarSize = true;
   private transient Integer width = null;
   private final Jg outline;

   public Jj(aCN var1, aCN var2) {
      this(var1, var2, Jj.a.DEFAULT, true);
   }

   public Jj(aCN var1, aCN var2, Jj.a var3) {
      this(var1, var2, var3, true);
   }

   public Jj(aCN var1, aCN var2, Jg var3) {
      this(var1, var2, Jj.a.DEFAULT, var3, new JX().e(new Kp(8.0F)).c(new Kp(6.0F)).d(new Kp(6.0F)));
   }

   public Jj(aCN var1, aCN var2, Jg var3, JX var4) {
      this(var1, var2, Jj.a.DEFAULT, var3, var4);
   }

   public Jj(aCN var1, aCN var2, Jj.a var3, Jg var4) {
      this(var1, var2, var3, var4, new JX());
   }

   public Jj(aCN var1, aCN var2, Jj.a var3, boolean var4) {
      this.scrollbarColor = var1;
      this.scrollSliderColor = var2;
      this.renderer = var3;
      this.rounding = var4;
      this.outline = null;
      this.margin = new JX();
   }

   public Jj(aCN var1, aCN var2, Jj.a var3, Jg var4, JX var5) {
      this.scrollbarColor = var1;
      this.scrollSliderColor = var2;
      this.renderer = var3;
      this.rounding = false;
      this.outline = var4;
      this.margin = var5;
   }

   public aCN HO() {
      return this.scrollbarColor;
   }

   public aCN IL() {
      return this.scrollSliderColor;
   }

   public boolean IM() {
      return this.rounding;
   }

   public Jj.a IN() {
      return this.renderer;
   }

   public Jg IO() {
      return this.outline;
   }

   public JX nm() {
      return this.margin;
   }

   public Jj b(JX var1) {
      this.margin = var1;
      return this;
   }

   public void cO(boolean var1) {
      this.alwaysShowScroll = var1;
   }

   public boolean IP() {
      return this.alwaysShowScroll;
   }

   public void cP(boolean var1) {
      this.alwaysIncludeScrollbarSize = var1;
   }

   public boolean IQ() {
      return this.alwaysIncludeScrollbarSize;
   }

   public List<String> oG() {
      ArrayList var1 = new ArrayList();
      var1.add("Scrollbar BG Color: " + this.scrollbarColor.brh());
      var1.add("Scrollbar Color: " + this.scrollSliderColor.brh());
      if (this.outline != null) {
         var1.addAll(this.outline.cF("Scrollbar "));
      }

      if (this.margin != null) {
         var1.addAll(this.margin.cF("Scrollbar "));
      }

      var1.add("Scrollbar Always Show: " + this.alwaysShowScroll);
      var1.add("Always Include Scrollbar Size: " + this.alwaysIncludeScrollbarSize);
      return var1;
   }

   public Jj IR() {
      return new Jj(this.scrollbarColor.brk(), this.scrollSliderColor.brk(), this.renderer, this.outline != null ? this.outline.Iv() : null, this.margin.Km());
   }

   public void bx(int var1) {
      this.width = var1;
   }

   @Nullable
   public Integer IS() {
      return this.width;
   }

   public static enum a {
      DEFAULT,
      CLASSIC;
   }
}
