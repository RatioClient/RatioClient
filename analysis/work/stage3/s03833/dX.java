package net.badlion.a;
import mc.*;

@aBN
public class dX implements gl {
   private Xv.a loadKey = Xv.a.KEY_DIVIDE;
   private Xv.a moveKey = Xv.a.KEY_SUBTRACT;
   private Xv.a exportKey = Xv.a.KEY_MULTIPLY;
   private boolean migratedKeys = false;
   private gm loadKeybind = new gm(Xv.a.KEY_DIVIDE, false, false, false);
   private gm moveKeybind = new gm(Xv.a.KEY_SUBTRACT, false, false, false);
   private gm exportKeybind = new gm(Xv.a.KEY_MULTIPLY, false, false, false);

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.loadKeybind.b(this.loadKey);
         this.moveKeybind.b(this.moveKey);
         this.exportKeybind.b(this.exportKey);
         this.migratedKeys = true;
      }

      this.loadKeybind.c(Xv.a.KEY_DIVIDE);
      this.moveKeybind.c(Xv.a.KEY_SUBTRACT);
      this.exportKeybind.c(Xv.a.KEY_MULTIPLY);
      var1.a(
         new gn(LC.b("Schematica"), LC.b("Load Menu"), this.loadKeybind, new dY(this)),
         new gn(LC.b("Schematica"), LC.b("Move Menu"), this.moveKeybind, new dZ(this)),
         new gn(LC.b("Schematica"), LC.b("Export Menu"), this.exportKeybind, new ea(this))
      );
   }

   public gm jB() {
      return this.loadKeybind;
   }

   public gm jC() {
      return this.moveKeybind;
   }

   public gm jD() {
      return this.exportKeybind;
   }
}
