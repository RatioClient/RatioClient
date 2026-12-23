package net.badlion.a;
import mc.*;

public class zI extends zu<zI> {
   protected final Vg itemStack;
   private asF rarity;
   private boolean WM = false;
   private boolean WN = false;
   private boolean WO = false;
   private boolean WP = false;
   private boolean WQ = true;

   public zI(Vl var1) {
      this(db.minecraft.UW().a(var1, 1));
   }

   public zI(UX var1) {
      this(db.minecraft.UW().a(var1, 1));
   }

   public zI(Vg var1) {
      this.c(Kc.RENDER);
      this.itemStack = var1;
      if (this.itemStack == null) {
         throw new IllegalArgumentException("itemStack cannot be null.");
      }
   }

   @Override
   public void a(IR var1) {
      gM var2 = this.nv();
      this.a(var2.op(), var2.oe());
      float var3 = this.width / 15.0F;
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aes();
      db.iW.s(0.0F, 0.0F, 35.0F);
      db.iW.r(var3, var3, 1.0F);
      if (this.WM) {
         Object var4 = this.VV != null && !this.WN ? this.VV : this;
         asE.bXo = true;
         asE.a(((zu)var4).getX(), ((zu)var4).getY(), ((zu)var4).getWidth(), ((zu)var4).getHeight(), this.itemStack, this.rarity, ((zu)var4).oe());
         asE.bXo = false;
      }

      if (!this.itemStack.isEmpty()) {
         db.minecraft.UV().a(this.itemStack, (int)(this.x / var3), (int)(this.y / var3), this.WP, this.WQ);
      }

      db.iW.aet();
      if (this.WO && this.itemStack.getStackSize() > 1) {
         String var8 = String.valueOf(this.itemStack.getStackSize());
         MT var5 = MT.OPEN_SANS_BOLD;
         float var6 = this.nv().om().Ji();
         float var7 = db.customFontManager.a(var5, var6, var8);
         db.iW.aes();
         db.iW.adY();
         db.iW.s(0.0F, 0.0F, 40.0F);
         db.customFontManager.a(var5, this.x + this.width - var7, this.y + this.height - var6, var6, var8, 255, 255, 255, 255);
         db.iW.aet();
      }

      super.a(var1);
   }

   public <T extends zI> T a(asF var1) {
      this.rarity = var1;
      this.WM = true;
      return (T)this;
   }

   public <T extends zI> T bq(boolean var1) {
      this.WM = var1;
      this.rarity = asF.fromItem(this.itemStack);
      return (T)this;
   }

   public <T extends zI> T br(boolean var1) {
      this.WN = var1;
      return (T)this;
   }

   public <T extends zI> T bs(boolean var1) {
      this.WO = var1;
      return (T)this;
   }

   public <T extends zI> T bt(boolean var1) {
      this.WP = var1;
      return (T)this;
   }

   public <T extends zI> T bu(boolean var1) {
      this.WQ = var1;
      return (T)this;
   }

   public Vg BB() {
      return this.itemStack;
   }
}
