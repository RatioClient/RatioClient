package net.badlion.a;
import mc.*;

public class JB extends IR {
   public JB() {
      super("Transparent");
   }

   @Override
   public void h(IR var1) {
      super.h(var1);
      if (db.eX()) {
         var1.textData = new Jm(new aCN(-16777216), MT.ROBOTO_REGULAR, IR.a.alL);
         var1.subTitleTextData = new Jm(IR.a.alN, MT.ROBOTO_REGULAR);
         var1.headerTextData = new Jm(new aCN(-1), MT.ROBOTO_REGULAR, IR.a.SMALL);
         var1.subHeaderTextData = new Jm(IR.a.SMALL, MT.ROBOTO_REGULAR);
         var1.fancyFont = new Jm(new aCN(-1), MT.ROBOTO_REGULAR, IR.a.alL);
         var1.oldFont = new Jm(new aCN(-1), MT.MINECRAFT, IR.a.alL);
         var1.boldFont = new Jm(new aCN(-1), MT.ROBOTO_REGULAR, IR.a.alL);
         var1.placeholderTextData = new Jm(new aCN(855638016), MT.ROBOTO_REGULAR, IR.a.alL);
         var1.unselectedTextData = new Jm(new aCN(Integer.MIN_VALUE), MT.ROBOTO_REGULAR, IR.a.alL);
         var1.successTextData = new Jm(new aCN(-16725194), MT.ROBOTO_REGULAR, IR.a.alL);
      }
   }
}
