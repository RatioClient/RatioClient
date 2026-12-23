package net.badlion.a;
import mc.*;

public class yy extends Ay<yy> {
   private final azC roomData;

   public yy(int var1, int var2, azC var3) {
      this.roomData = var3;
      this.a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START));
      this.s(var1, var2);
      this.O(10.0F);
      this.bT("voice-rounded-element-style");
      this.a(new Kc[]{Kc.MOUSE_DOUBLE_CLICK});
      this.y(
         new zt()
            .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
            .s(var1 / 2.0F, var2)
            .d(new zu[]{(zu)((Ah)((Ah)new Ah(var3.aLL()).bT("voice-text-content-style")).R(16.0F)).O(12.0F), this.a(var3)})
      );
      this.y(
         new zt()
            .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
            .s(var1 / 2.0F, var2)
            .d(
               new zu[]{
                  !var3.boC() ? null : (zu)((Ae)((Ae)((Ae)new Ae(gP.wl).a(yx.Tn)).p(18.0F, 21.0F)).P(8.0F)).O(12.0F),
                  (zu)((Ah)((Ah)((Ah)new Ah(var3.boD() + "/" + var3.boE()).bT("voice-text-content-dim-style")).P(2.0F)).O(12.0F)).Q(0.0F),
                  (zu)((Ae)((Ae)new Ae(gP.yR).p(22.0F, 25.0F)).P(16.0F)).O(12.0F)
               }
            )
      );
      this.y(new II(LC.b("Double Click to Join")));
      this.nx();
   }

   private zu<?> a(azC var1) {
      if (var1.boG()) {
         return (zu<?>)((Ae)((Ae)new Ae(gP.zG).p(21.0F, 21.0F)).R(8.0F)).O(14.0F);
      } else {
         return var1.boF() ? (zu)((Ae)((Ae)new Ae(gP.zF).p(21.0F, 21.0F)).R(8.0F)).O(15.0F) : null;
      }
   }

   @Override
   public boolean n(int var1, int var2, int var3) {
      if (yC.TA.aGZ()) {
         new yw(this.roomData).zg();
      } else {
         net.badlion.a.aza.bnA().a(aHH.a.WARNING, LC.b("Please wait a bit before doing this again!"));
      }

      return true;
   }
}
