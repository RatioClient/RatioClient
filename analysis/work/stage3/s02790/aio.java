package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

@aBN
public class aio {
   private boolean singleplayer;
   private String serverName;
   private int duration;
   private long date;
   private String mcversion;
   private String fileFormat;
   private int fileFormatVersion;
   private int protocol;
   private String generator;
   private int selfId = -1;
   private String[] players = new String[0];
   private UUID selfUuid = null;
   private String selfName = null;

   public aio() {
   }

   public aio(aio var1) {
      this.singleplayer = var1.singleplayer;
      this.serverName = var1.serverName;
      this.duration = var1.duration;
      this.date = var1.date;
      this.mcversion = var1.mcversion;
      this.fileFormat = var1.fileFormat;
      this.fileFormatVersion = var1.fileFormatVersion;
      this.generator = var1.generator;
      this.selfId = var1.selfId;
      this.players = Arrays.copyOf(var1.players, var1.players.length);
   }

   public boolean aCn() {
      return this.singleplayer;
   }

   public String getServerName() {
      return this.serverName == null ? LC.b("Unknown") : this.serverName;
   }

   public int ke() {
      return this.duration;
   }

   public long getDate() {
      return this.date;
   }

   public String aCo() {
      return this.mcversion;
   }

   public String aCp() {
      return this.fileFormat;
   }

   public int getFileFormatVersion() {
      return this.fileFormatVersion;
   }

   public int getProtocolVersion() {
      return this.protocol;
   }

   public String aCq() {
      return this.generator;
   }

   public int aCr() {
      return this.selfId;
   }

   public String[] aCs() {
      return this.players;
   }

   public UUID awU() {
      return this.selfUuid;
   }

   public String getSelfName() {
      return this.selfName;
   }

   public void fc(boolean var1) {
      this.singleplayer = var1;
   }

   public void ec(String var1) {
      this.serverName = var1;
   }

   public void eY(int var1) {
      this.duration = var1;
   }

   public void D(long var1) {
      this.date = var1;
   }

   public void gn(String var1) {
      this.mcversion = var1;
   }

   public void go(String var1) {
      this.fileFormat = var1;
   }

   public void eZ(int var1) {
      this.fileFormatVersion = var1;
   }

   public void fa(int var1) {
      this.protocol = var1;
   }

   public void gp(String var1) {
      this.generator = var1;
   }

   public void fb(int var1) {
      this.selfId = var1;
   }

   public void m(String[] var1) {
      this.players = var1;
   }

   public void x(UUID var1) {
      this.selfUuid = var1;
   }

   public void gq(String var1) {
      this.selfName = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aio)) {
         return false;
      } else {
         aio var2 = (aio)var1;
         return var2.G(this)
               && this.singleplayer == var2.singleplayer
               && Objects.equals(this.serverName, var2.serverName)
               && this.duration == var2.duration
               && this.date == var2.date
               && Objects.equals(this.mcversion, var2.mcversion)
               && Objects.equals(this.fileFormat, var2.fileFormat)
               && this.fileFormatVersion == var2.fileFormatVersion
               && this.protocol == var2.protocol
               && Objects.equals(this.generator, var2.generator)
               && this.selfId == var2.selfId
            ? Arrays.deepEquals(this.players, var2.players)
            : false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = 1;
      var1 = var1 * 59 + (this.singleplayer ? 79 : 97);
      var1 = var1 * 59 + (this.serverName == null ? 0 : this.serverName.hashCode());
      var1 = var1 * 59 + this.duration;
      var1 = var1 * 59 + (int)(this.date >>> 32 ^ this.date);
      var1 = var1 * 59 + (this.mcversion == null ? 0 : this.mcversion.hashCode());
      var1 = var1 * 59 + (this.fileFormat == null ? 0 : this.fileFormat.hashCode());
      var1 = var1 * 59 + this.fileFormatVersion;
      var1 = var1 * 59 + this.protocol;
      var1 = var1 * 59 + (this.generator == null ? 0 : this.generator.hashCode());
      var1 = var1 * 59 + this.selfId;
      return var1 * 59 + Arrays.deepHashCode(this.players);
   }

   protected boolean G(Object var1) {
      return var1 instanceof aio;
   }

   @Override
   public String toString() {
      return "ReplayMetaData{singleplayer="
         + this.singleplayer
         + ", serverName='"
         + this.serverName
         + '\''
         + ", duration="
         + this.duration
         + ", date="
         + this.date
         + ", mcversion='"
         + this.mcversion
         + '\''
         + ", fileFormat='"
         + this.fileFormat
         + '\''
         + ", fileFormatVersion="
         + this.fileFormatVersion
         + ", protocol="
         + this.protocol
         + ", generator='"
         + this.generator
         + '\''
         + ", selfId="
         + this.selfId
         + ", players="
         + Arrays.toString((Object[])this.players)
         + '}';
   }
}
