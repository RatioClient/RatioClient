package net.badlion.a;
import mc.*;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import org.joml.Vector2i;

public enum aAB {
   UP(new Vector2i(0, 1)),
   DOWN(new Vector2i(0, -1)),
   RIGHT(new Vector2i(1, 0)),
   LEFT(new Vector2i(-1, 0));

   private static final Collection<aAB> DIRECTIONS = ImmutableList.copyOf(values());
   private final Vector2i vector;

   private aAB(Vector2i var3) {
      this.vector = var3;
   }

   public Vector2i getVector() {
      return this.vector;
   }

   public static Collection<aAB> directions() {
      return DIRECTIONS;
   }
}
