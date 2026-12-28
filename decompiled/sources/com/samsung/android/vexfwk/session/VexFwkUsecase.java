package com.samsung.android.vexfwk.session;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b#\b\u0086\u0081\u0002\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001%B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$¨\u0006&"}, m14256d2 = {"Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "", "id", "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "DOCUMENT_DETECTION", "DOCUMENT_DEWARPING", "OBJECT_SEGMENTATION", "OBJECT_REMOVAL", "FRAME_RATE_CONVERSION", "WINE_DETECTION", "DOCUMENT_REFINEMENT", "VIDEO_OBJECT_REMOVAL", "OBJECT_EXTRACTION", "IMAGE_OBJECT_REMOVAL", "IMAGE_TRANSLATION", "TRANSLATION_UTIL", "IMAGE_CLIPPER", "IMAGE_TAGGER", "PORTRAIT_BOKEH_EFFECT", "IMAGE_EFFECT", "IMAGE_STYLE_TRANSFER", "IMAGE_ENHANCER", "IMAGE_OCR", "HUMAN_SEGMENTATION", "IMAGE_REMOVAL_SUGGESTION", "DEPTHMAP_PROCESSOR", "FOCALLENGTH_PROCESSOR", "UNIFIED_DETECTOR", "IMAGE_TAGGER_V2", "DOCUMENT_EDGE_SNAP", "BARCODE_SCAN", "INVISIBLE_WATERMARK", "IMAGE_CAPTION", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public enum VexFwkUsecase {
    DOCUMENT_DETECTION(0),
    DOCUMENT_DEWARPING(1),
    OBJECT_SEGMENTATION(2),
    OBJECT_REMOVAL(3),
    FRAME_RATE_CONVERSION(4),
    WINE_DETECTION(5),
    DOCUMENT_REFINEMENT(6),
    VIDEO_OBJECT_REMOVAL(7),
    OBJECT_EXTRACTION(8),
    IMAGE_OBJECT_REMOVAL(9),
    IMAGE_TRANSLATION(10),
    TRANSLATION_UTIL(11),
    IMAGE_CLIPPER(12),
    IMAGE_TAGGER(13),
    PORTRAIT_BOKEH_EFFECT(14),
    IMAGE_EFFECT(15),
    IMAGE_STYLE_TRANSFER(16),
    IMAGE_ENHANCER(17),
    IMAGE_OCR(18),
    HUMAN_SEGMENTATION(19),
    IMAGE_REMOVAL_SUGGESTION(20),
    DEPTHMAP_PROCESSOR(21),
    FOCALLENGTH_PROCESSOR(22),
    UNIFIED_DETECTOR(23),
    IMAGE_TAGGER_V2(24),
    DOCUMENT_EDGE_SNAP(25),
    BARCODE_SCAN(26),
    INVISIBLE_WATERMARK(27),
    IMAGE_CAPTION(28);

    private final int id;
    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/session/VexFwkUsecase$Companion;", "", "<init>", "()V", "from", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "id", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:11:0x0018  */
        public final VexFwkUsecase from(int id2) {
            for (VexFwkUsecase vexFwkUsecase : VexFwkUsecase.values()) {
                if (vexFwkUsecase.getId() == id2) {
                    if (vexFwkUsecase != null) {
                        return vexFwkUsecase;
                    }
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(id2, "Unknown usecase id "));
                }
            }
            vexFwkUsecase = null;
            if (vexFwkUsecase != null) {
                return vexFwkUsecase;
            }
            throw new IllegalArgumentException(AbstractC8471a.m17545f(id2, "Unknown usecase id "));
        }

        private Companion() {
        }
    }

    VexFwkUsecase(int i11) {
        this.id = i11;
    }

    public static final VexFwkUsecase from(int i11) {
        return INSTANCE.from(i11);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }
}
