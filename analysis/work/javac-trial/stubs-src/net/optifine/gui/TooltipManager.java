package net.optifine.gui;

public class TooltipManager {
   private Object gui;
   private Object provider;
   public TooltipManager(Object gui, Object provider) { this.gui = gui; this.provider = provider; }
   public void drawTooltips(int mouseX, int mouseY, Object button) {}
   public void setShowTooltip(boolean show) {}
}
