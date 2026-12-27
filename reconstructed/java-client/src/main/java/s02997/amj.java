package net.badlion.a;
import mc.*;


import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;

class amj implements FileVisitor<Path> {





   public FileVisitResult visitFileFailed(Path var1, IOException var2) {
      return this.a(var1, (BasicFileAttributes)var2);
   }


   public FileVisitResult visitFile(Path var1, BasicFileAttributes var2) {
      return this.b(var1, var2);
   }

   private final ami bxp;
   private final List btE;
   amj(ami var1, List var2) {
      this.bxp = var1;
      this.btE = var2;
   }

   public FileVisitResult a(Path var1, BasicFileAttributes var2) {
      return FileVisitResult.CONTINUE;
   }

   public FileVisitResult b(Path var1, BasicFileAttributes var2) {
      if (var1.getFileName().toString().endsWith(".blcroute")) {
         this.btE.add(var1);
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
