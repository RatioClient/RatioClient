package net.badlion.a;
import mc.*;


import java.util.Collection;

public class nx extends ns {
   private ayS section;
   private boolean GY;
   public Fo b(mR var1) {
      return this.c(var1);
   }


   public nx(ayS var1) {
      this(var1, true);
   }

   public nx(ayS var1, boolean var2) {
      this.section = var1;
      this.GY = var2;
   }

   @Override
   public String getDisplayName() {
      return this.section.getName();
   }

   @Override
   public Collection<Yv> sx() {
      return this.section.getFilters();
   }

   @Override
   public String getDescription() {
      return this.section.getDescription();
   }

   @Override
   public boolean isFavorite() {
      return this.section.isFavorite();
   }

   @Override
   public boolean isEnabled() {
      return false;
   }

   public Fz b(nc var1) {
      return new Fz(var1, this.section, "side-lite", this.GY);
   }

   public Fo c(mR var1) {
      return new Fo(this.section);
   }

   @Override
   public int compareTo(nt var1) {
      return this.getDisplayName().compareTo(var1.getDisplayName());
   }
}
