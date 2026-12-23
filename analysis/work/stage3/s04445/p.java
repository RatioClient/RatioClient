package net.badlion.a;
import mc.*;

import org.joml.Matrix4f;

public class p implements VS {
   public o controller;

   public p(o var1) {
      this.controller = var1;
   }

   @Override
   public void b(String var1, int var2, int var3) {
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void a(Wa.a var1, float var2) {
      switch (var1) {
         case BIPED_BODY:
            this.controller.a(this.controller.cm.oZ.get(0).pc.pF.get("low_body"));
            db.iW.A(180.0F, 0.0F, 0.0F, 1.0F);
            db.iW.s(0.0F, -0.375F, 0.0F);
            break;
         case BIPED_HEAD:
            this.controller.a(this.controller.cm.oZ.get(0).pc.pF.get("head"));
            db.iW.A(180.0F, 0.0F, 0.0F, 1.0F);
            db.iW.A(180.0F, 0.0F, 1.0F, 0.0F);
            break;
         case BIPED_LEFT_ARM:
            this.controller.a(this.controller.cm.oZ.get(0).pc.pF.get("low_left_arm.end"));
            db.iW.s(-0.0625F, -0.5F, 0.0F);
            break;
         case BIPED_RIGHT_ARM:
            this.controller.a(this.controller.cm.oZ.get(0).pc.pF.get("low_right_arm.end"));
            db.iW.s(0.0625F, -0.5F, 0.0F);
            break;
         case BIPED_LEFT_LEG:
            this.controller.a(this.controller.cm.oZ.get(0).pc.pF.get("low_left_leg"));
            db.iW.A(180.0F, 0.0F, 1.0F, 0.0F);
            db.iW.s(0.0F, -0.375F, 0.0F);
            break;
         case BIPED_RIGHT_LEG:
            this.controller.a(this.controller.cm.oZ.get(0).pc.pF.get("low_leg_right"));
            db.iW.A(180.0F, 0.0F, 1.0F, 0.0F);
            db.iW.s(0.0F, -0.375F, 0.0F);
      }
   }

   @Override
   public void b(Wa.a var1, float var2) {
   }

   @Override
   public void a(Wb var1) {
   }

   @Override
   public Wb a(Wa.a var1) {
      return null;
   }

   @Override
   public Matrix4f p(String var1) {
      return this.controller.cm.oZ.get(0).pc.pF.get(var1).pM;
   }

   @Override
   public void b(String var1, float var2) {
      this.controller.a(this.controller.cm.oZ.get(0).pc.pF.get(var1));
   }
}
