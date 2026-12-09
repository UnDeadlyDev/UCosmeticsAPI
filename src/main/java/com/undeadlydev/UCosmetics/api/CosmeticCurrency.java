package com.undeadlydev.UCosmetics.api;

import org.bukkit.entity.Player;

/** A shop currency that another plugin can register with Bukkit's ServicesManager. */
public interface CosmeticCurrency {
  /** Stable lowercase ID, such as "gems". Use letters, digits, underscores or hyphens. */
  String id();

  /** Whether the provider can currently serve purchases. */
  default boolean available() {
    return true;
  }

  /** Advisory balance for the menu. Called on the player's server thread. */
  double getCoins(Player player);

  /**
   * Debit exactly the positive amount if funds permit. Return true only on confirmed success.
   * Implementations must check funds at debit time and support calls from different player threads.
   */
  boolean tryWithdraw(Player player, int amount);
}
