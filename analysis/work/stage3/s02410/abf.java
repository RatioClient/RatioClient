package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

@aBX(
   bpW = "4.4.2"
)
public class abf extends Ys {
   @aBP
   private final MutableBoolean autoPartyAccept = new MutableBoolean(false);
   @aBP
   private final MutableBoolean autoPartyRequireWhitelist = new MutableBoolean(true);
   @aBP
   private final List<abf.a> autoPartyWhitelist = new ArrayList<>();
   private transient long aUD = -1L;

   public abf() {
      super(LC.cW("Hypixel Utils"), LC.cW("Various features which provide extra Quality of Life on Hypixel."), false, Yv.HYPIXEL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(200, 200);
      this.setSection(ayT.cor);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      super.init();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new alo(new Zh(LC.b("Auto Party Accept"), this.autoPartyAccept, this.refreshSettingsPageCallback()), "sba_item_price", this::refreshSettingsPage)
               .b(this.autoPartyAccept.isTrue(), new Zh(LC.b("Whitelisted Users Only"), this.autoPartyRequireWhitelist, this.refreshSettingsPageCallback()))
               .b(this.autoPartyAccept.isTrue() && this.autoPartyRequireWhitelist.isTrue(), LC.b("Add Auto Party Whitelisted User"), () -> {
                  abf.a var1x = new abf.a("XXXX", "XXXX", null);
                  this.autoPartyWhitelist.add(var1x);
                  this.refreshSettingsPage();
               })
               .a(
                  this.autoPartyAccept.isTrue() && this.autoPartyRequireWhitelist.isTrue() && !this.autoPartyWhitelist.isEmpty(),
                  "",
                  new FC(
                     this,
                     var2 - (db.getInstance().fu().hl() == nd.CENTER ? 20 : 16),
                     this.autoPartyWhitelist,
                     var1x -> {
                        if (var1x instanceof abf.a) {
                           this.autoPartyWhitelist.remove(var1x);
                        }
                     },
                     (var0, var1x) -> {
                        if (!(var0 instanceof abf.a)) {
                           return new ArrayList<>();
                        } else {
                           abf.a var2x = (abf.a)var0;
                           ArrayList var3x = new ArrayList();
                           var3x.add(
                              new zt()
                                 .bT("mod-list-options-option-sub-option-anchor")
                                 .h(var1x - 20.0F, 30.0F, var1x - 20.0F, 300.0F)
                                 .d(
                                    new zu[]{
                                       new Ah(LC.b("Name")).bT("mod-list-options-option-sub-option-label"),
                                       ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
                                          .f("mod-list-options-option-sub-option-input-container-text")
                                          .z(var1xx -> {
                                             var2x.value = var1xx;
                                             var2x.setName(var1xx);
                                          })
                                          .ck(var2x.value)
                                    }
                                 )
                           );
                           return var3x;
                        }
                     }
                  )
               )
         );
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && this.autoPartyAccept.isTrue()) {
         if (var1 instanceof eO) {
            this.v(((eO)var1).kE());
         }

         super.onEvent(var1);
      }
   }

   private void v(Xl var1) {
      String var2 = WY.getTextWithoutFormattingCodes(var1.ajo());
      if (var2 != null) {
         for (Xl var4 : var1.ajr()) {
            if (var4.ajw().ajM() != null) {
               long var5 = System.currentTimeMillis();
               if (var5 - this.aUD < 1000L) {
                  return;
               }

               String var7 = var4.ajw().ajM().getValue();
               if (this.autoPartyAccept.isTrue() && var7.contains("/party accept")) {
                  String var8 = var7.replace("/party accept ", "");
                  boolean var9 = false;
                  if (this.autoPartyRequireWhitelist.isTrue()) {
                     var9 = this.autoPartyWhitelist.stream().noneMatch(var1x -> var1x.isEnabled() && var1x.value.equalsIgnoreCase(var8));

                     for (abf.a var11 : this.autoPartyWhitelist) {
                        if (var11.isEnabled() && var11.value.equalsIgnoreCase(var8)) {
                           var9 = false;
                           break;
                        }
                     }
                  }

                  if (!var9) {
                     db.minecraft.UP().dP("/party accept " + var8);
                     this.aUD = var5;
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean isEnabled() {
      return db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA() && super.isEnabled();
   }

   @Override
   public void reset() {
      this.autoPartyAccept.setFalse();
      this.autoPartyRequireWhitelist.setTrue();
      this.autoPartyWhitelist.clear();
      super.reset();
   }

   private static class a extends aHe {
      @aBP
      private String value;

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
}
