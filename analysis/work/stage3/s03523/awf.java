package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class awf {
   public static final String cjH = "$ServerMapWorld$";
   @NotNull
   private final String cjI;
   @Nullable
   private final Path cjJ;

   public awf(@NotNull String var1) {
      this.cjI = var1.equals("$ServerMapWorld$") ? "$ServerMapWorld$" : net.badlion.clientcommon.util.br.mA(var1);
      if (this.bjT()) {
         this.cjJ = Paths.get(db.minecraft.UE().getAbsolutePath(), "BLClient-Map", this.cjI);
         if (Files.notExists(this.cjJ)) {
            try {
               Files.createDirectories(this.cjJ);
            } catch (IOException var3) {
               throw new IllegalStateException("Failed to make map data directory " + this.cjJ);
            }
         }
      } else {
         this.cjJ = null;
      }
   }

   @NotNull
   public Path d(XT var1, int var2, int var3) {
      Objects.requireNonNull(this.cjJ);
      return this.cjJ.resolve(var1.getId() + "_" + var2 + "," + var3 + ".gz");
   }

   public boolean bjT() {
      return !this.cjI.equals("$ServerMapWorld$");
   }

   @Override
   public int hashCode() {
      return this.cjI.hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof net.badlion.a.awf && ((net.badlion.a.awf)var1).cjI.equals(this.cjI);
   }
}
