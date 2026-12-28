package com.samsung.android.app.smartcapture.solution.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.app.smartcapture.solution.util.TFLiteModelInfo[], still in use, count: 1, list:
  (r0v1 com.samsung.android.app.smartcapture.solution.util.TFLiteModelInfo[]) from 0x0042: INVOKE (r0v1 com.samsung.android.app.smartcapture.solution.util.TFLiteModelInfo[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/util/TFLiteModelInfo;", "", "", "modelName", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "isResource", "Z", "b", "()Z", "SerAi", "SerBasic", "TinyCLipVisionEncoder", "TinyCLipTextEncoder", "MusicIconClassification", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TFLiteModelInfo {
    SerAi("Nut_table_v13_nms_3dl_020_rtdetr_r18vd_small_float32.tflite", false),
    SerBasic("table_5_cls_v3_nopp_3dl_025_rtdetr_r18vd_small_float16.tflite", false),
    TinyCLipVisionEncoder("TinyCLIP-ViT-8M-16-Text-3M-YFCC15M_VisionEncoder_quickGELU.tflite", false),
    TinyCLipTextEncoder("TinyCLIP-ViT-8M-16-Text-3M-YFCC15M_TextEncoder_quickGELU.tflite", true),
    MusicIconClassification("quantized_icon_classification.tflite", false);

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final boolean isResource;
    private final String modelName;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(tFLiteModelInfoArr);
    }

    public TFLiteModelInfo(String str, boolean z9) {
        super(str, i);
        this.modelName = str;
        this.isResource = z9;
    }

    public static TFLiteModelInfo valueOf(String str) {
        return (TFLiteModelInfo) Enum.valueOf(TFLiteModelInfo.class, str);
    }

    public static TFLiteModelInfo[] values() {
        return (TFLiteModelInfo[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getModelName() {
        return this.modelName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsResource() {
        return this.isResource;
    }
}
