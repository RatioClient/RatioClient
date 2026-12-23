package net.badlion.a;
import mc.*;

public class Qf extends PY {
   private String text;
   private net.badlion.clientcommon.util.co<String> ajl;
   private int color;
   private boolean shadow;

   public Qf(String var1, Qa var2) {
      this(var1, var2, false);
   }

   public Qf(String var1, Qa var2, boolean var3) {
      this(var1, 16777215, var2, var3);
   }

   public Qf(String var1, int var2, Qa var3) {
      this(var1, var2, var3, false);
   }

   public Qf(String var1, int var2, Qa var3, boolean var4) {
      super(var3, 0, 0);
      this.text = var1;
      this.color = var2;
      this.shadow = var4;
   }

   public Qf(Qa var1, net.badlion.clientcommon.util.co<String> var2, int var3, boolean var4) {
      super(var1, 0, 0);
      this.text = "";
      this.ajl = var2;
      this.color = var3;
      this.shadow = var4;
   }

   public void render(int var1, int var2) {
      Vt var3 = db.minecraft.UO();
      this.setWidth(var3.cq(this.getText()));
      this.setHeight(var3.abU());
      Qa var4 = this.Tu();
      int var5 = var4.aL(this.getWidth(), var1);
      int var6 = var4.aM(this.getHeight(), var2);
      var3.c(this.getText(), var5, var6, this.getColor(), this.shadow);
   }

   public void tick() {
      if (this.ajl != null) {
         this.text = this.ajl.get();
      }
   }

   public String getText() {
      return this.text;
   }

   public void setText(String var1) {
      this.text = var1;
   }

   public int getColor() {
      return this.color;
   }

   public void setColor(int var1) {
      this.color = var1;
   }
}
