package com.samsung.android.sdk.routines.p070v3.interfaces;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.sdk.routines.v3.interfaces.UnifiedToolOperation[], still in use, count: 1, list:
  (r0v1 com.samsung.android.sdk.routines.v3.interfaces.UnifiedToolOperation[]) from 0x002e: INVOKE (r0v1 com.samsung.android.sdk.routines.v3.interfaces.UnifiedToolOperation[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/interfaces/UnifiedToolOperation;", "", "GET", "SET", "NAVIGATE", "NOTIFY", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class UnifiedToolOperation {
    GET,
    SET,
    NAVIGATE,
    NOTIFY;


    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ EnumEntries f18029b;

    static {
        f18029b = AbstractC11664aa.m20951a(unifiedToolOperationArr);
    }

    public UnifiedToolOperation() {
        super(str, i);
    }

    public static EnumEntries getEntries() {
        return f18029b;
    }

    public static UnifiedToolOperation valueOf(String str) {
        return (UnifiedToolOperation) Enum.valueOf(UnifiedToolOperation.class, str);
    }

    public static UnifiedToolOperation[] values() {
        return (UnifiedToolOperation[]) f18028a.clone();
    }
}
