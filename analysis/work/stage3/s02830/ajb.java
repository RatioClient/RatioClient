package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public abstract class ajb implements Vq.a {
   private final String bcb;
   private final net.badlion.clientcommon.util.cx<String[]> biZ;
   private final List<String> commandAliases;

   public ajb(String var1, String... var2) {
      this(var1, null, var2);
   }

   public ajb(String var1, net.badlion.clientcommon.util.cx<String[]> var2, String... var3) {
      this.bcb = var1;
      this.biZ = var2;
      this.commandAliases = new ArrayList<>(Arrays.asList(var3));
   }

   @Override
   public String getCommandName() {
      return this.bcb;
   }

   @Override
   public int abK() {
      return 0;
   }

   @Override
   public String abL() {
      return "/" + this.getCommandName();
   }

   @Override
   public List<String> abM() {
      return this.commandAliases;
   }

   @Override
   public void i(String[] var1) {
      if (this.biZ != null) {
         this.biZ.update(var1);
      }
   }

   @NotNull
   @Override
   public List<String> j(String[] var1) {
      return new ArrayList<>();
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && asw.isOnSkyblock();
   }
}
