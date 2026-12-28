package androidx.fragment.app;

import com.samsung.android.app.smartcapture.R;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 androidx.fragment.app.c2[], still in use, count: 1, list:
  (r0v1 androidx.fragment.app.c2[]) from 0x0032: INVOKE (r0v1 androidx.fragment.app.c2[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: androidx.fragment.app.c2 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0430c2 {
    Horizontal(R.animator.sesl_fragment_open_exit, R.animator.sesl_fragment_close_enter, R.animator.sesl_fragment_close_exit, "Horizontal"),
    HorizontalForRTL(R.animator.sesl_fragment_open_exit_rtl, R.animator.sesl_fragment_close_enter_rtl, R.animator.sesl_fragment_close_exit_rtl, "HorizontalForRTL");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    public static final C0426b2 Companion = new C0426b2();
    private final int enter;
    private final int exit;
    private final int popEnter;
    private final int popExit;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(new EnumC0430c2[]{r0, r1});
    }

    public EnumC0430c2(int i11, int i12, int i13, String str) {
        super(str, i);
        this.enter = i;
        this.exit = i11;
        this.popEnter = i12;
        this.popExit = i13;
    }

    public static EnumC0430c2 valueOf(String str) {
        return (EnumC0430c2) Enum.valueOf(EnumC0430c2.class, str);
    }

    public static EnumC0430c2[] values() {
        return (EnumC0430c2[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m1267a() {
        return this.enter;
    }

    /* JADX INFO: renamed from: b */
    public final int m1268b() {
        return this.exit;
    }

    /* JADX INFO: renamed from: c */
    public final int m1269c() {
        return this.popEnter;
    }

    /* JADX INFO: renamed from: d */
    public final int m1270d() {
        return this.popExit;
    }
}
