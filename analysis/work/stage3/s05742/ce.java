package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.db;

public class ce implements Runnable {
   public int ccd;

   @Override
   public void run() {
      try {
         this.ccd = db.minecraft.Vz();
      } finally {
         if (db.minecraft.Vy().equals("Not Connected")) {
            this.ccd = 0;
         }
      }
   }
}
