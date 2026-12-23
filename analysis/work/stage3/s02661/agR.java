package net.badlion.a;
import mc.*;

import java.util.UUID;

public class agR {
   private final UUID uuid;
   private final String bek;
   private String name;

   public agR(UUID var1, String var2) {
      this.uuid = var1;
      this.bek = var2;
   }

   public agR(UUID var1, String var2, String var3) {
      this.uuid = var1;
      this.bek = var2;
      this.name = var3;
   }

   public UUID getUuid() {
      return this.uuid;
   }

   public String getFileExtension() {
      return this.bek;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         agR var2 = (agR)var1;
         return this.uuid.equals(var2.uuid);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.uuid.hashCode();
   }

   @Override
   public String toString() {
      return "ReplayAssetEntry{uuid=" + this.uuid + ", fileExtension='" + this.bek + '\'' + ", name='" + this.name + '\'' + '}';
   }
}
