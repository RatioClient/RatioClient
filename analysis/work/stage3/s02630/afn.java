package net.badlion.a;
import mc.*;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;

public class afn extends Ys {
   private static final Pattern bbf = Pattern.compile("Sending to server (?<lobbyName>([a-zA-Z0-9])+)(...|!)");
   private static final Pattern bbg = Pattern.compile("Request join for Hub (\\#[0-9]+ \\()?(mini|mega)[0-9]+[A-Z]\\)?(...|!)");
   private static final Pattern bbh = Pattern.compile("Sending you to (mini|mega)[0-9]+[A-Z](...|!)");
   private static final Pattern bbi = Pattern.compile(".*➤ .*'(?<detectedName>[a-zA-Z0-9_]+)'.*");
   private static final Pattern bbj = Pattern.compile(".*:\\n.*§l(?<detectedName>[a-zA-Z0-9_]+)§r\\n.*");
   @aBP
   public static final aft wordManager = new aft();
   @aBP
   public static final afr skinManager = new afr();
   @aBP
   public static final afo nickManager = new afo();
   @aBP
   public MutableBoolean hideNames = new MutableBoolean(true);
   @aBP
   public MutableBoolean hideOtherNames = new MutableBoolean(true);
   @aBP
   public MutableBoolean hideOwnName = new MutableBoolean(true);
   @aBP
   public MutableBoolean hideSkins = new MutableBoolean(false);
   @aBP
   public MutableBoolean hideOtherSkins = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.12"
   )
   public MutableBoolean hideNpcSkins = new MutableBoolean(false);
   @aBP
   public MutableBoolean usePlayerSkinForAll = new MutableBoolean(false);
   @aBP
   public MutableBoolean useRealSkinForSelf = new MutableBoolean(true);
   @aBP
   public MutableBoolean hideLobbyID = new MutableBoolean(true);
   @aBP
   public String prefix = "Player-";
   @aBP
   public String suffix = "";
   @aBP
   @aBX(
      bpW = "3.10"
   )
   public String selfName = "";
   private transient Zr bbk;
   private transient String bbl = "";

   public afn() {
      super(LC.cW("Nick Hider"), LC.cW("Hide your nick and skins on Hypixel"), false, Yv.HYPIXEL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(80, 80);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991239-NickHider-Mod");
      this.names.add("Hypixel");
      this.addModCredits(
         new Yu(LC.cW("Created by Sk1er"))
            .a(Yu.a.TWITTER, "https://twitter.com/Sk1er_")
            .a(Yu.a.YOUTUBE, "https://www.youtube.com/channel/UCupmKYprhkHcb5DJyRgA3zw")
      );
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cor);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      super.init();
      wordManager.init();
      nickManager.reset();
      this.fO(this.selfName);
   }

   @Override
   public void reset() {
      this.hideNames.setValue(true);
      this.hideSkins.setValue(false);
      this.hideOtherNames.setValue(true);
      this.hideOwnName.setValue(true);
      this.hideOtherSkins.setValue(true);
      this.hideNpcSkins.setValue(true);
      this.usePlayerSkinForAll.setValue(false);
      this.useRealSkinForSelf.setValue(true);
      this.hideLobbyID.setValue(true);
      this.prefix = "Player-";
      this.suffix = "";
      this.selfName = "";
      nickManager.reset();
      super.reset();
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      nickManager.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.GENERAL);
      var4.a(
         new alo(LC.b("Name Hiding"), "nick_hider_names", this::refreshSettingsPage)
            .b(
               new alo(new Zh(LC.b("Hide Names"), this.hideNames, this.refreshSettingsPageCallback()), "nick_hider_names_hidenames", this::refreshSettingsPage)
                  .b(
                     this.hideNames.isTrue(),
                     new Zh(LC.b("Hide Other Names"), this.hideOtherNames, var0 -> nickManager.reset()),
                     new alo(new Zh(LC.b("Hide Your Name"), LC.b("Hides your real name."), this.hideOwnName, var1x -> {
                           nickManager.reset();
                           this.refreshSettingsPage();
                        }), "nick_hider_names_hidenames_hideown", this::refreshSettingsPage)
                        .b(
                           this.hideOwnName.isTrue(),
                           this.bbk = new Zr(LC.b("Custom Name"), LC.b("Set a custom name for yourself. Will be ignored if empty."), this.selfName, null)
                              .P(this::fO)
                        ),
                     new alo(LC.b("Prefix And Suffix"), "nick_hider_names_presuffix", this::refreshSettingsPage)
                        .b(
                           new Zr(LC.b("Prefix"), this.prefix, null).P(var1x -> this.k(var1x, false)),
                           new Zr(LC.b("Suffix"), this.suffix, null).P(var1x -> this.k(var1x, true))
                        )
                  )
            ),
         new alo(new Zh(LC.b("Hide Skins"), this.hideSkins, this.refreshSettingsPageCallback()), "nick_hider_hideskins", this::refreshSettingsPage)
            .b(
               this.hideSkins.isTrue(),
               new Zh(LC.b("Hide NPC Skins"), this.hideNpcSkins),
               new Zh(LC.b("Use Own Skin For All"), this.usePlayerSkinForAll),
               new Zh(LC.b("Use Real Skin For Self"), LC.b("Only reveals your own skin."), this.useRealSkinForSelf)
            ),
         new alo(LC.b("Other"), (MutableBoolean)null, null).b(new Zh(LC.b("Hide Hypixel Lobby ID"), this.hideLobbyID))
      );
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT) {
         nickManager.a(this);
      }

      if (var1 instanceof eO) {
         String var2 = ((eO)var1).kE().ajo();
         if (this.hideLobbyID.booleanValue() && (bbf.matcher(var2).matches() || bbh.matcher(var2).matches() || bbg.matcher(var2).matches())) {
            var1.setCancelled(true);
         }

         if (var2.startsWith("You are now nicked as ")) {
            var1.setCancelled(true);
         }
      }

      super.onEvent(var1);
   }

   public Pair<String, Xl> x(Xl var1) {
      Pair var2 = null;
      String var3 = var1.ajo();
      String var4 = "";
      Xl var5 = null;
      Matcher var6 = bbi.matcher(var3);
      if (!var6.find()) {
         var6 = bbj.matcher(var3);
         if (!var6.find()) {
            if (this.bbl.isEmpty()) {
               return var2;
            }

            var4 = this.bbl;
            this.bbl = "";
         }
      }

      if (var4.isEmpty()) {
         var4 = var6.group("detectedName");
         if (!var4.isEmpty()) {
            this.bbl = var4;
         }
      }

      if (!var4.isEmpty()) {
         for (Xl var8 : var1.ajr()) {
            if (var8.ajo().contains(var4)) {
               var5 = var8;
               break;
            }
         }

         var2 = new Pair<>(var4, var5);
      }

      return var2;
   }

   private void k(String var1, boolean var2) {
      if (var1.equalsIgnoreCase(db.minecraft.UP().getName())) {
         db.getInstance().fJ().a(new aHI().lM(LC.b("Nick Hider")).lN(LC.b("You cannot set your actual username as a suffix or prefix")).a(aHH.a.ERROR).byS());
      } else {
         if (var1.length() > 8) {
            var1 = var1.substring(0, 8);
         }

         if (var2) {
            this.suffix = var1;
         } else {
            this.prefix = var1;
         }

         nickManager.reset();
      }
   }

   private void fO(String var1) {
      if (var1 != null && !var1.trim().isEmpty()) {
         if (var1.length() > 16) {
            var1 = var1.substring(0, 16);
         }

         String var2 = var1;
         db.jp.l(() -> {
            HttpGet var2x = new HttpGet("https://api.mojang.com/users/profiles/minecraft/" + var2);
            String var3 = null;

            try {
               CloseableHttpResponse var4 = net.badlion.clientcommon.util.x.bAs().execute(var2x);
               Throwable var5 = null;

               try {
                  if (var4.getStatusLine().getStatusCode() == 200) {
                     UP var6 = db.minecraft.UP();
                     if (var6 != null && !var6.getName().equals(var2)) {
                        var3 = LC.b("Cannot use existing username");
                     }
                  }
               } catch (Throwable var15) {
                  var5 = var15;
                  throw var15;
               } finally {
                  if (var4 != null) {
                     if (var5 != null) {
                        try {
                           var4.close();
                        } catch (Throwable var14) {
                           var5.addSuppressed(var14);
                        }
                     } else {
                        var4.close();
                     }
                  }
               }
            } catch (Exception var17) {
               var17.printStackTrace();
               var3 = var17.getMessage();
            }

            String var18 = var3;
            db.minecraft.q(() -> {
               if (var18 != null) {
                  db.getInstance().fJ().a(new aHI().lM(LC.b("Nick Hider")).lN(LC.b("Failed to set custom name: {0}", var18)).a(aHH.a.ERROR).byS());
                  this.selfName = "";
               } else {
                  this.selfName = var2;
               }

               if (this.bbk != null) {
                  EC var3x = this.bbk.aoW().get();
                  if (var3x != null) {
                     var3x.cf(this.selfName);
                  }
               }

               nickManager.reset();
            });
         });
      } else {
         this.selfName = "";
         nickManager.reset();
      }
   }

   public boolean y(Xl var1) {
      return this.isEnabled() && this.hideLobbyID.isTrue() && var1.ajo().contains("Server: ");
   }
}
