package net.badlion.client;
import mc.*;

import org.lwjgl.opengl.ContextCapabilities;

final class c implements Runnable {
   @Override
   public void run() {
      try {
         Class.forName(ContextCapabilities.class.getName(), true, ContextCapabilities.class.getClassLoader());
      } catch (ClassNotFoundException var2) {
      }
   }
}
