package net.hypixel.modapi.packet.impl.clientbound;
import mc.*;

import java.util.Optional;
import net.hypixel.data.rank.MonthlyPackageRank;
import net.hypixel.data.rank.PackageRank;
import net.hypixel.data.rank.PlayerRank;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundPlayerInfoPacket extends ClientboundVersionedPacket {
   private static final int CURRENT_VERSION = 1;
   private PlayerRank playerRank;
   private PackageRank packageRank;
   private MonthlyPackageRank monthlyPackageRank;
   @Nullable
   private String prefix;

   @Internal
   public ClientboundPlayerInfoPacket(PlayerRank var1, PackageRank var2, MonthlyPackageRank var3, @Nullable String var4) {
      super(1);
      this.playerRank = var1;
      this.packageRank = var2;
      this.monthlyPackageRank = var3;
      this.prefix = var4;
   }

   @Internal
   public ClientboundPlayerInfoPacket(PacketSerializer var1) {
      super(var1);
   }

   @Override
   protected boolean read(PacketSerializer var1) {
      if (!super.read(var1)) {
         return false;
      } else {
         this.playerRank = PlayerRank.getById(var1.readVarInt()).orElseThrow(() -> new IllegalArgumentException("Invalid player rank ID"));
         this.packageRank = PackageRank.getById(var1.readVarInt()).orElseThrow(() -> new IllegalArgumentException("Invalid package rank ID"));
         this.monthlyPackageRank = MonthlyPackageRank.getById(var1.readVarInt())
            .orElseThrow(() -> new IllegalArgumentException("Invalid monthly package rank ID"));
         this.prefix = var1.readOptionally(PacketSerializer::readString);
         return true;
      }
   }

   @Override
   public void write(PacketSerializer var1) {
      super.write(var1);
      var1.writeVarInt(this.playerRank.getId());
      var1.writeVarInt(this.packageRank.getId());
      var1.writeVarInt(this.monthlyPackageRank.getId());
      var1.writeOptionally(this.prefix, PacketSerializer::writeString);
   }

   @Override
   protected int getLatestVersion() {
      return 1;
   }

   public PlayerRank getPlayerRank() {
      return this.playerRank;
   }

   public PackageRank getPackageRank() {
      return this.packageRank;
   }

   public MonthlyPackageRank getMonthlyPackageRank() {
      return this.monthlyPackageRank;
   }

   public Optional<String> getPrefix() {
      return Optional.ofNullable(this.prefix);
   }

   @Override
   public String toString() {
      return "ClientboundPlayerInfoPacket{playerRank="
         + this.playerRank
         + ", packageRank="
         + this.packageRank
         + ", monthlyPackageRank="
         + this.monthlyPackageRank
         + ", prefix='"
         + this.prefix
         + '\''
         + "} "
         + super.toString();
   }
}
