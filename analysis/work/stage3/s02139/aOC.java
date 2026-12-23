package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

public class aOC implements Va {
   private final xi cUn;

   public aOC(xi var1) {
      this.cUn = var1;
   }

   @Override
   public boolean ZS() {
      return this.cUn instanceof ayu.a;
   }

   @Override
   public boolean ZT() {
      return this.cUn instanceof xy;
   }

   @Override
   public int ZU() {
      if (this.cUn instanceof xw) {
         return 4;
      } else if (this.cUn instanceof xu) {
         return 6;
      } else {
         return this.cUn instanceof xl ? 8 : 0;
      }
   }

   @Override
   public int ZV() {
      return this.cUn.c.size();
   }

   @NotNull
   @Override
   public Vg cJ(int var1) {
      yg var2 = this.cUn.a(var1);
      if (var2 == null) {
         return aOE.cUp;
      } else {
         zx var3 = var2.d();
         return var3 != null ? var3.getBadlionItemStack() : aOE.cUp;
      }
   }

   @Override
   public Vk cK(int var1) {
      yg var2 = this.cUn.a(var1);
      return var2 != null ? var2.getBadlionSlot() : null;
   }

   @NotNull
   @Override
   public List<Vg> getContents() {
      return Lists.transform(this.cUn.a(), new aOD(this));
   }

   @Override
   public void ZW() {
      Keyboard.enableRepeatEvents(true);
   }
}
