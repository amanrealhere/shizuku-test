package com.samsung.android.app.smartcapture.solution.feature.option;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature[], still in use, count: 1, list:
  (r0v4 com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature[]) from 0x00c7: INVOKE (r0v4 com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/option/ScreenAiSubFeature;", "", "", "tag", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "DEFAULT", "FOOD", "BOUNDARY_LITE", "MONOLINGUAL", "MONOLINGUAL_MULTI", "MULTILINGUAL", "SEMANTIC_HIGHLIGHT", "WITHOUT_MULTIMODAL_CLASSIFICATION", "OPEN_GRAPH", "MULTIMODAL_CLASSIFICATION_RULE_CAPTURE", "MULTIMODAL_CLASSIFICATION_RULE_AI_SELECT", "MULTIMODAL_EXTRACTION", "NAMED_TEXT_FULL", "NAMED_TEXT_ESSENTIAL", "TABLE_DETECTION_FULL", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenAiSubFeature {
    DEFAULT(""),
    FOOD("FOOD"),
    BOUNDARY_LITE("LITE"),
    MONOLINGUAL("MONO"),
    MONOLINGUAL_MULTI("MONO_MULTI"),
    MULTILINGUAL("MULTI"),
    SEMANTIC_HIGHLIGHT("SEMANTIC"),
    WITHOUT_MULTIMODAL_CLASSIFICATION("W/O_MM"),
    OPEN_GRAPH("OPEN_GR"),
    MULTIMODAL_CLASSIFICATION_RULE_CAPTURE("MM_CLS_CAP"),
    MULTIMODAL_CLASSIFICATION_RULE_AI_SELECT("MM_CLS_AS"),
    MULTIMODAL_EXTRACTION("MM_EXTRACT"),
    NAMED_TEXT_FULL("N_TXT_FULL"),
    NAMED_TEXT_ESSENTIAL("N_TXT_ESS"),
    TABLE_DETECTION_FULL("TABLE_DETECT_FULL");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final String tag;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(screenAiSubFeatureArr);
    }

    public ScreenAiSubFeature(String str) {
        super(str, i);
        this.tag = str;
    }

    public static ScreenAiSubFeature valueOf(String str) {
        return (ScreenAiSubFeature) Enum.valueOf(ScreenAiSubFeature.class, str);
    }

    public static ScreenAiSubFeature[] values() {
        return (ScreenAiSubFeature[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getTag() {
        return this.tag;
    }
}
