package com.samsung.android.app.smartcapture.aiassist.contextual;

import androidx.fragment.app.C0436e0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsulePriority;", "", "Companion", "CONTEXTUAL_SAVE_SCREENSHOT", "CONTEXTUAL_TRANSLATION", "CONTEXTUAL_ADD_TO_WALLET", "CONTEXTUAL_ADD_EVENT", "CONTEXTUAL_REWIND", "CONTEXTUAL_OTHER", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ContextualCapsulePriority {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ContextualCapsulePriority[] $VALUES;
    public static final ContextualCapsulePriority CONTEXTUAL_ADD_EVENT;
    public static final ContextualCapsulePriority CONTEXTUAL_ADD_TO_WALLET;
    public static final ContextualCapsulePriority CONTEXTUAL_OTHER;
    public static final ContextualCapsulePriority CONTEXTUAL_REWIND;
    public static final ContextualCapsulePriority CONTEXTUAL_SAVE_SCREENSHOT;
    public static final ContextualCapsulePriority CONTEXTUAL_TRANSLATION;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsulePriority$Companion;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f10244a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f10245b;

            static {
                int[] iArr = new int[ContextualCapsulePriority.values().length];
                try {
                    iArr[ContextualCapsulePriority.CONTEXTUAL_SAVE_SCREENSHOT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ContextualCapsulePriority.CONTEXTUAL_ADD_EVENT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ContextualCapsulePriority.CONTEXTUAL_ADD_TO_WALLET.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ContextualCapsulePriority.CONTEXTUAL_TRANSLATION.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ContextualCapsulePriority.CONTEXTUAL_REWIND.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ContextualCapsulePriority.CONTEXTUAL_OTHER.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f10244a = iArr;
                int[] iArr2 = new int[ContextualCapsuleType.values().length];
                try {
                    iArr2[ContextualCapsuleType.CONTEXTUAL_SAVE_SCREENSHOT.ordinal()] = 1;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[ContextualCapsuleType.CONTEXTUAL_ADD_EVENT.ordinal()] = 2;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr2[ContextualCapsuleType.CONTEXTUAL_ADD_TO_WALLET.ordinal()] = 3;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr2[ContextualCapsuleType.CONTEXTUAL_TRANSLATION.ordinal()] = 4;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr2[ContextualCapsuleType.CONTEXTUAL_REWIND.ordinal()] = 5;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr2[ContextualCapsuleType.CONTEXTUAL_OTHER.ordinal()] = 6;
                } catch (NoSuchFieldError unused12) {
                }
                f10245b = iArr2;
            }
        }

        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static ContextualCapsulePriority m5554a(ContextualCapsuleType capsuleType) {
            AbstractC6405j.m14278f(capsuleType, "capsuleType");
            switch (WhenMappings.f10245b[capsuleType.ordinal()]) {
                case 1:
                    return ContextualCapsulePriority.CONTEXTUAL_SAVE_SCREENSHOT;
                case 2:
                    return ContextualCapsulePriority.CONTEXTUAL_ADD_EVENT;
                case 3:
                    return ContextualCapsulePriority.CONTEXTUAL_ADD_TO_WALLET;
                case 4:
                    return ContextualCapsulePriority.CONTEXTUAL_TRANSLATION;
                case 5:
                    return ContextualCapsulePriority.CONTEXTUAL_REWIND;
                case 6:
                    return ContextualCapsulePriority.CONTEXTUAL_OTHER;
                default:
                    throw new C0436e0(7);
            }
        }

        private Companion() {
        }
    }

    static {
        ContextualCapsulePriority contextualCapsulePriority = new ContextualCapsulePriority("CONTEXTUAL_SAVE_SCREENSHOT", 0);
        CONTEXTUAL_SAVE_SCREENSHOT = contextualCapsulePriority;
        ContextualCapsulePriority contextualCapsulePriority2 = new ContextualCapsulePriority("CONTEXTUAL_TRANSLATION", 1);
        CONTEXTUAL_TRANSLATION = contextualCapsulePriority2;
        ContextualCapsulePriority contextualCapsulePriority3 = new ContextualCapsulePriority("CONTEXTUAL_ADD_TO_WALLET", 2);
        CONTEXTUAL_ADD_TO_WALLET = contextualCapsulePriority3;
        ContextualCapsulePriority contextualCapsulePriority4 = new ContextualCapsulePriority("CONTEXTUAL_ADD_EVENT", 3);
        CONTEXTUAL_ADD_EVENT = contextualCapsulePriority4;
        ContextualCapsulePriority contextualCapsulePriority5 = new ContextualCapsulePriority("CONTEXTUAL_REWIND", 4);
        CONTEXTUAL_REWIND = contextualCapsulePriority5;
        ContextualCapsulePriority contextualCapsulePriority6 = new ContextualCapsulePriority("CONTEXTUAL_OTHER", 5);
        CONTEXTUAL_OTHER = contextualCapsulePriority6;
        ContextualCapsulePriority[] contextualCapsulePriorityArr = {contextualCapsulePriority, contextualCapsulePriority2, contextualCapsulePriority3, contextualCapsulePriority4, contextualCapsulePriority5, contextualCapsulePriority6};
        $VALUES = contextualCapsulePriorityArr;
        $ENTRIES = AbstractC11664aa.m20951a(contextualCapsulePriorityArr);
        INSTANCE = new Companion(0);
    }

    /* JADX INFO: renamed from: a */
    public static EnumEntries m5553a() {
        return $ENTRIES;
    }

    public static ContextualCapsulePriority valueOf(String str) {
        return (ContextualCapsulePriority) Enum.valueOf(ContextualCapsulePriority.class, str);
    }

    public static ContextualCapsulePriority[] values() {
        return (ContextualCapsulePriority[]) $VALUES.clone();
    }
}
