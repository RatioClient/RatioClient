package net.badlion.a;
import mc.*;

public enum aCc {
   ADMIN("[ADMIN]", -43691, 6),
   DEV("[DEV]", -43691, 9),
   TECH_SUPPORT_MANAGER("[TECH-SUPPORT_MANAGER]", -43691, 9),
   MANAGER("[MANAGER]", -36461, 8),
   TESTER_MANAGER("[TEST-MANAGER]", -14629776, 11),
   EVENTS_SENIOR("[SR-EVENTS]", -5701463, 26),
   SUGGESTIONS_SENIOR("[SR-SUGGESTIONS]", -5701463, 27),
   COMMUNITY_MANAGER_SENIOR("[SR-COMMUNITY-MANAGER]", -5701463, 51),
   SENIOR("[SENIOR]", -5701463, 5),
   SENIOR_TECH_SUPPORT("[SR-TECH-SUPPORT]", -5701463, 22),
   SENIOR_TESTER("[SR-TESTER]", -14629776, 23),
   CLIENT_MOD("[STAFF]", -12146178, 4),
   TECH_SUPPORT("[TECH-SUPPORT]", -12146178, 21),
   EVENTS("[EVENTS]", -12146178, 25),
   SUGGESTIONS("[SUGGESTIONS]", -12146178, 28),
   COMMUNITY_MANAGER("[COMMUNITY-MANAGER]", -12146178, 50),
   TESTER("[TESTER]", -14629776, 12),
   TRIAL("[TRIAL]", -7216244, 7),
   TRANSLATOR("[TRANSLATOR]", -8141057, 10),
   YOUTUBE(true, -393216, 2),
   TWITCH(true, -8375902, 3),
   PREMIUM_PLUS(false, -741078, 39),
   INSIDER(false, -741078, 38),
   NONE;

   private final String tag;
   private final int tagColor;
   private final boolean hover;
   private final String hoverMessage = LC.cW("Click to see my channel!");
   private final gN textureKey;

   private aCc() {
      this("", -8026747);
   }

   private aCc(boolean var3, int var4) {
      this("", -8026747, var4, var3);
   }

   private aCc(boolean var3, int var4, int var5) {
      this("", var4, var5, var3);
   }

   private aCc(boolean var3) {
      this("", -8026747, -1, var3);
   }

   private aCc(String var3, int var4) {
      this(var3, var4, -1);
   }

   private aCc(String var3, int var4, int var5) {
      this(var3, var4, var5, false);
   }

   private aCc(String var3, int var4, int var5, boolean var6) {
      this.tag = var3;
      this.tagColor = var4;
      this.hover = var6;
      if (var5 != -1) {
         this.textureKey = gO.b("chat-icon-" + this.name(), "blc/textures/cosmetics/insider_nametag/" + var5 + aCX.getExtension()).oN();
      } else {
         this.textureKey = null;
      }
   }

   public gN getTextureKey() {
      return this.textureKey;
   }

   public String getTag() {
      return this.tag;
   }

   public int getTagColor() {
      return this.tagColor;
   }

   public boolean isHover() {
      return this.hover;
   }

   public String getHoverMessage() {
      return LC.translate(this.hoverMessage);
   }
}
