package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import org.apache.commons.codec.binary.Base64;
import org.jetbrains.annotations.NotNull;

@aBN
public class ajH {
   public final String auctioneerUuid;
   public long end;
   public final double starting_bid;
   public double highest_bid_amount;
   public int bid_count;
   public final boolean bin;
   public final String category;
   public final String rarity;
   public int dungeonTier;
   public final String item_tag_str;
   public int totalEnchants = 0;
   private final List<ajQ> bidList;
   private String internalName;
   private String sellerName;
   private String bidderName;
   public int enchLevel = 0;
   private transient Vg stack;
   public transient VN item_tag = null;

   public ajH(String var1, long var2, double var4, double var6, int var8, boolean var9, String var10, String var11, int var12, String var13, List<ajQ> var14) {
      this.auctioneerUuid = var1;
      this.end = var2;
      this.starting_bid = var4;
      this.highest_bid_amount = var6;
      this.bid_count = var8;
      this.bin = var9;
      this.category = var10;
      this.dungeonTier = var12;
      this.rarity = var11;
      this.item_tag_str = var13;
      this.bidList = var14;
   }

   public void hg(String var1) {
      this.bidderName = var1;
   }

   public String aHh() {
      return this.bidderName;
   }

   public void hh(String var1) {
      this.sellerName = var1;
   }

   public String aHi() {
      return this.sellerName;
   }

   public List<ajQ> aHj() {
      return this.bidList;
   }

   public void a(ajQ var1) {
      this.bidList.add(var1);
   }

   public void L(Vg var1) {
      this.stack = var1;
   }

   public String getInternalName() {
      return this.internalName;
   }

   private void aHk() {
      if (ais.bhx.aGk() != null) {
         String var1 = this.internalName;
         if (this.dungeonTier > 0) {
            var1 = var1 + ":" + this.dungeonTier;
         }

         net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.a var2 = ais.bhx.aGk().get(var1);
         if (var2 != null && this.stack.aaM() && this.stack.aaN().ej("display")) {
            String var4 = var1;
            if (var1.contains(":")) {
               var4 = var1.split(":")[0];
            }

            if (asz.isReforged(var4)) {
               if (var4.contains(" ")) {
                  var4 = var4.substring(var4.indexOf(" ") + 1);
               } else if (var1.contains("_")) {
                  var4 = var4.substring(var4.indexOf("_") + 1);
               }
            }

            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.a var3 = ais.bhx.aGk().get(var4);
            if (var3 == null) {
               var3 = var2;
            }

            if (var2.lowestBin > 0.0) {
               VN var5 = db.minecraft.Vp().adw();
               var5.setString(
                  "Price",
                  WY.BOLD + "" + WY.YELLOW + "Lowest BIN: " + WY.GOLD + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var2.lowestBin)
               );
               this.stack.aaN().en("display").n("Lore", 10).g(var5);
            }

            if (var2.average > 0.0) {
               VN var12 = db.minecraft.Vp().adw();
               var12.setString(
                  "Price",
                  WY.BOLD + "" + WY.YELLOW + "AVG Lowest BIN: " + WY.GOLD + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var2.average)
               );
               this.stack.aaN().en("display").n("Lore", 10).g(var12);
            }

            if (var3.cleanLowestBin > 0.0) {
               VN var13 = db.minecraft.Vp().adw();
               var13.setString(
                  "Price",
                  WY.BOLD
                     + ""
                     + WY.YELLOW
                     + "Clean Lowest BIN: "
                     + WY.GOLD
                     + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var3.cleanLowestBin)
               );
               this.stack.aaN().en("display").n("Lore", 10).g(var13);
            }

            if (var3.cleanAverage > 0.0) {
               VN var14 = db.minecraft.Vp().adw();
               var14.setString(
                  "Price",
                  WY.BOLD
                     + ""
                     + WY.YELLOW
                     + "Clean Average BIN: "
                     + WY.GOLD
                     + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var3.cleanAverage)
               );
               this.stack.aaN().en("display").n("Lore", 10).g(var14);
            }

            if (var2.salesPerDay > 0) {
               VN var15 = db.minecraft.Vp().adw();
               var15.setString(
                  "Price",
                  WY.BOLD + "" + WY.YELLOW + "AH Sales: " + WY.GOLD + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var2.salesPerDay)
               );
               this.stack.aaN().en("display").n("Lore", 10).g(var15);
            }

            if (var3.cleanSalesPerDay > 0) {
               VN var16 = db.minecraft.Vp().adw();
               var16.setString(
                  "Price",
                  WY.BOLD
                     + ""
                     + WY.YELLOW
                     + "AH Clean Sales: "
                     + WY.GOLD
                     + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var3.cleanSalesPerDay)
               );
               this.stack.aaN().en("display").n("Lore", 10).g(var16);
            }
         }
      }

      if (!ais.bhx.aGj().isEmpty()) {
         aoS var7 = ais.bhx.aGj().get(this.internalName);
         if (var7 == null) {
            return;
         }

         if (this.stack.aaM() && this.stack.aaN().ej("display")) {
            if (var7.aSi() != null && this.dungeonTier < 5) {
               String var8 = "Dungenization Price:";
               Map var10 = var7.aSi().aSo();
               StringBuilder var11 = new StringBuilder();

               for (Entry var6 : var10.entrySet()) {
                  var11.append(WY.GOLD).append(WY.BOLD).append(" ");
                  if (this.dungeonTier == 0 && ((List)var6.getValue()).size() == 5) {
                     var11.append("0");
                  } else if (((List)var6.getValue()).size() == 5) {
                     var11.append(((List)var6.getValue()).get(this.dungeonTier));
                  } else if (this.dungeonTier == 0) {
                     var11.append(((List)var6.getValue()).get(this.dungeonTier));
                  } else {
                     var11.append(((List)var6.getValue()).get(this.dungeonTier + 1));
                  }

                  var11.append(WY.LIGHT_PURPLE).append(WY.BOLD).append(" ").append(((String)var6.getKey()).replace("_", " "));
               }

               if (this.dungeonTier > 0) {
                  var8 = "Star Price: ";
               }

               VN var18 = db.minecraft.Vp().adw();
               var18.setString("Price", WY.BOLD + "" + WY.YELLOW + var8 + var11);
               this.stack.aaN().en("display").n("Lore", 10).g(var18);
            }

            if (var7.aSj() > 0.0F) {
               VN var9 = db.minecraft.Vp().adw();
               var9.setString(
                  "Price",
                  WY.BOLD
                     + ""
                     + WY.YELLOW
                     + "NPC Sell Price: "
                     + WY.GOLD
                     + WY.BOLD
                     + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var7.aSj())
               );
               this.stack.aaN().en("display").n("Lore", 10).g(var9);
            }
         }
      }
   }

   @NotNull
   public Vg la() {
      if (this.item_tag == null && this.item_tag_str != null) {
         try {
            this.item_tag = db.minecraft.Vp().f(new ByteArrayInputStream(Base64.decodeBase64(this.item_tag_str)));
         } catch (IOException var11) {
            return Vm.aLl;
         }
      }

      if (this.stack != null && !this.stack.isEmpty()) {
         return this.stack;
      } else {
         JsonObject var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().bgV.l(this.item_tag);
         if (var1 == null) {
            return Vm.aLl;
         } else {
            Vg var2 = oG.a(this.item_tag.em("i").cY(0));
            this.internalName = var1.get("internalname").getAsString();
            aoH var3 = ais.bhx.aFK().get(this.internalName);
            if (!var2.isEmpty()) {
               Optional var4 = var2.aaO();
               var4.ifPresent(var1x -> this.dungeonTier = var1x.ek("dungeon_item_level"));
               JsonObject var5 = var1.getAsJsonObject("enchantments");
               if (var5 != null) {
                  this.totalEnchants = var1.getAsJsonObject("enchantments").entrySet().size();
               }

               if (var3 != null && var2.aaM()) {
                  Vg var6 = var3.BB();
                  if (var6.aaM() && var2.l(var6)) {
                     String[] var7 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().bgV.n(var2.aaN());
                     String[] var8 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().bgV.n(var6.aaN());
                     boolean var9 = var7 != null && var8 != null && var7.length == var8.length;
                     if (var9) {
                        for (int var10 = 0; var10 < var7.length; var10++) {
                           if (!var7[var10].equals(var8[var10])) {
                              var9 = false;
                              break;
                           }
                        }
                     }

                     if (var9) {
                        var2 = var6;
                     }
                  }
               }
            }

            this.stack = var2;
            this.aHk();
            return var2;
         }
      }
   }
}
