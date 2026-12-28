package com.samsung.android.app.smartcapture.datastore;

import com.google.protobuf.AbstractC1904m6;
import com.google.protobuf.AbstractC1940p6;
import com.google.protobuf.C1760a7;
import com.google.protobuf.C1775b9;
import com.google.protobuf.C1795d5;
import com.google.protobuf.C1916n6;
import com.google.protobuf.C1945q;
import com.google.protobuf.C2015v9;
import com.google.protobuf.EnumC1928o6;
import com.google.protobuf.InterfaceC1882k8;
import com.google.protobuf.InterfaceC1988t6;
import com.google.protobuf.InterfaceC2000u6;
import com.google.protobuf.InterfaceC2026w8;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class Configuration extends AbstractC1940p6 implements InterfaceC1882k8 {
    public static final int AISELECTCONFIGURATION_FIELD_NUMBER = 3;
    public static final int AISELECTVICONFIGURATION_FIELD_NUMBER = 4;
    private static final Configuration DEFAULT_INSTANCE;
    public static final int ISDEVELOPERMODEENABLED_FIELD_NUMBER = 1;
    private static volatile InterfaceC2026w8 PARSER = null;
    public static final int SCREENAIENGINECONFIGURATION_FIELD_NUMBER = 2;
    private AiSelectConfiguration aiSelectConfiguration_;
    private AiSelectVIConfiguration aiSelectVIConfiguration_;
    private boolean isDeveloperModeEnabled_;
    private ScreenAiEngineConfiguration screenAiEngineConfiguration_;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.datastore.Configuration$1 */
    public static /* synthetic */ class C23591 {

        /* JADX INFO: renamed from: $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke */
        static final /* synthetic */ int[] f13518xa1df5c61;

        static {
            int[] iArr = new int[EnumC1928o6.values().length];
            f13518xa1df5c61 = iArr;
            try {
                iArr[EnumC1928o6.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13518xa1df5c61[EnumC1928o6.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13518xa1df5c61[EnumC1928o6.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13518xa1df5c61[EnumC1928o6.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13518xa1df5c61[EnumC1928o6.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13518xa1df5c61[EnumC1928o6.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13518xa1df5c61[EnumC1928o6.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class AiSelectConfiguration extends AbstractC1940p6 implements InterfaceC1882k8 {
        public static final int CONTEXTUALACTIONTRANSLATEMINCHAR_FIELD_NUMBER = 13;
        public static final int CONTEXTUALACTIONTRANSLATETHRESHOLD_FIELD_NUMBER = 11;
        public static final int CTSCAPSULECALLCTS_FIELD_NUMBER = 7;
        private static final AiSelectConfiguration DEFAULT_INSTANCE;
        public static final int ENABLEAUTOMATIONREADY_FIELD_NUMBER = 15;
        public static final int ENABLEINSTAGRAMCAPSULE_FIELD_NUMBER = 17;
        public static final int ENABLEPASTDATAINCLUDE_FIELD_NUMBER = 16;
        public static final int FREESELECTIONBYDRAG_FIELD_NUMBER = 5;
        public static final int MOVETHRESHOLD_FIELD_NUMBER = 6;
        private static volatile InterfaceC2026w8 PARSER = null;
        public static final int SELECTEDTEXTTRANSLATEMINCHAR_FIELD_NUMBER = 14;
        public static final int SELECTEDTEXTTRANSLATETHRESHOLD_FIELD_NUMBER = 12;
        public static final int SHOWBOUNDARY_FIELD_NUMBER = 1;
        public static final int SHOWHERORECT_FIELD_NUMBER = 9;
        public static final int SHOWMULTIMODALINFERENCE_FIELD_NUMBER = 10;
        public static final int SHOWOBJECTDETECTION_FIELD_NUMBER = 3;
        public static final int SHOWTABLEDETECTION_FIELD_NUMBER = 18;
        public static final int SHOWTEXTEXTRACTION_FIELD_NUMBER = 4;
        public static final int SUPPORTFASTSELECTION_FIELD_NUMBER = 8;
        public static final int USEOBJECTCAPTURE_FIELD_NUMBER = 2;
        private int contextualActionTranslateMinChar_;
        private float contextualActionTranslateThreshold_;
        private boolean ctsCapsuleCallCts_;
        private int enableAutomationReady_;
        private int enableInstagramCapsule_;
        private boolean enablePastDataInclude_;
        private boolean freeSelectionByDrag_;
        private float moveThreshold_;
        private int selectedTextTranslateMinChar_;
        private float selectedTextTranslateThreshold_;
        private boolean showBoundary_;
        private boolean showHeroRect_;
        private boolean showMultimodalInference_;
        private boolean showObjectDetection_;
        private boolean showTableDetection_;
        private boolean showTextExtraction_;
        private int supportFastSelection_;
        private boolean useObjectCapture_;

        public static final class Builder extends AbstractC1904m6 implements InterfaceC1882k8 {
            public /* synthetic */ Builder(int i11) {
                this();
            }

            /* JADX INFO: renamed from: C */
            public final void m6816C(int i11) {
                m4307A();
                AiSelectConfiguration.m6777J((AiSelectConfiguration) this.instance, i11);
            }

            /* JADX INFO: renamed from: E */
            public final void m6817E(float f11) {
                m4307A();
                AiSelectConfiguration.m6778K((AiSelectConfiguration) this.instance, f11);
            }

            /* JADX INFO: renamed from: F */
            public final void m6818F(boolean z9) {
                m4307A();
                AiSelectConfiguration.m6779L((AiSelectConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: G */
            public final void m6819G(RuneDefined runeDefined) {
                m4307A();
                AiSelectConfiguration.m6780M((AiSelectConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: H */
            public final void m6820H(RuneDefined runeDefined) {
                m4307A();
                AiSelectConfiguration.m6781N((AiSelectConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: I */
            public final void m6821I(boolean z9) {
                m4307A();
                AiSelectConfiguration.m6782O((AiSelectConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: J */
            public final void m6822J(boolean z9) {
                m4307A();
                AiSelectConfiguration.m6783P((AiSelectConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: K */
            public final void m6823K(float f11) {
                m4307A();
                AiSelectConfiguration.m6784Q((AiSelectConfiguration) this.instance, f11);
            }

            /* JADX INFO: renamed from: L */
            public final void m6824L(int i11) {
                m4307A();
                AiSelectConfiguration.m6785R((AiSelectConfiguration) this.instance, i11);
            }

            /* JADX INFO: renamed from: M */
            public final void m6825M(float f11) {
                m4307A();
                AiSelectConfiguration.m6786S((AiSelectConfiguration) this.instance, f11);
            }

            /* JADX INFO: renamed from: N */
            public final void m6826N(boolean z9) {
                m4307A();
                AiSelectConfiguration.m6787T((AiSelectConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: O */
            public final void m6827O(boolean z9) {
                m4307A();
                AiSelectConfiguration.m6788U((AiSelectConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: P */
            public final void m6828P(boolean z9) {
                m4307A();
                AiSelectConfiguration.m6789V((AiSelectConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: Q */
            public final void m6829Q(boolean z9) {
                m4307A();
                AiSelectConfiguration.m6790W((AiSelectConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: R */
            public final void m6830R(boolean z9) {
                m4307A();
                AiSelectConfiguration.m6791X((AiSelectConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: S */
            public final void m6831S(boolean z9) {
                m4307A();
                AiSelectConfiguration.m6792Y((AiSelectConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: T */
            public final void m6832T(RuneDefined runeDefined) {
                m4307A();
                AiSelectConfiguration.m6793Z((AiSelectConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: U */
            public final void m6833U(boolean z9) {
                m4307A();
                AiSelectConfiguration.m6794a0((AiSelectConfiguration) this.instance, z9);
            }

            private Builder() {
                super(AiSelectConfiguration.DEFAULT_INSTANCE);
            }
        }

        static {
            AiSelectConfiguration aiSelectConfiguration = new AiSelectConfiguration();
            DEFAULT_INSTANCE = aiSelectConfiguration;
            AbstractC1940p6.m4460H(AiSelectConfiguration.class, aiSelectConfiguration);
        }

        private AiSelectConfiguration() {
        }

        /* JADX INFO: renamed from: J */
        public static void m6777J(AiSelectConfiguration aiSelectConfiguration, int i11) {
            aiSelectConfiguration.contextualActionTranslateMinChar_ = i11;
        }

        /* JADX INFO: renamed from: K */
        public static void m6778K(AiSelectConfiguration aiSelectConfiguration, float f11) {
            aiSelectConfiguration.contextualActionTranslateThreshold_ = f11;
        }

        /* JADX INFO: renamed from: L */
        public static void m6779L(AiSelectConfiguration aiSelectConfiguration, boolean z9) {
            aiSelectConfiguration.ctsCapsuleCallCts_ = z9;
        }

        /* JADX INFO: renamed from: M */
        public static void m6780M(AiSelectConfiguration aiSelectConfiguration, RuneDefined runeDefined) {
            aiSelectConfiguration.getClass();
            aiSelectConfiguration.enableAutomationReady_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: N */
        public static void m6781N(AiSelectConfiguration aiSelectConfiguration, RuneDefined runeDefined) {
            aiSelectConfiguration.getClass();
            aiSelectConfiguration.enableInstagramCapsule_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: O */
        public static void m6782O(AiSelectConfiguration aiSelectConfiguration, boolean z9) {
            aiSelectConfiguration.enablePastDataInclude_ = z9;
        }

        /* JADX INFO: renamed from: P */
        public static void m6783P(AiSelectConfiguration aiSelectConfiguration, boolean z9) {
            aiSelectConfiguration.freeSelectionByDrag_ = z9;
        }

        /* JADX INFO: renamed from: Q */
        public static void m6784Q(AiSelectConfiguration aiSelectConfiguration, float f11) {
            aiSelectConfiguration.moveThreshold_ = f11;
        }

        /* JADX INFO: renamed from: R */
        public static void m6785R(AiSelectConfiguration aiSelectConfiguration, int i11) {
            aiSelectConfiguration.selectedTextTranslateMinChar_ = i11;
        }

        /* JADX INFO: renamed from: S */
        public static void m6786S(AiSelectConfiguration aiSelectConfiguration, float f11) {
            aiSelectConfiguration.selectedTextTranslateThreshold_ = f11;
        }

        /* JADX INFO: renamed from: T */
        public static void m6787T(AiSelectConfiguration aiSelectConfiguration, boolean z9) {
            aiSelectConfiguration.showBoundary_ = z9;
        }

        /* JADX INFO: renamed from: U */
        public static void m6788U(AiSelectConfiguration aiSelectConfiguration, boolean z9) {
            aiSelectConfiguration.showHeroRect_ = z9;
        }

        /* JADX INFO: renamed from: V */
        public static void m6789V(AiSelectConfiguration aiSelectConfiguration, boolean z9) {
            aiSelectConfiguration.showMultimodalInference_ = z9;
        }

        /* JADX INFO: renamed from: W */
        public static void m6790W(AiSelectConfiguration aiSelectConfiguration, boolean z9) {
            aiSelectConfiguration.showObjectDetection_ = z9;
        }

        /* JADX INFO: renamed from: X */
        public static void m6791X(AiSelectConfiguration aiSelectConfiguration, boolean z9) {
            aiSelectConfiguration.showTableDetection_ = z9;
        }

        /* JADX INFO: renamed from: Y */
        public static void m6792Y(AiSelectConfiguration aiSelectConfiguration, boolean z9) {
            aiSelectConfiguration.showTextExtraction_ = z9;
        }

        /* JADX INFO: renamed from: Z */
        public static void m6793Z(AiSelectConfiguration aiSelectConfiguration, RuneDefined runeDefined) {
            aiSelectConfiguration.getClass();
            aiSelectConfiguration.supportFastSelection_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: a0 */
        public static void m6794a0(AiSelectConfiguration aiSelectConfiguration, boolean z9) {
            aiSelectConfiguration.useObjectCapture_ = z9;
        }

        /* JADX INFO: renamed from: f0 */
        public static AiSelectConfiguration m6796f0() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: v0 */
        public static Builder m6797v0() {
            return (Builder) ((AbstractC1904m6) DEFAULT_INSTANCE.mo4467y(EnumC1928o6.NEW_BUILDER));
        }

        /* JADX INFO: renamed from: c0 */
        public final int m6798c0() {
            return this.contextualActionTranslateMinChar_;
        }

        /* JADX INFO: renamed from: d0 */
        public final float m6799d0() {
            return this.contextualActionTranslateThreshold_;
        }

        /* JADX INFO: renamed from: e0 */
        public final boolean m6800e0() {
            return this.ctsCapsuleCallCts_;
        }

        /* JADX INFO: renamed from: g0 */
        public final RuneDefined m6801g0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.enableAutomationReady_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: h0 */
        public final RuneDefined m6802h0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.enableInstagramCapsule_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: i0 */
        public final boolean m6803i0() {
            return this.enablePastDataInclude_;
        }

        /* JADX INFO: renamed from: j0 */
        public final boolean m6804j0() {
            return this.freeSelectionByDrag_;
        }

        /* JADX INFO: renamed from: k0 */
        public final float m6805k0() {
            return this.moveThreshold_;
        }

        /* JADX INFO: renamed from: l0 */
        public final int m6806l0() {
            return this.selectedTextTranslateMinChar_;
        }

        /* JADX INFO: renamed from: m0 */
        public final float m6807m0() {
            return this.selectedTextTranslateThreshold_;
        }

        /* JADX INFO: renamed from: n0 */
        public final boolean m6808n0() {
            return this.showBoundary_;
        }

        /* JADX INFO: renamed from: o0 */
        public final boolean m6809o0() {
            return this.showHeroRect_;
        }

        /* JADX INFO: renamed from: p0 */
        public final boolean m6810p0() {
            return this.showMultimodalInference_;
        }

        /* JADX INFO: renamed from: q0 */
        public final boolean m6811q0() {
            return this.showObjectDetection_;
        }

        /* JADX INFO: renamed from: r0 */
        public final boolean m6812r0() {
            return this.showTableDetection_;
        }

        /* JADX INFO: renamed from: s0 */
        public final boolean m6813s0() {
            return this.showTextExtraction_;
        }

        /* JADX INFO: renamed from: t0 */
        public final RuneDefined m6814t0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.supportFastSelection_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: u0 */
        public final boolean m6815u0() {
            return this.useObjectCapture_;
        }

        @Override // com.google.protobuf.AbstractC1940p6
        /* JADX INFO: renamed from: y */
        public final Object mo4467y(EnumC1928o6 enumC1928o6) {
            InterfaceC2026w8 c1916n6;
            switch (C23591.f13518xa1df5c61[enumC1928o6.ordinal()]) {
                case 1:
                    return new AiSelectConfiguration();
                case 2:
                    return new Builder(0);
                case 3:
                    return new C1775b9(DEFAULT_INSTANCE, "\u0000\u0012\u0000\u0000\u0001\u0012\u0012\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007\u0004\u0007\u0005\u0007\u0006\u0001\u0007\u0007\b\f\t\u0007\n\u0007\u000b\u0001\f\u0001\r\u0004\u000e\u0004\u000f\f\u0010\u0007\u0011\f\u0012\u0007", new Object[]{"showBoundary_", "useObjectCapture_", "showObjectDetection_", "showTextExtraction_", "freeSelectionByDrag_", "moveThreshold_", "ctsCapsuleCallCts_", "supportFastSelection_", "showHeroRect_", "showMultimodalInference_", "contextualActionTranslateThreshold_", "selectedTextTranslateThreshold_", "contextualActionTranslateMinChar_", "selectedTextTranslateMinChar_", "enableAutomationReady_", "enablePastDataInclude_", "enableInstagramCapsule_", "showTableDetection_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    InterfaceC2026w8 interfaceC2026w8 = PARSER;
                    if (interfaceC2026w8 != null) {
                        return interfaceC2026w8;
                    }
                    synchronized (AiSelectConfiguration.class) {
                        try {
                            c1916n6 = PARSER;
                            if (c1916n6 == null) {
                                c1916n6 = new C1916n6(DEFAULT_INSTANCE);
                                PARSER = c1916n6;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return c1916n6;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    public static final class AiSelectVIConfiguration extends AbstractC1940p6 implements InterfaceC1882k8 {
        private static final AiSelectVIConfiguration DEFAULT_INSTANCE;
        public static final int DISABLEGUIDEICON_FIELD_NUMBER = 1;
        public static final int OUTLINEANIMATIONDURATION_FIELD_NUMBER = 2;
        private static volatile InterfaceC2026w8 PARSER = null;
        public static final int PROCESSINGANIMATIONDURATION_FIELD_NUMBER = 3;
        private boolean disableGuideIcon_;
        private long outlineAnimationDuration_;
        private long processingAnimationDuration_;

        public static final class Builder extends AbstractC1904m6 implements InterfaceC1882k8 {
            public /* synthetic */ Builder(int i11) {
                this();
            }

            /* JADX INFO: renamed from: C */
            public final void m6843C(boolean z9) {
                m4307A();
                AiSelectVIConfiguration.m6834J((AiSelectVIConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: E */
            public final void m6844E(long j11) {
                m4307A();
                AiSelectVIConfiguration.m6835K((AiSelectVIConfiguration) this.instance, j11);
            }

            /* JADX INFO: renamed from: F */
            public final void m6845F(long j11) {
                m4307A();
                AiSelectVIConfiguration.m6836L((AiSelectVIConfiguration) this.instance, j11);
            }

            private Builder() {
                super(AiSelectVIConfiguration.DEFAULT_INSTANCE);
            }
        }

        static {
            AiSelectVIConfiguration aiSelectVIConfiguration = new AiSelectVIConfiguration();
            DEFAULT_INSTANCE = aiSelectVIConfiguration;
            AbstractC1940p6.m4460H(AiSelectVIConfiguration.class, aiSelectVIConfiguration);
        }

        private AiSelectVIConfiguration() {
        }

        /* JADX INFO: renamed from: J */
        public static void m6834J(AiSelectVIConfiguration aiSelectVIConfiguration, boolean z9) {
            aiSelectVIConfiguration.disableGuideIcon_ = z9;
        }

        /* JADX INFO: renamed from: K */
        public static void m6835K(AiSelectVIConfiguration aiSelectVIConfiguration, long j11) {
            aiSelectVIConfiguration.outlineAnimationDuration_ = j11;
        }

        /* JADX INFO: renamed from: L */
        public static void m6836L(AiSelectVIConfiguration aiSelectVIConfiguration, long j11) {
            aiSelectVIConfiguration.processingAnimationDuration_ = j11;
        }

        /* JADX INFO: renamed from: N */
        public static AiSelectVIConfiguration m6838N() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: R */
        public static Builder m6839R() {
            return (Builder) ((AbstractC1904m6) DEFAULT_INSTANCE.mo4467y(EnumC1928o6.NEW_BUILDER));
        }

        /* JADX INFO: renamed from: O */
        public final boolean m6840O() {
            return this.disableGuideIcon_;
        }

        /* JADX INFO: renamed from: P */
        public final long m6841P() {
            return this.outlineAnimationDuration_;
        }

        /* JADX INFO: renamed from: Q */
        public final long m6842Q() {
            return this.processingAnimationDuration_;
        }

        @Override // com.google.protobuf.AbstractC1940p6
        /* JADX INFO: renamed from: y */
        public final Object mo4467y(EnumC1928o6 enumC1928o6) {
            InterfaceC2026w8 c1916n6;
            switch (C23591.f13518xa1df5c61[enumC1928o6.ordinal()]) {
                case 1:
                    return new AiSelectVIConfiguration();
                case 2:
                    return new Builder(0);
                case 3:
                    return new C1775b9(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0007\u0002\u0002\u0003\u0002", new Object[]{"disableGuideIcon_", "outlineAnimationDuration_", "processingAnimationDuration_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    InterfaceC2026w8 interfaceC2026w8 = PARSER;
                    if (interfaceC2026w8 != null) {
                        return interfaceC2026w8;
                    }
                    synchronized (AiSelectVIConfiguration.class) {
                        try {
                            c1916n6 = PARSER;
                            if (c1916n6 == null) {
                                c1916n6 = new C1916n6(DEFAULT_INSTANCE);
                                PARSER = c1916n6;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return c1916n6;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    public static final class Builder extends AbstractC1904m6 implements InterfaceC1882k8 {
        public /* synthetic */ Builder(int i11) {
            this();
        }

        /* JADX INFO: renamed from: C */
        public final void m6846C(AiSelectConfiguration aiSelectConfiguration) {
            m4307A();
            Configuration.m6767J((Configuration) this.instance, aiSelectConfiguration);
        }

        /* JADX INFO: renamed from: E */
        public final void m6847E(AiSelectVIConfiguration aiSelectVIConfiguration) {
            m4307A();
            Configuration.m6768K((Configuration) this.instance, aiSelectVIConfiguration);
        }

        /* JADX INFO: renamed from: F */
        public final void m6848F() {
            m4307A();
            Configuration.m6769L((Configuration) this.instance);
        }

        /* JADX INFO: renamed from: G */
        public final void m6849G(ScreenAiEngineConfiguration screenAiEngineConfiguration) {
            m4307A();
            Configuration.m6770M((Configuration) this.instance, screenAiEngineConfiguration);
        }

        private Builder() {
            super(Configuration.DEFAULT_INSTANCE);
        }
    }

    public enum MultimodalInferenceSolution implements InterfaceC1988t6 {
        NONE(0),
        SPAC_QWEN3_6_35B(13),
        SPAC_GEMMA_4_31B(15),
        UNRECOGNIZED(-1);

        public static final int NONE_VALUE = 0;
        public static final int SPAC_GEMMA_4_31B_VALUE = 15;
        public static final int SPAC_QWEN3_6_35B_VALUE = 13;
        private static final InterfaceC2000u6 internalValueMap = new InterfaceC2000u6() { // from class: com.samsung.android.app.smartcapture.datastore.Configuration.MultimodalInferenceSolution.1
        };
        private final int value;

        MultimodalInferenceSolution(int i11) {
            this.value = i11;
        }

        @Override // com.google.protobuf.InterfaceC1988t6
        /* JADX INFO: renamed from: a */
        public final int mo3888a() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    public enum ObjectExtractionSolution implements InterfaceC1988t6 {
        VEX(0),
        YOLO(1),
        UNSPECIFIED(9),
        UNRECOGNIZED(-1);

        public static final int UNSPECIFIED_VALUE = 9;
        public static final int VEX_VALUE = 0;
        public static final int YOLO_VALUE = 1;
        private static final InterfaceC2000u6 internalValueMap = new InterfaceC2000u6() { // from class: com.samsung.android.app.smartcapture.datastore.Configuration.ObjectExtractionSolution.1
        };
        private final int value;

        ObjectExtractionSolution(int i11) {
            this.value = i11;
        }

        @Override // com.google.protobuf.InterfaceC1988t6
        /* JADX INFO: renamed from: a */
        public final int mo3888a() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    public enum OcrSolution implements InterfaceC1988t6 {
        OCR_MLKIT(0),
        OCR_DEEPSKY(1),
        UNRECOGNIZED(-1);

        public static final int OCR_DEEPSKY_VALUE = 1;
        public static final int OCR_MLKIT_VALUE = 0;
        private static final InterfaceC2000u6 internalValueMap = new InterfaceC2000u6() { // from class: com.samsung.android.app.smartcapture.datastore.Configuration.OcrSolution.1
        };
        private final int value;

        OcrSolution(int i11) {
            this.value = i11;
        }

        @Override // com.google.protobuf.InterfaceC1988t6
        /* JADX INFO: renamed from: a */
        public final int mo3888a() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    public enum RuneDefined implements InterfaceC1988t6 {
        DEFAULT(0),
        FORCE_DISABLE(1),
        FORCE_ENABLE(2),
        UNRECOGNIZED(-1);

        public static final int DEFAULT_VALUE = 0;
        public static final int FORCE_DISABLE_VALUE = 1;
        public static final int FORCE_ENABLE_VALUE = 2;
        private static final InterfaceC2000u6 internalValueMap = new InterfaceC2000u6() { // from class: com.samsung.android.app.smartcapture.datastore.Configuration.RuneDefined.1
        };
        private final int value;

        RuneDefined(int i11) {
            this.value = i11;
        }

        /* JADX INFO: renamed from: b */
        public static RuneDefined m6850b(int i11) {
            if (i11 == 0) {
                return DEFAULT;
            }
            if (i11 == 1) {
                return FORCE_DISABLE;
            }
            if (i11 != 2) {
                return null;
            }
            return FORCE_ENABLE;
        }

        @Override // com.google.protobuf.InterfaceC1988t6
        /* JADX INFO: renamed from: a */
        public final int mo3888a() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    public static final class ScreenAiEngineConfiguration extends AbstractC1940p6 implements InterfaceC1882k8 {
        public static final int BOUNDARYDETECTIONFILTER_FIELD_NUMBER = 12;
        private static final ScreenAiEngineConfiguration DEFAULT_INSTANCE;
        public static final int ENABLEAUTOHIGHLIGHT_FIELD_NUMBER = 31;
        public static final int ENABLEBARCODEDETECTION_FIELD_NUMBER = 1;
        public static final int ENABLEBOUNDARYDETECTION_FIELD_NUMBER = 11;
        public static final int ENABLEIMAGECLIPPINGATSELECTEDREGION_FIELD_NUMBER = 52;
        public static final int ENABLEIMAGECLIPPING_FIELD_NUMBER = 51;
        public static final int ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER = 42;
        public static final int ENABLEMULTIMODALINFERENCE_FIELD_NUMBER = 21;
        public static final int ENABLENODELAYSCREENSHOTWORK_FIELD_NUMBER = 26;
        public static final int ENABLEOBJECTDETECTION_FIELD_NUMBER = 61;
        public static final int ENABLEOCRINCLUDEPROMPT_FIELD_NUMBER = 25;
        public static final int ENABLEOPENGRAPH_FIELD_NUMBER = 23;
        public static final int ENABLEPOSTCLASSIFICATION_FIELD_NUMBER = 27;
        public static final int ENABLEPRECLASSIFICATION_FIELD_NUMBER = 24;
        public static final int ENABLESEMANTICHIGHLIGHT_FIELD_NUMBER = 32;
        public static final int ENABLETABLEDETECTION_FIELD_NUMBER = 66;
        public static final int ENABLETABLEDEWARP_FIELD_NUMBER = 69;
        public static final int ENABLETELEMETRYDATA_FIELD_NUMBER = 99;
        public static final int ENABLETEXTEXTRACTION_FIELD_NUMBER = 41;
        public static final int ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER = 63;
        public static final int ENABLEWINESEARCHCAPSULE_FIELD_NUMBER = 62;
        public static final int FORCEAFTERONEUI95_FIELD_NUMBER = 104;
        public static final int FORCEAIVERSIONOVER20271_FIELD_NUMBER = 103;
        public static final int MULTIMODALINFERENCEPROMPT_FIELD_NUMBER = 28;
        public static final int MULTIMODALINFERENCESOLUTION_FIELD_NUMBER = 22;
        public static final int OBJECTEXTRACTIONSOLUTION_FIELD_NUMBER = 64;
        public static final int OVERRIDEOCRSOLUTION_FIELD_NUMBER = 98;
        private static volatile InterfaceC2026w8 PARSER = null;
        public static final int SMALLVISIONLANGUAGEMODEL_FIELD_NUMBER = 33;
        public static final int TABLESOLUTION_FIELD_NUMBER = 72;
        private boolean boundaryDetectionFilter_;
        private int enableAutoHighlight_;
        private int enableBarcodeDetection_;
        private int enableBoundaryDetection_;
        private int enableImageClippingAtSelectedRegion_;
        private int enableImageClipping_;
        private int enableLazyTextExtraction_;
        private int enableMultimodalInference_;
        private boolean enableNoDelayScreenshotWork_;
        private int enableObjectDetection_;
        private boolean enableOcrIncludePrompt_;
        private int enableOpenGraph_;
        private boolean enablePostClassification_;
        private boolean enablePreClassification_;
        private int enableSemanticHighlight_;
        private int enableTableDetection_;
        private boolean enableTableDewarp_;
        private boolean enableTelemetryData_;
        private int enableTextExtraction_;
        private int enableWineSearchCapsuleDisplayVivinoInstallPopup_;
        private int enableWineSearchCapsule_;
        private int forceAfterOneUi95_;
        private int forceAiVersionOver20271_;
        private String multimodalInferencePrompt_ = "";
        private int multimodalInferenceSolution_;
        private int objectExtractionSolution_;
        private int overrideOcrSolution_;
        private int smallVisionLanguageModel_;
        private int tableSolution_;

        public static final class Builder extends AbstractC1904m6 implements InterfaceC1882k8 {
            public /* synthetic */ Builder(int i11) {
                this();
            }

            /* JADX INFO: renamed from: C */
            public final void m6909C(boolean z9) {
                m4307A();
                ScreenAiEngineConfiguration.m6851J((ScreenAiEngineConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: E */
            public final void m6910E(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6852K((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: F */
            public final void m6911F(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6853L((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: G */
            public final void m6912G(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6854M((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: H */
            public final void m6913H(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6855N((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: I */
            public final void m6914I(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6856O((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: J */
            public final void m6915J(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6858P((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: K */
            public final void m6916K(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6859Q((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: L */
            public final void m6917L(boolean z9) {
                m4307A();
                ScreenAiEngineConfiguration.m6860R((ScreenAiEngineConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: M */
            public final void m6918M(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6861S((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: N */
            public final void m6919N(boolean z9) {
                m4307A();
                ScreenAiEngineConfiguration.m6862T((ScreenAiEngineConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: O */
            public final void m6920O(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6863U((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: P */
            public final void m6921P(boolean z9) {
                m4307A();
                ScreenAiEngineConfiguration.m6864V((ScreenAiEngineConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: Q */
            public final void m6922Q(boolean z9) {
                m4307A();
                ScreenAiEngineConfiguration.m6865W((ScreenAiEngineConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: R */
            public final void m6923R(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6866X((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: S */
            public final void m6924S(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6867Y((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: T */
            public final void m6925T(boolean z9) {
                m4307A();
                ScreenAiEngineConfiguration.m6868Z((ScreenAiEngineConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: U */
            public final void m6926U(boolean z9) {
                m4307A();
                ScreenAiEngineConfiguration.m6869a0((ScreenAiEngineConfiguration) this.instance, z9);
            }

            /* JADX INFO: renamed from: V */
            public final void m6927V(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6870b0((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: W */
            public final void m6928W(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6871c0((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: X */
            public final void m6929X(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6872d0((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: Y */
            public final void m6930Y(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6873e0((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: Z */
            public final void m6931Z(RuneDefined runeDefined) {
                m4307A();
                ScreenAiEngineConfiguration.m6874f0((ScreenAiEngineConfiguration) this.instance, runeDefined);
            }

            /* JADX INFO: renamed from: a0 */
            public final void m6932a0() {
                m4307A();
                ScreenAiEngineConfiguration.m6875g0((ScreenAiEngineConfiguration) this.instance);
            }

            /* JADX INFO: renamed from: b0 */
            public final void m6933b0(MultimodalInferenceSolution multimodalInferenceSolution) {
                m4307A();
                ScreenAiEngineConfiguration.m6876h0((ScreenAiEngineConfiguration) this.instance, multimodalInferenceSolution);
            }

            /* JADX INFO: renamed from: c0 */
            public final void m6934c0(ObjectExtractionSolution objectExtractionSolution) {
                m4307A();
                ScreenAiEngineConfiguration.m6877i0((ScreenAiEngineConfiguration) this.instance, objectExtractionSolution);
            }

            /* JADX INFO: renamed from: d0 */
            public final void m6935d0(OcrSolution ocrSolution) {
                m4307A();
                ScreenAiEngineConfiguration.m6878j0((ScreenAiEngineConfiguration) this.instance, ocrSolution);
            }

            /* JADX INFO: renamed from: e0 */
            public final void m6936e0(SmallVisionLanguageModel smallVisionLanguageModel) {
                m4307A();
                ScreenAiEngineConfiguration.m6879k0((ScreenAiEngineConfiguration) this.instance, smallVisionLanguageModel);
            }

            /* JADX INFO: renamed from: f0 */
            public final void m6937f0(TableSolution tableSolution) {
                m4307A();
                ScreenAiEngineConfiguration.m6880l0((ScreenAiEngineConfiguration) this.instance, tableSolution);
            }

            private Builder() {
                super(ScreenAiEngineConfiguration.DEFAULT_INSTANCE);
            }
        }

        static {
            ScreenAiEngineConfiguration screenAiEngineConfiguration = new ScreenAiEngineConfiguration();
            DEFAULT_INSTANCE = screenAiEngineConfiguration;
            AbstractC1940p6.m4460H(ScreenAiEngineConfiguration.class, screenAiEngineConfiguration);
        }

        private ScreenAiEngineConfiguration() {
        }

        /* JADX INFO: renamed from: J */
        public static void m6851J(ScreenAiEngineConfiguration screenAiEngineConfiguration, boolean z9) {
            screenAiEngineConfiguration.boundaryDetectionFilter_ = z9;
        }

        /* JADX INFO: renamed from: K */
        public static void m6852K(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.enableAutoHighlight_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: L */
        public static void m6853L(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.enableBarcodeDetection_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: M */
        public static void m6854M(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.enableBoundaryDetection_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: N */
        public static void m6855N(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.enableImageClipping_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: O */
        public static void m6856O(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.enableImageClippingAtSelectedRegion_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: O0 */
        public static Builder m6857O0() {
            return (Builder) ((AbstractC1904m6) DEFAULT_INSTANCE.mo4467y(EnumC1928o6.NEW_BUILDER));
        }

        /* JADX INFO: renamed from: P */
        public static void m6858P(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.enableLazyTextExtraction_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: Q */
        public static void m6859Q(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.enableMultimodalInference_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: R */
        public static void m6860R(ScreenAiEngineConfiguration screenAiEngineConfiguration, boolean z9) {
            screenAiEngineConfiguration.enableNoDelayScreenshotWork_ = z9;
        }

        /* JADX INFO: renamed from: S */
        public static void m6861S(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.enableObjectDetection_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: T */
        public static void m6862T(ScreenAiEngineConfiguration screenAiEngineConfiguration, boolean z9) {
            screenAiEngineConfiguration.enableOcrIncludePrompt_ = z9;
        }

        /* JADX INFO: renamed from: U */
        public static void m6863U(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.enableOpenGraph_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: V */
        public static void m6864V(ScreenAiEngineConfiguration screenAiEngineConfiguration, boolean z9) {
            screenAiEngineConfiguration.enablePostClassification_ = z9;
        }

        /* JADX INFO: renamed from: W */
        public static void m6865W(ScreenAiEngineConfiguration screenAiEngineConfiguration, boolean z9) {
            screenAiEngineConfiguration.enablePreClassification_ = z9;
        }

        /* JADX INFO: renamed from: X */
        public static void m6866X(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.enableSemanticHighlight_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: Y */
        public static void m6867Y(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.enableTableDetection_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: Z */
        public static void m6868Z(ScreenAiEngineConfiguration screenAiEngineConfiguration, boolean z9) {
            screenAiEngineConfiguration.enableTableDewarp_ = z9;
        }

        /* JADX INFO: renamed from: a0 */
        public static void m6869a0(ScreenAiEngineConfiguration screenAiEngineConfiguration, boolean z9) {
            screenAiEngineConfiguration.enableTelemetryData_ = z9;
        }

        /* JADX INFO: renamed from: b0 */
        public static void m6870b0(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.enableTextExtraction_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: c0 */
        public static void m6871c0(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.enableWineSearchCapsule_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: d0 */
        public static void m6872d0(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.enableWineSearchCapsuleDisplayVivinoInstallPopup_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: e0 */
        public static void m6873e0(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.forceAfterOneUi95_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: f0 */
        public static void m6874f0(ScreenAiEngineConfiguration screenAiEngineConfiguration, RuneDefined runeDefined) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.forceAiVersionOver20271_ = runeDefined.mo3888a();
        }

        /* JADX INFO: renamed from: g0 */
        public static void m6875g0(ScreenAiEngineConfiguration screenAiEngineConfiguration) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.multimodalInferencePrompt_ = "";
        }

        /* JADX INFO: renamed from: h0 */
        public static void m6876h0(ScreenAiEngineConfiguration screenAiEngineConfiguration, MultimodalInferenceSolution multimodalInferenceSolution) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.multimodalInferenceSolution_ = multimodalInferenceSolution.mo3888a();
        }

        /* JADX INFO: renamed from: i0 */
        public static void m6877i0(ScreenAiEngineConfiguration screenAiEngineConfiguration, ObjectExtractionSolution objectExtractionSolution) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.objectExtractionSolution_ = objectExtractionSolution.mo3888a();
        }

        /* JADX INFO: renamed from: j0 */
        public static void m6878j0(ScreenAiEngineConfiguration screenAiEngineConfiguration, OcrSolution ocrSolution) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.overrideOcrSolution_ = ocrSolution.mo3888a();
        }

        /* JADX INFO: renamed from: k0 */
        public static void m6879k0(ScreenAiEngineConfiguration screenAiEngineConfiguration, SmallVisionLanguageModel smallVisionLanguageModel) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.smallVisionLanguageModel_ = smallVisionLanguageModel.mo3888a();
        }

        /* JADX INFO: renamed from: l0 */
        public static void m6880l0(ScreenAiEngineConfiguration screenAiEngineConfiguration, TableSolution tableSolution) {
            screenAiEngineConfiguration.getClass();
            screenAiEngineConfiguration.tableSolution_ = tableSolution.mo3888a();
        }

        /* JADX INFO: renamed from: o0 */
        public static ScreenAiEngineConfiguration m6882o0() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: A0 */
        public final boolean m6883A0() {
            return this.enablePostClassification_;
        }

        /* JADX INFO: renamed from: B0 */
        public final boolean m6884B0() {
            return this.enablePreClassification_;
        }

        /* JADX INFO: renamed from: C0 */
        public final RuneDefined m6885C0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.enableSemanticHighlight_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: D0 */
        public final RuneDefined m6886D0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.enableTableDetection_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: E0 */
        public final boolean m6887E0() {
            return this.enableTableDewarp_;
        }

        /* JADX INFO: renamed from: F0 */
        public final boolean m6888F0() {
            return this.enableTelemetryData_;
        }

        /* JADX INFO: renamed from: G0 */
        public final RuneDefined m6889G0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.enableTextExtraction_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: H0 */
        public final RuneDefined m6890H0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.forceAfterOneUi95_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: I0 */
        public final RuneDefined m6891I0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.forceAiVersionOver20271_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: J0 */
        public final MultimodalInferenceSolution m6892J0() {
            MultimodalInferenceSolution multimodalInferenceSolution;
            int i11 = this.multimodalInferenceSolution_;
            if (i11 == 0) {
                multimodalInferenceSolution = MultimodalInferenceSolution.NONE;
            } else if (i11 == 13) {
                multimodalInferenceSolution = MultimodalInferenceSolution.SPAC_QWEN3_6_35B;
            } else if (i11 != 15) {
                MultimodalInferenceSolution multimodalInferenceSolution2 = MultimodalInferenceSolution.NONE;
                multimodalInferenceSolution = null;
            } else {
                multimodalInferenceSolution = MultimodalInferenceSolution.SPAC_GEMMA_4_31B;
            }
            return multimodalInferenceSolution == null ? MultimodalInferenceSolution.UNRECOGNIZED : multimodalInferenceSolution;
        }

        /* JADX INFO: renamed from: K0 */
        public final ObjectExtractionSolution m6893K0() {
            ObjectExtractionSolution objectExtractionSolution;
            int i11 = this.objectExtractionSolution_;
            if (i11 == 0) {
                objectExtractionSolution = ObjectExtractionSolution.VEX;
            } else if (i11 == 1) {
                objectExtractionSolution = ObjectExtractionSolution.YOLO;
            } else if (i11 != 9) {
                ObjectExtractionSolution objectExtractionSolution2 = ObjectExtractionSolution.VEX;
                objectExtractionSolution = null;
            } else {
                objectExtractionSolution = ObjectExtractionSolution.UNSPECIFIED;
            }
            return objectExtractionSolution == null ? ObjectExtractionSolution.UNRECOGNIZED : objectExtractionSolution;
        }

        /* JADX INFO: renamed from: L0 */
        public final OcrSolution m6894L0() {
            OcrSolution ocrSolution;
            int i11 = this.overrideOcrSolution_;
            if (i11 == 0) {
                ocrSolution = OcrSolution.OCR_MLKIT;
            } else if (i11 != 1) {
                OcrSolution ocrSolution2 = OcrSolution.OCR_MLKIT;
                ocrSolution = null;
            } else {
                ocrSolution = OcrSolution.OCR_DEEPSKY;
            }
            return ocrSolution == null ? OcrSolution.UNRECOGNIZED : ocrSolution;
        }

        /* JADX INFO: renamed from: M0 */
        public final SmallVisionLanguageModel m6895M0() {
            SmallVisionLanguageModel smallVisionLanguageModel;
            int i11 = this.smallVisionLanguageModel_;
            if (i11 == 0) {
                smallVisionLanguageModel = SmallVisionLanguageModel.TINY_CLIP;
            } else if (i11 == 1) {
                smallVisionLanguageModel = SmallVisionLanguageModel.CLIP;
            } else if (i11 != 2) {
                SmallVisionLanguageModel smallVisionLanguageModel2 = SmallVisionLanguageModel.TINY_CLIP;
                smallVisionLanguageModel = null;
            } else {
                smallVisionLanguageModel = SmallVisionLanguageModel.TINYVIT_MINILM;
            }
            return smallVisionLanguageModel == null ? SmallVisionLanguageModel.UNRECOGNIZED : smallVisionLanguageModel;
        }

        /* JADX INFO: renamed from: N0 */
        public final TableSolution m6896N0() {
            TableSolution tableSolution;
            int i11 = this.tableSolution_;
            if (i11 == 0) {
                tableSolution = TableSolution.TABLE_DEFAULT;
            } else if (i11 == 1) {
                tableSolution = TableSolution.TABLE_STRIDE;
            } else if (i11 != 2) {
                TableSolution tableSolution2 = TableSolution.TABLE_DEFAULT;
                tableSolution = null;
            } else {
                tableSolution = TableSolution.TABLE_BOUNDARY;
            }
            return tableSolution == null ? TableSolution.UNRECOGNIZED : tableSolution;
        }

        /* JADX INFO: renamed from: n0 */
        public final boolean m6897n0() {
            return this.boundaryDetectionFilter_;
        }

        /* JADX INFO: renamed from: p0 */
        public final RuneDefined m6898p0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.enableAutoHighlight_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: q0 */
        public final RuneDefined m6899q0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.enableBarcodeDetection_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: r0 */
        public final RuneDefined m6900r0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.enableBoundaryDetection_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: s0 */
        public final RuneDefined m6901s0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.enableImageClipping_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: t0 */
        public final RuneDefined m6902t0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.enableImageClippingAtSelectedRegion_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: u0 */
        public final RuneDefined m6903u0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.enableLazyTextExtraction_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: v0 */
        public final RuneDefined m6904v0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.enableMultimodalInference_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        /* JADX INFO: renamed from: w0 */
        public final boolean m6905w0() {
            return this.enableNoDelayScreenshotWork_;
        }

        /* JADX INFO: renamed from: x0 */
        public final RuneDefined m6906x0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.enableObjectDetection_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }

        @Override // com.google.protobuf.AbstractC1940p6
        /* JADX INFO: renamed from: y */
        public final Object mo4467y(EnumC1928o6 enumC1928o6) {
            InterfaceC2026w8 c1916n6;
            switch (C23591.f13518xa1df5c61[enumC1928o6.ordinal()]) {
                case 1:
                    return new ScreenAiEngineConfiguration();
                case 2:
                    return new Builder(0);
                case 3:
                    return new C1775b9(DEFAULT_INSTANCE, "\u0000\u001d\u0000\u0000\u0001h\u001d\u0000\u0000\u0000\u0001\f\u000b\f\f\u0007\u0015\f\u0016\f\u0017\f\u0018\u0007\u0019\u0007\u001a\u0007\u001b\u0007\u001cȈ\u001f\f \f!\f)\f*\f3\f4\f=\f>\f?\f@\fB\fE\u0007H\fb\fc\u0007g\fh\f", new Object[]{"enableBarcodeDetection_", "enableBoundaryDetection_", "boundaryDetectionFilter_", "enableMultimodalInference_", "multimodalInferenceSolution_", "enableOpenGraph_", "enablePreClassification_", "enableOcrIncludePrompt_", "enableNoDelayScreenshotWork_", "enablePostClassification_", "multimodalInferencePrompt_", "enableAutoHighlight_", "enableSemanticHighlight_", "smallVisionLanguageModel_", "enableTextExtraction_", "enableLazyTextExtraction_", "enableImageClipping_", "enableImageClippingAtSelectedRegion_", "enableObjectDetection_", "enableWineSearchCapsule_", "enableWineSearchCapsuleDisplayVivinoInstallPopup_", "objectExtractionSolution_", "enableTableDetection_", "enableTableDewarp_", "tableSolution_", "overrideOcrSolution_", "enableTelemetryData_", "forceAiVersionOver20271_", "forceAfterOneUi95_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    InterfaceC2026w8 interfaceC2026w8 = PARSER;
                    if (interfaceC2026w8 != null) {
                        return interfaceC2026w8;
                    }
                    synchronized (ScreenAiEngineConfiguration.class) {
                        try {
                            c1916n6 = PARSER;
                            if (c1916n6 == null) {
                                c1916n6 = new C1916n6(DEFAULT_INSTANCE);
                                PARSER = c1916n6;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return c1916n6;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: y0 */
        public final boolean m6907y0() {
            return this.enableOcrIncludePrompt_;
        }

        /* JADX INFO: renamed from: z0 */
        public final RuneDefined m6908z0() {
            RuneDefined runeDefinedM6850b = RuneDefined.m6850b(this.enableOpenGraph_);
            return runeDefinedM6850b == null ? RuneDefined.UNRECOGNIZED : runeDefinedM6850b;
        }
    }

    public enum SmallVisionLanguageModel implements InterfaceC1988t6 {
        TINY_CLIP(0),
        CLIP(1),
        TINYVIT_MINILM(2),
        UNRECOGNIZED(-1);

        public static final int CLIP_VALUE = 1;
        public static final int TINYVIT_MINILM_VALUE = 2;
        public static final int TINY_CLIP_VALUE = 0;
        private static final InterfaceC2000u6 internalValueMap = new InterfaceC2000u6() { // from class: com.samsung.android.app.smartcapture.datastore.Configuration.SmallVisionLanguageModel.1
        };
        private final int value;

        SmallVisionLanguageModel(int i11) {
            this.value = i11;
        }

        @Override // com.google.protobuf.InterfaceC1988t6
        /* JADX INFO: renamed from: a */
        public final int mo3888a() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    public enum TableSolution implements InterfaceC1988t6 {
        TABLE_DEFAULT(0),
        TABLE_STRIDE(1),
        TABLE_BOUNDARY(2),
        UNRECOGNIZED(-1);

        public static final int TABLE_BOUNDARY_VALUE = 2;
        public static final int TABLE_DEFAULT_VALUE = 0;
        public static final int TABLE_STRIDE_VALUE = 1;
        private static final InterfaceC2000u6 internalValueMap = new InterfaceC2000u6() { // from class: com.samsung.android.app.smartcapture.datastore.Configuration.TableSolution.1
        };
        private final int value;

        TableSolution(int i11) {
            this.value = i11;
        }

        @Override // com.google.protobuf.InterfaceC1988t6
        /* JADX INFO: renamed from: a */
        public final int mo3888a() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    static {
        Configuration configuration = new Configuration();
        DEFAULT_INSTANCE = configuration;
        AbstractC1940p6.m4460H(Configuration.class, configuration);
    }

    private Configuration() {
    }

    /* JADX INFO: renamed from: J */
    public static void m6767J(Configuration configuration, AiSelectConfiguration aiSelectConfiguration) {
        configuration.getClass();
        configuration.aiSelectConfiguration_ = aiSelectConfiguration;
    }

    /* JADX INFO: renamed from: K */
    public static void m6768K(Configuration configuration, AiSelectVIConfiguration aiSelectVIConfiguration) {
        configuration.getClass();
        configuration.aiSelectVIConfiguration_ = aiSelectVIConfiguration;
    }

    /* JADX INFO: renamed from: L */
    public static void m6769L(Configuration configuration) {
        configuration.isDeveloperModeEnabled_ = false;
    }

    /* JADX INFO: renamed from: M */
    public static void m6770M(Configuration configuration, ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        configuration.getClass();
        configuration.screenAiEngineConfiguration_ = screenAiEngineConfiguration;
    }

    /* JADX INFO: renamed from: R */
    public static Builder m6772R() {
        return (Builder) ((AbstractC1904m6) DEFAULT_INSTANCE.mo4467y(EnumC1928o6.NEW_BUILDER));
    }

    /* JADX INFO: renamed from: S */
    public static Configuration m6773S(FileInputStream fileInputStream) throws C1760a7 {
        AbstractC1940p6 abstractC1940p6M4459G = AbstractC1940p6.m4459G(DEFAULT_INSTANCE, new C1945q(fileInputStream), C1795d5.m3988a());
        if (AbstractC1940p6.m4458B(abstractC1940p6M4459G, true)) {
            return (Configuration) abstractC1940p6M4459G;
        }
        throw new C2015v9().m4713a();
    }

    /* JADX INFO: renamed from: O */
    public final AiSelectConfiguration m6774O() {
        AiSelectConfiguration aiSelectConfiguration = this.aiSelectConfiguration_;
        return aiSelectConfiguration == null ? AiSelectConfiguration.m6796f0() : aiSelectConfiguration;
    }

    /* JADX INFO: renamed from: P */
    public final AiSelectVIConfiguration m6775P() {
        AiSelectVIConfiguration aiSelectVIConfiguration = this.aiSelectVIConfiguration_;
        return aiSelectVIConfiguration == null ? AiSelectVIConfiguration.m6838N() : aiSelectVIConfiguration;
    }

    /* JADX INFO: renamed from: Q */
    public final ScreenAiEngineConfiguration m6776Q() {
        ScreenAiEngineConfiguration screenAiEngineConfiguration = this.screenAiEngineConfiguration_;
        return screenAiEngineConfiguration == null ? ScreenAiEngineConfiguration.m6882o0() : screenAiEngineConfiguration;
    }

    @Override // com.google.protobuf.AbstractC1940p6
    /* JADX INFO: renamed from: y */
    public final Object mo4467y(EnumC1928o6 enumC1928o6) {
        InterfaceC2026w8 c1916n6;
        switch (C23591.f13518xa1df5c61[enumC1928o6.ordinal()]) {
            case 1:
                return new Configuration();
            case 2:
                return new Builder(0);
            case 3:
                return new C1775b9(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0007\u0002\t\u0003\t\u0004\t", new Object[]{"isDeveloperModeEnabled_", "screenAiEngineConfiguration_", "aiSelectConfiguration_", "aiSelectVIConfiguration_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC2026w8 interfaceC2026w8 = PARSER;
                if (interfaceC2026w8 != null) {
                    return interfaceC2026w8;
                }
                synchronized (Configuration.class) {
                    try {
                        c1916n6 = PARSER;
                        if (c1916n6 == null) {
                            c1916n6 = new C1916n6(DEFAULT_INSTANCE);
                            PARSER = c1916n6;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return c1916n6;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
