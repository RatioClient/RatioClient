package net.badlion.a;
import mc.*;

@aBN
public class Jm implements Cloneable {
   private aCN textColor;
   private boolean textShadow;
   private int fontSize;
   private MT guiFont;
   private boolean minecraftRendering;

   public Jm() {
      this(new aCN(-1));
   }

   public Jm(int var1) {
      this(var1, (MT)null);
   }

   public Jm(int var1, MT var2) {
      this(new aCN(-1), var2, var1);
   }

   public Jm(int var1, aCN var2) {
      this(var2, null, var1);
   }

   public Jm(aCN var1) {
      this(var1, null);
   }

   public Jm(aCN var1, int var2) {
      this(var1, null, var2);
   }

   public Jm(aCN var1, int var2, boolean var3) {
      this(var1, var3, var2, null);
   }

   public Jm(aCN var1, MT var2) {
      this(var1, var2, 18);
   }

   public Jm(aCN var1, MT var2, int var3) {
      this(var1, false, var3, var2);
   }

   public Jm(aCN var1, boolean var2, int var3, MT var4) {
      this.textColor = var1;
      this.textShadow = var2;
      this.fontSize = var3;
      this.guiFont = var4;
   }

   public aCN getTextColor() {
      return this.textColor;
   }

   public void p(aCN var1) {
      this.textColor = var1;
   }

   public boolean Jg() {
      return this.textShadow;
   }

   public float Jh() {
      return this.fontSize;
   }

   public float Ji() {
      return this.fontSize * db.getInstance().fu().hy().getScaleFactor();
   }

   public Jm by(int var1) {
      this.fontSize = var1;
      return this;
   }

   public void b(MT var1) {
      this.guiFont = var1;
   }

   public MT Jj() {
      return this.guiFont != null ? this.guiFont : Jn();
   }

   public void cR(boolean var1) {
      this.textShadow = var1;
   }

   public Jm Jk() {
      this.minecraftRendering = true;
      return this;
   }

   public boolean Jl() {
      return this.minecraftRendering;
   }

   public Jm Jm() {
      Jm var1 = new Jm(this.textColor == null ? null : this.textColor.brk(), this.textShadow, this.fontSize, this.guiFont);
      if (this.minecraftRendering) {
         var1.Jk();
      }

      return var1;
   }

   private static MT Jn() {
      Yl var0 = db.getInstance().getActiveModProfile();
      return var0 != null ? var0.getBetterframesConfig().getDefaultFont() : MT.ROBOTO_REGULAR;
   }

   public Jm Jo() {
      try {
         return this.Jm();
      } catch (CloneNotSupportedException var2) {
         throw new RuntimeException(var2);
      }
   }
}
