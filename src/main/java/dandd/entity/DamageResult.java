package dandd.entity;

public record DamageResult(int absorbed, int healthLost, boolean armorBroken, boolean died) {}