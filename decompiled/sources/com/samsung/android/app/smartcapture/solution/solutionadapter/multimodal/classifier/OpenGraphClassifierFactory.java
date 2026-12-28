package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import com.samsung.android.app.smartcapture.solution.model.Classification;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/OpenGraphClassifierFactory;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OpenGraphClassifierFactory {

    /* JADX INFO: renamed from: a */
    public static final OpenGraphClassifierFactory f17220a = new OpenGraphClassifierFactory();

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17221a;

        static {
            int[] iArr = new int[Classification.values().length];
            try {
                iArr[Classification.OPEN_GRAPH_SOCIAL_MEDIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Classification.OPEN_GRAPH_COMMUNICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17221a = iArr;
        }
    }

    private OpenGraphClassifierFactory() {
    }
}
