package net.badlion.a;
import mc.*;

public enum aBZ {
   IN_GAME(LC.cW("In Game"), "blc/textures/gui/icon/controller.png"),
   BLC(LC.cW("Badlion Client"), "blc/textures/gui/icon/flag.png"),
   BLC_DM(LC.cW("Badlion DMs"), "blc/textures/gui/icon/enveloppe.png");

   private final String name;
   private final String iconPath;
   private aCd selectedChat;
   private boolean buttonRendered = false;
   private int buttonWidth;
   private int buttonHeight;
   private int buttonXCoordinate;
   private int buttonYCoordinate;

   private aBZ(String var3, String var4) {
      this.name = var3;
      this.iconPath = var4;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   public void setSelectedChat(aCd var1) {
      this.selectedChat = var1;
      if (this.selectedChat != null) {
         this.selectedChat.setHidden(false);
         this.selectedChat.bqa();
         if (db.jF != null) {
            db.jF.a(this.selectedChat);
         }
      }
   }

   public aCd getSelectedChat() {
      return this.selectedChat;
   }

   public boolean isMouseOverButton(int var1, int var2) {
      return this.buttonRendered
         && net.badlion.clientcommon.util.ap.l(var1, var2, this.buttonXCoordinate, this.buttonYCoordinate, this.buttonWidth, this.buttonHeight);
   }

   public void setButtonRendered(boolean var1) {
      this.buttonRendered = var1;
   }

   public void setButtonCoordinates(int var1, int var2, int var3, int var4) {
      this.buttonWidth = var1;
      this.buttonHeight = var2;
      this.buttonXCoordinate = var3;
      this.buttonYCoordinate = var4;
   }

   public int getNumberOfUnreadMessages() {
      int var1 = 0;

      for (aCd var3 : db.jF.MM().get(this)) {
         if (!var3.isHidden()) {
            var1 += var3.getNumberOfUnreadMessages();
         }
      }

      return var1;
   }

   public String getIcon() {
      return db.jl.a("category-" + this.name(), this.iconPath, true, true, true);
   }
}
