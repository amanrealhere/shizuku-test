package com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo[], still in use, count: 1, list:
  (r0v1 com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo[]) from 0x0141: INVOKE (r0v1 com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006j\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/policy/PolicyInfo;", "", "", "policyname", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "fileName", "b", "scpmIntentAction", "d", "subscriberIntentAction", "e", "Companion", "SOLUTION_CONFIG", "SMART_CAPTURE_APP_ALLOW_LIST", "REWIND_APP_ALLOWLIST", "SMART_CAPTURE_EN", "SMART_CAPTURE_KO", "SMART_CAPTURE_DE", "SMART_CAPTURE_ES", "SMART_CAPTURE_PT", "SMART_CAPTURE_FR", "SMART_CAPTURE_JA", "SMART_CAPTURE_IT", "SMART_CAPTURE_ZH", "SMART_CAPTURE_PL", "SMART_CAPTURE_HI", "SMART_CAPTURE_TH", "SMART_CAPTURE_VI", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PolicyInfo {
    SOLUTION_CONFIG("SOLUTION_CONFIG", "solution_config.json", "com.samsung.android.scpm.policy.UPDATE.SOLUTION_CONFIG", "com.samsung.android.app.smartcapture.solution.UPDATE.SOLUTION_CONFIG"),
    SMART_CAPTURE_APP_ALLOW_LIST("smart-capture-app-allowlist", "smart_capture_app_allowlist.json", "com.samsung.android.scpm.policy.UPDATE.smart-capture-app-allowlist", "com.samsung.android.app.smartcapture.solution.UPDATE.SMART_CAPTURE_APP_ALLOWLIST"),
    REWIND_APP_ALLOWLIST("rewind-app-allowlist", "rewind_app_allowlist.json", "com.samsung.android.scpm.policy.UPDATE.rewind-app-allowlist", "com.samsung.android.app.smartcapture.solution.UPDATE.REWIND_APP_ALLOWLIST"),
    SMART_CAPTURE_EN("smart-capture-en", "smart_capture_en.json", "com.samsung.android.scpm.policy.UPDATE.smart-capture-en", "com.samsung.android.app.smartcapture.solution.UPDATE.SMART_CAPTURE_EN"),
    SMART_CAPTURE_KO("smart-capture-ko", "smart_capture_ko.json", "com.samsung.android.scpm.policy.UPDATE.smart-capture-ko", "com.samsung.android.app.smartcapture.solution.UPDATE.SMART_CAPTURE_KO"),
    SMART_CAPTURE_DE("smart-capture-de", "smart_capture_de.json", "com.samsung.android.scpm.policy.UPDATE.smart-capture-de", "com.samsung.android.app.smartcapture.solution.UPDATE.SMART_CAPTURE_DE"),
    SMART_CAPTURE_ES("smart-capture-es", "smart_capture_es.json", "com.samsung.android.scpm.policy.UPDATE.smart-capture-es", "com.samsung.android.app.smartcapture.solution.UPDATE.SMART_CAPTURE_ES"),
    SMART_CAPTURE_PT("smart-capture-pt", "smart_capture_pt.json", "com.samsung.android.scpm.policy.UPDATE.smart-capture-pt", "com.samsung.android.app.smartcapture.solution.UPDATE.SMART_CAPTURE_PT"),
    SMART_CAPTURE_FR("smart-capture-fr", "smart_capture_fr.json", "com.samsung.android.scpm.policy.UPDATE.smart-capture-fr", "com.samsung.android.app.smartcapture.solution.UPDATE.SMART_CAPTURE_FR"),
    SMART_CAPTURE_JA("smart-capture-ja", "smart_capture_ja.json", "com.samsung.android.scpm.policy.UPDATE.smart-capture-ja", "com.samsung.android.app.smartcapture.solution.UPDATE.SMART_CAPTURE_JA"),
    SMART_CAPTURE_IT("smart-capture-it", "smart_capture_it.json", "com.samsung.android.scpm.policy.UPDATE.smart-capture-it", "com.samsung.android.app.smartcapture.solution.UPDATE.SMART_CAPTURE_IT"),
    SMART_CAPTURE_ZH("smart-capture-zh", "smart_capture_zh.json", "com.samsung.android.scpm.policy.UPDATE.smart-capture-zh", "com.samsung.android.app.smartcapture.solution.UPDATE.SMART_CAPTURE_ZH"),
    SMART_CAPTURE_PL("smart-capture-pl", "smart_capture_pl.json", "com.samsung.android.scpm.policy.UPDATE.smart-capture-pl", "com.samsung.android.app.smartcapture.solution.UPDATE.SMART_CAPTURE_PL"),
    SMART_CAPTURE_HI("smart-capture-hi", "smart_capture_hi.json", "com.samsung.android.scpm.policy.UPDATE.smart-capture-hi", "com.samsung.android.app.smartcapture.solution.UPDATE.SMART_CAPTURE_HI"),
    SMART_CAPTURE_TH("smart-capture-th", "smart_capture_th.json", "com.samsung.android.scpm.policy.UPDATE.smart-capture-th", "com.samsung.android.app.smartcapture.solution.UPDATE.SMART_CAPTURE_TH"),
    SMART_CAPTURE_VI("smart-capture-vi", "smart_capture_vi.json", "com.samsung.android.scpm.policy.UPDATE.smart-capture-vi", "com.samsung.android.app.smartcapture.solution.UPDATE.SMART_CAPTURE_VI");

    private static final /* synthetic */ EnumEntries $ENTRIES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String fileName;
    private final String policyname;
    private final String scpmIntentAction;
    private final String subscriberIntentAction;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/policy/PolicyInfo$Companion;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        $ENTRIES = AbstractC11664aa.m20951a(new PolicyInfo[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r16});
    }

    public PolicyInfo(String str, String str2, String str3, String str4) {
        super(str, i);
        this.policyname = str;
        this.fileName = str2;
        this.scpmIntentAction = str3;
        this.subscriberIntentAction = str4;
    }

    /* JADX INFO: renamed from: a */
    public static EnumEntries m6241a() {
        return $ENTRIES;
    }

    public static PolicyInfo valueOf(String str) {
        return (PolicyInfo) Enum.valueOf(PolicyInfo.class, str);
    }

    public static PolicyInfo[] values() {
        return (PolicyInfo[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPolicyname() {
        return this.policyname;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getScpmIntentAction() {
        return this.scpmIntentAction;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSubscriberIntentAction() {
        return this.subscriberIntentAction;
    }
}
