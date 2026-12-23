package net.badlion.a;
import mc.*;

import java.util.stream.Stream;

public class ajm implements ajg {
   @Override
   public void k(String[] var1) {
      String var2 = var1.length > 1 ? var1[1] : null;
      if ("meta".equalsIgnoreCase(var2)) {
         String var8 = var1.length > 2 ? var1[2] : null;
         if ("swaponcomplete".equalsIgnoreCase(var8)) {
            Xl var11 = net.badlion.clientcommon.util.ab.mr(
               LC.b(
                  "{0}[BLC] {1}How to use {2}/route meta swaponcomplete\n{0} - {2}/route meta swaponcomplete{3} Shows this message\n{0} - {2}/route meta swaponcomplete null{3} Disables swaponcomplete\n{0} - {2}/route meta swaponcomplete [value]{3} Sets the swapOnComplete value for the route\n{0}   {2}Format of value:{3} Value is a semicolon seperate list of routename:sectionindex\n{0}   {2}EG Soopyboo32-normal:2;Soopyboo32-noaotv:1 would mean try to show the second section of Soopyboo32-normal, and fall back to the first section of Soopyboo32-noaotv if the user doesent have the needed items for that route\n{0}   {2}To test to see how the fallback functonality works u can use /route select [value]",
                  WY.AQUA,
                  WY.GREEN,
                  WY.YELLOW,
                  WY.GRAY
               )
            );
            db.minecraft.UP().f(var11);
         } else {
            Xl var10 = net.badlion.clientcommon.util.ab.mr(
               LC.b(
                  "{0}[BLC] {1}How to use {2}/route meta\n{0} - {2}/route meta{3} Shows an interactive chat message of the meta of the current route\n{0} - {2}/route meta hidden [true|false]{3} Sets whether the route will show by default when the user enters a room\n{0} - {2}/route meta swaponcomplete [null|<value>]{3} Sets the swapOnComplete value for the route, see /help meta swaponcomplete",
                  WY.AQUA,
                  WY.GREEN,
                  WY.YELLOW,
                  WY.GRAY
               )
            );
            db.minecraft.UP().f(var10);
         }
      } else if ("sectionmeta".equalsIgnoreCase(var2)) {
         String var7 = var1.length > 2 ? var1[2] : null;
         if ("swaponlocked".equalsIgnoreCase(var7)) {
            Xl var9 = net.badlion.clientcommon.util.ab.mr(
               LC.b(
                  "{0}[BLC] {1}How to use {2}/route sectionmeta swaponlocked\n{0}   {2}NOTE:{3} Set this value on the route section directly AFTER the section with the locked chest\n{0} - {2}/route sectionmeta swaponlocked{3} Shows this message\n{0} - {2}/route sectionmeta swaponlocked null{3} Disables swaponlocked\n{0} - {2}/route sectionmeta swaponlocked [value]{3} Sets the swapOnComplete value for the route\n{0}   {2}Format of value:{3} Value is a semicolon seperate list of routename:sectionindex\n{0}   {2}EG Soopyboo32-normal:2;Soopyboo32-noaotv:1 would mean try to show the second section of Soopyboo32-normal, and fall back to the first section of Soopyboo32-noaotv if the user doesent have the needed items for that route\n{0}   {2}To test to see how the fallback functonality works u can use /route select [value]",
                  WY.AQUA,
                  WY.GREEN,
                  WY.YELLOW,
                  WY.GRAY
               )
            );
            db.minecraft.UP().f(var9);
         } else {
            Xl var4 = net.badlion.clientcommon.util.ab.mr(
               LC.b(
                  "{0}[BLC] {1}How to use {2}/route sectionmeta\n{0} - {2}/route sectionmeta{3} Shows an interactive chat message of the meta of the current route section\n{0} - {2}/route sectionmeta swaponlocked [null|<value]{3} Sets the swapOnLocked value for the route section, see /help sectionmeta swaponlocked\n{0} - {2}/route sectionmeta holograms add [text]{3} Adds a hologram with the given text at your current location (use & for color codes)\n{0} - {2}/route sectionmeta holograms remove [id]{3} Removes the hologram with the given id",
                  WY.AQUA,
                  WY.GREEN,
                  WY.YELLOW,
                  WY.GRAY
               )
            );
            db.minecraft.UP().f(var4);
         }
      } else if ("whitelist".equalsIgnoreCase(var2)) {
         Xl var6 = net.badlion.clientcommon.util.ab.mr(
            LC.b(
               "{0}[BLC] {1}How to use {2}/route whitelist\n{0} - {2}/route whitelist{3} Shows the list of routes whitelisted\n{0} - {2}/route whitelist list{3} Shows the list of routes whitelisted\n{0} - {2}/route whitelist clear{3} Clears the whitelist\n{0} - {2}/route whitelist add{3} Adds the current room to the whitelist\n{0} - {2}/route whitelist remove{3} Removes the current room from the whitelist",
               WY.AQUA,
               WY.GREEN,
               WY.YELLOW,
               WY.GRAY
            )
         );
         db.minecraft.UP().f(var6);
      } else if ("blacklist".equalsIgnoreCase(var2)) {
         Xl var5 = net.badlion.clientcommon.util.ab.mr(
            LC.b(
               "{0}[BLC] {1}How to use {2}/route blacklist\n{0} - {2}/route blacklist{3} Shows the list of routes blacklist\n{0} - {2}/route blacklist list{3} Shows the list of routes blacklist\n{0} - {2}/route blacklist clear{3} Clears the blacklist\n{0} - {2}/route blacklist add{3} Adds the current room to the blacklist\n{0} - {2}/route blacklist remove{3} Removes the current room from the blacklist",
               WY.AQUA,
               WY.GREEN,
               WY.YELLOW,
               WY.GRAY
            )
         );
         db.minecraft.UP().f(var5);
      } else {
         Xl var3 = net.badlion.clientcommon.util.ab.mr(
            LC.b(
               "{0}[BLC] {1}How to use {2}/route\n{0} - {2}/route help [argument?]{3} Shows this message\n{0} - {2}/route start{3} Starts a route recording\n{0} - {2}/route save [name]{3} Saves a recorded route\n{0} - {2}/route clone [name]{3} Saves a copy of the active route under the specified name\n{0} - {2}/route cancel{3} Cancels an ongoing recording\n{0} - {2}/route reset{3} Resets the progress thru traversing a route\n{0} - {2}/route show{3} Shows all loaded routes for the current room and their names in the world\n{0} - {2}/route show [route]{3} Force the route to be rendered, even if its not active, useful for re-recording a route\n{0} - {2}/route list{3} Shows all loaded routes for the current room and their names in the chat\n{0} - {2}/route delete [name]{3} Deletes a route in the current room by its name\n{0} - {2}/route select [name]{3} Selects a route as currently active in the current room\n{0} - {2}/route deselect{3} Deselects any active route\n{0} - {2}/route section [next|prev|<index>]{3} Navigates to the section in the active route\n{0} - {2}/route meta{3} A group of commands for modifying a routes meta info, see /route help meta\n{0} - {2}/route sectionmeta{3} A group of commands for modifying the meta info for the currently active section, see /route help sectionmeta\n{0} - {2}/route whitelist{3} A group of commands for whitelisting rooms to show routes in, see /route help whitelist\n{0} - {2}/route blacklist{3} A group of commands for blacklisting rooms to show routes in, see /route help blacklist",
               WY.AQUA,
               WY.GREEN,
               WY.YELLOW,
               WY.GRAY
            )
         );
         db.minecraft.UP().f(var3);
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      if (var1.length == 2) {
         return Stream.of("meta", "sectionmeta", "whitelist", "blacklist");
      } else if (var1.length == 3 && var1[1].equalsIgnoreCase("meta")) {
         return Stream.of("swaponcomplete");
      } else {
         return var1.length == 3 && var1[1].equalsIgnoreCase("sectionmeta") ? Stream.of("swaponlocked") : Stream.empty();
      }
   }
}
