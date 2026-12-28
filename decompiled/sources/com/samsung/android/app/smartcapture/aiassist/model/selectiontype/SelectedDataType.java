package com.samsung.android.app.smartcapture.aiassist.model.selectiontype;

import java.util.Set;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import mu.AbstractC7329l;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType[], still in use, count: 1, list:
  (r0v1 com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType[]) from 0x00ba: INVOKE (r0v1 com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/selectiontype/SelectedDataType;", "", "", "loggingType", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "Companion", "UNDEFINED", "TEXT_ONLY", "IMAGE_ONLY", "TEXT_IMAGE", "QR", "MULTIMODAL", "MULTIMODAL_TEXT", "OBJECT_CAPTURE", "SEGMENTATION", "SEGMENTATION_TEXT", "OBJECT_ENTITY", "OBJECT_ENTITY_TEXT", "LAZY_TEXT_ONLY", "LAZY_TEXT_WITH_IMAGE", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SelectedDataType {
    UNDEFINED(""),
    TEXT_ONLY("Text only"),
    IMAGE_ONLY("Image only"),
    TEXT_IMAGE("Image + Text"),
    QR("Image only"),
    MULTIMODAL("Image only"),
    MULTIMODAL_TEXT("Image + Text"),
    OBJECT_CAPTURE("Image only"),
    SEGMENTATION("Image only"),
    SEGMENTATION_TEXT("Image + Text"),
    OBJECT_ENTITY("Image only"),
    OBJECT_ENTITY_TEXT("Image + Text"),
    LAZY_TEXT_ONLY("Text only"),
    LAZY_TEXT_WITH_IMAGE("Image + Text");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final Set<SelectedDataType> IMAGE_TYPES;
    private static final Set<SelectedDataType> TEXT_INCLUDED_TYPES;
    private final String loggingType;

    static {
        SelectedDataType selectedDataType = TEXT_ONLY;
        SelectedDataType selectedDataType2 = IMAGE_ONLY;
        SelectedDataType selectedDataType3 = TEXT_IMAGE;
        SelectedDataType selectedDataType4 = MULTIMODAL;
        SelectedDataType selectedDataType5 = MULTIMODAL_TEXT;
        SelectedDataType selectedDataType6 = SEGMENTATION;
        SelectedDataType selectedDataType7 = SEGMENTATION_TEXT;
        SelectedDataType selectedDataType8 = OBJECT_ENTITY;
        SelectedDataType selectedDataType9 = OBJECT_ENTITY_TEXT;
        SelectedDataType selectedDataType10 = LAZY_TEXT_ONLY;
        SelectedDataType selectedDataType11 = LAZY_TEXT_WITH_IMAGE;
        $ENTRIES = AbstractC11664aa.m20951a(selectedDataTypeArr);
        INSTANCE = new Companion(0);
        IMAGE_TYPES = AbstractC7329l.m15683Q(new SelectedDataType[]{selectedDataType2, selectedDataType3, selectedDataType10, selectedDataType11, selectedDataType4, selectedDataType5, selectedDataType8, selectedDataType9, selectedDataType6, selectedDataType7});
        TEXT_INCLUDED_TYPES = AbstractC7329l.m15683Q(new SelectedDataType[]{selectedDataType, selectedDataType3, selectedDataType5, selectedDataType7, selectedDataType9, selectedDataType10, selectedDataType11});
    }

    public SelectedDataType(String str) {
        super(str, i);
        this.loggingType = str;
    }

    public static SelectedDataType valueOf(String str) {
        return (SelectedDataType) Enum.valueOf(SelectedDataType.class, str);
    }

    public static SelectedDataType[] values() {
        return (SelectedDataType[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLoggingType() {
        return this.loggingType;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5997b() {
        return IMAGE_TYPES.contains(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m5998c() {
        TEXT_INCLUDED_TYPES.contains(this);
    }
}
