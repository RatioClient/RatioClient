package net.badlion.a;
import mc.*;

public enum aqj {
   DEFAULT_LIGHT(-3750202),
   DEFAULT_DARK(-12566464),
   DARK_BLUE(-13617840);

   public final int mainColor;
   public final int searchNoMatchOverlay;
   public final int panelBackground;
   public final int panelBorderRight;
   public final int panelBorderLeft;
   public final int panelBorderOut;
   public final int insetBackground;
   public final int insetBorderRight;
   public final int insetBorderLeft;

   private aqj(int var3) {
      net.badlion.clientcommon.util.U var4 = new net.badlion.clientcommon.util.U(var3);
      this.mainColor = var3;
      this.searchNoMatchOverlay = -1728053248;
      this.panelBorderOut = -16777216;
      this.panelBackground = net.badlion.clientcommon.util.W.c(var4);
      this.panelBorderLeft = net.badlion.clientcommon.util.W.c(var4.bAU());
      this.panelBorderRight = net.badlion.clientcommon.util.W.c(var4.bAV().bAV().bAV());
      this.insetBackground = net.badlion.clientcommon.util.W.c(var4.bAV());
      this.insetBorderLeft = net.badlion.clientcommon.util.W.c(var4.bAV().bAV().bAV());
      this.insetBorderRight = net.badlion.clientcommon.util.W.c(var4.bAU());
   }
}
