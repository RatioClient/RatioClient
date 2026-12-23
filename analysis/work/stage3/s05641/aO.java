package net.badlion.clientcommon.util;
import mc.*;

import com.google.gson.GsonBuilder;
import net.badlion.a.aGJ;
import net.badlion.a.aGL;
import net.badlion.a.aGM;
import net.badlion.a.aGQ;
import net.badlion.a.aGR;
import net.badlion.a.aGT;
import net.badlion.a.aGV;
import net.badlion.a.aGX;
import net.badlion.a.aGZ;
import net.badlion.a.aHb;
import net.badlion.a.afD;
import net.badlion.a.gD;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public final class aO {
   private aO() {
   }

   public static GsonBuilder bBC() {
      return new GsonBuilder()
         .registerTypeAdapterFactory(new ar())
         .registerTypeAdapter(MutableInt.class, new aGV())
         .registerTypeAdapter(MutableDouble.class, new aGT())
         .registerTypeAdapter(az.class, new aGM())
         .registerTypeAdapter(MutableBoolean.class, new aGR())
         .registerTypeAdapter(gD.a.class, new aGQ())
         .registerTypeAdapterFactory(new aGZ())
         .registerTypeAdapterFactory(new aGJ())
         .registerTypeAdapterFactory(new aGX())
         .registerTypeAdapter(Emote.class, new aGL())
         .registerTypeAdapter(net.badlion.a.f.class, net.badlion.a.a.cs())
         .registerTypeAdapter(afD.class, new aHb())
         .serializeSpecialFloatingPointValues()
         .enableComplexMapKeySerialization();
   }
}
