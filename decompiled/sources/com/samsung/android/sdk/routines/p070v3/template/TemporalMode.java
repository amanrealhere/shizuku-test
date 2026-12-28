package com.samsung.android.sdk.routines.p070v3.template;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.sdk.routines.v3.template.TemporalMode[], still in use, count: 1, list:
  (r0v1 com.samsung.android.sdk.routines.v3.template.TemporalMode[]) from 0x002c: INVOKE (r0v1 com.samsung.android.sdk.routines.v3.template.TemporalMode[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/TemporalMode;", "", "", "a", "Ljava/lang/String;", "getWireId$routine_plugin_sdk_4_0_27_release", "()Ljava/lang/String;", "wireId", "b", "getSemanticType$routine_plugin_sdk_4_0_27_release", "semanticType", "DATE_TIME", TextConst.DATE_TIME_UNIT_DATE, TextConst.DATE_TIME_UNIT_TIME, "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TemporalMode {
    DATE_TIME("date_time", "date_time"),
    DATE("date", "date_time"),
    TIME(ImageConst.KEY_PARAM_TIME, "time_of_day");


    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ EnumEntries f18251d;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String wireId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String semanticType;

    static {
        f18251d = AbstractC11664aa.m20951a(temporalModeArr);
    }

    public TemporalMode(String str, String str2) {
        super(str, i);
        this.wireId = str;
        this.semanticType = str2;
    }

    public static EnumEntries getEntries() {
        return f18251d;
    }

    public static TemporalMode valueOf(String str) {
        return (TemporalMode) Enum.valueOf(TemporalMode.class, str);
    }

    public static TemporalMode[] values() {
        return (TemporalMode[]) f18250c.clone();
    }

    /* JADX INFO: renamed from: getSemanticType$routine_plugin_sdk_4_0_27_release, reason: from getter */
    public final String getSemanticType() {
        return this.semanticType;
    }

    /* JADX INFO: renamed from: getWireId$routine_plugin_sdk_4_0_27_release, reason: from getter */
    public final String getWireId() {
        return this.wireId;
    }
}
