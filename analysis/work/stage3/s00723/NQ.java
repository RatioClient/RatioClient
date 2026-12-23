package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class NQ extends NH {
   private final aOh aCI;
   private final boolean aCQ;
   private final aOk aCR;

   public NQ(aOh var1) {
      super(false);
      this.aCI = var1;
      this.aCl = this.aCI.bIX();
      this.aCj.set(0.0F, this.aCI.bIW() ? -0.01F : 0.01F, 0.0F);
      this.aCR = this.Rd();
      this.aCQ = this.aCR.shouldCycle();
      if (this.aCR.isColored()) {
         this.aCo.set(this.Rf(), 1.0F);
      }
   }

   @Override
   public void a(Vector3fc var1) {
      this.b(var1);
   }

   @Override
   public void tick() {
      if (this.aCQ) {
         this.Rc();
      }

      super.tick();
   }

   public void Rc() {
      int var1 = this.aCR == aOk.ENCHANT_GLYPHS ? 13 : 6;
      int var2 = this.aCR == aOk.ENCHANT_GLYPHS ? 3 : 0;
      int var3 = ThreadLocalRandom.current().nextInt(var2, var1);
      this.aC(var3, this.aCR.getTextureIndexY());
   }

   private aOk Rd() {
      List var1 = this.aCI.bJb();
      aOk var2 = (aOk)var1.get(0);
      if (var1.size() > 1) {
         var2 = (aOk)var1.get(ThreadLocalRandom.current().nextInt(0, var1.size()));
      }

      this.aC(var2.getTextureIndexX(), var2.getTextureIndexY());
      return var2;
   }

   private void aC(int var1, int var2) {
      float var3 = var1 / 16.0F;
      float var4 = var3 + 0.0625F;
      float var5 = var2 / 16.0F;
      float var6 = var5 + 0.0625F;
      this.aCn.set(var3, var5, var4, var6);
   }

   public boolean Re() {
      return this.aCQ;
   }

   public Vector3fc Rf() {
      float var1;
      float var2;
      float var3;
      switch (this.aCR) {
         case SMOKE:
            var1 = var2 = var3 = (float)(Math.random() * 0.3F);
            break;
         case CLOUD:
            var1 = var2 = var3 = 1.0F - (float)(Math.random() * 0.3F);
            break;
         case CRIT:
            var1 = var2 = var3 = (float)(Math.random() * 0.3F + 0.6F);
            break;
         case CRIT_ENCHANT:
            var1 = var2 = var3 = (float)(Math.random() * 0.3F + 0.6F);
            var1 *= 0.3F;
            var2 *= 0.8F;
            break;
         case NOTE:
            var1 = (float)XG.sin(0.0) * 0.65F + 0.35F;
            var2 = (float)XG.sin((float) (Math.PI * 2.0 / 3.0)) * 0.65F + 0.35F;
            var3 = (float)XG.sin((float) (Math.PI * 4.0 / 3.0)) * 0.65F + 0.35F;
            break;
         case SPELL_MOB:
            var3 = 1.0F;
            var2 = 1.0F;
            var1 = 1.0F;
            break;
         case ENCHANT_GLYPHS:
            float var4 = ThreadLocalRandom.current().nextFloat() * 0.6F + 0.4F;
            var3 = var4;
            var2 = var4 * 0.9F;
            var1 = var4 * 0.9F;
            break;
         default:
            var3 = 1.0F;
            var2 = 1.0F;
            var1 = 1.0F;
      }

      return new Vector3f(var1, var2, var3);
   }
}
