package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.LC;
import net.badlion.a.UW;
import net.badlion.a.Vq;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.aIU;
import net.badlion.a.aIV;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.bq;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class O extends bF {
   private static final Logger LOGGER = LogManager.getLogger(O.class);

   public O() {
      super("Heart Of The Mountain Showcase", "", true);
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      db.minecraft.Vl().a(new O.b());
   }

   @Override
   public void onEvent(Event var1) {
      super.onEvent(var1);
   }

   private void a(aIV var1, String var2) {
      Map var3 = var1.data.crystals;
      Xl var4 = net.badlion.clientcommon.util.ab.a(
         net.badlion.clientcommon.util.ab.a(LC.b("HOTM Data for: ") + var2, WY.DARK_AQUA),
         net.badlion.clientcommon.util.ab.bAZ(),
         net.badlion.clientcommon.util.ab.a(LC.b("Level "), WY.GOLD),
         net.badlion.clientcommon.util.ab.a(Integer.toString(var1.data.currentLevel), WY.LIGHT_PURPLE)
      );
      Xl var5 = net.badlion.clientcommon.util.ab.mr(WY.DARK_GREEN + LC.b("Tree Perks: {0}(Hover)", WY.GRAY));
      db.minecraft.UP().f(var4);
      Xl var6 = net.badlion.clientcommon.util.ab.bBa();
      Map var7 = var1.data.treePerks;
      boolean var8 = true;

      for (O.c var12 : O.c.values()) {
         Object var13 = var7.get(var12.id);
         if (var13 != null) {
            int var14 = (int)((Double)var13).doubleValue();
            if (var14 > 0) {
               if (!var8) {
                  var6.s(net.badlion.clientcommon.util.ab.bAZ());
               } else {
                  var8 = false;
               }

               var6.s(net.badlion.clientcommon.util.ab.a(LC.translate(var12.name), WY.GREEN));
               var6.s(net.badlion.clientcommon.util.ab.a(": ", WY.GRAY));
               var6.s(net.badlion.clientcommon.util.ab.a(Integer.toString(var14), WY.DARK_AQUA));
            }
         }
      }

      var5.b(UW.a.SHOW_TEXT, var6);
      db.minecraft.UP().f(var5);
      StringBuilder var15 = new StringBuilder();
      var15.append(LC.b("{0}Crystals:", "§d")).append("\n");

      for (O.a var20 : O.a.values()) {
         aIV.a var21 = (aIV.a)var3.get(var20.toString().toLowerCase());
         if (var21 != null) {
            var15.append("§3 - ").append(var20.color).append(LC.translate(var20.name)).append("(").append(var21.totalPlaced).append(") §3- §a");
            if (var21.state.equals("FOUND")) {
               var15.append(LC.b("Found!"));
            } else {
               var15.append(LC.b("Not Found!"));
            }

            if (!var20.equals(O.a.RUBY_CRYSTAL)) {
               var15.append("\n");
            }
         }
      }

      db.minecraft.UP().f(net.badlion.clientcommon.util.ab.mr(var15.toString()));
      String var17 = WY.GREEN
         + LC.b("Powder")
         + WY.GOLD
         + "["
         + WY.GREEN
         + LC.b("Available")
         + "§6/§b"
         + LC.b("Total")
         + WY.GOLD
         + "§6]:\n§3 - "
         + WY.DARK_GREEN
         + LC.b("Mithril: ")
         + WY.GOLD
         + "§6[§a"
         + var1.data.powder.mithril
         + "§6/§b"
         + var1.data.powder.totalMithril
         + "§6]\n§3 - "
         + WY.LIGHT_PURPLE
         + LC.b("Gemstone: ")
         + "§6[§a"
         + var1.data.powder.gemstones
         + "§6/§b"
         + var1.data.powder.totalGemstones
         + "§6]";
      db.minecraft.UP().f(net.badlion.clientcommon.util.ab.mr(var17));
   }

   public static aIV i(UUID var0, String var1) {
      aIU var2 = new aIU();
      var2.uuid = var0;
      LOGGER.debug("Checking HOTM Data for player: " + var1);
      String var3 = db.iR.toJson(var2);
      String var4 = db.getInstance().getWrapper().getHypixelData(var3);
      LOGGER.debug("HOTM Data response: '" + var4 + "'");
      return (aIV)db.iR.fromJson(var4, aIV.class);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && asw.isOnSkyblock();
   }

   public static enum a {
      JADE_CRYSTAL(
         LC.cW("Jade Crystal"),
         "§a",
         "Fine Jade Gemstone",
         "7fc6225b-8faf-4bf1-8625-476dd538fdd1",
         "b28f1c0c5092e12d33770df45c5845a9610886039b34abe93a16c5e942dfc8e4"
      ),
      AMBER_CRYSTAL(
         LC.cW("Amber Crystal"),
         "§6",
         "Fine Amber Gemstone",
         "bffcdd29-b612-4026-b5d1-02b6e5a4e0fc",
         "4b1cce22de19ed6727abc5e6c2d57864c871a44c956bbe2eb3960269b686b8b3"
      ),
      TOPAZ_CRYSTAL(
         LC.cW("Topaz Crystal"),
         "§e",
         "Fine Topaz Gemstone",
         "4414ab9a-2636-490d-bc24-aa7d899af5ed",
         "92cb6e51c461e7359526bea5e06209cddde7c6469a819f3405cf0a038c159502"
      ),
      SAPPHIRE_CRYSTAL(
         LC.cW("Sapphire Crystal"),
         "§b",
         "Fine Sapphire Gemstone",
         "10d551be-ce4f-4c8e-b55a-4b44d2ee4c3a",
         "36161daa3589ec9c8187459ac36fd4dd2646c040678d3bfacb72a2210c6c801c"
      ),
      AMETHYST_CRYSTAL(
         LC.cW("Amethyst Crystal"),
         "§5",
         "Fine Amethsyt Gemstone",
         "3697f115-0044-4a08-9dd7-2c40e55df19d",
         "7a1ee5ffce04eb7da592d42414ff35e1bf38194d6b82e310dbc6261b47fb9c91"
      ),
      JASPER_CRYSTAL(
         LC.cW("Jasper Crystal"),
         "§d",
         "Fine Jasper Gemstone",
         "b51dfe76-1866-4e90-b057-5f06e87980fd",
         "aac15f6fcf2ce963ef4ca71f1a8685adb97eb769e1d11194cbbd2e964a88978c"
      ),
      RUBY_CRYSTAL(
         LC.cW("Ruby Crystal"),
         "§4",
         "Fine Ruby Gemstone",
         "0b38240f-b243-4705-8935-aa01277e8ce5",
         "e672959028f274b379d430f068f0f15a4f793eac12afb94ae0b4e50cf895df0f"
      ),
      ONYX_CRYSTAL(
         LC.cW("Onyx Crystal"),
         "§f",
         "Fine Onyx Gemstone",
         "b343ff62-cfcf-4859-97ff-d07e5307df2a",
         "787a326331fe27f7ee074f97727604c495f95c378121302e879e1f40ba4d20a8"
      ),
      OPAL_CRYSTAL(
         LC.cW("Opal Crystal"),
         "§c",
         "Fine Opal Gemstone",
         "3f66d84e-e4cd-4fa1-abdc-c536163c88ea",
         "ad798e20a47d251a9e33d40332973c7189ac1550760ba25c4b956c9159364568"
      ),
      AQUAMARINE_CRYSTAL(
         LC.cW("Aquamarine Crystal"),
         "§3",
         "Fine Aquamarine Gemstone",
         "fdd6f1ed-fd56-471d-ad65-df1d6a925f8e",
         "2b822b9dc70b9ca20008c332f481cbebb52bd50669ca98a89fd33d1345fa10f2"
      ),
      PERIDOT_CRYSTAL(
         LC.cW("Peridot Crystal"),
         "§2",
         "Fine Peridot Gemstone",
         "a6990dcc-898a-4019-bbc4-25773a36f0e1",
         "fcba7aefc1c4f412868739e2f2c2e651edeb1be25d3c7175e68a05b67506a1ed"
      ),
      CITRINE_CRYSTAL(
         LC.cW("Citrine Crystal"),
         "§6",
         "Fine Citrine Gemstone",
         "49d0e029-6f6f-4759-91fd-f354a91c7c18",
         "ec0ab9c9f35a1bf44de18a0db2aa0ed2ebe8b9faa820307da3638f36a8306536"
      );

      private final String name;
      private final String color;
      private final String skinName;
      private final String skullID;
      private final String textureURL;

      private a(String var3, String var4, String var5, String var6, String var7) {
         this.name = var3;
         this.color = var4;
         this.skinName = var5;
         this.skullID = var6;
         this.textureURL = var7;
      }

      public String getName() {
         return this.name;
      }

      public String getColor() {
         return this.color;
      }

      public String getSkinName() {
         return this.skinName;
      }

      public String getSkullID() {
         return this.skullID;
      }

      public String getTextureURL() {
         return this.textureURL;
      }
   }

   public class b implements Vq.a {
      @Override
      public String getCommandName() {
         return "sbhotm";
      }

      @Override
      public int abK() {
         return 0;
      }

      @Override
      public String abL() {
         return this.getCommandName() + " <Player Name>";
      }

      @Override
      public List<String> abM() {
         return Collections.singletonList("sbhotm");
      }

      @Override
      public void i(String[] var1) {
         db.jp.l(() -> {
            Optional var2 = bq.mz(var1[0]);
            var2.ifPresent(var2x -> {
               UUID var3 = (UUID)var2x.getB();
               aIV var4 = O.i(var3, var1[0]);
               if (var4 != null) {
                  O.this.a(var4, var1[0]);
               }
            });
         });
      }

      @NotNull
      @Override
      public List<String> j(String[] var1) {
         return Collections.emptyList();
      }

      @Override
      public boolean isEnabled() {
         return O.this.isEnabled();
      }
   }

   public static enum c {
      MINING_SPEED(LC.cW("Mining Speed"), "mining_speed"),
      MINING_SPEED_BOOST(LC.cW("Mining Speed Boost"), "mining_speed_boost"),
      TITANIUM_INSANIUM(LC.cW("Titanium Insanium"), "titanium_insanium"),
      MINING_FORTUNE(LC.cW("Mining Fortune"), "mining_fortune"),
      QUICK_FORGE(LC.cW("Quick Forge"), "forge_time"),
      PICKOBULUS(LC.cW("Pickobulus"), "pickaxe_toss"),
      LUCK_OF_THE_CAVE(LC.cW("Luck of the Cave"), "random_event"),
      DAILY_POWDER(LC.cW("Daily Powder"), "daily_powder"),
      CRYSTALLIZED(LC.cW("Crystallized"), "crystallized"),
      SKY_MALL(LC.cW("Sky Mall"), "daily_effect"),
      MINING_MADNESS(LC.cW("Mining Madness"), "mining_madness"),
      SEASONED_MINEMAN(LC.cW("Seasoned Mineman"), "mining_experience"),
      EFFICIENT_MINER(LC.cW("Efficient Miner"), "efficient_miner"),
      ORBITER(LC.cW("Orbiter"), "orbiter"),
      FRONT_LOADED(LC.cW("Front Loaded"), "front_loaded"),
      PRECISION_MINING(LC.cW("Precision Mining"), "precision_mining"),
      GOBLIN_KILLER(LC.cW("Goblin Killer"), "goblin_killer"),
      PEAK_OF_THE_MOUNTAIN(LC.cW("Peak of the Mountain"), "special_0"),
      STAR_POWDER(LC.cW("Star Powder"), "star_powder"),
      VEIN_SEEKER(LC.cW("Vein Seeker"), "vein_seeker"),
      LONESOME_MINER(LC.cW("Lonesome Miner"), "lonesome_miner"),
      PROFESSIONAL(LC.cW("Professional"), "professional"),
      MOLE(LC.cW("Mole"), "mole"),
      FORTUNATE(LC.cW("Fortunate"), "fortunate"),
      GREAT_EXPLORER(LC.cW("Great Explorer"), "great_explorer"),
      MANIAC_MINER(LC.cW("Maniac Miner"), "maniac_miner"),
      MINING_SPEED_II(LC.cW("Mining Speed II"), "mining_speed_2"),
      POWDER_BUFF(LC.cW("Powder Buff"), "powder_buff"),
      MINING_FORTUNE_II(LC.cW("Mining Fortune II"), "mining_fortune_2");

      private final String name;
      private final String id;

      private c(String var3, String var4) {
         this.name = var3;
         this.id = var4;
      }

      public String getName() {
         return this.name;
      }

      public String getId() {
         return this.id;
      }
   }
}
