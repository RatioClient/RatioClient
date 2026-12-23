package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public class Qk extends PY {
   private final PO aHx;
   private final Qc aHy;
   private final int aHz;
   private final int aHA;
   private final List<Ql> elements = new ArrayList<>();
   private String aHB = null;
   private Ui<Ql> aHq;
   private Ql aHC = null;

   public Qk(PO var1, Qc var2, int var3, int var4) {
      super(new Qa(0, 0), 0, 0);
      this.aHx = var1;
      this.aHy = var2;
      this.aHz = var3;
      this.aHA = var4;
   }

   public void g(int var1, int var2, int var3, int var4, int var5, int var6) {
      String var7 = this.TV();
      if (var7 != null) {
         db.iY.f(var1, var2, var3, var4 - 1, Integer.MIN_VALUE);
         float var8 = 1.5F;
         float var9 = db.minecraft.UO().cq(var7) * var8;
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glTranslatef((var3 - var1) / 2.0F - var9 / 2.0F, this.aHx.getHeight() / 2.0F - 5.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glScalef(var8, var8, 1.0F);
         db.minecraft.UO().c(var7, 0.0F, 0.0F, -1, true);
         net.badlion.clientcommon.util.aF.glPopMatrix();
      }
   }

   public Qk a(Ql var1) {
      this.elements.add(var1);
      return this;
   }

   public Qk f(Ui<Ql> var1) {
      this.aHq = var1;
      return this;
   }

   public void b(Ql var1) {
      this.aHq.onChange(var1);
      this.aHC = var1;
   }

   public void c(Ql var1) {
      this.aHC = var1;
   }

   public Ql TU() {
      return this.aHC;
   }

   public String TV() {
      return this.aHB;
   }

   public Qk dy(@Nullable String var1) {
      this.aHB = var1;
      this.setDisabled(var1 != null);
      return this;
   }

   @Override
   public int getWidth() {
      return this.aHy.a(this.aHx);
   }

   @Override
   public int getHeight() {
      return this.aHy.b(this.aHx);
   }

   public int TW() {
      return this.aHz;
   }

   public int TX() {
      return this.aHA;
   }

   public int TY() {
      return 15;
   }

   public int TZ() {
      return this.aHy.a(this.aHx) - 15;
   }

   public List<Ql> getElements() {
      return this.elements;
   }
}
