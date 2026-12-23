package net.badlion.a;
import mc.*;

import java.util.Collection;

public class nj extends ns {
   private final Yq GR;
   private final net.badlion.clientcommon.util.bo GS;
   private final boolean GT;

   public nj(Yq var1, net.badlion.clientcommon.util.bo var2) {
      this(var1, var2, false);
   }

   public nj(Yq var1, net.badlion.clientcommon.util.bo var2, boolean var3) {
      this.GR = var1;
      this.GS = var2;
      this.GT = var3;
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

   public nl a(nc var1) {
      return new nl(this.GT, var1, this.GR, this.GS);
   }

   @Override
   public zu<?> b(mR var1) {
      return null;
   }

   public Yq sy() {
      return this.GR;
   }

   public net.badlion.clientcommon.util.bo getCategory() {
      return this.GS;
   }

   public boolean sz() {
      return this.GT;
   }
}
