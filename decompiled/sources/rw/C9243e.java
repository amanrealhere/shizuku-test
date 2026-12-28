package rw;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: rw.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C9243e extends AbstractC9239a {

    /* JADX INFO: renamed from: g */
    public static final C9243e f38160g;

    /* JADX INFO: renamed from: h */
    public static final C9243e f38161h;

    /* JADX INFO: renamed from: f */
    public final boolean f38162f;

    static {
        C9243e c9243e = new C9243e(new int[]{2, 2, 0}, false);
        f38160g = c9243e;
        int i11 = c9243e.f38114c;
        int i12 = c9243e.f38113b;
        f38161h = (i12 == 1 && i11 == 9) ? new C9243e(new int[]{2, 0, 0}, false) : new C9243e(new int[]{i12, i11 + 1, 0}, false);
        new C9243e(new int[0], false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9243e(int[] versionArray, boolean z9) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        AbstractC6405j.m14278f(versionArray, "versionArray");
        this.f38162f = z9;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m18488b(C9243e metadataVersionFromLanguageVersion) {
        AbstractC6405j.m14278f(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        C9243e c9243e = this.f38162f ? f38160g : f38161h;
        int i11 = c9243e.f38113b;
        int i12 = metadataVersionFromLanguageVersion.f38113b;
        if (i11 > i12 || (i11 >= i12 && c9243e.f38114c > metadataVersionFromLanguageVersion.f38114c)) {
            metadataVersionFromLanguageVersion = c9243e;
        }
        int i13 = this.f38114c;
        boolean z9 = false;
        int i14 = this.f38113b;
        if ((i14 == 1 && i13 == 0) || i14 == 0) {
            return false;
        }
        int i15 = metadataVersionFromLanguageVersion.f38113b;
        if (i14 > i15 || (i14 >= i15 && i13 > metadataVersionFromLanguageVersion.f38114c)) {
            z9 = true;
        }
        return !z9;
    }
}
