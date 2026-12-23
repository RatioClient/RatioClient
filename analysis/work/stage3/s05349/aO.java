package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.badlion.a.Yl;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBP;

public abstract class aO<T extends bF> extends Ys {
   @aBP
   protected net.badlion.clientcommon.util.az locked = new net.badlion.clientcommon.util.az(true);
   @aBP
   protected LinkedList<T> childMods = new LinkedList<>();
   protected transient boolean firstLoaded = false;
   protected transient boolean registeredChildren = false;
   protected transient net.badlion.a.f box;
   private transient String boxId;

   public aO(String var1, String var2, boolean var3, Yv... var4) {
      this(var1, var2, null, var3, var4);
   }

   public aO(String var1, String var2, String var3, boolean var4, Yv... var5) {
      super(var1, var2, var4, var5);
      this.boxId = var3;
   }

   public String getBoxId() {
      return this.boxId == null ? this.getName() : this.boxId;
   }

   @Override
   public void init() {
      Yl var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile();
      net.badlion.a.f var2 = var1.getBoxForName(this.getBoxId());
      if (var2 != null) {
         this.box = var2;
      } else if (this.isEnabled() && this.isLocked()) {
         this.box = this.createDefaultBox();
         if (this.box != null) {
            this.box.setIdentifier(this.getBoxId());
         }
      }

      if (this.isEnabled() && this.box != null) {
         var1.registerBox(this.box);
      }

      super.init();
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      if (this.childMods == null || this.childMods.size() == 0) {
         this.reset();
      }

      for (bF var3 : this.childMods) {
         var3.setEnabled(var1);
         var3.getDisableInF3().ao(this.getDisableInF3());
      }

      if (this.locked.booleanValue()) {
         if (var1) {
            if (this.box == null) {
               this.updateBox();
            } else {
               net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().registerBox(this.box);
            }
         } else if (this.box != null) {
            net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().unregisterBox(this.box);
         }
      }
   }

   @Override
   public void reset() {
      this.locked.setValue(true);

      for (bF var2 : this.childMods) {
         var2.reset();
      }

      this.updateBox();
      super.reset();
   }

   public LinkedList<T> getDefaultChildren() {
      return new LinkedList<>();
   }

   public void registerChildren() {
      if (!this.registeredChildren) {
         this.registeredChildren = true;
         if (this.childMods == null || this.childMods.isEmpty()) {
            this.childMods = this.getDefaultChildren();
            this.firstLoaded = true;
         }

         Yl var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile();

         for (bF var3 : this.childMods) {
            var1.registerMod(var3);
         }
      }
   }

   public void updateBox() {
      Yl var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile();
      if (this.box != null) {
         var1.unregisterBox(this.box);
         var1.removeBox(this.box);
      }

      this.box = this.createDefaultBox();
      if (this.box != null) {
         var1.registerBox(this.box);
      }
   }

   public void lock() {
      aP var1 = new aP(this);
      this.lock(var1);
   }

   public void lock(aO.a<T> var1) {
      Yl var2 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile();
      if (this.box != null) {
         var2.unregisterBox(this.box);
         var2.removeBox(this.box);
      }

      ArrayList var3 = new ArrayList();

      for (bF var5 : this.childMods) {
         if (var1.K(var5)) {
            var3.add(var5.mz());
            var2.unregisterBox(var5.mz());
            var2.removeBox(var5.mz());
         }
      }

      net.badlion.a.h var6 = net.badlion.a.g.e(var3);
      if (var6 != null) {
         var6.setIdentifier(this.getBoxId());
         var6.setEditable(false);
         this.box = var6;
         net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().registerBox(var6);
         this.updateBoxes(var6.getBoxes());
         this.locked.setValue(true);
      }
   }

   public void unlock() {
      if (this.box != null && this.box instanceof net.badlion.a.h) {
         net.badlion.a.h var1 = (net.badlion.a.h)this.box;
         Yl var2 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile();
         var2.unregisterBox(var1);
         var2.removeBox(var1);
         List var3 = net.badlion.a.g.a(var1);
         this.updateBoxes(var3);

         for (net.badlion.a.b var5 : var3) {
            var2.registerBox(var5);
         }

         this.box = null;
      }

      this.locked.setValue(false);
   }

   private void updateBoxes(List<? extends net.badlion.a.f> var1) {
      for (net.badlion.a.f var3 : var1) {
         for (bF var5 : this.childMods) {
            if (var5.mz() == null && var3.getIdentifier().equalsIgnoreCase(var5.getName())) {
               var5.g(var3);
            } else if (var5.mz() != null && var3.getIdentifier().equalsIgnoreCase(var5.mz().getIdentifier())) {
               var5.g(var3);
            }
         }
      }
   }

   public void addChild(T var1) {
      var1.init();
      var1.getDisableInF3().setValue(this.getDisableInF3().getValue());
      this.childMods.add((T)var1);
      List var2 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getAllMods();
      if (!var2.contains(var1)) {
         var2.add(var1);
      }
   }

   public void removeChild(T var1) {
      net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().forceRemove(var1);
      this.childMods.remove(var1);
   }

   public void clearChildren() {
      this.registeredChildren = false;
      Iterator var1 = this.childMods.iterator();
      Yl var2 = this.getActiveModProfile();

      while (var1.hasNext()) {
         bF var3 = (bF)var1.next();
         var3.setEnabled(false);
         var2.removeBox(var3.mz());
         var2.forceRemove(var3);
         var1.remove();
      }
   }

   public List<T> getChildMods() {
      return new ArrayList<>(this.childMods);
   }

   public boolean isLocked() {
      return this.locked.getValue();
   }

   public abstract net.badlion.a.h createDefaultBox();

   public interface a<T> {
      boolean K(T var1);
   }
}
