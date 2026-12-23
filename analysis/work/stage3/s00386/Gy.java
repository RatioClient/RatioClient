package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableInt;

public class Gy extends Ay<Gy> {
   private final MutableInt renderStringId = new MutableInt(-1);
   private int number;
   private net.badlion.clientcommon.util.cx<Integer> Ln;

   public Gy(int var1) {
      this(var1, null);
   }

   public Gy(int var1, net.badlion.clientcommon.util.cx<Integer> var2) {
      this.bT("page-button-element");
      this.number = var1;
      this.Ln = var2;
   }

   @Override
   public void a(IR var1) {
      gM var2 = this.nv();
      Jm var3 = var2.om();
      aCN var4 = var3.getTextColor();
      String var5;
      if (this.number > 0) {
         var5 = "" + this.number;
      } else {
         var5 = "..";
      }

      float var6 = db.customFontManager.a(var3.Jj(), var3.Ji(), var5);
      db.customFontManager
         .a(
            this.Hv,
            this.Wf,
            this.renderStringId,
            var3.Jj(),
            this.x + this.width / 2.0F - var6 / 2.0F,
            this.y + this.height / 2.0F - var3.Ji() / 2.0F - 1.0F,
            var3.Ji(),
            var5,
            MO.ASCENT,
            MO.ASCENT,
            var4.Ay().getRed(),
            var4.Ay().getGreen(),
            var4.Ay().getBlue(),
            var4.Ay().getAlpha()
         );
      super.a(var1);
   }

   @Override
   public void onClick() {
      if (this.number > 0 && this.Ln != null) {
         this.Ln.update(this.number);
      }
   }

   public Gy G(net.badlion.clientcommon.util.cx<Integer> var1) {
      this.Ln = var1;
      return this;
   }

   public Gy bo(int var1) {
      this.number = var1;
      return this;
   }

   public Gy cq(boolean var1) {
      if (var1) {
         this.bT("page-button-element-selected");
      } else {
         this.bU("page-button-element-selected");
      }

      return this;
   }

   public Gy cr(boolean var1) {
      if (var1) {
         this.bT("page-button-element-blocked");
      } else {
         this.bU("page-button-element-blocked");
      }

      return this;
   }
}
