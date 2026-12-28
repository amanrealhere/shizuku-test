package com.samsung.android.sdk.routines.p070v3.template;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.sdk.routines.v3.template.AppFilter[], still in use, count: 1, list:
  (r0v1 com.samsung.android.sdk.routines.v3.template.AppFilter[]) from 0x000d: INVOKE (r0v1 com.samsung.android.sdk.routines.v3.template.AppFilter[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/AppFilter;", "", "", "wireId", "Ljava/lang/String;", "getWireId$routine_plugin_sdk_4_0_27_release", "()Ljava/lang/String;", "LAUNCHABLE_APPS", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class AppFilter {
    LAUNCHABLE_APPS;


    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ EnumEntries f18144b;

    static {
        f18144b = AbstractC11664aa.m20951a(appFilterArr);
    }

    public AppFilter() {
        super("LAUNCHABLE_APPS", 0);
    }

    public static EnumEntries getEntries() {
        return f18144b;
    }

    public static AppFilter valueOf(String str) {
        return (AppFilter) Enum.valueOf(AppFilter.class, str);
    }

    public static AppFilter[] values() {
        return (AppFilter[]) f18143a.clone();
    }

    public final String getWireId$routine_plugin_sdk_4_0_27_release() {
        return "launchable_apps";
    }
}
