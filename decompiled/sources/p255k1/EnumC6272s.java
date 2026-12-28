package p255k1;

import androidx.fragment.app.C0436e0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: k1.s */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6272s {
    private static final /* synthetic */ EnumC6272s[] $VALUES;
    public static final EnumC6272s Active;
    public static final EnumC6272s ActiveParent;
    public static final EnumC6272s Captured;
    public static final EnumC6272s Inactive;

    static {
        EnumC6272s enumC6272s = new EnumC6272s("Active", 0);
        Active = enumC6272s;
        EnumC6272s enumC6272s2 = new EnumC6272s("ActiveParent", 1);
        ActiveParent = enumC6272s2;
        EnumC6272s enumC6272s3 = new EnumC6272s("Captured", 2);
        Captured = enumC6272s3;
        EnumC6272s enumC6272s4 = new EnumC6272s("Inactive", 3);
        Inactive = enumC6272s4;
        $VALUES = new EnumC6272s[]{enumC6272s, enumC6272s2, enumC6272s3, enumC6272s4};
    }

    public static EnumC6272s valueOf(String str) {
        return (EnumC6272s) Enum.valueOf(EnumC6272s.class, str);
    }

    public static EnumC6272s[] values() {
        return (EnumC6272s[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14118a() {
        int i11 = AbstractC6271r.f27735a[ordinal()];
        if (i11 == 1 || i11 == 2) {
            return true;
        }
        if (i11 == 3 || i11 == 4) {
            return false;
        }
        throw new C0436e0(7);
    }
}
