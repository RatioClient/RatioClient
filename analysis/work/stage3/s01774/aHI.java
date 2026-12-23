package net.badlion.a;
import mc.*;

import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import net.badlion.clientcommon.util.Pair;

public class aHI {
   private String title;
   private String description;
   private String texture;
   private aCN textureColor = new aCN(-1);
   private UUID uuid;
   private final List<Pair<String, At.a>> buttons = new ArrayList<>();
   private long cBi = 5000L;
   private boolean closeOnClick = true;

   public aHI lM(String var1) {
      Objects.requireNonNull(var1);
      this.title = var1;
      return this;
   }

   public aHI lN(String var1) {
      Objects.requireNonNull(var1);
      this.description = var1;
      return this;
   }

   public aHI lO(String var1) {
      Objects.requireNonNull(var1);
      this.texture = var1;
      return this;
   }

   public aHI N(aCN var1) {
      Objects.requireNonNull(var1);
      this.textureColor = var1;
      return this;
   }

   public aHI N(UUID var1) {
      Objects.requireNonNull(var1);
      this.uuid = var1;
      return this;
   }

   public aHI a(aHH.a var1) {
      Objects.requireNonNull(var1);
      this.texture = var1.getTexture().nz();
      this.textureColor = var1.getTextureColor();
      return this;
   }

   public aHI e(String var1, At.a var2) {
      Objects.requireNonNull(var1);
      Objects.requireNonNull(var2);
      this.buttons.add(Pair.of(var1, var2));
      return this;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public aHI a(String var1, aHG var2, String var3) {
      Objects.requireNonNull(var2);
      Objects.requireNonNull(var3);
      switch (var2) {
         case OPEN_URL:
            aHJ var6 = new aHJ(this, var3);
            this.buttons.add(Pair.of(Strings.isNullOrEmpty(var1) ? LC.b("Open URL") : var1, var6));
            break;
         case RUN_COMMAND:
            aHL var5 = new aHL(this, var3);
            this.buttons.add(Pair.of(Strings.isNullOrEmpty(var1) ? LC.b("Run command") : var1, var5));
            break;
         case SUGGEST_COMMAND:
            aHM var4 = new aHM(this, var3);
            this.buttons.add(Pair.of(Strings.isNullOrEmpty(var1) ? LC.b("Suggest command") : var1, var4));
      }

      return this;
   }

   public aHI aC(long var1) {
      this.cBi = var1;
      return this;
   }

   public aHI hw(boolean var1) {
      this.closeOnClick = var1;
      return this;
   }

   public aHH byS() {
      if (this.title == null) {
         throw new RuntimeException("Title of notification cannot be null!");
      } else if (this.description == null) {
         throw new RuntimeException("Description of notification cannot be null!");
      } else if (this.texture == null && this.uuid == null) {
         throw new RuntimeException("Texture/Head of notification cannot be null!");
      } else {
         return new aHH(this.title, this.description, this.texture, this.textureColor, this.uuid, this.buttons, this.cBi, this.closeOnClick);
      }
   }

   public static aHI b(aHH.a var0, String var1, String var2) {
      return new aHI().a(var0).lM(var1).lN(var2);
   }
}
