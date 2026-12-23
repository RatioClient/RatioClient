package net.badlion.a;
import mc.*;

import java.util.List;

public abstract class aPQ extends axu implements Wr {
   @Override
   public int getWidth() {
      return this.l;
   }

   @Override
   public int getHeight() {
      return this.m;
   }

   @Override
   public boolean afK() {
      return false;
   }

   @Override
   public VO afL() {
      return null;
   }

   @Override
   public int afM() {
      return 0;
   }

   @Override
   public boolean afN() {
      return false;
   }

   @Override
   public boolean afO() {
      return false;
   }

   @Override
   public UZ afP() {
      return null;
   }

   @Override
   public Wq afQ() {
      return null;
   }

   @Override
   public boolean afR() {
      return true;
   }

   @Override
   public void dp(int var1) {
   }

   @Override
   public void L(int var1, int var2, int var3) {
   }

   @Override
   public Vg bb(int var1, int var2) {
      if (!(ave.A().m instanceof ayl)) {
         return null;
      } else {
         ayl var3 = (ayl)ave.A().m;
         yg var4 = var3.c(var1, var2);
         return var4 != null && var4.e() ? new aOO(var4.d()) : null;
      }
   }

   @Override
   public Vk afS() {
      axu var1 = ave.A().m;
      if (!(var1 instanceof ayl)) {
         return null;
      } else {
         ayl var2 = (ayl)var1;
         return var2.u == null ? null : var2.u.getBadlionSlot();
      }
   }

   @Override
   public void a(int var1, int var2, List<String> var3) {
      super.a(var3, var1, var2);
   }

   @Override
   public int getGuiLeft() {
      return -1;
   }

   @Override
   public int afT() {
      return -1;
   }

   @Override
   public Object afY() {
      return this;
   }

   @Override
   public int dq(int var1) {
      return 0;
   }
}
