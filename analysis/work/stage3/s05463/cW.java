package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.gb;
import org.apache.commons.lang3.mutable.MutableBoolean;

class cW implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   cW(cV var1) {
      this.ceK = var1;
   }

   public void g(MutableBoolean var1) {
      if (this.ceK.aSv() == gb.TEXT) {
         this.ceK.bC(180, cV.a(this.ceK).booleanValue() ? 2 : 1);
         this.ceK.mz().setSize(180.0F, cV.a(this.ceK).booleanValue() ? 46.0F : 23.0F);
      } else {
         this.ceK.mz().setSize(130.0F, cV.a(this.ceK).booleanValue() ? 60.0F : 30.0F);
         this.ceK.getGraphicModeSettings().js().setValue(cV.a(this.ceK).booleanValue() ? 0.5F : 1.0F);
      }

      if (var1 != null) {
         this.ceK.refreshSettingsPage();
      }
   }
}
