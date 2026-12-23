package net.badlion.a;
import mc.*;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@aBN
public class aze {
   private final boolean muted;
   private final boolean deafen;
   @SerializedName("extra_data")
   private final String extraDataJsonString;
   private transient net.badlion.a.aze.a parsedExtraDataObject;

   public aze(boolean var1, boolean var2, String var3) {
      this.muted = var1;
      this.deafen = var2;
      this.extraDataJsonString = var3;
      this.parsedExtraDataObject = null;
   }

   aze(net.badlion.a.aze.a var1) {
      this.muted = false;
      this.deafen = false;
      this.extraDataJsonString = null;
      this.parsedExtraDataObject = var1;
   }

   public String getUsername() {
      return this.parsedExtraDataObject.username;
   }

   public String bnL() {
      return this.parsedExtraDataObject.playerHead;
   }

   boolean bnM() {
      return this.muted;
   }

   boolean bnN() {
      return this.deafen;
   }

   void a(@NotNull net.badlion.a.aze.a var1) {
      this.parsedExtraDataObject = var1;
   }

   @Nullable
   String bnO() {
      return this.extraDataJsonString;
   }

   @aBN
   public static class a {
      private final String username;
      private final String playerHead;

      public a(String var1, String var2) {
         this.username = var1;
         this.playerHead = var2;
      }
   }
}
