package dev.ninefoldrin.ccapothcompat;

public final class ConstructionWindow {

    public static final ThreadLocal<Boolean> ACTIVE = ThreadLocal.withInitial(() -> Boolean.FALSE);

    private ConstructionWindow() {}
}
