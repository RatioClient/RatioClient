package net.hypixel.modapi.packet;
import mc.*;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public class PacketRegistry {
   private final Map<String, PacketRegistry.Registration> registrations = new ConcurrentHashMap<>();
   private final Map<Class<? extends HypixelPacket>, String> classToIdentifier = new ConcurrentHashMap<>();

   private void register(
      String var1,
      int var2,
      Class<? extends ClientboundHypixelPacket> var3,
      Function<PacketSerializer, ? extends ClientboundHypixelPacket> var4,
      Class<? extends HypixelPacket> var5,
      Function<PacketSerializer, ? extends HypixelPacket> var6
   ) {
      this.registrations.put(var1, new PacketRegistry.Registration(var2, var3, var4, var5, var6));
      if (var3 != null) {
         this.classToIdentifier.put(var3, var1);
      }

      if (var5 != null) {
         this.classToIdentifier.put(var5, var1);
      }
   }

   public PacketRegistry.RegistrationBuilder define(String var1) {
      return new PacketRegistry.RegistrationBuilder(this, var1);
   }

   private PacketRegistry.Registration getRegistration(String var1) {
      PacketRegistry.Registration var2 = this.registrations.get(var1);
      if (var2 == null) {
         throw new IllegalArgumentException("Unknown packet identifier: " + var1);
      } else {
         return var2;
      }
   }

   Collection<PacketRegistry.Registration> getRegistrations() {
      return this.registrations.values();
   }

   public ClientboundHypixelPacket createClientboundPacket(String var1, PacketSerializer var2) {
      return this.getRegistration(var1).clientPacketFactory.apply(var2);
   }

   public HypixelPacket createServerboundPacket(String var1, PacketSerializer var2) {
      return this.getRegistration(var1).serverPacketFactory.apply(var2);
   }

   public boolean isRegistered(String var1) {
      return this.registrations.containsKey(var1);
   }

   public String getIdentifier(Class<? extends HypixelPacket> var1) {
      return this.classToIdentifier.get(var1);
   }

   public Set<String> getIdentifiers() {
      return Collections.unmodifiableSet(this.registrations.keySet());
   }

   public Set<String> getClientboundIdentifiers() {
      return Collections.unmodifiableSet(
         this.registrations
            .values()
            .stream()
            .filter(var0 -> var0.getClientboundClazz() != null)
            .map(var1 -> this.classToIdentifier.get(var1.getClientboundClazz()))
            .collect(Collectors.toSet())
      );
   }

   public Set<String> getServerboundIdentifiers() {
      return Collections.unmodifiableSet(
         this.registrations
            .values()
            .stream()
            .filter(var0 -> var0.getServerboundClazz() != null)
            .map(var1 -> this.classToIdentifier.get(var1.getServerboundClazz()))
            .collect(Collectors.toSet())
      );
   }

   public Map<String, Integer> getEventVersions(Set<String> var1) {
      return var1.stream()
         .filter(this::isRegistered)
         .filter(var1x -> this.getRegistration(var1x).getVersion() > 0)
         .collect(Collectors.toMap(Function.identity(), var1x -> this.getRegistration(var1x).getVersion()));
   }

   static final class Registration {
      private final int version;
      private final Class<? extends ClientboundHypixelPacket> clientboundClazz;
      private final Function<PacketSerializer, ? extends ClientboundHypixelPacket> clientPacketFactory;
      private final Class<? extends HypixelPacket> serverboundClazz;
      private final Function<PacketSerializer, ? extends HypixelPacket> serverPacketFactory;

      public Registration(
         int var1,
         Class<? extends ClientboundHypixelPacket> var2,
         Function<PacketSerializer, ? extends ClientboundHypixelPacket> var3,
         Class<? extends HypixelPacket> var4,
         Function<PacketSerializer, ? extends HypixelPacket> var5
      ) {
         this.version = var1;
         this.clientboundClazz = var2;
         this.clientPacketFactory = var3;
         this.serverboundClazz = var4;
         this.serverPacketFactory = var5;
      }

      int getVersion() {
         return this.version;
      }

      Class<? extends ClientboundHypixelPacket> getClientboundClazz() {
         return this.clientboundClazz;
      }

      Class<? extends HypixelPacket> getServerboundClazz() {
         return this.serverboundClazz;
      }

      @Override
      public String toString() {
         return "Registration{clientboundClazz=" + this.clientboundClazz + ", serverboundClazz=" + this.serverboundClazz + '}';
      }
   }

   public static final class RegistrationBuilder {
      private final PacketRegistry registry;
      private final String identifier;
      private Class<? extends ClientboundHypixelPacket> clientboundClazz;
      private Function<PacketSerializer, ? extends ClientboundHypixelPacket> clientPacketFactory;
      private Class<? extends HypixelPacket> serverboundClazz;
      private Function<PacketSerializer, ? extends HypixelPacket> serverPacketFactory;
      private int version = 0;

      RegistrationBuilder(PacketRegistry var1, String var2) {
         this.registry = var1;
         this.identifier = var2;
      }

      public <T extends ClientboundHypixelPacket> PacketRegistry.RegistrationBuilder clientBoundEvent(
         int var1, Class<T> var2, Function<PacketSerializer, T> var3
      ) {
         this.version = var1;
         this.clientboundClazz = var2;
         this.clientPacketFactory = var3;
         return this;
      }

      public <T extends ClientboundHypixelPacket> PacketRegistry.RegistrationBuilder clientbound(Class<T> var1, Function<PacketSerializer, T> var2) {
         this.clientboundClazz = var1;
         this.clientPacketFactory = var2;
         return this;
      }

      public <T extends HypixelPacket> PacketRegistry.RegistrationBuilder serverbound(Class<T> var1, Function<PacketSerializer, T> var2) {
         this.serverboundClazz = var1;
         this.serverPacketFactory = var2;
         return this;
      }

      public void register() {
         this.registry
            .register(this.identifier, this.version, this.clientboundClazz, this.clientPacketFactory, this.serverboundClazz, this.serverPacketFactory);
      }
   }
}
