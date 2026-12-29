package net.badlion.a;
import mc.*;
import mc.jy;


import com.google.common.collect.ImmutableSet;
import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Set;

public class cW implements bnk {
   @Override
   public InputStream getInputStreamIfExists(jy var1) throws FileNotFoundException {
      return !this.b(var1) ? null : cW.class.getResourceAsStream("/assets/minecraft/blc/sounds/sounds.json");
   }

   @Override
   public bgm getBlockDefinitionIfExists(jy var1) {
      return null;
   }

   @Override
   public bgl getModelBlockIfExists(jy var1) {
      return null;
   }

   @Override
   public net.badlion.clientcommon.util.aT getImageDataIfExists(jy var1) {
      return null;
   }

   @Override
   public InputStream a(jy var1) throws FileNotFoundException {
      InputStream var2 = this.getInputStreamIfExists(var1);
      if (var2 == null) {
         throw new FileNotFoundException(var1.toString());
      } else {
         return var2;
      }
   }

   @Override
   public boolean b(jy var1) {
      return var1.b().equals("minecraft") && var1.a().equals("sounds.json");
   }

   @Override
   public Set<String> c() {
      return ImmutableSet.of("minecraft");
   }

   @Override
   public <T extends bnw> T a(bny var1, String var2) throws java.io.IOException {
      return null;
   }

   @Override
   public BufferedImage a() {
      return null;
   }

   @Override
   public String b() {
      return "Badlion SoundPack";
   }
}
