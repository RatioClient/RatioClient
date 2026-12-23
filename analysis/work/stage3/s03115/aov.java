package net.badlion.a;
import mc.*;

public class aov extends aox {
   private transient aow bEd = null;
   private transient aow bEe = null;
   private transient aow bEf = null;

   public aov() {
      this.color = new aCN(-11861886);
      this.bEn = true;
      this.bEo.add("You have already found that Enigma Soul!");
      this.bEo.add("SOUL! You unlocked an Enigma Soul!");
   }

   @Override
   public void aRs() {
      this.a(
         asw.a.WYLD_WOODS,
         new aow[]{
            new aow("rift_enigma_original", "Enigma: Next to Enigma", -27, 71, 90),
            new aow("rift_enigma_bark", "Enigma: Tough Bark", -15, 91, 94, "Hit with 20 muted barks", -15, 92, 94),
            this.bEf = new aow("rift_enigma_flower_pot_1", "Enigma: Woods Flower Pot", -6, 60, 226, "Follow flower pot", -57, 68, 160),
            new aow("rift_enigma_wither_cage", "Enigma: Wither Cage", -142, 68, 174, "Click the wither skull", -145, 68, 173),
            new aow("rift_enigma_pressure_water", "Enigma: Pressurized", -137, 51, 120, "Jump from a high place", -122, 68, 134),
            new aow("rift_enigma_two_plates", "Enigma: Two Plates", -129, 72, 77, "2 Players on pressure plates", -129, 73, 77),
            new aow("rift_enigma_phantom", "Enigma: Fleespook", -27, 89, 136, "Follow the Fleespook", -72, 77, 96),
            new aow("rift_enigma_jump_pad_1", "Enigma: Up in the Sky", -137, 133, 156, "Jump on the slime", -137, 69, 156),
            new aow("rift_enigma_silk_1", "Enigma: Between Branches", -108, 117, 123, "Ride on silk", -108, 118, 123)
         }
      );
      this.a(
         asw.a.BLACK_LAGOON,
         new aow[]{
            this.bEe = new aow("rift_tel_kar", "Enigma: Tel Kar", -115, 69, 61, "Talk to Tel Kar", -115, 70, 61),
            new aow("rift_lagoon_parkour", "Enigma: Lagoon Cave", 43, 91, 56, "Finish parkour", -66, 80, 40),
            new aow("rift_long_shrooms", "Mushroom Guy", -168, 81, 12, "Parkour using the mushrooms", -175, 76, 11),
            new aow("rift_lagoon_shop", "Enigma: Roy", -205, 75, 49, "Purchase from Roy", -205, 77, 49),
            new aow("rift_rocks_enigma", "Enigma: Spinning Runes", -93, 73, 36, "Face the runes towards the tree", -109, 71, 36)
         }
      );
      this.a(
         asw.a.WEST_VILLAGE,
         new aow[]{
            new aow("rift_hot_dog", "Enigma: Hot Dog Contest", -102, 72, -103, "Complete the hot dog challenge", -102, 73, -103),
            new aow("rift_kat_soul", "Enigma: Fake Neuroscience", -34, 71, -88, "Purchase key from Kat", -34, 72, -88),
            new aow("rift_two_player_soul", "Enigma: 2 Players Soul", -106, 78, -101, "Complete 2 player minigame", -106, 79, -101),
            new aow("rift_cake_house_1", "Enigma: Cake House #1", -94, 70, -84),
            new aow("rift_cake_house_2", "Enigma: Cake House #2", -95, 76, -82),
            new aow("rift_dolphin_soul", "Enigma: Dolphin Parkour", -38, 44, 130, "Dolphin parkour", -68, 68, -96),
            new aow("rift_silk_2", "Enigma: Between Roofs", -88, 79, -102, "Ride on silk", -88, 80, -102)
         }
      );
      this.a(
         asw.a.DREADFARM,
         new aow[]{
            new aow("rift_dreadfarm_flowerpot", "Enigma: Farm Flower Pot", -76, 90, -149, "Follow flower pot", -57, 71, -126),
            new aow("rift_beanstalk", "Enigma: Beanstalk", -106, 249, -149, "Grow the beanstalk", -96, 73, -149),
            this.bEd = new aow("rift_buttons_soul", "Enigma: Buttons", -74, 65, -119, "Click the wooden buttons on houses", -74, 66, -119),
            new aow("rift_dreadfarm_balloons", "Enigma: Farm Balloons", -77, 72, -176, "Pop balloons with a blowgun", -77, 73, -176)
         }
      );
      this.a(
         asw.a.VILLAGE_PLAZA,
         new aow[]{
            new aow("rift_rabbit_under_hat", "Enigma: Rabbit in the Hat!", -21, 72, -18, "Bring a rabbit", -21, 73, -21),
            new aow("rift_back2basics", "Enigma: Back to Basics", -88, 20, 0, "Go to your island", -3, 71, -63),
            new aow("rift_scammer", "Enigma: Buy BZT Today", 27, 71, -78, "Buy a BZT", 27, 72, -78),
            new aow("rift_village_phantom", "Enigma: Plaza Fleespook", 42, 88, -91, "Follow the Fleespook", -11, 72, -67),
            new aow("rift_plaza_balloons", "Enigma: Plaza Balloons", 47, 68, -59, "Pop balloons with a blowgun", 47, 69, -59),
            new aow("rift_lonely_dave", "Enigma: Lonely Ävaeìkx", -34, 66, -25, "Sit near Ävaeìkx for 3 minuites", -34, 67, -25),
            new aow("rift_village_glass", "Enigma: Between Cooler Roofs", -23, 84, -92, "Ride on silk", -23, 84, -92),
            new aow("rift_carrots", "Enigma: Horsing Around", 40, 70, 27)
         }
      );
      this.a(
         asw.a.LIVING_CAVE,
         new aow[]{
            new aow("rift_cave_wall", "Enigma: Behind a Living Wall", 38, 63, -198, "Use horsezooka", 42, 63, -198),
            new aow("rift_cave_flowers", "Enigma: Flowery Message", 3, 68, -204, "Follow flowers and say \"Hi\"", 3, 69, -204)
         }
      );
      this.a(asw.a.COLOSSEUM, new aow[]{new aow("rift_mole", "Enigma: Full Circle", -161, 98, -72, "Talk to the mole and do parkour", -161, 99, -72)});
      this.a(
         asw.a.STILLGORE_CHATEAU,
         new aow[]{
            new aow("rift_castle_standing", "Enigma: Standing there", 255, 74, 160),
            new aow("rift_silk_castle", "Enigma: Between Towers", 262, 118, 94, "Ride on silk", 262, 119, 94),
            new aow("rift_castle_phantom", "Enigma: Castle Fleespook", 182, 92, 124, "Follow the Fleespook", 216, 93, 111),
            new aow("rift_castle_flowerpot", "Enigma: Castle Flower Pot", 266, 60, 145, "Follow flowerpots", 230, 90, 63),
            new aow("rift_castle_balloons", "Enigma: Castle Balloons", 232, 94, 168, "Pop balloons with a blowgun", 232, 95, 168),
            new aow("rift_fairylosopher_soul", "Enigma: Fairylosopher", 256, 130, 75, "Purchase from Fairylosopher", 256, 131, 75)
         }
      );
      this.a(
         asw.a.MOUNTAINTOP,
         new aow[]{
            new aow("mountain_balloons", "Enigma: Mountain Balloons", 7, 113, 73, "Pop balloons with a blowgun", 7, 114, 73),
            new aow("mountain_flowers", "Enigma: Rose's End Flower Pot", 35, 97, 166, "Follow flowerpots", 46, 170, 44),
            new aow("mountain_ikrus", "Enigma: Ikrus", 8, 157, 59, "Help Ikrus squat", 8, 157, 59),
            new aow("leap_of_faith", "Enigma: Leap of Faith", 26, 166, 7, "Theres barriers here", 26, 167, 20),
            new aow("mountain_phantom", "Enigma: Fleespook", 22, 208, -5, "Follow the Fleespook", -7, 146, 7),
            new aow("mountain_sungecko_perks", "Enigma: Sun Gecko", 38, 89, 16, "Purchase in shop", 38, 90, 16),
            new aow("mountain_ublik_averages", "Enigma: Ublik's Averages", 39, 133, 17, "Win the averages game", 39, 134, 17),
            new aow("mountain_ublik_boxes", "Enigma: Ublik's Boxes", 21, 108, 55, "Always switch cus it increases the odds", 21, 108, 55),
            new aow("mountain_ublik_tats", "Enigma: Ublik's Tit for Tats", -21, 135, 38, "Do the opposite for the last game (start with split)", -21, 136, 38),
            new aow("walk_of_fame_wall", "Enigma: Walk of Fame", -203, 24, -57)
         }
      );
   }

   @Override
   public void cZ(float var1) {
      if (asw.isInTheRift() && this.shouldRender()) {
         asw.a var2 = asw.getCurrentRiftArea();
         if (var2 == asw.a.WEST_VILLAGE && this.bEd != null) {
            this.bEd.a(var1, this.color);
         }

         if (var2 == asw.a.WYLD_WOODS && this.bEe != null) {
            this.bEe.a(var1, this.color);
         }

         if (asw.getCurrentLocation() == asw.OTHERSIDE && this.bEf != null) {
            this.bEf.a(var1, this.color);
         }

         super.cZ(var1);
      }
   }

   @Override
   public boolean shouldRender() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.riftEnigmaSoulWaypoints.isTrue();
   }
}
