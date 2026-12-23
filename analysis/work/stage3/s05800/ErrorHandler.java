package net.hypixel.modapi.handler;
import mc.*;

import net.hypixel.modapi.error.ErrorReason;

@FunctionalInterface
public interface ErrorHandler {
   void onError(ErrorReason var1);
}
