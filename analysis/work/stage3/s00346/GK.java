package net.badlion.a;
import mc.*;

import java.util.UUID;

public abstract class GK extends Ab<GK> {
   private final UUID uuid;
   protected boolean Hx;
   protected Ab<?> adb;

   public GK(UUID var1, String var2, aCN var3) {
      this.uuid = var1;
      this.bT("party-menu-member-container-entry")
         .d(
            new zu[]{
               this.adb = new Ab<Ab<Ab<?>>>()
                  .bT("party-menu-member-container-entry-container")
                  .d(new zu[]{new DZ(this.Fm(), var3).bT("party-menu-member-container-entry-head")})
            }
         );
      this.adb.d(new zu[]{new zt().bT("party-menu-member-container-text-container").d(new zu[]{new Ah(var2).bT("party-menu-member-container-entry-name")})});
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_HOVER});
   }

   @Override
   public void a(IR var1) {
      if (this.Hx) {
         aCN var2 = this.nv().oh();
         gI.a(this.x, this.y, this.width, this.height, var2);
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Hx = false;
         return false;
      } else {
         return this.Hx = this.H(var1, var2);
      }
   }

   public WJ Fm() {
      WJ var1 = db.getInstance().fo().Q(this.uuid);
      return var1 != null ? var1 : db.jl.eN();
   }
}
