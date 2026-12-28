package p385q3;

import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 q3.b[], still in use, count: 1, list:
  (r0v1 q3.b[]) from 0x0032: INVOKE (r0v1 q3.b[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: q3.b */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8501b {
    UNKNOWN("UNKNOWN", C2paManifestList.UNKNOWN_VALUE),
    ONEUI_8_0("ONEUI_8_0", "8.0"),
    ONEUI_8_5("ONEUI_8_5", "8.5");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    public static final C8500a Companion = new C8500a();
    private final String displayName;
    private final int sepSdkVersion;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(new EnumC8501b[]{r0, r1, r2});
    }

    public EnumC8501b(String str, String str2) {
        super(str, i);
        this.displayName = str2;
        this.sepSdkVersion = i;
    }

    public static EnumC8501b valueOf(String str) {
        return (EnumC8501b) Enum.valueOf(EnumC8501b.class, str);
    }

    public static EnumC8501b[] values() {
        return (EnumC8501b[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m17610a() {
        return this.sepSdkVersion;
    }
}
