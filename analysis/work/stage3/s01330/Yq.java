package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.clientcommon.event.Event;
import org.jetbrains.annotations.Nullable;

public interface Yq extends gl {
   String getName();

   String getDescriptor();

   List<String> getNames();

   String getDescription();

   String getDisplayName();

   void onEvent(Event var1, aiG.a var2);

   void onEvent(Event var1);

   ayS getSection();

   Set<YK> getModTags();

   Set<Yv> getModFilters();

   Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2);

   void reset();

   void init();

   boolean isShowInModslist();

   void registerEvent(net.badlion.clientcommon.event.a var1);

   boolean isEventRegistered(net.badlion.clientcommon.event.a var1);

   void handleDisallowedMods(aGE var1);

   void setForceDisabled(boolean var1);

   void setForceEnabled(boolean var1);

   void handleForce(String var1, boolean var2);

   int getZIndex();

   boolean isCurrentlyEnabled();

   boolean isEnabled();

   void setEnabled(boolean var1);

   void toggle();

   boolean isChanged();

   net.badlion.clientcommon.util.aU getIconDimension();

   WJ getIconTexture();

   String getIconTextureKey();

   boolean isFavorite();

   void setFavorite(boolean var1);

   boolean isForceDisabled();

   boolean isForceEnabled();

   String getForceReason();

   String getWikiUrl();

   List<Yu> getModCredits();

   boolean isImplemented();

   void clearEvents();

   void handleModServerSetting(String var1, JsonElement var2, boolean var3);

   void resetModServerSettings();

   void setSupportsDisableInF3(boolean var1);

   boolean doesSupportDisableInF3();

   net.badlion.clientcommon.util.ak getDisableInF3();

   String getCurrentOptionsKey();

   boolean isForceAdded();

   boolean isModAdded();

   boolean hasModOptions();

   void setModAdded(boolean var1);

   Yq getParentMod();

   void setDisabled();

   At.a getCustomBackButtonCallback();

   net.badlion.clientcommon.util.bo getCategory();

   boolean isSupportingModSquareSizes();

   @Nullable
   default yM anz() {
      return null;
   }
}
