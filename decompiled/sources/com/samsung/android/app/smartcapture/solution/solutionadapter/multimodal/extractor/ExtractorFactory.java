package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor;

import com.samsung.android.app.smartcapture.solution.model.Classification;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/extractor/ExtractorFactory;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ExtractorFactory {

    /* JADX INFO: renamed from: a */
    public static final ExtractorFactory f17477a = new ExtractorFactory();

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17478a;

        static {
            int[] iArr = new int[Classification.values().length];
            try {
                iArr[Classification.EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Classification.RESERVATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17478a = iArr;
        }
    }

    private ExtractorFactory() {
    }
}
