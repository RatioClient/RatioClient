package net.hypixel.modapi;
import mc.*;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import net.hypixel.modapi.error.ErrorReason;
import net.hypixel.modapi.handler.ClientboundPacketHandler;
import net.hypixel.modapi.handler.ErrorHandler;
import net.hypixel.modapi.handler.RegisteredHandler;
import net.hypixel.modapi.packet.ClientboundHypixelPacket;
import net.hypixel.modapi.packet.EventPacket;
import net.hypixel.modapi.packet.HypixelPacket;
import net.hypixel.modapi.packet.PacketRegistry;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundHelloPacket;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundPartyInfoPacket;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundPingPacket;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundPlayerInfoPacket;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundVersionedPacket;
import net.hypixel.modapi.packet.impl.clientbound.event.ClientboundLocationPacket;
import net.hypixel.modapi.packet.impl.serverbound.ServerboundPartyInfoPacket;
import net.hypixel.modapi.packet.impl.serverbound.ServerboundPingPacket;
import net.hypixel.modapi.packet.impl.serverbound.ServerboundPlayerInfoPacket;
import net.hypixel.modapi.packet.impl.serverbound.ServerboundRegisterPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus.Internal;

public class HypixelModAPI {
   private static final HypixelModAPI INSTANCE = new HypixelModAPI();
   private final PacketRegistry registry = new PacketRegistry();
   private final Map<String, Collection<HypixelModAPI.RegisteredHandlerImpl<?>>> handlers = new ConcurrentHashMap<>();
   private final Set<String> subscribedEvents = ConcurrentHashMap.newKeySet();
   private Set<String> lastSubscribedEvents = Collections.emptySet();
   private Predicate<HypixelPacket> packetSender = null;

   public static HypixelModAPI getInstance() {
      return INSTANCE;
   }

   private HypixelModAPI() {
      this.registerHypixelPackets();
      this.registerEventPackets();
      this.registerDefaultHandler();
   }

   private void registerHypixelPackets() {
      this.registry.define("hypixel:hello").clientbound(ClientboundHelloPacket.class, ClientboundHelloPacket::new).register();
      this.registry
         .define("hypixel:ping")
         .clientbound(ClientboundPingPacket.class, ClientboundPingPacket::new)
         .serverbound(ServerboundPingPacket.class, ServerboundPingPacket::new)
         .register();
      this.registry
         .define("hypixel:party_info")
         .clientbound(ClientboundPartyInfoPacket.class, ClientboundPartyInfoPacket::new)
         .serverbound(ServerboundPartyInfoPacket.class, ServerboundPartyInfoPacket::new)
         .register();
      this.registry
         .define("hypixel:player_info")
         .clientbound(ClientboundPlayerInfoPacket.class, ClientboundPlayerInfoPacket::new)
         .serverbound(ServerboundPlayerInfoPacket.class, ServerboundPlayerInfoPacket::new)
         .register();
      this.registry.define("hypixel:register").serverbound(ServerboundRegisterPacket.class, ServerboundRegisterPacket::new).register();
   }

   private void registerEventPackets() {
      this.registry.define("hyevent:location").clientBoundEvent(1, ClientboundLocationPacket.class, ClientboundLocationPacket::new).register();
   }

   private void registerDefaultHandler() {
      this.createHandler(ClientboundHelloPacket.class, var1 -> this.sendRegisterPacket(true));
   }

   private void sendRegisterPacket(boolean var1) {
      if (this.packetSender != null) {
         if (!this.lastSubscribedEvents.equals(this.subscribedEvents) || var1 && !this.subscribedEvents.isEmpty()) {
            HashSet var2 = new HashSet<>(this.subscribedEvents);
            if (this.sendPacket(new ServerboundRegisterPacket(this.registry, var2))) {
               this.lastSubscribedEvents = var2;
            }
         }
      }
   }

   @Internal
   public PacketRegistry getRegistry() {
      return this.registry;
   }

   @Internal
   public void handle(String var1, PacketSerializer var2) {
      if (!this.handlers.isEmpty()) {
         if (this.registry.isRegistered(var1)) {
            if (!var2.readBoolean()) {
               ErrorReason var4 = ErrorReason.getById(var2.readVarInt());
               this.handleError(var1, var4);
            } else {
               ClientboundHypixelPacket var3 = this.registry.createClientboundPacket(var1, var2);
               if (!(var3 instanceof ClientboundVersionedPacket) || ((ClientboundVersionedPacket)var3).isExpectedVersion()) {
                  this.handle(var3);
               }
            }
         }
      }
   }

   @Internal
   public void handle(ClientboundHypixelPacket var1) {
      Collection var2 = this.handlers.get(var1.getIdentifier());
      if (var2 != null) {
         for (HypixelModAPI.RegisteredHandlerImpl var4 : var2) {
            var4.handle(var1);
         }
      }
   }

   @Internal
   public void handleError(String var1, ErrorReason var2) {
      Collection var3 = this.handlers.get(var1);
      if (var3 != null) {
         for (HypixelModAPI.RegisteredHandlerImpl var5 : var3) {
            var5.handleError(var2);
         }
      }
   }

   @Internal
   public void setPacketSender(Predicate<HypixelPacket> var1) {
      if (this.packetSender != null) {
         throw new IllegalArgumentException("Packet sender already set");
      } else {
         this.packetSender = var1;
      }
   }

   @Deprecated
   public <T extends ClientboundHypixelPacket> void registerHandler(Class<T> var1, ClientboundPacketHandler<T> var2) {
      this.createHandler(var1, var2);
   }

   public <T extends ClientboundHypixelPacket> RegisteredHandler<T> createHandler(Class<T> var1, ClientboundPacketHandler<T> var2) {
      if (var1 == null) {
         throw new NullPointerException("packetClass cannot be null");
      } else if (var2 == null) {
         throw new NullPointerException("handler cannot be null");
      } else {
         HypixelModAPI.RegisteredHandlerImpl var3 = new HypixelModAPI.RegisteredHandlerImpl(var2);
         this.handlers.computeIfAbsent(this.getRegistry().getIdentifier(var1), var0 -> new CopyOnWriteArrayList<>()).add(var3);
         return var3;
      }
   }

   public void subscribeToEventPacket(Class<? extends EventPacket> var1) {
      if (this.subscribedEvents.add(this.getRegistry().getIdentifier(var1))) {
         this.sendRegisterPacket(false);
      }
   }

   public boolean sendPacket(HypixelPacket var1) {
      if (this.packetSender == null) {
         throw new IllegalStateException("Packet sender not set");
      } else {
         return this.packetSender.test(var1);
      }
   }

   private static class RegisteredHandlerImpl<T extends ClientboundHypixelPacket> implements RegisteredHandler<T> {
      private final ClientboundPacketHandler<T> handler;
      private ErrorHandler errorHandler;

      RegisteredHandlerImpl(ClientboundPacketHandler<T> var1) {
         this.handler = var1;
      }

      @Override
      public void onError(ErrorHandler var1) {
         if (this.errorHandler != null) {
            throw new IllegalStateException("Error handler already set");
         } else {
            this.errorHandler = var1;
         }
      }

      void handle(ClientboundHypixelPacket var1) {
         this.handler.handle((T)var1);
      }

      void handleError(ErrorReason var1) {
         if (this.errorHandler != null) {
            this.errorHandler.onError(var1);
         }
      }
   }
}
