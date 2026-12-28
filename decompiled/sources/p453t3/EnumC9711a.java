package p453t3;

import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 t3.a[], still in use, count: 1, list:
  (r0v7 t3.a[]) from 0x00d4: INVOKE (r0v7 t3.a[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: renamed from: t3.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9711a {
    FLOATING_SLOT("floating", "slot"),
    FLOATING_VISIBILITY("floating", "visibility"),
    FLOATING_LAYOUT("floating", "layout"),
    FLOATING_INSET("floating", "inset"),
    FLOATING_BLUR("floating", "blur"),
    FLOATING_API("floating", "api"),
    APPBAR_STATE("appbar", "state"),
    APPBAR_OFFSET("appbar", "offset"),
    APPBAR_HEIGHT("appbar", IParameterKey.SRC_HEIGHT),
    APPBAR_API("appbar", "api"),
    APPBAR_NESTED("appbar", "nested"),
    RESPONSIVEPANE_STATE("responsivepane", "state"),
    RESPONSIVEPANE_API("responsivepane", "api"),
    VIEWPAGER2_LAYOUT("viewpager2", "layout"),
    VIEWPAGER2_SELECTION("viewpager2", "selection");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final String feature;
    private final String token;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(enumC9711aArr);
    }

    public EnumC9711a(String str, String str2) {
        super(str, i);
        this.feature = str;
        this.token = str2;
    }

    public static EnumC9711a valueOf(String str) {
        return (EnumC9711a) Enum.valueOf(EnumC9711a.class, str);
    }

    public static EnumC9711a[] values() {
        return (EnumC9711a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m18993a() {
        return this.feature;
    }

    /* JADX INFO: renamed from: b */
    public final String m18994b() {
        return this.feature + '.' + this.token;
    }
}
