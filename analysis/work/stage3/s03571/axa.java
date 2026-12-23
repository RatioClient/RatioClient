package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class axa implements awF {
   private static final Vg cls = db.minecraft.UW().b(UX.GRASS);
   private Vg clt;
   private final XX[][][] clu;
   private final List<UT> clv = new ArrayList<>();
   private final List<UI> bEC = new ArrayList<>();
   private final int width;
   private final int height;
   private final int length;
   private String author;

   public axa(Vg var1, int var2, int var3, int var4) {
      this(var1, var2, var3, var4, "");
   }

   public axa(Vg var1, int var2, int var3, int var4, String var5) {
      if (var5 == null) {
         throw new IllegalArgumentException("Author cannot be null");
      } else {
         this.clt = var1;
         this.clu = new XX[var2][var3][var4];
         this.width = var2;
         this.height = var3;
         this.length = var4;
         this.author = var5;
      }
   }

   @Override
   public XX k(Xk var1) {
      XX var2 = null;
      if (this.K(var1)) {
         int var3 = var1.getX();
         int var4 = var1.getY();
         int var5 = var1.getZ();
         var2 = this.clu[var3][var4][var5];
      }

      return var2 != null ? var2 : db.minecraft.UW().d(UX.AIR);
   }

   @Override
   public boolean a(Xk var1, XX var2) {
      if (!this.K(var1)) {
         return false;
      } else {
         int var3 = var1.getX();
         int var4 = var1.getY();
         int var5 = var1.getZ();
         this.clu[var3][var4][var5] = var2;
         return true;
      }
   }

   @Override
   public UT l(Xk var1) {
      for (UT var3 : this.clv) {
         if (var3.ZB().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   @Override
   public List<UT> bkN() {
      return this.clv;
   }

   @Override
   public void a(Xk var1, UT var2) {
      if (this.K(var1)) {
         this.J(var1);
         if (var2 != null) {
            this.clv.add(var2);
         }
      }
   }

   @Override
   public void J(Xk var1) {
      Iterator var2 = this.clv.iterator();

      while (var2.hasNext()) {
         UT var3 = (UT)var2.next();
         if (var3.ZB().equals(var1)) {
            var2.remove();
         }
      }
   }

   @Override
   public List<UI> getEntities() {
      return this.bEC;
   }

   @Override
   public void ag(UI var1) {
      if (var1 != null && var1.WI() != null && !(var1 instanceof UP)) {
         for (UI var3 : this.bEC) {
            if (var1.WI().equals(var3.WI())) {
               return;
            }
         }

         this.bEC.add(var1);
      }
   }

   @Override
   public void ah(UI var1) {
      if (var1 != null && var1.WI() != null) {
         Iterator var2 = this.bEC.iterator();

         while (var2.hasNext()) {
            UI var3 = (UI)var2.next();
            if (var1.WI().equals(var3.WI())) {
               var2.remove();
            }
         }
      }
   }

   @Override
   public Vg getIcon() {
      return this.clt;
   }

   @Override
   public void ao(Vg var1) {
      if (var1 != null) {
         this.clt = var1;
      } else {
         this.clt = cls.aaL();
      }
   }

   @Override
   public int getWidth() {
      return this.width;
   }

   @Override
   public int getLength() {
      return this.length;
   }

   @Override
   public int getHeight() {
      return this.height;
   }

   private boolean K(Xk var1) {
      int var2 = var1.getX();
      int var3 = var1.getY();
      int var4 = var1.getZ();
      return var2 >= 0 && var3 >= 0 && var4 >= 0 && var2 < this.width && var3 < this.height && var4 < this.length;
   }

   @Override
   public String amY() {
      return this.author;
   }

   @Override
   public void eT(String var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Author cannot be null");
      } else {
         this.author = var1;
      }
   }
}
