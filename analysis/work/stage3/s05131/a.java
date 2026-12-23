package net.badlion.clientcommon.manager.survey;
import mc.*;

import java.util.List;
import net.badlion.a.aBN;
import org.checkerframework.checker.nullness.qual.Nullable;

@aBN
public class a {
   public String id;
   public String title;
   public String description;
   public List<String> selectionOptions;
   public int selectionCount;
   public net.badlion.clientcommon.manager.survey.a.aR selectionType;
   public long timeFrom;
   public long timeTo;
   @Nullable
   public String featureFlagId;

   public static enum aR {
      RADIO,
      CHECKBOX;
   }
}
