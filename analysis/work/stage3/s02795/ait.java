package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableInt;

public abstract class ait extends net.badlion.clientcommon.mods.render.bF implements aiu {
   public ait(String var1, String var2, boolean var3, Yv... var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public Ys getParentMod() {
      return db.getInstance().getActiveModProfile().getSkyblockAddons();
   }

   @Override
   protected float a(MutableInt var1, float var2, float var3, String var4, aCN var5) {
      return super.a(var1, var2, var3, var4, db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue(), var5);
   }

   @Override
   protected float a(MutableInt var1, float var2, float var3, Xl var4, aCN var5) {
      return this.a(var1, var2, var3, var4, db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue(), var5);
   }

   @Override
   public boolean Lk() {
      return db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
   }
}
