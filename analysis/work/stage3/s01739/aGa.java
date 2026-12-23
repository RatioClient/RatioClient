package net.badlion.a;
import mc.*;

import java.util.UUID;

public class aGa {
   private final String username;
   private final UUID uuid;
   private boolean favorite;
   private boolean playing;
   private aGe czy;
   private String server;
   private final boolean czz;
   private long lastOnline;
   private aGb.a iconData = aGb.DEFAULT_ICON;

   public aGa(UUID var1, aGb var2) {
      this(var2.getName(), var1, var2.isFavorite(), var2.yY());
      this.czy = var2.bxt();
      this.playing = var2.bxp();
      this.server = var2.getServer();
      this.lastOnline = var2.bxq();
      this.iconData = var2.bxr();
   }

   public aGa(String var1, String var2, boolean var3) {
      this(var1, UUID.fromString(var2), var3, false);
   }

   public aGa(String var1, UUID var2, boolean var3, boolean var4) {
      this.username = var1;
      this.uuid = var2;
      this.favorite = var3;
      this.czy = aGe.ONLINE;
      this.server = null;
      this.czz = var4;
      db.getInstance().fo().l(var2, var1);
   }

   public void hv(boolean var1) {
      this.playing = var1;
   }

   public String getUsername() {
      return this.username;
   }

   public UUID getUuid() {
      return this.uuid;
   }

   public aGa bxl() {
      this.czy = aGe.OFFLINE;
      return this;
   }

   public aGa bxm() {
      this.czy = aGe.IDLE;
      return this;
   }

   public aGa bxn() {
      this.czy = aGe.DO_NOT_DISTURB;
      return this;
   }

   public void setFavorite(boolean var1) {
      this.favorite = var1;
   }

   public void c(aGe var1) {
      this.czy = var1;
   }

   public boolean isFavorite() {
      return this.favorite;
   }

   public WJ Fm() {
      WJ var1 = db.getInstance().fo().Q(this.uuid);
      return var1 != null ? var1 : db.jl.eN();
   }

   public aGe bxo() {
      return this.czy;
   }

   public boolean bxp() {
      return this.playing;
   }

   public String getServer() {
      return this.server;
   }

   public aGa lH(String var1) {
      this.server = var1.isEmpty() ? null : var1;
      return this;
   }

   public boolean yY() {
      return this.czz;
   }

   public long bxq() {
      return this.lastOnline;
   }

   public void aB(long var1) {
      this.lastOnline = var1;
   }

   public aGb.a bxr() {
      return this.iconData;
   }
}
