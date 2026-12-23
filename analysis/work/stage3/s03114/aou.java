package net.badlion.a;
import mc.*;

public class aou extends aox {
   public aou() {
      this.color = new aCN(-16711936);
      this.bEo.add("You have already found this Montezuma soul piece!");
      this.bEo.add("You found Montezuma, or whatever is left of it...");
   }

   @Override
   public void aRs() {
      this.a(
         asw.a.WYLD_WOODS,
         new aow[]{
            new aow("rift_dead_cat_1", "Montezuma's First", -94, 69, 112),
            new aow("rift_dead_cat_2", "Montezuma's Second", 0, 56, 63, "Press button", 4, 57, 62)
         }
      );
      this.a(asw.a.BLACK_LAGOON, new aow[]{new aow("rift_dead_cat_3", "Montezuma's Third", -140, 45, 15)});
      this.a(asw.a.WEST_VILLAGE, new aow[]{new aow("rift_dead_cat_4", "Montezuma's Fourth", -63, 88, -82)});
      this.a(asw.a.DREADFARM, new aow[]{new aow("rift_dead_cat_5", "Montezuma's Fifth", -25, 72, -199, "Use horsezooka", -28, 74, -199)});
      this.a(
         asw.a.VILLAGE_PLAZA,
         new aow[]{
            new aow("rift_dead_cat_6", "Montezuma's Sixth", 2, 63, -17, "Click this bookshelf", 8, 72, -15),
            new aow("rift_dead_cat_7", "Montezuma's Seventh", 38, 65, -118)
         }
      );
      this.a(asw.a.LIVING_CAVE, new aow[]{new aow("rift_dead_cat_8", "Montezuma's Eighth", 22, 43, -220, "Break the snow", 22, 44, -220)});
      this.a(asw.a.STILLGORE_CHATEAU, new aow[]{new aow("rift_dead_cat_9", "Montezuma's Ninth", 152, 80, -14)});
   }

   @Override
   public boolean shouldRender() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.riftDeadCatWaypoints.isTrue();
   }
}
