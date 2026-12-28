package p350op;

import com.sec.spac.core.domain.model.PolicyServiceTypes;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: op.a */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC7888a {

    /* JADX INFO: renamed from: a */
    public static final EnumC7888a f32803a;

    /* JADX INFO: renamed from: b */
    public static final EnumC7888a f32804b;

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ EnumC7888a[] f32805c;

    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ EnumEntries f32806d;

    static {
        EnumC7888a enumC7888a = new EnumC7888a(PolicyServiceTypes.IDENTITY_SERVICE, 0);
        f32803a = enumC7888a;
        EnumC7888a enumC7888a2 = new EnumC7888a(PolicyServiceTypes.FRAUD_DETECTOR, 1);
        f32804b = enumC7888a2;
        EnumC7888a[] enumC7888aArr = {enumC7888a, enumC7888a2};
        f32805c = enumC7888aArr;
        f32806d = AbstractC11664aa.m20951a(enumC7888aArr);
    }

    public static EnumC7888a valueOf(String str) {
        return (EnumC7888a) Enum.valueOf(EnumC7888a.class, str);
    }

    public static EnumC7888a[] values() {
        return (EnumC7888a[]) f32805c.clone();
    }
}
