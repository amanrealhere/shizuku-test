package com.samsung.android.app.smartcapture.baseutil.analytics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.app.smartcapture.baseutil.analytics.SALogHandlerType[], still in use, count: 1, list:
  (r0v1 com.samsung.android.app.smartcapture.baseutil.analytics.SALogHandlerType[]) from 0x002a: INVOKE (r0v1 com.samsung.android.app.smartcapture.baseutil.analytics.SALogHandlerType[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/analytics/SALogHandlerType;", "", "", "value", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "HANDLER", "LINE", "MOVE", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SALogHandlerType {
    HANDLER("Handler"),
    LINE("Line"),
    MOVE("Move");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final String value;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(sALogHandlerTypeArr);
    }

    public SALogHandlerType(String str) {
        super(str, i);
        this.value = str;
    }

    public static SALogHandlerType valueOf(String str) {
        return (SALogHandlerType) Enum.valueOf(SALogHandlerType.class, str);
    }

    public static SALogHandlerType[] values() {
        return (SALogHandlerType[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
