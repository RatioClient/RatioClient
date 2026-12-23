package net.badlion.a;
import mc.*;

import java.util.function.Consumer;

public class KM extends Kz {
   private final KL apW = new KL();
   private final KG apX = new KG(true);
   private final KG apY = new KG(true, KG.a.END);
   private final KI apZ = new KI(new KG().b(this.apX).b(KG.apD).b(this.apY).l(() -> this.apW.getWidth() - this.apZ.Lj()));

   public KM() {
      KG var1 = new KG(KG.a.CENTER).b(KG.apD).b(this.apW).b(KG.apD).l(this.apZ::getWidth);
      super.apg = new KG(true).b(var1).b(this.apZ);
   }

   public KM d(Ky var1) {
      this.apW.a(var1);
      return this;
   }

   public KM a(Ky var1, Ky var2) {
      this.apX.b(var1);
      this.apY.b(var2);
      return this;
   }

   public KM a(int var1, Ky var2, Ky var3) {
      this.apX.a(var1, var2);
      this.apY.a(var1, var3);
      return this;
   }

   public KM Ll() {
      this.apX.Lh();
      this.apY.Lh();
      return this;
   }

   public KB Lm() {
      return this.apZ;
   }

   public KM b(Consumer<KB> var1) {
      var1.accept(this.apZ);
      return this;
   }
}
