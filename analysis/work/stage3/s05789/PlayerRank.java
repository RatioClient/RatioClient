package net.hypixel.data.rank;
import mc.*;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.badlion.a.aBN;

@aBN
public enum PlayerRank {
   NORMAL(1),
   YOUTUBER(2),
   GAME_MASTER(3),
   ADMIN(4);

   private static final Collection<PlayerRank> VALUES = Arrays.asList(values());
   private static final Map<Integer, PlayerRank> BY_ID = VALUES.stream().collect(Collectors.toMap(PlayerRank::getId, Function.identity()));
   private final int id;

   public static Collection<PlayerRank> getValues() {
      return VALUES;
   }

   public static Optional<PlayerRank> getById(int var0) {
      return Optional.ofNullable(BY_ID.get(var0));
   }

   private PlayerRank(int var3) {
      this.id = var3;
   }

   public int getId() {
      return this.id;
   }
}
