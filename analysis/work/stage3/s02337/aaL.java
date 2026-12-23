package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

public class aaL extends Ys {
   private static final Pattern aTs = Pattern.compile("The game starts in (\\d+) second(s?)!");
   @aBP
   private MutableFloat sendAt = new MutableFloat(5.0F);
   @aBP
   private final List<aaL.a> customMessages = new ArrayList<>();
   @aBP
   private final MutableBoolean useCustomMessages = new MutableBoolean(false);
   @aBP
   private aaL.b orderType = aaL.b.SMART;
   private transient int aTm = 0;
   private transient boolean aTt = false;

   public aaL() {
      super(LC.cW("AutoGL"), LC.cW("Send a good luck message to your opponent(s) automatically before a match"), false, Yv.HYPIXEL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(100, 58);
      this.names.add("Hypixel");
      this.forceAddMod = true;
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cor);
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.HYPIXEL_CHANGE_LOCATION);
   }

   @Override
   public void reset() {
      this.sendAt.setValue(5.0F);
      this.customMessages.clear();
      this.aTm = 0;
      this.useCustomMessages.setFalse();
      this.orderType = aaL.b.SMART;
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (!this.aTt && var1 instanceof eO) {
         eO var2 = (eO)var1;
         String var3 = var2.kE().ajp();
         Matcher var4 = aTs.matcher(var3);
         if (var4.matches()) {
            int var5 = Integer.parseInt(var4.group(1));
            int var6 = this.sendAt.intValue();
            if (var5 <= var6 || var6 == 0 && var5 == 1) {
               this.sendMessage();
               this.aTt = true;
            }
         }
      } else if (var1 instanceof fj) {
         this.aTt = false;
      }

      super.onEvent(var1);
   }

   private void sendMessage() {
      String var1 = "";
      if (this.useCustomMessages.isTrue() && !this.customMessages.isEmpty()) {
         switch (this.orderType) {
            case SMART:
               var1 = this.customMessages.get(this.aTm++).getMessage();
               this.aTm = this.aTm % this.customMessages.size();
               break;
            case RANDOM:
               var1 = this.customMessages.get(ThreadLocalRandom.current().nextInt(this.customMessages.size())).getMessage();
         }
      }

      if (var1.isEmpty()) {
         var1 = "gl";
      }

      db.minecraft.UP().dP("/achat " + var1);
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.GENERAL);
      var4.a(
         new Zl(
            LC.b("Send At"),
            LC.b("Example: a value of 15 means the message is sent{0}when the game start timer is at 15 seconds.", "\n"),
            this.sendAt,
            0.0F,
            15.0F,
            5.0F
         ),
         new Zh(LC.b("Custom Messages"), this.useCustomMessages, this.refreshSettingsPageCallback())
      );
      if (this.useCustomMessages.isTrue()) {
         var4.a(new Ze<>(LC.b("Custom Message Order"), this.orderType, aaL.b.values(), var1x -> this.orderType = var1x, aaL.b::getName));
         var4.a(LC.b("Add AutoGL Message"), () -> {
            this.customMessages.add(new aaL.a("gl", "gl"));
            this.refreshSettingsPage();
         });
         if (!this.customMessages.isEmpty()) {
            var4.b(
               "",
               new FC(
                  this,
                  var2,
                  this.customMessages,
                  var1x -> {
                     if (var1x instanceof aaL.a) {
                        this.customMessages.remove(var1x);
                        this.aTm = 0;
                     }
                  },
                  (var1x, var2x) -> {
                     if (!(var1x instanceof aaL.a)) {
                        return Collections.emptyList();
                     } else {
                        aaL.a var3x = (aaL.a)var1x;
                        return Collections.singletonList(
                           new zt()
                              .bT("mod-list-options-option-sub-option-anchor")
                              .h(var2x - 20.0F, 30.0F, var2x - 20.0F, 300.0F)
                              .d(
                                 new zu[]{
                                    new Ah(LC.b("Message")).bT("mod-list-options-option-sub-option-label"),
                                    ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
                                       .f("mod-list-options-option-sub-option-input-container-text")
                                       .z(var1xx -> {
                                          var3x.setMessage(var1xx);
                                          var3x.setName(var1xx);
                                       })
                                       .A(this.refreshSettingsPageCallback())
                                       .ck(var3x.getMessage())
                                       .bk(32)
                                 }
                              )
                        );
                     }
                  }
               )
            );
         }
      }

      return var3.r(this);
   }

   @aBN
   private static class a extends aHe {
      private String message;

      public a(String var1, String var2) {
         super(var1, true);
         this.message = var2;
      }

      @Override
      public String apv() {
         return super.getName();
      }

      public String getMessage() {
         return this.message;
      }

      public void setMessage(String var1) {
         this.message = var1;
      }
   }

   private static enum b {
      SMART(LC.cW("Smart")),
      RANDOM(LC.cW("Random"));

      private final String name;

      private b(String var3) {
         this.name = var3;
      }

      public String getName() {
         return LC.translate(this.name);
      }
   }
}
