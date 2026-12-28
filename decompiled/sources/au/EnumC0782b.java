package au;

import p562xt.InterfaceC12092a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: au.b */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0782b implements InterfaceC12092a {
    private static final /* synthetic */ EnumC0782b[] $VALUES;
    public static final EnumC0782b INSTANCE;
    public static final EnumC0782b NEVER;

    static {
        EnumC0782b enumC0782b = new EnumC0782b("INSTANCE", 0);
        INSTANCE = enumC0782b;
        EnumC0782b enumC0782b2 = new EnumC0782b("NEVER", 1);
        NEVER = enumC0782b2;
        $VALUES = new EnumC0782b[]{enumC0782b, enumC0782b2};
    }

    public static EnumC0782b valueOf(String str) {
        return (EnumC0782b) Enum.valueOf(EnumC0782b.class, str);
    }

    public static EnumC0782b[] values() {
        return (EnumC0782b[]) $VALUES.clone();
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
    }
}
