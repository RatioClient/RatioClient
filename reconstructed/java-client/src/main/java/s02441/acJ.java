package net.badlion.a;
import mc.*;


import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.ParseException;
import java.util.Date;
import org.apache.commons.io.FilenameUtils;

class acJ implements FileVisitor<Path> {





   public FileVisitResult visitFileFailed(Path var1, IOException var2) {
      return this.a(var1, (BasicFileAttributes)var2);
   }


   public FileVisitResult visitFile(Path var1, BasicFileAttributes var2) {
      return this.b(var1, var2);
   }

   private final acI aWs;
   acJ(acI var1) {
      this.aWs = var1;
   }

   public FileVisitResult a(Path var1, BasicFileAttributes var2) {
      return var1.equals(acI.a(this.aWs).aur()) ? FileVisitResult.CONTINUE : FileVisitResult.SKIP_SUBTREE;
   }

   public FileVisitResult b(Path var1, BasicFileAttributes var2) {
      String var3 = FilenameUtils.removeExtension(var1.getFileName().toString());

      Date var4;
      try {
         var4 = acI.atx().parse(var3);
      } catch (ParseException var6) {
         return FileVisitResult.CONTINUE;
      }

      new adF(var4).auk();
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
