package net.badlion.a;
import mc.*;

import java.util.Date;

public class aAi {
   private final String skinName;
   private final Date cpW;
   private final String cpX;
   private final aAi.a cpY;
   private int id;

   public aAi(String var1, Date var2, String var3, aAi.a var4, int var5) {
      this.skinName = var1;
      this.cpW = var2;
      this.cpX = var3;
      this.cpY = var4;
      this.id = var5;
   }

   public String getSkinName() {
      return this.skinName;
   }

   public Date boV() {
      return this.cpW;
   }

   public String boW() {
      return this.cpX;
   }

   public aAi.a boX() {
      return this.cpY;
   }

   public int getId() {
      return this.id;
   }

   public static enum a {
      APPROVED,
      PENDING,
      DENIED;
   }
}
