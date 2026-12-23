package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum akB {
   FLOOR_0(LC.cW("Entrance"), "", ""),
   FLOOR_I(
      LC.cW("Floor I"),
      "[BOSS] Bonzo: Gratz for making it this far, but I",
      "[BOSS] Bonzo: Alright, maybe I'm just weak after all..",
      ast.FUMING_POTATO_BOOK,
      ast.RECOMBOBULATOR,
      ast.BONZOS_STAFF,
      ast.BONZOS_MASK
   ),
   FLOOR_II(
      LC.cW("Floor II"),
      "[BOSS] Scarf: This is where the journey ends for you, Adventurers.",
      "[BOSS] Scarf: You'll never beat my teacher..",
      ast.FUMING_POTATO_BOOK,
      ast.RECOMBOBULATOR,
      ast.SCARFS_STUDIES,
      ast.ADAPTIVE_BLADE
   ),
   FLOOR_III(
      LC.cW("Floor III"),
      "[BOSS] The Professor: I was burdened with terrible news recently...",
      "[BOSS] The Professor: How could you... I needed more power...",
      ast.FUMING_POTATO_BOOK,
      ast.RECOMBOBULATOR,
      ast.ADAPTIVE_HELMET,
      ast.ADAPTIVE_CHESTPLATE,
      ast.ADAPTIVE_LEGGINGS,
      ast.ADAPTIVE_BOOTS
   ),
   FLOOR_IV(
      LC.cW("Floor IV"),
      "[BOSS] Thorn: Welcome Adventurers! I am Thorn, the Spirit! And host of the Vegan Trials!",
      Arrays.asList(
         "OOF",
         "I'm reporting them right now!",
         "Not coool... Not cool.",
         "Another 2021 catastrophe.",
         "I hope you get terrible loot! Boooo!!!",
         "I shouldn't have put so many coins on this match...",
         "Those people are so rude, I feel sorry for Thorn.",
         "There is no justice in this world...",
         "I need a refund!!!",
         "Killing a spirit... what kind of a man does that? No man at all.",
         "Lame!!!! Boooo!!!!",
         "There was a bug...rematch!!!",
         "This game is UNBALANCED!!!",
         "Nerf ",
         "My disappointment is immeasurable and my day is ruined.",
         "Whatttt? How did they win??",
         "Where is the arbiter? What wasn't right...",
         "Why do the good guys always win!!",
         "Pack it up boys...nothing to see here",
         "Thorn was lagging! Not fair!",
         "You won't beat the next floor anyways!!",
         "Make it a best of 3, best of 3!!!!",
         "Where is watchdog when we need it??"
      ),
      ast.FUMING_POTATO_BOOK,
      ast.RECOMBOBULATOR,
      ast.SPIRIT_WING,
      ast.SPIRIT_BONE,
      ast.SPIRIT_BOOTS,
      ast.SPIRIT_BOW,
      ast.EPIC_SPIRIT_PET,
      ast.LEGENDARY_SPIRIT_PET
   ),
   FLOOR_V(
      LC.cW("Floor V"),
      "[BOSS] Livid: Welcome, you've arrived right on time. I am Livid, the Master of Shadows.",
      "Impossible! How did you figure out which one I was?!",
      ast.FUMING_POTATO_BOOK,
      ast.RECOMBOBULATOR,
      ast.WARPED_STONE,
      ast.DARK_ORB,
      ast.SHADOW_ASSASSIN_HELMET,
      ast.SHADOW_ASSASSIN_CHESTPLATE,
      ast.SHADOW_ASSASSIN_LEGGINGS,
      ast.SHADOW_ASSASSIN_BOOTS,
      ast.LAST_BREATH,
      ast.LIVID_DAGGER,
      ast.SHADOW_FURY
   ),
   FLOOR_VI(
      LC.cW("Floor VI"),
      "[BOSS] Sadan: So you made it all the way here... Now you wish to defy me? Sadan?!",
      "[BOSS] Sadan: NOOOOOO!!! THIS IS IMPOSSIBLE!!! FATHER, FORGIVE ME!!!",
      ast.FUMING_POTATO_BOOK,
      ast.RECOMBOBULATOR,
      ast.ANCIENT_ROSE,
      ast.PRECURSOR_EYE,
      ast.GIANTS_SWORD,
      ast.NECROMANCER_LORD_HELMET,
      ast.NECROMANCER_LORD_CHESTPLATE,
      ast.NECROMANCER_LORD_LEGGINGS,
      ast.NECROMANCER_LORD_BOOTS,
      ast.NECROMANCER_SWORD
   ),
   FLOOR_VII(
      LC.cW("Floor VII"),
      "[BOSS] Necron: Finally, I heard so much about you. The Eye likes you very much.",
      "[BOSS] Necron: I understand your words now, my master.",
      "Incredible. You did what I couldn't do myself.",
      ast.FUMING_POTATO_BOOK,
      ast.RECOMBOBULATOR,
      ast.PRECURSOR_GEAR,
      ast.WITHER_BLOOD,
      ast.WITHER_CLOAK_SWORD,
      ast.IMPLOSIONS,
      ast.WITHER_SHIELD,
      ast.SHADOW_WARPS,
      ast.NECRONS_HANDLE,
      ast.WITHER_HELMET,
      ast.WITHER_CHESTPLATE,
      ast.WITHER_LEGGINGS,
      ast.WITHER_BOOTS
   );

   private final String name;
   private final String bossRoomEnterMessage;
   private final List<String> bossCompletedMessage;
   private final List<String> masterBossCompletedMessage;
   private final List<ast> drops;

   private akB(String var3, String var4, String var5, ast... var6) {
      this.name = var3;
      this.bossRoomEnterMessage = var4;
      this.bossCompletedMessage = Collections.singletonList(var5);
      this.masterBossCompletedMessage = null;
      this.drops = Arrays.asList(var6);
   }

   private akB(String var3, String var4, String var5, String var6, ast... var7) {
      this.name = var3;
      this.bossRoomEnterMessage = var4;
      this.bossCompletedMessage = Collections.singletonList(var5);
      this.masterBossCompletedMessage = Collections.singletonList(var6);
      this.drops = Arrays.asList(var7);
   }

   private akB(String var3, String var4, List<String> var5, ast... var6) {
      this.name = var3;
      this.bossRoomEnterMessage = var4;
      this.bossCompletedMessage = var5;
      this.masterBossCompletedMessage = null;
      this.drops = Arrays.asList(var6);
   }

   private akB(String var3, String var4, List<String> var5, List<String> var6, ast... var7) {
      this.name = var3;
      this.bossRoomEnterMessage = var4;
      this.bossCompletedMessage = var5;
      this.masterBossCompletedMessage = var6;
      this.drops = Arrays.asList(var7);
   }

   public String getName() {
      return this.name;
   }

   public String getNameTranslated() {
      return LC.translate(this.name);
   }

   public String getBossRoomEnterMessage() {
      return this.bossRoomEnterMessage;
   }

   public List<String> getBossCompletedMessage() {
      return this.bossCompletedMessage;
   }

   public List<String> getMasterBossCompletedMessage() {
      return this.masterBossCompletedMessage;
   }

   public List<ast> getDrops() {
      return this.drops;
   }

   public static akB valueOf(int var0) {
      return var0 == 0
         ? FLOOR_0
         : (
            var0 == 1
               ? FLOOR_I
               : (
                  var0 == 2
                     ? FLOOR_II
                     : (var0 == 3 ? FLOOR_III : (var0 == 4 ? FLOOR_IV : (var0 == 5 ? FLOOR_V : (var0 == 6 ? FLOOR_VI : (var0 == 7 ? FLOOR_VII : null)))))
               )
         );
   }
}
