package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.UUID;
import net.badlion.clientcommon.util.Pair;

public class aHH {
   private String title;
   private String description;
   private String texture;
   private aCN textureColor;
   private UUID uuid;
   private List<Pair<String, At.a>> buttons;
   private Long cBh;
   private boolean closeOnClick;

   public aHH(String var1, String var2, String var3, aCN var4, UUID var5, List<Pair<String, At.a>> var6, long var7, boolean var9) {
      this.title = var1;
      this.description = var2;
      this.texture = var3;
      this.textureColor = var4;
      this.uuid = var5;
      this.buttons = var6;
      this.cBh = var7;
      this.closeOnClick = var9;
   }

   public String getTitle() {
      return this.title;
   }

   public String getDescription() {
      return this.description;
   }

   public String getTexture() {
      return this.texture;
   }

   public aCN getTextureColor() {
      return this.textureColor;
   }

   public UUID getUuid() {
      return this.uuid;
   }

   public List<Pair<String, At.a>> byP() {
      return this.buttons;
   }

   public Long byQ() {
      return this.cBh;
   }

   public boolean byR() {
      return this.closeOnClick;
   }

   public static enum a {
      ERROR(gP.uT, new aCN(-2342848)),
      WARNING(gP.uT, new aCN(-741078)),
      SUCCESS(gP.uU, new aCN(-16725194)),
      INFO(gP.uV, new aCN(-14826497));

      private final gN texture;
      private final aCN textureColor;

      private a(gN var3, aCN var4) {
         this.texture = var3;
         this.textureColor = var4;
      }

      public gN getTexture() {
         return this.texture;
      }

      public aCN getTextureColor() {
         return this.textureColor;
      }
   }
}
