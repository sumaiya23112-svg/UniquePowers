package com.phantrox.uniquepowers;

public enum PowerType {
    MOB_MASTER("Mob Master", "§a", "Shift + Right-Click a mob to control it & make it attack enemies!", 5),
    SKY_WALKER("Sky Walker", "§b", "Type /power or Right-Click empty hand to toggle Flight for 8s!", 15),
    LASER_EYES("Laser Eyes", "§c", "Right-Click empty hand to fire a burning laser beam!", 3),
    SIZE_SHIFTER("Size Shifter", "§d", "Right-Click empty hand to cycle: Giant / Tiny / Normal!", 2),
    THUNDER_CALLER("Thunder Caller", "§e", "Right-Click empty hand to strike lightning where you look!", 8),
    SHADOW_BLINK("Shadow Blink", "§5", "Right-Click empty hand to teleport 10 blocks forward!", 4);

    private final String displayName;
    private final String color;
    private final String description;
    private final int cooldownSeconds;

    PowerType(String displayName, String color, String description, int cooldownSeconds) {
        this.displayName = displayName;
        this.color = color;
        this.description = description;
        this.cooldownSeconds = cooldownSeconds;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getColor() {
        return color;
    }

    public String getDescription() {
        return description;
    }

    public int getCooldownSeconds() {
        return cooldownSeconds;
    }
}
