package p565xw;

import com.samsung.android.app.bixby2.Constants;

/* JADX INFO: renamed from: xw.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C12147n {

    /* JADX INFO: renamed from: c */
    public static final C12147n f46081c = new C12147n(EnumC12146m.OVERRIDABLE, "SUCCESS");

    /* JADX INFO: renamed from: a */
    public final EnumC12146m f46082a;

    /* JADX INFO: renamed from: b */
    public final String f46083b;

    public C12147n(EnumC12146m enumC12146m, String str) {
        if (enumC12146m == null) {
            m21594a(3);
            throw null;
        }
        this.f46082a = enumC12146m;
        this.f46083b = str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0031  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m21594a(int i11) {
        String str = (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) ? 3 : 2];
        if (i11 == 1 || i11 == 2) {
            objArr[0] = "debugMessage";
        } else if (i11 == 3) {
            objArr[0] = Constants.BixbyResponse.RESULT_SUCCESS;
        } else if (i11 != 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
        } else {
            objArr[0] = "debugMessage";
        }
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 4:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                break;
            case 5:
                objArr[1] = "getResult";
                break;
            case 6:
                objArr[1] = "getDebugMessage";
                break;
            default:
                objArr[1] = Constants.BixbyResponse.RESULT_SUCCESS;
                break;
        }
        if (i11 == 1) {
            objArr[2] = "incompatible";
        } else if (i11 == 2) {
            objArr[2] = "conflict";
        } else if (i11 == 3 || i11 == 4) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 2 && i11 != 3 && i11 != 4) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    /* JADX INFO: renamed from: c */
    public static C12147n m21595c(String str) {
        return new C12147n(EnumC12146m.INCOMPATIBLE, str);
    }

    /* JADX INFO: renamed from: b */
    public final EnumC12146m m21596b() {
        EnumC12146m enumC12146m = this.f46082a;
        if (enumC12146m != null) {
            return enumC12146m;
        }
        m21594a(5);
        throw null;
    }

    public final String toString() {
        return this.f46082a + ": " + this.f46083b;
    }
}
