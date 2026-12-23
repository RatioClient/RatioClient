package net.hypixel.modapi.packet.impl.clientbound;
import mc.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.aBN;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundPartyInfoPacket extends ClientboundVersionedPacket {
   private static final int CURRENT_VERSION = 2;
   private boolean inParty;
   private Map<UUID, ClientboundPartyInfoPacket.PartyMember> memberMap;

   @Internal
   public ClientboundPartyInfoPacket(int var1, boolean var2, Map<UUID, ClientboundPartyInfoPacket.PartyMember> var3) {
      super(var1);
      if (var1 > 2) {
         throw new IllegalArgumentException("Version " + var1 + " is greater than the current version " + 2);
      } else {
         this.inParty = var2;
         this.memberMap = var3;
      }
   }

   @Internal
   public ClientboundPartyInfoPacket(PacketSerializer var1) {
      super(var1);
   }

   @Override
   protected boolean read(PacketSerializer var1) {
      if (!super.read(var1)) {
         return false;
      } else {
         this.inParty = var1.readBoolean();
         if (!this.inParty) {
            this.memberMap = Collections.emptyMap();
            return true;
         } else {
            int var2 = var1.readVarInt();
            HashMap var3 = new HashMap(var2);

            for (int var4 = 0; var4 < var2; var4++) {
               ClientboundPartyInfoPacket.PartyMember var5 = new ClientboundPartyInfoPacket.PartyMember(var1);
               var3.put(var5.getUuid(), var5);
            }

            this.memberMap = Collections.unmodifiableMap(var3);
            return true;
         }
      }
   }

   @Override
   public void write(PacketSerializer var1) {
      super.write(var1);
      if (this.version == 1) {
         Optional var6 = this.getLeader();
         if (!var6.isPresent()) {
            var1.writeBoolean(false);
         } else {
            var1.writeBoolean(true);
            var1.writeUuid((UUID)var6.get());
            Set var7 = this.getMembers();
            var1.writeVarInt(var7.size());

            for (UUID var5 : var7) {
               var1.writeUuid(var5);
            }
         }
      } else {
         var1.writeBoolean(this.inParty);
         if (this.inParty) {
            var1.writeVarInt(this.memberMap.size());

            for (ClientboundPartyInfoPacket.PartyMember var3 : this.memberMap.values()) {
               var3.write(var1);
            }
         }
      }
   }

   @Override
   protected int getLatestVersion() {
      return 2;
   }

   public boolean isInParty() {
      return this.inParty;
   }

   public Optional<UUID> getLeader() {
      return !this.inParty
         ? Optional.empty()
         : this.memberMap
            .values()
            .stream()
            .filter(var0 -> var0.getRole() == ClientboundPartyInfoPacket.PartyRole.LEADER)
            .map(ClientboundPartyInfoPacket.PartyMember::getUuid)
            .findFirst();
   }

   public Set<UUID> getMembers() {
      return this.memberMap.keySet();
   }

   public Map<UUID, ClientboundPartyInfoPacket.PartyMember> getMemberMap() {
      return this.memberMap;
   }

   @Override
   public String toString() {
      return "ClientboundPartyInfoPacket{inParty=" + this.inParty + ", memberMap=" + this.memberMap + "} " + super.toString();
   }

   public static class PartyMember {
      private final UUID uuid;
      private final ClientboundPartyInfoPacket.PartyRole role;

      @Internal
      public PartyMember(UUID var1, ClientboundPartyInfoPacket.PartyRole var2) {
         this.uuid = var1;
         this.role = var2;
      }

      @Internal
      PartyMember(PacketSerializer var1) {
         this.uuid = var1.readUuid();
         this.role = ClientboundPartyInfoPacket.PartyRole.VALUES[var1.readVarInt()];
      }

      void write(PacketSerializer var1) {
         var1.writeUuid(this.uuid);
         var1.writeVarInt(this.role.ordinal());
      }

      public UUID getUuid() {
         return this.uuid;
      }

      public ClientboundPartyInfoPacket.PartyRole getRole() {
         return this.role;
      }

      @Override
      public String toString() {
         return "PartyMember{uuid=" + this.uuid + ", role=" + this.role + '}';
      }
   }

   @aBN
   public static enum PartyRole {
      LEADER,
      MOD,
      MEMBER;

      private static final ClientboundPartyInfoPacket.PartyRole[] VALUES = values();
   }
}
