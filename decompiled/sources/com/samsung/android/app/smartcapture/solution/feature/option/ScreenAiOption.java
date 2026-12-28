package com.samsung.android.app.smartcapture.solution.feature.option;

import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7341x;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/option/ScreenAiOption;", "", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ScreenAiOption {

    /* JADX INFO: renamed from: d */
    public static final Companion f16501d = new Companion(0);

    /* JADX INFO: renamed from: a */
    public final ScreenAiFeature f16502a;

    /* JADX INFO: renamed from: b */
    public final ScreenAiSubFeature f16503b;

    /* JADX INFO: renamed from: c */
    public final boolean f16504c;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/option/ScreenAiOption$Companion;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f16505a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f16506b;

            static {
                int[] iArr = new int[ScreenAiFeature.values().length];
                try {
                    iArr[ScreenAiFeature.BOUNDARY_DETECTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ScreenAiFeature.TEXT_EXTRACTION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ScreenAiFeature.NAMED_TEXT_EXTRACTION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ScreenAiFeature.MULTIMODAL_INFERENCE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ScreenAiFeature.TABLE_DETECTION.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f16505a = iArr;
                int[] iArr2 = new int[ScreenAiSubFeature.values().length];
                try {
                    iArr2[ScreenAiSubFeature.NAMED_TEXT_FULL.ordinal()] = 1;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[ScreenAiSubFeature.NAMED_TEXT_ESSENTIAL.ordinal()] = 2;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[ScreenAiSubFeature.TABLE_DETECTION_FULL.ordinal()] = 3;
                } catch (NoSuchFieldError unused8) {
                }
                f16506b = iArr2;
            }
        }

        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static ScreenAiOption m7846a(ScreenAiOption parentOption, ScreenAiFeature childFeature, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration, Set otherOptions) {
            int i11;
            AbstractC6405j.m14278f(parentOption, "parentOption");
            AbstractC6405j.m14278f(childFeature, "childFeature");
            AbstractC6405j.m14278f(otherOptions, "otherOptions");
            ScreenAiSubFeature screenAiSubFeature = parentOption.f16503b;
            boolean z9 = parentOption.f16504c;
            int i12 = WhenMappings.f16505a[parentOption.f16502a.ordinal()];
            if (i12 == 3 ? (i11 = WhenMappings.f16506b[screenAiSubFeature.ordinal()]) == 1 || i11 == 2 : i12 == 5 && WhenMappings.f16506b[screenAiSubFeature.ordinal()] == 3) {
                z9 = false;
            }
            return new ScreenAiOption(childFeature, m7847b(childFeature, screenAiEngineConfiguration, z9, otherOptions), z9);
        }

        /* JADX INFO: renamed from: b */
        public static ScreenAiSubFeature m7847b(ScreenAiFeature screenAiFeature, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration, boolean z9, Set otherOptions) {
            ScreenAiSubFeature screenAiSubFeature;
            AbstractC6405j.m14278f(screenAiFeature, "screenAiFeature");
            AbstractC6405j.m14278f(otherOptions, "otherOptions");
            int i11 = WhenMappings.f16505a[screenAiFeature.ordinal()];
            if (i11 == 1) {
                Rune.f13043a.getClass();
                return ((Boolean) Rune.f13025R.getValue()).booleanValue() ? ScreenAiSubFeature.BOUNDARY_LITE : ScreenAiSubFeature.DEFAULT;
            }
            Object obj = null;
            if (i11 == 2) {
                if ((screenAiEngineConfiguration != null ? screenAiEngineConfiguration.m6894L0() : null) == Configuration.OcrSolution.OCR_DEEPSKY || !z9) {
                    return ScreenAiSubFeature.MULTILINGUAL;
                }
                Rune.f13043a.getClass();
                return Rune.m6393l() ? ScreenAiSubFeature.MONOLINGUAL_MULTI : ScreenAiSubFeature.DEFAULT;
            }
            if (i11 == 3) {
                if (z9) {
                    return ScreenAiSubFeature.DEFAULT;
                }
                Rune.f13043a.getClass();
                return Rune.m6392k() ? ScreenAiSubFeature.NAMED_TEXT_FULL : ScreenAiSubFeature.NAMED_TEXT_ESSENTIAL;
            }
            if (i11 == 4 && z9) {
                for (Object obj2 : otherOptions) {
                    if (((ScreenAiOption) obj2).f16502a == ScreenAiFeature.MULTIMODAL_INFERENCE) {
                        obj = obj2;
                        break;
                    }
                }
                ScreenAiOption screenAiOption = (ScreenAiOption) obj;
                if (screenAiOption != null && (screenAiSubFeature = screenAiOption.f16503b) != null) {
                    return screenAiSubFeature;
                }
                Rune.f13043a.getClass();
                return !Rune.m6394m() ? ScreenAiSubFeature.MULTIMODAL_CLASSIFICATION_RULE_AI_SELECT : ScreenAiSubFeature.DEFAULT;
            }
            return ScreenAiSubFeature.DEFAULT;
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16507a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f16508b;

        static {
            int[] iArr = new int[ScreenAiSubFeature.values().length];
            try {
                iArr[ScreenAiSubFeature.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenAiSubFeature.MONOLINGUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f16507a = iArr;
            int[] iArr2 = new int[ScreenAiFeature.values().length];
            try {
                iArr2[ScreenAiFeature.TEXT_EXTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            f16508b = iArr2;
        }
    }

    public ScreenAiOption(ScreenAiFeature screenAiFeature, ScreenAiSubFeature screenAiSubFeature, boolean z9) {
        AbstractC6405j.m14278f(screenAiFeature, "screenAiFeature");
        AbstractC6405j.m14278f(screenAiSubFeature, "screenAiSubFeature");
        this.f16502a = screenAiFeature;
        this.f16503b = screenAiSubFeature;
        this.f16504c = z9;
    }

    /* JADX INFO: renamed from: a */
    public final String m7845a() {
        return AbstractC10177l0.m19442h(this.f16502a.getTag(), "/", this.f16503b.getTag());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ScreenAiOption) {
            ScreenAiOption screenAiOption = (ScreenAiOption) obj;
            if (this.f16502a == screenAiOption.f16502a && this.f16503b == screenAiOption.f16503b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return m7845a().hashCode();
    }

    public final String toString() {
        return "ScreenAiOption(screenAiFeature=" + this.f16502a + ", screenAiSubFeature=" + this.f16503b + ", performanceOptimizeMode=" + this.f16504c + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScreenAiOption(ScreenAiFeature screenAiFeature) {
        this(screenAiFeature, Companion.m7847b(screenAiFeature, null, true, C7341x.f30923a), true);
        AbstractC6405j.m14278f(screenAiFeature, "screenAiFeature");
        f16501d.getClass();
    }
}
