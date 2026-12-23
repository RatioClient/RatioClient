package net.badlion.clientcommon.mods.render.crosshair;
import mc.*;

import java.util.Objects;
import net.badlion.a.WJ;
import net.badlion.a.aBP;
import net.badlion.a.db;

@aBP
public class Preset {
   @aBP
   private final String id;
   @aBP
   private final PresetSnapshot snapshot;
   private transient WJ texture;

   public Preset(String var1) {
      this(var1, null);
   }

   public Preset(String var1, PresetSnapshot var2) {
      this.id = var1;
      this.snapshot = var2;
   }

   public PresetSnapshot getSnapshot() {
      return this.snapshot;
   }

   public WJ getTexture() {
      if (this.snapshot != null) {
         return null;
      } else {
         if (this.texture == null) {
            this.texture = db.jd.dY(this.id);
         }

         return this.texture;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         Preset var2 = (Preset)var1;
         return this.id.equals(var2.id) && Objects.equals(this.snapshot, var2.snapshot);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.snapshot == null ? Objects.hash(this.id) : Objects.hash(this.id, this.snapshot);
   }
}
