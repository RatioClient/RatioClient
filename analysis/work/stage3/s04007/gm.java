package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

@aBN
public class gm {
   private Xv.a keyCode = Xv.a.KEY_UNKNOWN;
   private final MutableBoolean ctrlDown = new MutableBoolean(false);
   private final MutableBoolean altDown = new MutableBoolean(false);
   private final MutableBoolean shiftDown = new MutableBoolean(false);
   private aBS createdVersion;
   private String createdName;
   private transient Xv.a defaultKeycode = Xv.a.KEY_UNKNOWN;
   private transient boolean defaultCtrl = false;
   private transient boolean defaultAlt = false;
   private transient boolean defaultShift = false;
   private transient boolean isEditing = false;
   private transient boolean allowExtra = true;
   private transient boolean ignoreOtherCategories = false;

   public gm() {
   }

   public gm(Xv.a var1, boolean var2, boolean var3, boolean var4) {
      this.keyCode = var1;
      this.ctrlDown.setValue(var2);
      this.altDown.setValue(var3);
      this.shiftDown.setValue(var4);
   }

   public void F(boolean var1) {
      this.allowExtra = var1;
      if (!this.allowExtra) {
         this.ctrlDown.setValue(false);
         this.altDown.setValue(false);
         this.shiftDown.setValue(false);
      }
   }

   public void b(Xv.a var1) {
      this.keyCode = var1;
      this.validate();
      this.createdVersion = db.getInstance().fr();
      this.createdName = db.minecraft.getKeyName(db.jG.j(this.keyCode));
      db.jI.mb();
   }

   public Xv.a mh() {
      this.validate();
      return this.keyCode;
   }

   public MutableBoolean mi() {
      return this.ctrlDown;
   }

   public MutableBoolean mj() {
      return this.altDown;
   }

   public MutableBoolean mk() {
      return this.shiftDown;
   }

   public boolean isEditing() {
      return this.isEditing;
   }

   public void G(boolean var1) {
      this.isEditing = var1;
   }

   public boolean ml() {
      return this.allowExtra;
   }

   public aBS mm() {
      return this.createdVersion;
   }

   public boolean matches() {
      return db.jG.k(this.mh()) ? this.aa(db.jG.j(this.mh())) : false;
   }

   public boolean aa(int var1) {
      return this.a(var1, net.badlion.clientcommon.util.aP.bBE(), net.badlion.clientcommon.util.aP.bBH(), net.badlion.clientcommon.util.aP.bBF());
   }

   public boolean a(int var1, boolean var2, boolean var3, boolean var4) {
      this.validate();
      return db.jG.j(this.keyCode) == var1
         && (!this.ctrlDown.booleanValue() || var2)
         && (!this.altDown.booleanValue() || var3)
         && (!this.shiftDown.booleanValue() || var4)
         && !this.isEditing;
   }

   public void reset() {
      this.b(this.defaultKeycode);
      this.ctrlDown.setValue(this.defaultCtrl);
      this.altDown.setValue(this.defaultAlt);
      this.shiftDown.setValue(this.defaultShift);
      this.G(false);
   }

   public void c(Xv.a var1) {
      this.defaultKeycode = var1;
   }

   public void a(Xv.a var1, boolean var2, boolean var3, boolean var4) {
      this.defaultKeycode = var1;
      this.defaultCtrl = var2;
      this.defaultAlt = var3;
      this.defaultShift = var4;
   }

   public boolean mn() {
      this.validate();
      return this.defaultKeycode != this.keyCode
         || this.defaultCtrl != this.ctrlDown.booleanValue()
         || this.defaultAlt != this.altDown.booleanValue()
         || this.defaultShift != this.shiftDown.booleanValue();
   }

   public void H(boolean var1) {
      this.ignoreOtherCategories = var1;
   }

   public boolean mo() {
      return this.ignoreOtherCategories;
   }

   public String getName() {
      this.validate();
      String var1 = "";
      if (this.ml()) {
         if (this.mi().booleanValue()) {
            var1 = var1 + "CTRL + ";
         } else if (this.mj().booleanValue()) {
            var1 = var1 + "ALT + ";
         } else if (this.mk().booleanValue()) {
            var1 = var1 + "SHIFT + ";
         }
      }

      if (this.createdName == null) {
         var1 = var1 + db.minecraft.getKeyName(db.jG.j(this.keyCode));
      } else {
         var1 = var1 + this.createdName;
      }

      return var1;
   }

   private void validate() {
      if (this.keyCode == null) {
         this.keyCode = Xv.a.KEY_UNKNOWN;
      }

      if (db.jG.l(this.keyCode) || db.jG.m(this.keyCode) || db.jG.n(this.keyCode)) {
         this.ctrlDown.setValue(false);
         this.altDown.setValue(false);
         this.shiftDown.setValue(false);
      }
   }

   public gm mp() {
      gm var1 = new gm(this.keyCode, this.ctrlDown.booleanValue(), this.altDown.booleanValue(), this.shiftDown.booleanValue());
      var1.defaultKeycode = this.defaultKeycode;
      var1.defaultCtrl = this.defaultCtrl;
      var1.defaultAlt = this.defaultAlt;
      var1.defaultShift = this.defaultShift;
      var1.allowExtra = this.allowExtra;
      var1.ignoreOtherCategories = this.ignoreOtherCategories;
      return var1;
   }

   public static enum a {
      HOLD(LC.cW("Hold")),
      TOGGLE(LC.cW("Toggle"));

      private final String niceName;

      private a(String var3) {
         this.niceName = var3;
      }

      public String getNiceName() {
         return this.niceName;
      }
   }
}
