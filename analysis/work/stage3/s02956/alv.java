package net.badlion.a;
import mc.*;

public enum alv {
   FANCY,
   HIGHRES,
   SECRETS,
   ROOM_NAME,
   SECRETS_AND_NAME,
   HYPIXEL_NEW,
   HYPIXEL_OLD,
   NONE;

   private static final alv[] knownRoomValues = new alv[]{FANCY, SECRETS, ROOM_NAME, SECRETS_AND_NAME, HYPIXEL_NEW, HYPIXEL_OLD, HIGHRES};
   private static final alv[] unknownRoomValues = new alv[]{FANCY, HYPIXEL_NEW, HYPIXEL_OLD, HIGHRES, NONE};

   public static alv[] knownRoomValues() {
      return knownRoomValues;
   }

   public static alv[] unknownRoomValues() {
      return unknownRoomValues;
   }

   @Override
   public String toString() {
      return asA.kg(this.name());
   }
}
