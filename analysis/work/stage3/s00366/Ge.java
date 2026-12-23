package net.badlion.a;
import mc.*;

import java.util.HashMap;

public class Ge extends zt {
   private static final String ahl = db.jl.ad("ts-channel-icon", "blc/textures/gui/teamspeak/channel.png");
   private static final String ahm = db.jl.ad("ts-private-channel-icon", "blc/textures/slideout/mods/teamspeak/private_channel_icon.png");
   protected final PI ahn;
   protected final pm aho;
   private final zt ahp;
   private final zt ahq;
   private Av ahr;
   protected boolean ahs = true;

   public Ge(PI var1, pm var2) {
      this.ahn = var1;
      this.aho = var2;
      this.bT("ts-menu-channel");
      this.ahp = this.EQ();
      this.y(this.ahp);
      this.ahq = new zt().bT("ts-menu-channel-sub");
      if (var1.visible) {
         for (PJ var4 : var1.aGm) {
            this.ahq.y(new Gh(var4, var1));
         }
      }

      for (PI var6 : var1.aGl) {
         this.ahq.y(new Ge(var6, this.aho));
      }

      if (!this.ahn.toggled) {
         this.y(this.ahq);
      }

      this.a(new Kc[]{Kc.MOUSE_CLICK, Kc.CURSOR_TYPE});
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (var3 == 0 && this.ac(var1, var2)) {
         HashMap var4 = new HashMap();
         var4.put("clid", String.valueOf(db.jJ.SU()));
         var4.put("cid", String.valueOf(this.ahn.channelId));
         db.jJ.a("clientmove", var4);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.ac(var1, var2) ? gG.a.HAND : null;
   }

   private boolean ac(int var1, int var2) {
      return this.ahs && this.ahp.H(var1, var2) && (this.ahr == null || !this.ahr.H(var1, var2));
   }

   protected zt EQ() {
      zt var1 = new zt().bT("ts-menu-name-anchor");
      this.a(var1);
      var1.d(new zu[]{new Ae(ahl).bT("ts-menu-name-channel-icon"), new Ah(this.ahn.name).bT("ts-menu-name-channel-name")});
      if (this.ahn.aGq) {
         var1.y(new Ae(ahm).bT("ts-menu-name-channel-pass-icon"));
      }

      return var1;
   }

   protected void a(zt var1) {
      if (this.ahn.aGl.size() <= 0 && this.ahn.aGm.size() <= 0) {
         var1.Z(31.0F);
      } else {
         var1.y(this.ahr = new Av(-90.0F, new Gf(this)).bT("ts-menu-name-channel-toggle"));
         if (this.ahn.toggled) {
            this.ahr.toggle();
         }
      }
   }

   protected void ER() {
      if (this.ahn.toggled && this.ahq.isRegistered()) {
         this.ahq.rE();
         this.x(this.ahq);
      } else if (!this.ahn.toggled && !this.ahq.isRegistered()) {
         this.y(this.ahq);
         this.ahq.k(this.aho);
      }
   }
}
