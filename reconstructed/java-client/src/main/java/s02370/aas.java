package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aas extends Ys {
   static boolean eC(boolean var0) {
      aTe = var0;
      return var0;
   }

   static boolean eD(boolean var0) {
      aTd = var0;
      return var0;
   }

   static boolean apr() {
      return aTe;
   }

   static java.util.List aps() {
      return aTc;
   }

   static java.util.List apt() {
      return aTb;
   }

   static boolean apu() {
      return aTd;
   }


   static List a(aas var0) {
      return var0.blockList;
   }

   private static final List<String> aTb = new ArrayList<>();
   private static final List<aas.b> aTc = new ArrayList<>();
   private static boolean aTd = false;
   private static boolean aTe = false;
   @aBP
   private final MutableBoolean showMessages = new MutableBoolean(true);
   @aBP
   private final List<aas.a> blockList = new ArrayList<>();

   public aas() {
      super(LC.cW("Auto Friend"), LC.cW("Automatically accept friend requests on Hypixel"), false, Yv.HYPIXEL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(80, 78);
      this.addModCredits(
         new Yu(LC.cW("Created by 2pi"))
            .a(Yu.a.YOUTUBE, "https://www.youtube.com/channel/UC5s1lD3r5ofBnypQUonjcRg")
            .a(Yu.a.TWITTER, "https://twitter.com/2_P_I")
      );
      this.names.add("Hypixel");
      this.setSection(ayT.cor);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      super.init();
   }

   @Override
   public void reset() {
      this.showMessages.setValue(true);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL).a(new Zh(LC.b("Show Messages"), this.showMessages));
      String var4 = LC.b("Add Blocklisted User");
      var3.a(YJ.GENERAL).b(var4, ((AO)new AO(var4).bT("mod-option-button")).f(new aat(this)));
      if (!this.blockList.isEmpty()) {
         var3.fg(LC.b("Edit Users")).b("", new FC(this, var2, this.blockList, new aau(this), new aav(this)));
      }

      String var5 = LC.b("See Recently Added Users");
      var3.a(YJ.GENERAL).b(var5, ((AO)new AO(var5).bT("mod-option-button")).f(new aax(this)));
      var3.a(YJ.GENERAL).b("", new FC(this, var2, aTc, new aay(this), null));
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && var1 instanceof eO && db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA() && this.u(((eO)var1).kE())) {
         var1.setCancelled(true);
      }

      super.onEvent(var1);
   }

   private boolean u(Xl var1) {
      String var2 = WY.getTextWithoutFormattingCodes(var1.ajo());
      if (var2 != null) {
         for (Xl var4 : var1.ajr()) {
            if (var4.ajw() != null && var4.ajw().ajM() != null && var4.ajw().ajM().ZI()) {
               String var5 = var4.ajw().ajM().getValue();
               if (var5.contains("/f accept")) {
                  String var6 = var5.replace("/f accept ", "");
                  boolean var7 = false;

                  for (aas.a var9 : this.blockList) {
                     if (var9.isEnabled() && var9.value.equalsIgnoreCase(var6)) {
                        var7 = true;
                        break;
                     }
                  }

                  if (!var7) {
                     db.minecraft.UP().dP("/friend accept " + var6);
                     aTb.add(var6);
                  }

                  if (!this.showMessages.isTrue()) {
                     return true;
                  }
               }
            }
         }

         if (!this.showMessages.isTrue()) {
            String var10 = var1.ajq();
            return var2.contains(" removed you from their friends list!")
               || var2.startsWith("You are now friends with ")
               || var10.startsWith("§9§m-----------------------------------------------------");
         }
      }

      return false;
   }

   static class a  extends aHe {
      @aBP
      private String value;

      static String a(a var0) {
         return var0.value;
      }

      static String a(a var0, String var1) {
         var0.value = var1;
         return var1;
      }

      private a(String var1, String var2) {
         super(var1, true);
         this.value = var2;
      }

      @Override
      public String apv() {
         return super.getName();
      }

      @Override
      public String getName() {
         return this.value;
      }
   }

   static class b  extends aHe {
      private b(String var1) {
         super(var1, true);
      }

      b(String var1, aat var2) {
         this(var1);
      }

      @Override
      public boolean isEnabled() {
         return true;
      }

      @Override
      public String apv() {
         return super.getName();
      }
   }
}
