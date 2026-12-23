package net.badlion.a;
import mc.*;

public class pm extends yM {
   private static final String JQ = db.jl.ad("ts-teamspeak-icon", "blc/textures/slideout/mods/teamspeak/teamspeak_icon.png");
   private static final String JR = db.jl.ad("ts-server-default-icon", "blc/textures/gui/teamspeak/server.png");
   private static final String JT = db.jl.ad("ts-messages-icon", "blc/textures/gui/teamspeak/messages.png");
   public static final String JU = db.jl.ad("ts-unmute-mic-icon", "blc/textures/gui/teamspeak/unmute_mic.png");
   public static final String JV = db.jl.ad("ts-mute-mic-icon", "blc/textures/gui/teamspeak/mute_mic.png");
   public static final String JW = db.jl.ad("ts-mute-sound-icon", "blc/textures/gui/teamspeak/mute_speaker.png");
   public static final String JX = db.jl.ad("ts-unmute-sound-icon", "blc/textures/gui/teamspeak/unmute_speaker.png");
   private static final String JY = db.jl.ad("ts-connect-icon", "blc/textures/gui/teamspeak/connect.png");
   private static final String JZ = db.jl.ad("ts-disconnect-icon", "blc/textures/gui/teamspeak/disconnect.png");
   private final AC<?> Ka;
   private final AC<?> Kb;
   private final zt Kc;
   private final Ab<?> Kd;
   private zt Bm;

   public pm() {
      this.aM(true);
      PJ var1 = db.jJ.SV();
      zu var2 = ((Ab)new Ab().bT("ts-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("ts-menu-header"))
                  .d(new zu[]{((Ae)new Ae(JQ).bT("ts-menu-header-logo")).bx(true), new Ah("TEAMSPEAK 3").bT("ts-menu-header-text")}),
               new zt()
                  .bT("ts-menu-anchor")
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("ts-menu-controls"))
                           .d(
                              new zu[]{
                                 ((AC)new AC("ts-menu-controls-icon", JY).f(new pp(this))).bT("ts-menu-controls-icon"),
                                 ((AC)new AC("ts-menu-controls-icon", JZ).f(new pq(this))).bT("ts-menu-controls-icon"),
                                 this.Ka = new AC<AC<AC<?>>>("ts-menu-controls-icon", var1 != null && !var1.micMuted ? JV : JU)
                                    .f(new pn(this))
                                    .bT("ts-menu-controls-icon"),
                                 this.Kb = new AC<AC<AC<?>>>("ts-menu-controls-icon", var1 != null && !var1.soundMuted ? JW : JX)
                                    .f(new po(this))
                                    .bT("ts-menu-controls-icon")
                              }
                           ),
                        this.Kc = new zt().bT("ts-menu-channels"),
                        ((Ab)new Ab().bT("ts-menu-chat"))
                           .d(
                              new zu[]{
                                 new zt()
                                    .bT("ts-menu-chat-header")
                                    .d(
                                       new zu[]{
                                          new Ae(JT).bT("ts-menu-chat-header-icon"), new Ah(LC.b("Recent Chat Messages")).bT("ts-menu-chat-header-title")
                                       }
                                    ),
                                 this.Kd = new Ab<Ab<?>>().bT("ts-menu-chat-container")
                              }
                           )
                     }
                  )
            }
         );
      gL var3 = this.Kd.Bj().Bz();
      var3.a(gL.a.END);
      this.p(var2);
      this.vd();
      this.ve();
      db.jJ.Td();
      db.jJ.Tf();
      db.jJ.Th();
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void tick() {
      super.tick();
      if (db.jJ.Td()) {
         this.uZ();
      }

      if (db.jJ.Tf()) {
         this.vb();
      }

      if (db.jJ.Th()) {
         this.vc();
      }
   }

   private void uZ() {
      PJ var1 = db.jJ.SV();
      if (var1 != null) {
         this.Ka.Ca().cb(!var1.micMuted ? JV : JU);
         this.Kb.Ca().cb(!var1.soundMuted ? JW : JX);
      }
   }

   public void va() {
      this.Kc.Bl();
   }

   private void vb() {
      float var1 = this.Bm.Bj().Bz().nC();

      for (zu var3 : this.Kc.getChildren()) {
         var3.rE();
      }

      this.Kc.getChildren().clear();
      this.vd();

      for (zu var5 : this.Kc.getChildren()) {
         var5.k(this);
      }

      this.Kc.Bl();
      this.Bm.Bj().Bz().y(var1);
   }

   private void vc() {
      for (zu var2 : this.Kd.getChildren()) {
         var2.rE();
      }

      this.Kd.getChildren().clear();
      this.ve();

      for (zu var4 : this.Kd.getChildren()) {
         var4.k(this);
      }

      this.Kd.Bl();
   }

   private void vd() {
      this.Kc
         .y(
            new zt()
               .bT("ts-menu-channels-header")
               .d(new zu[]{new Ae(JR).bT("ts-menu-channels-header-icon"), new Ah(db.jJ.getName()).bT("ts-menu-channels-header-text")})
         );
      this.Bm = new zt().bT("ts-menu-channels-anchor");
      this.Kc.y(this.Bm);
      synchronized (db.jJ.aGb) {
         for (PI var3 : db.jJ.SS()) {
            if (var3.aGo) {
               this.Bm.y(new Gg(var3, this));
            } else {
               this.Bm.y(new Ge(var3, this));
            }
         }
      }
   }

   private void ve() {
      for (String var3 : db.jJ.ST()) {
         this.Kd.y(new Ah(var3).bT("ts-menu-chat-message"));
      }
   }
}
