package net.badlion.a;
import mc.*;

import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.util.function.Function;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.SystemUtils;
import org.lwjgl.input.Keyboard;

public class XD extends Xv {
   public static Function<Integer, Integer> aOk;

   @Override
   public Xv.a dL(int var1) {
      Xv.a var2 = (Xv.a)aOe.inverse().get(var1);
      return var2 != null ? var2 : Xv.a.KEY_UNKNOWN;
   }

   @Override
   public int j(Xv.a var1) {
      if (var1 == null) {
         return 0;
      } else {
         if (var1 == Xv.a.KEY_LALT) {
            var1 = Xv.a.KEY_LMENU;
         } else if (var1 == Xv.a.KEY_RALT) {
            var1 = Xv.a.KEY_RMENU;
         }

         Integer var2 = (Integer)aOe.get(var1);
         return var2 != null ? var2 : 0;
      }
   }

   @Override
   public boolean k(Xv.a var1) {
      if (var1 != null && var1 != Xv.a.KEY_UNKNOWN) {
         if (var1 == Xv.a.KEY_LALT) {
            var1 = Xv.a.KEY_LMENU;
         } else if (var1 == Xv.a.KEY_RALT) {
            var1 = Xv.a.KEY_RMENU;
         }

         return var1.name().startsWith("KEY_MOUSE") ? db.minecraft.isKeyDown((Integer)aOe.get(var1)) : Keyboard.isKeyDown((Integer)aOe.get(var1));
      } else {
         return false;
      }
   }

   @Override
   public String getClipboard() {
      try {
         Transferable var1 = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null);
         if (var1 != null && var1.isDataFlavorSupported(DataFlavor.stringFlavor)) {
            return (String)var1.getTransferData(DataFlavor.stringFlavor);
         }
      } catch (Exception var2) {
      }

      return "";
   }

   @Override
   public void eH(String var1) {
      if (!StringUtils.isEmpty(var1)) {
         try {
            StringSelection var2 = new StringSelection(var1);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(var2, null);
         } catch (Exception var3) {
         }
      }
   }

   @Override
   public boolean l(Xv.a var1) {
      return var1 == Xv.a.KEY_LCONTROL || var1 == Xv.a.KEY_RCONTROL;
   }

   @Override
   public boolean m(Xv.a var1) {
      return var1 == Xv.a.KEY_LMENU || var1 == Xv.a.KEY_RMENU;
   }

   @Override
   public boolean n(Xv.a var1) {
      return var1 == Xv.a.KEY_LSHIFT || var1 == Xv.a.KEY_RSHIFT;
   }

   @Override
   public boolean dM(int var1) {
      throw new UnsupportedOperationException("This function is only available for versions of minecraft supporting GLFW");
   }

   @Override
   public int dN(int var1) {
      return SystemUtils.IS_OS_WINDOWS && aOk != null ? aOk.apply(var1) : 0;
   }
}
