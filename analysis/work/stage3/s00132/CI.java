package net.badlion.a;
import mc.*;

public class CI extends qH {
   public CI(At.a var1, At.a var2) {
      zu var3 = ((Ab)new Ab().bT("save-discard-body"))
         .d(
            new zu[]{
               (zu)((Ah)new Ah("You have unsaved changes.").c(new String[]{"center-text", "parent-width"})).b(new Kp(30.0F)),
               new zt()
                  .a(new Kp(300.0F), new Kp(50.0F))
                  .bT("flex-row-start")
                  .d(
                     new zu[]{
                        new zt().p(50.0F, 50.0F).d(new zu[]{(zu)((Ae)new Ae(gP.vJ).p(40.0F, 40.0F)).a(Ks.a.CENTER, Ks.a.CENTER)}),
                        ((Ay)((Ay)((Ay)new Ay().p(230.0F, 50.0F)).R(20.0F)).d(new zu[]{new Ah("Save").c(new String[]{"center-text", "parent-size"})}))
                           .f(() -> {
                              this.close(false);
                              var1.onClick();
                           })
                     }
                  ),
               new zt()
                  .a(new Kp(300.0F), new Kp(50.0F))
                  .bT("flex-row-start")
                  .d(
                     new zu[]{
                        new zt().p(50.0F, 50.0F).d(new zu[]{(zu)((Ae)new Ae(gP.vk).p(40.0F, 40.0F)).a(Ks.a.CENTER, Ks.a.CENTER)}),
                        ((Ay)((Ay)((Ay)new Ay().p(230.0F, 50.0F)).R(20.0F)).d(new zu[]{new Ah("Discard").c(new String[]{"center-text", "parent-size"})}))
                           .f(() -> {
                              this.close(false);
                              var2.onClick();
                           })
                     }
                  )
            }
         );
      this.p(var3);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
