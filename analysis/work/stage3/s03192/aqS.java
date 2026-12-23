package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class aqS extends aiP {
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(false);
   @aBP
   @aiM
   private aCN color = new aCN(-1899524);
   private transient UI bQH;

   public aqS() {
      super(aiO.DUNGEONS);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new alo(new Zh(LC.b("Spirit Bear Highlight"), this.enabled, var1x -> var1.run()), this.aDV(), var1)
         .b(this.enabled.isTrue(), new Zj(LC.b("Color"), this.color));
   }

   @aiG
   private void g(fo var1) {
      if (var1.lb()) {
         this.bQH = null;
      }
   }

   @aiK(
      aDT = 5
   )
   private void aXE() {
      if (this.bQH == null) {
         Us var1 = db.minecraft;
         if (var1.UP() != null) {
            this.bQH = var1.kA()
               .getEntities()
               .stream()
               .filter(var0 -> var0.XO() && var0.WL() && var0.WM() ? WY.getTextWithoutFormattingCodes(var0.WN()).startsWith("Spirit Bear") : false)
               .findFirst()
               .orElse(null);
         }
      }
   }

   @aiG
   private void c(fY var1) {
      this.color.awq();
      if (this.bQH != null) {
         if (this.bQH.isDead()) {
            this.bQH = null;
         } else {
            net.badlion.clientcommon.util.ci.a(this.bQH, 1.0, -2.09, this.color, 2.0F, false, true, var1.lY());
         }
      }
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.enabled.getValue() && asw.isInDungeon();
   }
}
