package me.friwi.jcefmaven.impl.progress;

import me.friwi.jcefmaven.EnumProgress;

public interface ProgressHandler {
   void onProgressChanged(EnumProgress state, float percent);
}
