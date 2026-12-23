package net.badlion.a;
import mc.*;


import java.util.Collection;

public class nw extends ns {
   @Override
   public zu<?> b(mR var1) {
      return this.d(var1);
   }
   @Override
   public zu<?> b(nc var1) {
      return this.e(var1);
   }

   @Override
   public int compareTo(nt var1) {
      return this.a(var1);
   }
   private final Yq GR;
   private final net.badlion.clientcommon.util.bo GS;
   private final boolean GT;
   private final boolean GY;

   public nw(Yq var1, net.badlion.clientcommon.util.bo var2) {
      this(var1, var2, false);
   }

   public nw(Yq var1, net.badlion.clientcommon.util.bo var2, boolean var3) {
      this(var1, var2, var3, var3);
   }

   public nw(Yq var1, net.badlion.clientcommon.util.bo var2, boolean var3, boolean var4) {
      this.GR = var1;
      this.GS = var2;
      this.GT = var3;
      this.GY = var4;
   }

   @Override
   public String getDisplayName() {
      return this.GR.getDisplayName();
   }

   @Override
   public Collection<Yv> sx() {
      return this.GR.getModFilters();
   }

   @Override
   public String getDescription() {
      return this.GR.getDescription();
   }

   @Override
   public boolean isFavorite() {
      return this.GR.isFavorite();
   }

   @Override
   public boolean isEnabled() {
      return this.GR.isEnabled();
   }

   public Fu e(nc var1) {
      return new Fu(this.GT, var1, this.GR, this.GS, "side-lite", this.GY);
   }

   public Fm d(mR var1) {
      return new Fm(this.GR);
   }

   public Yq sy() {
      return this.GR;
   }

   public net.badlion.clientcommon.util.bo getCategory() {
      return this.GS;
   }
}
