package mc;

import mc.bow.a;
import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Phaser;
import net.badlion.a.ad;
import net.badlion.a.cy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import mc.bgm;

public class bot {
   private static final Set<jy> b = Sets.newHashSet(
      new jy[]{
         new jy("blocks/water_flow"),
         new jy("blocks/water_still"),
         new jy("blocks/lava_flow"),
         new jy("blocks/lava_still"),
         new jy("blocks/destroy_stage_0"),
         new jy("blocks/destroy_stage_1"),
         new jy("blocks/destroy_stage_2"),
         new jy("blocks/destroy_stage_3"),
         new jy("blocks/destroy_stage_4"),
         new jy("blocks/destroy_stage_5"),
         new jy("blocks/destroy_stage_6"),
         new jy("blocks/destroy_stage_7"),
         new jy("blocks/destroy_stage_8"),
         new jy("blocks/destroy_stage_9"),
         new jy("items/empty_armor_slot_helmet"),
         new jy("items/empty_armor_slot_chestplate"),
         new jy("items/empty_armor_slot_leggings"),
         new jy("items/empty_armor_slot_boots")
      }
   );
   private static final Logger c = LogManager.getLogger();
   protected static final bov a = new bov("builtin/missing", "missing");
   public static final Map<String, String> d = Maps.newHashMap();
   private static final Joiner e = Joiner.on(" -> ");
   private final bni f;
   private final Map<jy, bmi> g = Maps.newHashMap();

   static Map a(bot var0) {
      return var0.g;
   }
   public final Map<jy, bgl> h = Maps.newConcurrentMap();
   public final Map<bov, bgm.d> i = Maps.newHashMap();
   private final bmh j;
   private final bgc k;
   private final bgo l = new bgo();
   private final bgp m = new bgp();
   private dd<bov, boq> n = new dd();
   public static final bgl o = bgl.a(
      "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
   );
   public static final bgl p = bgl.a(
      "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
   );
   public static final bgl q = bgl.a(
      "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
   );
   public static final bgl r = bgl.a(
      "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
   );
   public final Map<String, jy> s = Maps.newConcurrentMap();
   private final Map<jy, bgm> t = Maps.newConcurrentMap();
   private Map<zw, List<String>> u = Maps.newIdentityHashMap();

   public bot(bni var1, bmh var2, bgc var3) {
      cy.clearData();
      this.f = var1;
      this.j = var2;
      this.k = var3;
   }

   public db<bov, boq> a() {
      this.b();
      this.h();
      this.j();
      this.l();
      this.f();
      return this.n;
   }

   private void b() {
      this.a(this.k.a().a().values());
      this.i.put(a, new bgm.d(a.c(), Lists.newArrayList(new bgm.c[]{new bgm.c(new jy(a.a()), bor.a, false, 1)})));
      jy var1 = new jy("item_frame");
      bgm var2 = this.a(var1);
      this.a(var2, new bov(var1, "normal"));
      this.a(var2, new bov(var1, "map"));
      this.c();
      this.d();
   }

   private void a(Collection<bov> var1) {
      CountDownLatch var2 = new CountDownLatch(var1.size());

      for (bov var4 : var1) {
         ad.a(this, var4, var2);
      }

      try {
         var2.await();
      } catch (InterruptedException var5) {
      }
   }

   public void a(bgm var1, bov var2) {
      this.i.put(var2, var1.b(var2.c()));
   }

   public bgm a(jy var1) {
      jy var2 = this.b(var1);
      bgm var3 = this.t.get(var2);
      if (var3 == null) {
         List<bgm> var4;
         try {
            var4 = this.f.getAllBlockDefinitions(var2);
         } catch (IOException var6) {
            throw new RuntimeException("Encountered an exception when loading model definition of model " + var2.toString(), var6);
         }

         var3 = new bgm(var4);
         this.t.put(var2, var3);
         cy.registerDefinition(var2, var4);
      }

      return var3;
   }

   private jy b(jy var1) {
      return new jy(var1.b(), "blockstates/" + var1.a() + ".json");
   }

   private void c() {
      Phaser var1 = new Phaser(1);

      for (bov var3 : this.i.keySet()) {
         for (bgm.c var5 : this.i.get(var3).b()) {
            jy var6 = var5.a();
            if (this.h.get(var6) == null) {
               ad.a(this.h, this, var6, var3, var1);
            }
         }
      }

      var1.arriveAndAwaitAdvance();
   }

   public bgl c(jy var1) throws java.io.FileNotFoundException {
      String var2 = var1.a();
      if ("builtin/generated".equals(var2)) {
         return o;
      } else if ("builtin/compass".equals(var2)) {
         return p;
      } else if ("builtin/clock".equals(var2)) {
         return q;
      } else if ("builtin/entity".equals(var2)) {
         return r;
      } else {
         bgl var3;
         if (var2.startsWith("builtin/")) {
            String var4 = var2.substring("builtin/".length());
            String var5 = d.get(var4);
            if (var5 == null) {
               throw new FileNotFoundException(var1.toString());
            }

            var3 = bgl.a(new StringReader(var5));
         } else {
            var3 = this.f.getModelBlock(this.d(var1));
         }

         var3.b = var1.toString();
         return var3;
      }
   }

   private jy d(jy var1) {
      return new jy(var1.b(), "models/" + var1.a() + ".json");
   }

   private void d() {
      this.e();

      for (zw var2 : zw.e) {
         for (String var4 : this.a(var2)) {
            jy var5 = this.a(var4);
            this.s.put(var4, var5);
            if (this.h.get(var5) == null) {
               try {
                  bgl var6 = this.c(var5);
                  this.h.put(var5, var6);
               } catch (Exception var7) {
                  c.warn("Unable to load item model: '" + var5 + "' for item: '" + zw.e.c(var2) + "'", var7);
               }
            }
         }
      }
   }

   private void e() {
      this.u
         .put(zw.a(afi.b), Lists.newArrayList(new String[]{"stone", "granite", "granite_smooth", "diorite", "diorite_smooth", "andesite", "andesite_smooth"}));
      this.u.put(zw.a(afi.d), Lists.newArrayList(new String[]{"dirt", "coarse_dirt", "podzol"}));
      this.u
         .put(zw.a(afi.f), Lists.newArrayList(new String[]{"oak_planks", "spruce_planks", "birch_planks", "jungle_planks", "acacia_planks", "dark_oak_planks"}));
      this.u
         .put(
            zw.a(afi.g),
            Lists.newArrayList(new String[]{"oak_sapling", "spruce_sapling", "birch_sapling", "jungle_sapling", "acacia_sapling", "dark_oak_sapling"})
         );
      this.u.put(zw.a(afi.m), Lists.newArrayList(new String[]{"sand", "red_sand"}));
      this.u.put(zw.a(afi.r), Lists.newArrayList(new String[]{"oak_log", "spruce_log", "birch_log", "jungle_log"}));
      this.u.put(zw.a(afi.t), Lists.newArrayList(new String[]{"oak_leaves", "spruce_leaves", "birch_leaves", "jungle_leaves"}));
      this.u.put(zw.a(afi.v), Lists.newArrayList(new String[]{"sponge", "sponge_wet"}));
      this.u.put(zw.a(afi.A), Lists.newArrayList(new String[]{"sandstone", "chiseled_sandstone", "smooth_sandstone"}));
      this.u.put(zw.a(afi.cM), Lists.newArrayList(new String[]{"red_sandstone", "chiseled_red_sandstone", "smooth_red_sandstone"}));
      this.u.put(zw.a(afi.H), Lists.newArrayList(new String[]{"dead_bush", "tall_grass", "fern"}));
      this.u.put(zw.a(afi.I), Lists.newArrayList(new String[]{"dead_bush"}));
      this.u
         .put(
            zw.a(afi.L),
            Lists.newArrayList(
               new String[]{
                  "black_wool",
                  "red_wool",
                  "green_wool",
                  "brown_wool",
                  "blue_wool",
                  "purple_wool",
                  "cyan_wool",
                  "silver_wool",
                  "gray_wool",
                  "pink_wool",
                  "lime_wool",
                  "yellow_wool",
                  "light_blue_wool",
                  "magenta_wool",
                  "orange_wool",
                  "white_wool"
               }
            )
         );
      this.u.put(zw.a(afi.N), Lists.newArrayList(new String[]{"dandelion"}));
      this.u
         .put(
            zw.a(afi.O),
            Lists.newArrayList(
               new String[]{"poppy", "blue_orchid", "allium", "houstonia", "red_tulip", "orange_tulip", "white_tulip", "pink_tulip", "oxeye_daisy"}
            )
         );
      this.u
         .put(
            zw.a(afi.U),
            Lists.newArrayList(
               new String[]{"stone_slab", "sandstone_slab", "cobblestone_slab", "brick_slab", "stone_brick_slab", "nether_brick_slab", "quartz_slab"}
            )
         );
      this.u.put(zw.a(afi.cP), Lists.newArrayList(new String[]{"red_sandstone_slab"}));
      this.u
         .put(
            zw.a(afi.cG),
            Lists.newArrayList(
               new String[]{
                  "black_stained_glass",
                  "red_stained_glass",
                  "green_stained_glass",
                  "brown_stained_glass",
                  "blue_stained_glass",
                  "purple_stained_glass",
                  "cyan_stained_glass",
                  "silver_stained_glass",
                  "gray_stained_glass",
                  "pink_stained_glass",
                  "lime_stained_glass",
                  "yellow_stained_glass",
                  "light_blue_stained_glass",
                  "magenta_stained_glass",
                  "orange_stained_glass",
                  "white_stained_glass"
               }
            )
         );
      this.u
         .put(
            zw.a(afi.be),
            Lists.newArrayList(
               new String[]{
                  "stone_monster_egg",
                  "cobblestone_monster_egg",
                  "stone_brick_monster_egg",
                  "mossy_brick_monster_egg",
                  "cracked_brick_monster_egg",
                  "chiseled_brick_monster_egg"
               }
            )
         );
      this.u.put(zw.a(afi.bf), Lists.newArrayList(new String[]{"stonebrick", "mossy_stonebrick", "cracked_stonebrick", "chiseled_stonebrick"}));
      this.u.put(zw.a(afi.bM), Lists.newArrayList(new String[]{"oak_slab", "spruce_slab", "birch_slab", "jungle_slab", "acacia_slab", "dark_oak_slab"}));
      this.u.put(zw.a(afi.bZ), Lists.newArrayList(new String[]{"cobblestone_wall", "mossy_cobblestone_wall"}));
      this.u.put(zw.a(afi.cf), Lists.newArrayList(new String[]{"anvil_intact", "anvil_slightly_damaged", "anvil_very_damaged"}));
      this.u.put(zw.a(afi.cq), Lists.newArrayList(new String[]{"quartz_block", "chiseled_quartz_block", "quartz_column"}));
      this.u
         .put(
            zw.a(afi.cu),
            Lists.newArrayList(
               new String[]{
                  "black_stained_hardened_clay",
                  "red_stained_hardened_clay",
                  "green_stained_hardened_clay",
                  "brown_stained_hardened_clay",
                  "blue_stained_hardened_clay",
                  "purple_stained_hardened_clay",
                  "cyan_stained_hardened_clay",
                  "silver_stained_hardened_clay",
                  "gray_stained_hardened_clay",
                  "pink_stained_hardened_clay",
                  "lime_stained_hardened_clay",
                  "yellow_stained_hardened_clay",
                  "light_blue_stained_hardened_clay",
                  "magenta_stained_hardened_clay",
                  "orange_stained_hardened_clay",
                  "white_stained_hardened_clay"
               }
            )
         );
      this.u
         .put(
            zw.a(afi.cH),
            Lists.newArrayList(
               new String[]{
                  "black_stained_glass_pane",
                  "red_stained_glass_pane",
                  "green_stained_glass_pane",
                  "brown_stained_glass_pane",
                  "blue_stained_glass_pane",
                  "purple_stained_glass_pane",
                  "cyan_stained_glass_pane",
                  "silver_stained_glass_pane",
                  "gray_stained_glass_pane",
                  "pink_stained_glass_pane",
                  "lime_stained_glass_pane",
                  "yellow_stained_glass_pane",
                  "light_blue_stained_glass_pane",
                  "magenta_stained_glass_pane",
                  "orange_stained_glass_pane",
                  "white_stained_glass_pane"
               }
            )
         );
      this.u.put(zw.a(afi.u), Lists.newArrayList(new String[]{"acacia_leaves", "dark_oak_leaves"}));
      this.u.put(zw.a(afi.s), Lists.newArrayList(new String[]{"acacia_log", "dark_oak_log"}));
      this.u.put(zw.a(afi.cI), Lists.newArrayList(new String[]{"prismarine", "prismarine_bricks", "dark_prismarine"}));
      this.u
         .put(
            zw.a(afi.cy),
            Lists.newArrayList(
               new String[]{
                  "black_carpet",
                  "red_carpet",
                  "green_carpet",
                  "brown_carpet",
                  "blue_carpet",
                  "purple_carpet",
                  "cyan_carpet",
                  "silver_carpet",
                  "gray_carpet",
                  "pink_carpet",
                  "lime_carpet",
                  "yellow_carpet",
                  "light_blue_carpet",
                  "magenta_carpet",
                  "orange_carpet",
                  "white_carpet"
               }
            )
         );
      this.u.put(zw.a(afi.cF), Lists.newArrayList(new String[]{"sunflower", "syringa", "double_grass", "double_fern", "double_rose", "paeonia"}));
      this.u
         .put(
            zy.f,
            Lists.newArrayList(
               new String[]{
                  "bow",
                  "bow_pulling_0",
                  "bow_pulling_1",
                  "bow_pulling_2",
                  "7_bow_pulling_0",
                  "7_bow_pulling_1",
                  "7_bow_pulling_2",
                  "7_opti_bow_pulling_0",
                  "7_opti_bow_pulling_1",
                  "7_opti_bow_pulling_2"
               }
            )
         );
      this.u.put(zy.h, Lists.newArrayList(new String[]{"coal", "charcoal"}));
      this.u
         .put(
            zy.aR,
            Lists.newArrayList(
               new String[]{"fishing_rod", "fishing_rod_cast", "7_fishing_rod", "7_fishing_rod_cast", "7_opti_fishing_rod", "7_opti_fishing_rod_cast"}
            )
         );
      this.u.put(zy.aU, Lists.newArrayList(new String[]{"cod", "salmon", "clownfish", "pufferfish"}));
      this.u.put(zy.aV, Lists.newArrayList(new String[]{"cooked_cod", "cooked_salmon"}));
      this.u
         .put(
            zy.aW,
            Lists.newArrayList(
               new String[]{
                  "dye_black",
                  "dye_red",
                  "dye_green",
                  "dye_brown",
                  "dye_blue",
                  "dye_purple",
                  "dye_cyan",
                  "dye_silver",
                  "dye_gray",
                  "dye_pink",
                  "dye_lime",
                  "dye_yellow",
                  "dye_light_blue",
                  "dye_magenta",
                  "dye_orange",
                  "dye_white"
               }
            )
         );
      this.u.put(zy.bz, Lists.newArrayList(new String[]{"bottle_drinkable", "bottle_splash"}));
      this.u.put(zy.bX, Lists.newArrayList(new String[]{"skull_skeleton", "skull_wither", "skull_zombie", "skull_char", "skull_creeper"}));
      this.u.put(zw.a(afi.bo), Lists.newArrayList(new String[]{"oak_fence_gate"}));
      this.u.put(zw.a(afi.aO), Lists.newArrayList(new String[]{"oak_fence"}));
      this.u.put(zy.aq, Lists.newArrayList(new String[]{"oak_door"}));
   }

   public List<String> a(zw var1) {
      List var2 = this.u.get(var1);
      if (var2 == null) {
         var2 = Collections.singletonList(((jy)zw.e.c(var1)).toString());
      }

      return var2;
   }

   public jy a(String var1) {
      jy var2 = new jy(var1);
      return new jy(var2.b(), "item/" + var2.a());
   }

   public void f() {
      CountDownLatch var1 = new CountDownLatch(this.i.size());

      for (Entry var3 : this.i.entrySet()) {
         ad.a(this, var3, this.n, var1);
      }

      try {
         var1.await();
      } catch (InterruptedException var5) {
      }

      var1 = new CountDownLatch(this.s.size());

      for (Entry var8 : this.s.entrySet()) {
         ad.b(this, var8, this.n, var1);
      }

      try {
         var1.await();
      } catch (InterruptedException var4) {
      }
   }

   private Set<jy> g() {
      HashSet var1 = Sets.newHashSet();
      List<bov> var2 = Lists.newArrayList(this.i.keySet());
      new bot$1(this);

      for (bov var4 : var2) {
         bgm.d var5 = this.i.get(var4);

         for (bgm.c var7 : var5.b()) {
            bgl var8 = this.h.get(var7.a());
            if (var8 == null) {
               c.warn("Missing model for: " + var4);
            } else {
               this.getTextureLocations(var8, var1);
            }
         }
      }

      var1.addAll(b);
      return var1;
   }

   public boq a(bgl var1, bor var2, boolean var3) {
      bmi var4 = this.g.get(new jy(var1.c("particle")));
      a var5 = new a(var1).a(var4);

      for (bgh var7 : var1.a()) {
         for (cq var9 : var7.c.keySet()) {
            bgi var10 = (bgi)var7.c.get(var9);
            bmi var11 = this.g.get(new jy(var1.c(var10.d)));
            if (var10.b == null) {
               var5.a(this.a(var7, var10, var11, var9, var2, var3));
            } else {
               var5.a(var2.a(var10.b), this.a(var7, var10, var11, var9, var2, var3));
            }
         }
      }

      return var5.b();
   }

   private bgg a(bgh var1, bgi var2, bmi var3, cq var4, bor var5, boolean var6) {
      return this.l.a(var1.a, var1.b, var2, var3, var4, var5, var1.d, var6, var1.e);
   }

   private void h() {
      cy.loadModels(this.f);
      this.i();

      for (bgl var2 : this.h.values()) {
         var2.a(this.h);
      }

      cy.mergeData(this.i, this.h);
      bgl.b(this.h);
   }

   private void i() {
      ArrayDeque var1 = Queues.newArrayDeque();
      HashSet var2 = Sets.newHashSet();

      for (jy var4 : this.h.keySet()) {
         var2.add(var4);
         jy var5 = this.h.get(var4).e();
         if (var5 != null) {
            var1.add(var5);
         }
      }

      while (!var1.isEmpty()) {
         jy var7 = (jy)var1.pop();

         try {
            if (this.h.get(var7) != null) {
               continue;
            }

            bgl var8 = this.c(var7);
            this.h.put(var7, var8);
            jy var9 = var8.e();
            if (var9 != null && !var2.contains(var9)) {
               var1.add(var9);
            }
         } catch (Exception var6) {
            c.warn("In parent chain: " + e.join(this.e(var7)) + "; unable to load model: '" + var7 + "'", var6);
         }

         var2.add(var7);
      }
   }

   private List<jy> e(jy var1) {
      ArrayList var2 = Lists.newArrayList(new jy[]{var1});
      jy var3 = var1;

      while ((var3 = this.f(var3)) != null) {
         var2.add(0, var3);
      }

      return var2;
   }

   private jy f(jy var1) {
      for (Entry var3 : this.h.entrySet()) {
         bgl var4 = (bgl)var3.getValue();
         if (var4 != null && var1.equals(var4.e())) {
            return (jy)var3.getKey();
         }
      }

      return null;
   }

   private void getTextureLocations(bgl var1, Set<jy> var2) {
      for (bgh var4 : var1.a()) {
         for (bgi var6 : var4.c.values()) {
            jy var7 = new jy(var1.c(var6.d));
            var2.add(var7);
         }
      }

      var2.add(new jy(var1.c("particle")));
   }

   public void j() {
      Set var1 = this.g();
      var1.addAll(this.k());
      var1.remove(bmh.f);
      bot$2 var2 = new bot$2(this, var1);
      this.j.a(this.f, var2);
      this.g.put(new jy("missingno"), this.j.f());
   }

   private Set<jy> k() {
      HashSet var1 = Sets.newHashSet();

      for (jy var3 : this.s.values()) {
         bgl var4 = this.h.get(var3);
         if (var4 != null) {
            var1.add(new jy(var4.c("particle")));
            if (this.b(var4)) {
               for (String var11 : bgp.a) {
                  jy var12 = new jy(var4.c(var11));
                  if (var4.f() == p && !bmh.f.equals(var12)) {
                     bmi.b(var12.toString());
                  } else if (var4.f() == q && !bmh.f.equals(var12)) {
                     bmi.a(var12.toString());
                  }

                  var1.add(var12);
               }
            } else if (!this.c(var4)) {
               for (bgh var6 : var4.a()) {
                  for (bgi var8 : var6.c.values()) {
                     jy var9 = new jy(var4.c(var8.d));
                     var1.add(var9);
                  }
               }
            }
         }
      }

      return var1;
   }

   private boolean b(bgl var1) {
      if (var1 == null) {
         return false;
      } else {
         bgl var2 = var1.f();
         return var2 == o || var2 == p || var2 == q;
      }
   }

   public boolean c(bgl var1) {
      if (var1 == null) {
         return false;
      } else {
         bgl var2 = var1.f();
         return var2 == r;
      }
   }

   public void l() {
      Phaser var1 = new Phaser(1);

      for (jy var3 : this.s.values()) {
         bgl var4 = this.h.get(var3);
         if (this.b(var4)) {
            ad.a(this, var3, var4, var1);
         } else if (this.c(var4)) {
            this.h.put(var3, var4);
         }
      }

      var1.arriveAndAwaitAdvance();

      for (bmi var6 : this.g.values()) {
         if (!var6.m()) {
            var6.l();
         }
      }
   }

   public bgl d(bgl var1) {
      return this.m.a(this.j, var1);
   }

   static {
      d.put(
         "missing",
         "{ \"textures\": {   \"particle\": \"missingno\",   \"missingno\": \"missingno\"}, \"elements\": [ {     \"from\": [ 0, 0, 0 ],     \"to\": [ 16, 16, 16 ],     \"faces\": {         \"down\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"down\", \"texture\": \"#missingno\" },         \"up\":    { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"up\", \"texture\": \"#missingno\" },         \"north\": { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"north\", \"texture\": \"#missingno\" },         \"south\": { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"south\", \"texture\": \"#missingno\" },         \"west\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"west\", \"texture\": \"#missingno\" },         \"east\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"east\", \"texture\": \"#missingno\" }    }}]}"
      );
      o.b = "generation marker";
      p.b = "compass generation marker";
      q.b = "class generation marker";
      r.b = "block entity marker";
   }
}
