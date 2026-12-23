package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

@aBN
public class yk {
   private static final Logger LOGGER = LogManager.getLogger(yk.class);
   @Nullable
   public static yk imagePanels;
   public static net.badlion.clientcommon.util.ag<yk> future;
   public final List<ye> mainImagePanels = new ArrayList<>();
   public final List<ye> subImagePanels = new ArrayList<>();
   public final List<ye> bottomRightPanels = new ArrayList<>();

   public static void yZ() {
      future = db.jp.b(new yl());
   }

   public static Optional<ye> za() {
      yk var0 = imagePanels;
      return var0 != null && var0.mainImagePanels.size() > 0 ? Optional.of(var0.mainImagePanels.get(0)) : Optional.empty();
   }
}
