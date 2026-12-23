package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class aRn {
   private static final JsonParser cZk = new JsonParser();
   private static final String[] cZl = new String[]{"drill_part_upgrade_module", "drill_part_fuel_tank", "drill_part_engine"};
   public final String cZm;
   public final int count;
   public final String name;
   public final aRm cZn;
   public final String cZo;
   public final int cZp;
   public final int cZq;
   public final int cZr;
   public final int cZs;
   public final int cZt;
   public final int cZu;
   public final int cZv;
   public final int cZw;
   public final List<aRj> cZx;
   public final String uuid;
   public final List<String> cZy;
   public final boolean cZz;
   public final String skin;
   public final Long cZA;
   public final Integer cZB;
   public final Integer cZC;
   public final Integer cZD;
   public final List<aRi> attributes;
   public final int cZE;
   public final int cZF;
   public final int cZG;
   public final String cZH;
   public final String cZI;
   public final aRo cZJ;
   public final boolean cZK;
   public final int cZL;
   public final String cZM;
   public final String cZN;
   public final int cZO;
   public final int cZP;
   public final boolean cZQ;
   public final List<String> cZR;
   public final List<Integer> cZS;
   public final boolean cZT;
   public final aRs cZU;
   public final int cZV;
   public final boolean cZW;
   public int cZX;

   public aRn(aRs var1, aQR var2) {
      aRs var3 = var1.ej("tag") ? var1.nr("tag") : var1;
      aRs var4 = var3.nr("ExtraAttributes");
      aRs var5 = var3.nr("display");
      this.cZm = var4.getString("id", null);
      if (this.cZm == null) {
         throw new IllegalStateException("Skyblock item does not have 'id' field!");
      } else {
         this.count = var1.b("Count", (byte)1);
         this.name = var5.getString("Name", null);
         if (this.name == null) {
            throw new IllegalStateException("Skyblock item does not have 'name' field!");
         } else {
            aRs var6 = var4.nr("runes");
            Set var7 = var6.getKeys();
            if (var7.isEmpty()) {
               this.cZn = null;
            } else {
               String var8 = (String)var7.iterator().next();
               this.cZn = new aRm(var8, var6.a(var8, 0));
            }

            this.cZo = var4.getString("modifier", null);
            this.cZp = var4.a("rarity_upgrades", 0);
            this.cZq = var4.a("art_of_war_count", 0);
            this.cZr = var4.a("artOfPeaceApplied", 0);
            this.cZs = var4.a("jalapeno_book", 0);
            this.cZu = var4.a("farming_for_dummies_count", 0);
            this.cZt = Math.min(10, var4.a("hot_potato_count", 0));
            this.cZv = Math.max(0, var4.a("hot_potato_count", 0) - 10);
            this.cZw = Math.max(var4.a("dungeon_item_level", 0), var4.a("upgrade_level", 0));
            this.cZx = new ArrayList<>();
            aRs var22 = var4.nr("enchantments");

            for (String var10 : var22.getKeys()) {
               this.cZx.add(new aRj(var10.toUpperCase(Locale.ROOT), var22.a(var10, 0)));
            }

            this.uuid = var4.getString("uuid", null);
            this.cZy = var4.ns("ability_scroll");
            this.cZz = var4.c("donated_museum", false);
            this.skin = var4.getString("skin", null);
            this.cZA = var4.getLong("price", null);
            this.cZB = var4.a("auction", null);
            this.cZC = var4.a("bid", null);
            this.cZD = var4.a("winning_bid", null);
            this.attributes = new ArrayList<>();
            aRs var23 = var4.nr("attributes");

            for (String var11 : var23.getKeys()) {
               this.attributes.add(new aRi(var11.toUpperCase(Locale.ROOT), var23.a(var11, 0)));
            }

            this.cZE = var4.a("wood_singularity_count", 0);
            this.cZF = var4.a("tuned_transmission", 0);
            this.cZG = var4.a("thunder_charge", 0);
            String var25 = var4.getString("dye_item", null);
            if (var25 != null) {
               var25 = var25.toUpperCase(Locale.ROOT);
            }

            this.cZH = var25;
            String var26 = var4.getString("talisman_enrichment", null);
            if (var26 != null) {
               var26 = var26.toUpperCase(Locale.ROOT);
            }

            this.cZI = var26;
            String var12 = var4.getString("petInfo", null);
            if (var12 != null) {
               JsonElement var13 = cZk.parse(var12);
               this.cZJ = new aRo(var13);
            } else {
               this.cZJ = null;
            }

            boolean var27 = false;
            List var14 = var5.ns("Lore");
            boolean var15 = false;
            if (!var14.isEmpty()) {
               String var16 = (String)var14.get(var14.size() - 1);
               var27 = var16.contains("ACCESSORY") || var16.contains("HATCESSORY");

               for (String var18 : var14) {
                  if (var18.contains("Soulbound")) {
                     var15 = true;
                     break;
                  }
               }
            }

            this.cZT = var15;
            this.cZK = var27;
            this.cZL = var4.a("new_years_cake", -999);
            this.cZM = var4.getString("party_hat_color", null);
            this.cZN = var4.getString("party_hat_emoji", null);
            this.cZO = var4.a("edition", -1);
            this.cZP = var4.a("mana_disintegrator_count", 0);
            this.cZQ = var4.c("ethermerge", false);
            this.cZR = new ArrayList<>();

            for (String var19 : cZl) {
               String var20 = var4.getString(var19, null);
               if (var20 != null) {
                  this.cZR.add(var20.toUpperCase(Locale.ROOT));
               }
            }

            this.cZS = new ArrayList<>();
            byte[] var29 = var4.getByteArray("new_year_cake_bag_data");
            if (var29 != null) {
               aRt var31 = new aRt(var2.e(var29), var2);

               for (aRs var35 : var31.nt("i")) {
                  int var21 = var35.nr("tag").nr("ExtraAttributes").a("new_years_cake", -999);
                  if (var21 != -999) {
                     this.cZS.add(var21);
                  }
               }
            }

            this.cZU = var4.nr("gems");
            this.cZV = var4.a("item_tier", 0);
            this.cZW = var4.c("is_shiny", false);
            this.cZX = var4.a("pickonimbus_durability", 0);
         }
      }
   }
}
