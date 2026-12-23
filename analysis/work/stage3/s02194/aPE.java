package net.badlion.a;
import mc.*;

import org.joml.Matrix4f;

public class aPE implements Wa {
   private final bbo cVI;

   public aPE(bbo var1) {
      this.cVI = var1;
   }

   @Override
   public void b(String var1, int var2, int var3) {
      this.cVI.a(var1, var2, var3);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void a(Wa.a var1, float var2) {
      if (this.cVI instanceof bbr) {
         switch (var1) {
            case PLAYER_LEFT_ARMWEAR:
               ((bbr)this.cVI).a.c(var2);
               break;
            case PLAYER_RIGHT_ARMWEAR:
               ((bbr)this.cVI).b.c(var2);
               break;
            case PLAYER_LEFT_LEGWEAR:
               ((bbr)this.cVI).c.c(var2);
               break;
            case PLAYER_RIGHT_LEGWEAR:
               ((bbr)this.cVI).d.c(var2);
               break;
            case PLAYER_BODY_WEAR:
               ((bbr)this.cVI).v.c(var2);
         }
      }

      if (this.cVI instanceof bbj) {
         switch (var1) {
            case BIPED_HEAD:
               ((bbj)this.cVI).e.c(var2);
               break;
            case BIPED_HEADWEAR:
               ((bbj)this.cVI).f.c(var2);
               break;
            case BIPED_BODY:
               ((bbj)this.cVI).g.c(var2);
               break;
            case BIPED_LEFT_ARM:
               ((bbj)this.cVI).i.c(var2);
               break;
            case BIPED_RIGHT_ARM:
               ((bbj)this.cVI).h.c(var2);
               break;
            case BIPED_LEFT_LEG:
               ((bbj)this.cVI).k.c(var2);
               break;
            case BIPED_RIGHT_LEG:
               ((bbj)this.cVI).j.c(var2);
         }
      }
   }

   @Override
   public void b(Wa.a var1, float var2) {
      if (this.cVI instanceof bbr) {
         switch (var1) {
            case PLAYER_LEFT_ARMWEAR:
               ((bbr)this.cVI).a.a(var2);
               break;
            case PLAYER_RIGHT_ARMWEAR:
               ((bbr)this.cVI).b.a(var2);
               break;
            case PLAYER_LEFT_LEGWEAR:
               ((bbr)this.cVI).c.a(var2);
               break;
            case PLAYER_RIGHT_LEGWEAR:
               ((bbr)this.cVI).d.a(var2);
               break;
            case PLAYER_BODY_WEAR:
               ((bbr)this.cVI).v.a(var2);
            case BIPED_HEAD:
            case BIPED_HEADWEAR:
            case BIPED_BODY:
            case BIPED_LEFT_ARM:
            case BIPED_RIGHT_ARM:
            case BIPED_LEFT_LEG:
            case BIPED_RIGHT_LEG:
            default:
               break;
            case PLAYER_CLOAK:
               ((bbr)this.cVI).c(var2);
         }
      }

      if (this.cVI instanceof bbj) {
         switch (var1) {
            case BIPED_HEAD:
               ((bbj)this.cVI).e.a(var2);
               break;
            case BIPED_HEADWEAR:
               ((bbj)this.cVI).f.a(var2);
               break;
            case BIPED_BODY:
               ((bbj)this.cVI).g.a(var2);
               break;
            case BIPED_LEFT_ARM:
               ((bbj)this.cVI).i.a(var2);
               break;
            case BIPED_RIGHT_ARM:
               ((bbj)this.cVI).h.a(var2);
               break;
            case BIPED_LEFT_LEG:
               ((bbj)this.cVI).k.a(var2);
               break;
            case BIPED_RIGHT_LEG:
               ((bbj)this.cVI).j.a(var2);
         }
      }
   }

   @Override
   public Wb a(Wa.a var1) {
      if (this.cVI instanceof bbr) {
         switch (var1) {
            case PLAYER_LEFT_ARMWEAR:
               return new aPG(((bbr)this.cVI).a);
            case PLAYER_RIGHT_ARMWEAR:
               return new aPG(((bbr)this.cVI).b);
            case PLAYER_LEFT_LEGWEAR:
               return new aPG(((bbr)this.cVI).c);
            case PLAYER_RIGHT_LEGWEAR:
               return new aPG(((bbr)this.cVI).d);
            case PLAYER_BODY_WEAR:
               return new aPG(((bbr)this.cVI).v);
         }
      }

      if (this.cVI instanceof bbj) {
         switch (var1) {
            case BIPED_HEAD:
               return new aPG(((bbj)this.cVI).e);
            case BIPED_HEADWEAR:
               return new aPG(((bbj)this.cVI).f);
            case BIPED_BODY:
               return new aPG(((bbj)this.cVI).g);
            case BIPED_LEFT_ARM:
               return new aPG(((bbj)this.cVI).i);
            case BIPED_RIGHT_ARM:
               return new aPG(((bbj)this.cVI).h);
            case BIPED_LEFT_LEG:
               return new aPG(((bbj)this.cVI).k);
            case BIPED_RIGHT_LEG:
               return new aPG(((bbj)this.cVI).j);
         }
      }

      return null;
   }

   @Override
   public void a(Wb var1) {
      this.cVI.s.remove(((aPG)var1).bJt());
   }

   public bbo bJs() {
      return this.cVI;
   }

   @Override
   public Matrix4f p(String var1) {
      return null;
   }
}
