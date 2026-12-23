package net.hypixel.modapi.packet.impl.clientbound.event;
import mc.*;

import java.util.Optional;
import net.hypixel.data.type.ServerType;
import net.hypixel.modapi.packet.EventPacket;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundVersionedPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundLocationPacket extends ClientboundVersionedPacket implements EventPacket {
   public static final int CURRENT_VERSION = 1;
   private String serverName;
   @Nullable
   private ServerType serverType;
   @Nullable
   private String lobbyName;
   @Nullable
   private String mode;
   @Nullable
   private String map;

   @Internal
   public ClientboundLocationPacket(String var1, @Nullable ServerType var2, @Nullable String var3, @Nullable String var4, @Nullable String var5) {
      super(1);
      this.serverName = var1;
      this.serverType = var2;
      this.lobbyName = var3;
      this.mode = var4;
      this.map = var5;
   }

   @Internal
   public ClientboundLocationPacket(PacketSerializer var1) {
      super(var1);
   }

   @Override
   protected boolean read(PacketSerializer var1) {
      if (!super.read(var1)) {
         return false;
      } else {
         this.serverName = var1.readString();
         this.serverType = var1.<String>readOptional(PacketSerializer::readString).flatMap(ServerType::valueOf).orElse(null);
         this.lobbyName = var1.readOptionally(PacketSerializer::readString);
         this.mode = var1.readOptionally(PacketSerializer::readString);
         this.map = var1.readOptionally(PacketSerializer::readString);
         return true;
      }
   }

   @Override
   public void write(PacketSerializer var1) {
      super.write(var1);
      var1.writeString(this.serverName);
      var1.writeOptionally(this.serverType, (var0, var1x) -> var0.writeString(var1x.name()));
      var1.writeOptionally(this.lobbyName, PacketSerializer::writeString);
      var1.writeOptionally(this.mode, PacketSerializer::writeString);
      var1.writeOptionally(this.map, PacketSerializer::writeString);
   }

   @Override
   protected int getLatestVersion() {
      return 1;
   }

   public String getServerName() {
      return this.serverName;
   }

   public Optional<ServerType> getServerType() {
      return Optional.ofNullable(this.serverType);
   }

   public Optional<String> getLobbyName() {
      return Optional.ofNullable(this.lobbyName);
   }

   public Optional<String> getMode() {
      return Optional.ofNullable(this.mode);
   }

   public Optional<String> getMap() {
      return Optional.ofNullable(this.map);
   }

   @Override
   public String toString() {
      return "ClientboundLocationPacket{serverName='"
         + this.serverName
         + '\''
         + ", serverType='"
         + this.serverType
         + '\''
         + ", lobbyName='"
         + this.lobbyName
         + '\''
         + ", mode='"
         + this.mode
         + '\''
         + ", map='"
         + this.map
         + '\''
         + "} "
         + super.toString();
   }
}
