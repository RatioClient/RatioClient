package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public abstract class ahJ implements ahM {
   private final String id;
   private final String bfL;
   private final List<ahL> properties = new ArrayList<>();

   public ahJ(String var1, String var2) {
      this.id = var1;
      this.bfL = var2;
   }

   @Override
   public String getLocalizedName() {
      return "";
   }

   @Override
   public String getId() {
      return this.id;
   }

   @Override
   public List<ahL> getProperties() {
      return this.properties;
   }
}
