package net.badlion.a;
import mc.*;

import java.util.Map;

@aBN
public class afK {
   private String name;
   private Map<String, afL> gameModesByName;
   private String gameIcon;
   private String imageUrl;

   public afK() {
   }

   public afK(String var1, Map<String, afL> var2, String var3, String var4) {
      this.name = var1;
      this.gameModesByName = var2;
      this.gameIcon = var3;
      this.imageUrl = var4;
   }

   public String getName() {
      return this.name;
   }

   public Map<String, afL> axY() {
      return this.gameModesByName;
   }

   public String axZ() {
      return afN.b(this);
   }

   public String aya() {
      return this.gameIcon;
   }

   public String yQ() {
      return this.imageUrl;
   }

   public void fY(String var1) {
      this.imageUrl = var1;
   }
}
