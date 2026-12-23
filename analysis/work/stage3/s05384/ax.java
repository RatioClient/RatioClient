package net.badlion.clientcommon.mods.render;
import mc.*;

import java.io.BufferedInputStream;
import java.io.InputStream;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;

final class ax implements Runnable {
   @Override
   public void run() {
      try (InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("assets/minecraft/blc/damagetint/heartbeat.wav")) {
         if (var1 == null) {
            aw.access$000().info("Damage Tint failed to load inputstream");
            return;
         }

         try (AudioInputStream var3 = AudioSystem.getAudioInputStream(new BufferedInputStream(var1))) {
            aw.a(AudioSystem.getClip());
            aw.beq().open(var3);
            aw.beq().addLineListener(new ay(this));
         }
      } catch (Throwable var34) {
         aw.access$000().info("Damage Tint failed to load heartbeat", var34);
      }
   }
}
