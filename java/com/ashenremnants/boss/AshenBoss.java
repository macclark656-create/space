package com.ashenremnants.boss;

/** Implemented by every boss entity so progression tracking and duplicate-summon checks can find it. */
public interface AshenBoss {
    BossType bossType();
}
