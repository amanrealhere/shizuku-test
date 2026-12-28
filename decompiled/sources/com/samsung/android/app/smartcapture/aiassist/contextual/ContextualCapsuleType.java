package com.samsung.android.app.smartcapture.aiassist.contextual;

import com.samsung.android.app.smartcapture.solution.model.Classification;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleType[], still in use, count: 1, list:
  (r0v1 com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleType[]) from 0x004e: INVOKE (r0v1 com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleType[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsuleType;", "", "", "typeName", "Ljava/lang/String;", "getTypeName", "()Ljava/lang/String;", "Lcom/samsung/android/app/smartcapture/solution/model/Classification;", "detail", "Lcom/samsung/android/app/smartcapture/solution/model/Classification;", "getDetail", "()Lcom/samsung/android/app/smartcapture/solution/model/Classification;", "setDetail", "(Lcom/samsung/android/app/smartcapture/solution/model/Classification;)V", "Companion", "CONTEXTUAL_SAVE_SCREENSHOT", "CONTEXTUAL_ADD_EVENT", "CONTEXTUAL_ADD_TO_WALLET", "CONTEXTUAL_TRANSLATION", "CONTEXTUAL_REWIND", "CONTEXTUAL_OTHER", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ContextualCapsuleType {
    CONTEXTUAL_SAVE_SCREENSHOT("save screenshot"),
    CONTEXTUAL_ADD_EVENT("add event"),
    CONTEXTUAL_ADD_TO_WALLET("add to wallet"),
    CONTEXTUAL_TRANSLATION("translation"),
    CONTEXTUAL_REWIND("rewind"),
    CONTEXTUAL_OTHER("OTHERS");

    private static final /* synthetic */ EnumEntries $ENTRIES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public Classification detail;
    private final String typeName;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualCapsuleType$Companion;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f10246a;

            static {
                int[] iArr = new int[Classification.values().length];
                try {
                    iArr[Classification.BOARDING_PASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Classification.COUPON.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Classification.MEMBERSHIP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Classification.EVENT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Classification.RESERVATION.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f10246a = iArr;
            }
        }

        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static ContextualCapsuleType m5555a(Classification category) {
            AbstractC6405j.m14278f(category, "category");
            int i11 = WhenMappings.f10246a[category.ordinal()];
            if (i11 != 1 && i11 != 2 && i11 != 3) {
                return (i11 == 4 || i11 == 5) ? ContextualCapsuleType.CONTEXTUAL_ADD_EVENT : ContextualCapsuleType.CONTEXTUAL_OTHER;
            }
            ContextualCapsuleType contextualCapsuleType = ContextualCapsuleType.CONTEXTUAL_ADD_TO_WALLET;
            contextualCapsuleType.getClass();
            contextualCapsuleType.detail = category;
            return contextualCapsuleType;
        }

        private Companion() {
        }
    }

    static {
        $ENTRIES = AbstractC11664aa.m20951a(new ContextualCapsuleType[]{r0, r1, r2, r3, r4, r5});
    }

    public ContextualCapsuleType(String str) {
        super(str, i);
        this.typeName = str;
    }

    public static ContextualCapsuleType valueOf(String str) {
        return (ContextualCapsuleType) Enum.valueOf(ContextualCapsuleType.class, str);
    }

    public static ContextualCapsuleType[] values() {
        return (ContextualCapsuleType[]) $VALUES.clone();
    }
}
