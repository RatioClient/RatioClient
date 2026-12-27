package net.badlion.clientcommon.mods.importer;
import mc.*;


import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;

class c implements FileVisitor<Path> {

   public FileVisitResult visitFile(Path var1, BasicFileAttributes var2) {
      return this.b(var1, var2);
   }


   public FileVisitResult visitFileFailed(Path var1, IOException var2) {
      return this.a(var1, (BasicFileAttributes)var2);
   }

   private final net.badlion.clientcommon.mods.importer.b aSP;
   private final List aSO;
   c(net.badlion.clientcommon.mods.importer.b var1, List var2) {
      this.aSP = var1;
      this.aSO = var2;
   }

   public FileVisitResult a(Path var1, BasicFileAttributes var2) {
      return FileVisitResult.CONTINUE;
   }

   public FileVisitResult b(Path var1, BasicFileAttributes var2) {
      net.badlion.clientcommon.mods.importer.b.access$000().debug("Visiting file {}", var1);
      if (net.badlion.clientcommon.mods.importer.b.a(this.aSP).equals(var1.getFileName().toString())) {
         this.aSO.add(var1);
      }

      return FileVisitResult.CONTINUE;
   }

   public FileVisitResult a(Path var1, IOException var2) {
      return FileVisitResult.CONTINUE;
   }

   public FileVisitResult b(Path var1, IOException var2) {
      return FileVisitResult.CONTINUE;
   }

   public FileVisitResult preVisitDirectory(Path var1, BasicFileAttributes var2) {
      return this.a(var1, var2);
   }

   public FileVisitResult postVisitDirectory(Path var1, IOException var2) {
      return this.b(var1, var2);
   }
}
