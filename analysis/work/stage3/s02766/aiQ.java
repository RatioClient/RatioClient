package net.badlion.a;
import mc.*;

public abstract class aiQ extends aiP implements aiJ {
   private final transient f defaultBox = this.aDX();
   private final transient String name;
   private transient f box;
   private transient boolean biU = false;

   protected abstract f aDX();

   public abstract String aDP();

   public abstract void disable();

   public aiQ(String var1) {
      this.name = var1;
   }

   public aiQ(String var1, aiO var2) {
      super(var2);
      this.name = var1;
   }

   @Override
   public String getBoxId() {
      return this.getName();
   }

   @Override
   public void init() {
      Yl var1 = db.getInstance().getActiveModProfile();
      f var2 = var1.getBoxForName(this.getBoxId());
      if (var2 != null) {
         this.box = var2;
      } else {
         this.box = this.defaultBox.clone();
         this.box.setIdentifier(this.getBoxId());
         var1.addBox(this.box);
      }

      if (this.aEa()) {
         db.getInstance().getModProfileManager().aon().a(this.box);
         this.biU = true;
      }

      super.init();
   }

   @Override
   public void reset() {
      Yl var1 = db.getInstance().getActiveModProfile();
      if (this.box != null) {
         if (this.box instanceof i && ((i)this.box).getParent().isEditable()) {
            gy.a((i)this.box);
         }

         if (this.biU) {
            db.getInstance().getModProfileManager().aon().b(this.box);
         }

         var1.removeBox(this.box);
         this.box = this.defaultBox.clone();
         this.box.setIdentifier(this.getBoxId());
         var1.addBox(this.box);
         if (this.biU) {
            db.getInstance().getModProfileManager().aon().a(this.box);
         }

         this.biU = true;
      }

      super.reset();
   }

   public void aDY() {
      this.fd(true);
   }

   public void fd(boolean var1) {
      if (this.mz() instanceof d) {
         throw new IllegalStateException("ComputedBox must be given a width and height when rendered!");
      } else {
         this.c(this.defaultBox.getWidth(), this.defaultBox.getHeight(), var1);
      }
   }

   public void bn(int var1, int var2) {
      this.c(var1, var2, true);
   }

   public void c(float var1, float var2, boolean var3) {
      net.badlion.clientcommon.mods.render.bV.a(var1, var2, var3, this);
   }

   protected void a(Ky var1, boolean var2) {
      net.badlion.clientcommon.mods.render.bV.a(var1, var2, this);
   }

   protected void e(Ky var1) {
      net.badlion.clientcommon.mods.render.bV.a(var1, this);
   }

   public void aDZ() {
      net.badlion.clientcommon.mods.render.bV.aDZ();
   }

   public void fe(boolean var1) {
      net.badlion.clientcommon.mods.render.bV.fe(var1);
   }

   protected boolean aEa() {
      return this.isEnabled();
   }

   @aiK(
      aDT = 5,
      aDR = true
   )
   private void updateBox() {
      if (this.box != null) {
         boolean var1 = this.aEa();
         if (var1 != this.biU) {
            this.biU = var1;
            if (var1) {
               db.getInstance().getModProfileManager().aon().a(this.box);
            } else {
               db.getInstance().getModProfileManager().aon().b(this.box);
            }
         }
      }
   }

   @Override
   public f aDS() {
      return this.defaultBox;
   }

   @Override
   public f mz() {
      return this.box;
   }

   @Override
   public String getName() {
      return this.name;
   }

   @Override
   public void g(f var1) {
      this.box = var1;
   }

   @Override
   public boolean Lk() {
      return db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
   }
}
