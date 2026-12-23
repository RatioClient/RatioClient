package net.badlion.a;
import mc.*;

public class apc extends apa {
   public apc() {
      super(
         "note.bassattack",
         "note.snare",
         "note.harp",
         "note.hat",
         "note.bd",
         "block.note.basedrum",
         "block.note.snare",
         "block.note.harp",
         "block.note.bass",
         "block.note.hat",
         "block.note_block.basedrum",
         "block.note_block.snare",
         "block.note_block.harp",
         "block.note_block.bass",
         "block.note_block.hat"
      );
   }

   @Override
   protected boolean isEnabled() {
      return db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().muteStereoPants.isTrue();
   }

   @Override
   public boolean o(UP var1) {
      return "MUSIC_PANTS".equals(asp.ad(var1.cI(2)));
   }
}
