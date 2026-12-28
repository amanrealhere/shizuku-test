package com.samsung.android.app.smartcapture.aiassist.p061vi.renderer;

import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/DebugRenderer;", "", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DebugRenderer {

    /* JADX INFO: renamed from: a */
    public final ArrayList f12564a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final ArrayList f12565b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f12566c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f12567d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final ArrayList f12568e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final ArrayList f12569f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final ArrayList f12570g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final ArrayList f12571h = new ArrayList();

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/DebugRenderer$Companion;", "", "<init>", "()V", "TABLE_SOURCE_PADDING", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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
        public static final /* synthetic */ int[] f12572a;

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
                iArr[ScreenAiFeature.OBJECT_DETECTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ScreenAiFeature.AUTO_HIGHLIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ScreenAiFeature.MULTIMODAL_INFERENCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ScreenAiFeature.TABLE_DETECTION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f12572a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    /* JADX INFO: renamed from: a */
    public static int m6123a(ScreenAiFeature screenAiFeature) {
        switch (screenAiFeature == null ? -1 : WhenMappings.f12572a[screenAiFeature.ordinal()]) {
            case 1:
                return -13220;
            case 2:
                return -9969665;
            case 3:
                return -6621993;
            case 4:
                return -5418920;
            case 5:
                return -39521;
            case 6:
                return -8130163;
            case 7:
                return -4881922;
            case 8:
                return -24804;
            default:
                return -16777216;
        }
    }
}
