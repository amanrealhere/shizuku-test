package com.samsung.android.app.smartcapture.solution.feature.option;

import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.app.smartcapture.solution.model.DocumentEntity;
import com.samsung.android.app.smartcapture.solution.model.HeroEntity;
import com.samsung.android.app.smartcapture.solution.model.IconEntity;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.model.TableEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.model.TranslatableTextEntity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature[], still in use, count: 1, list:
  (r0v1 com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature[]) from 0x009a: INVOKE (r0v1 com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/option/ScreenAiFeature;", "", "", "tag", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Companion", "BARCODE_DETECTION", "BOUNDARY_DETECTION", "IMAGE_CLIPPING", "TEXT_EXTRACTION", "NAMED_TEXT_EXTRACTION", "OBJECT_DETECTION", "AUTO_HIGHLIGHT", "MULTIMODAL_INFERENCE", "TEXT_TRANSLATABLE", "ICON_CLASSIFICATION", "TABLE_DETECTION", "DOCUMENT_DETECTION", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenAiFeature {
    BARCODE_DETECTION("BarCode"),
    BOUNDARY_DETECTION("Boundary"),
    IMAGE_CLIPPING("ImageClip"),
    TEXT_EXTRACTION("TextExt"),
    NAMED_TEXT_EXTRACTION("NamedExt"),
    OBJECT_DETECTION("ObjectDetect"),
    AUTO_HIGHLIGHT("AutoHighlight"),
    MULTIMODAL_INFERENCE("Multimodal"),
    TEXT_TRANSLATABLE("TextTranslatable"),
    ICON_CLASSIFICATION("IconClassify"),
    TABLE_DETECTION("TableDetect"),
    DOCUMENT_DETECTION("DocumentDetect");

    private static final /* synthetic */ EnumEntries $ENTRIES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String tag;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/option/ScreenAiFeature$Companion;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16500a;

        static {
            int[] iArr = new int[ScreenAiFeature.values().length];
            try {
                iArr[ScreenAiFeature.BARCODE_DETECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenAiFeature.BOUNDARY_DETECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScreenAiFeature.IMAGE_CLIPPING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ScreenAiFeature.TEXT_EXTRACTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ScreenAiFeature.NAMED_TEXT_EXTRACTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ScreenAiFeature.OBJECT_DETECTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ScreenAiFeature.AUTO_HIGHLIGHT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ScreenAiFeature.MULTIMODAL_INFERENCE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ScreenAiFeature.TEXT_TRANSLATABLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ScreenAiFeature.ICON_CLASSIFICATION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ScreenAiFeature.TABLE_DETECTION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ScreenAiFeature.DOCUMENT_DETECTION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            f16500a = iArr;
        }
    }

    static {
        $ENTRIES = AbstractC11664aa.m20951a(new ScreenAiFeature[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11});
    }

    public ScreenAiFeature(String str) {
        super(str, i);
        this.tag = str;
    }

    /* JADX INFO: renamed from: a */
    public static EnumEntries m7842a() {
        return $ENTRIES;
    }

    public static ScreenAiFeature valueOf(String str) {
        return (ScreenAiFeature) Enum.valueOf(ScreenAiFeature.class, str);
    }

    public static ScreenAiFeature[] values() {
        return (ScreenAiFeature[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: c */
    public final Class m7844c() {
        switch (WhenMappings.f16500a[ordinal()]) {
            case 1:
                return BarcodeEntity.class;
            case 2:
                return BoundaryEntity.class;
            case 3:
                return ClippedImageEntity.class;
            case 4:
                return TextEntity.class;
            case 5:
                return NamedTextEntity.class;
            case 6:
                return ObjectEntity.class;
            case 7:
                return HeroEntity.class;
            case 8:
                return MultimodalEntity.class;
            case 9:
                return TranslatableTextEntity.class;
            case 10:
                return IconEntity.class;
            case 11:
                return TableEntity.class;
            case 12:
                return DocumentEntity.class;
            default:
                throw new C0436e0(7);
        }
    }
}
