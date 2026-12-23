package net.badlion.a;
import mc.*;

public class pr extends yM {
   private final VJ Kf;
   private String name;
   private String ip;
   private VJ.b Kg;
   private final boolean Kh;

   public pr() {
      this(null);
   }

   public pr(VJ var1) {
      this(var1, false);
   }

   public pr(VJ var1, boolean var2) {
      this.aN(true);
      this.aM(true);
      this.Kf = var1;
      this.Kh = var2;
      String var3 = var2 ? LC.b("Edit Server Info") : LC.b("Add Server");
      if (var1 != null) {
         this.name = var1.getServerName();
         this.ip = var1.Vy();
         this.Kg = var1.ado();
      } else {
         this.name = LC.b("Minecraft Server");
         this.ip = "";
         this.Kg = VJ.b.PROMPT;
      }

      Ab var4 = (Ab)((Ab)new Ab().bT("add-edit-server-menu-container"))
         .d(
            new zu[]{
               new Aa(var3).BU(),
               ((Ab)new Ab().bT("add-edit-server-menu-header-container"))
                  .d(new zu[]{new Ah(LC.b("Configure your Multiplayer Server")).bT("add-edit-server-menu-header-text")}),
               ((Ab)new Ab().bT("add-edit-server-menu-main-container"))
                  .d(
                     new zu[]{
                        new zt()
                           .bT("add-edit-server-menu-input-container")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Server Name")).bT("add-edit-server-menu-text-label"),
                                 new EI("", this.name, new ps(this)).bT("add-edit-server-menu-input-field")
                              }
                           ),
                        new zt()
                           .bT("add-edit-server-menu-input-container")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Server Address")).bT("add-edit-server-menu-text-label"),
                                 new EI("", this.ip, new pt(this)).bT("add-edit-server-menu-input-field")
                              }
                           ),
                        new zt()
                           .bT("add-edit-server-menu-input-container")
                           .d(
                              new zu[]{
                                 new AK(LC.cW("Server Resource Packs: {0}"), this.Kg, VJ.b.values(), new pu(this), new pv(this))
                                    .bT("add-edit-server-menu-list-button")
                              }
                           )
                     }
                  ),
               ((Ab)new Ab().bT("add-edit-server-menu-footer-container"))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.b("Cancel")).bT("add-edit-server-menu-footer-button")).f(new pw(this)),
                        ((AO)((AO)new AO(LC.b("Done")).bT("add-edit-server-menu-footer-button")).bT("add-edit-server-menu-footer-join-button"))
                           .f(new px(this, var1))
                     }
                  )
            }
         );
      this.c(new zu[]{var4});
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
