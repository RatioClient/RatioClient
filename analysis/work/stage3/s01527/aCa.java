package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum aCa {
   KAPPA(":kappa:", "blc/textures/emotes/kappa.png", 40, 40),
   GAPPLE(":gapple:", "blc/textures/emotes/gapple.png", 40, 40),
   GG(":gg:", "blc/textures/emotes/gg.png", 40, 40),
   HYPE(":hype:", "blc/textures/emotes/hype.png", 40, 40),
   LION_HAPPY(":lionhappy:", "blc/textures/emotes/lionhappy.png", 40, 40),
   LION_JOY(":lionjoy:", "blc/textures/emotes/lionjoy.png", 40, 40),
   LION_LOL(":lionlol:", "blc/textures/emotes/lionlol.png", 40, 40),
   LION_SAD(":lionsad:", "blc/textures/emotes/lionsad.png", 40, 40),
   LION_TEAR(":liontear:", "blc/textures/emotes/liontear.png", 40, 40),
   POTION(":potion:", "blc/textures/emotes/potion.png", 40, 40),
   SWORD(":sword:", "blc/textures/emotes/sword.png", 40, 40);

   private WJ resourceLocation;
   private String syntax;
   private int height;
   private int width;
   private static Map<String, aCa> syntaxMapping = new HashMap<>();
   private static Pattern pattern = Pattern.compile(":[a-zA-Z0-9_-]+:");

   private aCa(String var3, String var4, int var5, int var6) {
      this.syntax = var3;
      this.resourceLocation = db.jd.dY(var4);
      this.height = var5;
      this.width = var6;
   }

   public WJ getResourceLocation() {
      return this.resourceLocation;
   }

   public String getSyntax() {
      return this.syntax;
   }

   public int getHeight() {
      return this.height;
   }

   public int getWidth() {
      return this.width;
   }

   public static aCa getBySyntax(String var0) {
      return syntaxMapping.get(var0);
   }

   public static aCa getFromWord(String var0) {
      Matcher var1 = pattern.matcher(var0);
      return var1.find() ? syntaxMapping.get(var1.group()) : null;
   }

   static {
      for (aCa var3 : values()) {
         syntaxMapping.put(var3.syntax, var3);
      }
   }
}
