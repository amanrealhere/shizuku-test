package com.samsung.android.app.smartcapture.solution.model;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;
import si.C9453a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'COUPON' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/Classification;", "", "", "key", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lkotlin/Function0;", "", "supportAiSelect", "Lkotlin/jvm/functions/Function0;", "c", "()Lkotlin/jvm/functions/Function0;", "supportScreenshot", "d", "supportScreenshotWorker", "e", "Companion", "COUPON", "BOARDING_PASS", "MEMBERSHIP", ParameterTypeConst.TYPE_EVENT, "TRANSPORT", "RESERVATION", "PLACE", "SHOPPING", "MEDIA", "OPEN_GRAPH_SOCIAL_MEDIA", "OPEN_GRAPH_COMMUNICATION", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class Classification {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Classification[] $VALUES;
    public static final Classification BOARDING_PASS;
    public static final Classification COUPON;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final Classification EVENT;
    public static final Classification MEDIA;
    public static final Classification MEMBERSHIP;
    public static final Classification OPEN_GRAPH_COMMUNICATION;
    public static final Classification OPEN_GRAPH_SOCIAL_MEDIA;
    public static final Classification PLACE;
    public static final Classification RESERVATION;
    public static final Classification SHOPPING;
    public static final Classification TRANSPORT;
    private final String key;
    private final Function0 supportAiSelect;
    private final Function0 supportScreenshot;
    private final Function0 supportScreenshotWorker;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/Classification$Companion;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f16663a;

            static {
                int[] iArr = new int[Classification.values().length];
                try {
                    iArr[Classification.MEDIA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Classification.PLACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f16663a = iArr;
            }
        }

        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static Classification m7876a(String str) {
            Object next;
            AbstractC6405j.m14278f(str, "str");
            Iterator<E> it = Classification.m7871a().iterator();
            while (it.hasNext()) {
                next = it.next();
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((Classification) next).getKey().toLowerCase(locale);
                AbstractC6405j.m14277e(lowerCase2, "toLowerCase(...)");
                if (lowerCase.equals(lowerCase2)) {
                    return (Classification) next;
                }
            }
            next = null;
            return (Classification) next;
        }

        private Companion() {
        }
    }

    static {
        int i11 = 11;
        Classification classification = new Classification("COUPON", 0, "Coupon", new C9453a(i11), new C9453a(i11), new C9453a(i11));
        COUPON = classification;
        int i12 = 11;
        Classification classification2 = new Classification("BOARDING_PASS", 1, "Boardingpass", new C9453a(i12), new C9453a(i12), new C9453a(i12));
        BOARDING_PASS = classification2;
        int i13 = 11;
        Classification classification3 = new Classification("MEMBERSHIP", 2, "Membership", new C9453a(i13), new C9453a(i13), new C9453a(i13));
        MEMBERSHIP = classification3;
        Classification classification4 = new Classification(ParameterTypeConst.TYPE_EVENT, 3, "Event", new C9453a(13), new C9453a(14), new C9453a(15));
        EVENT = classification4;
        int i14 = 14;
        Classification classification5 = new Classification("TRANSPORT", 4, "Transport", new C9453a(i14), new C9453a(i14), new C9453a(16));
        TRANSPORT = classification5;
        Classification classification6 = new Classification("RESERVATION", 5, "Reservation", new C9453a(17), new C9453a(14), new C9453a(18));
        RESERVATION = classification6;
        int i15 = 14;
        Classification classification7 = new Classification("PLACE", 6, "Place", new C9453a(i15), new C9453a(i15), new C9453a(19));
        PLACE = classification7;
        int i16 = 14;
        Classification classification8 = new Classification("SHOPPING", 7, "Shopping", new C9453a(i16), new C9453a(i16), new C9453a(20));
        SHOPPING = classification8;
        int i17 = 14;
        Classification classification9 = new Classification("MEDIA", 8, "Media", new C9453a(21), new C9453a(i17), new C9453a(i17));
        MEDIA = classification9;
        int i18 = 14;
        Classification classification10 = new Classification("OPEN_GRAPH_SOCIAL_MEDIA", 9, "OpenGraphSocialMedia", new C9453a(i18), new C9453a(i18), new C9453a(22));
        OPEN_GRAPH_SOCIAL_MEDIA = classification10;
        int i19 = 14;
        Classification classification11 = new Classification("OPEN_GRAPH_COMMUNICATION", 10, "OpenGraphCommunication", new C9453a(i19), new C9453a(i19), new C9453a(12));
        OPEN_GRAPH_COMMUNICATION = classification11;
        Classification[] classificationArr = {classification, classification2, classification3, classification4, classification5, classification6, classification7, classification8, classification9, classification10, classification11};
        $VALUES = classificationArr;
        $ENTRIES = AbstractC11664aa.m20951a(classificationArr);
        INSTANCE = new Companion(0);
    }

    public Classification(String str, int i11, String str2, Function0 function0, Function0 function1, Function0 function2) {
        super(str, i11);
        this.key = str2;
        this.supportAiSelect = function0;
        this.supportScreenshot = function1;
        this.supportScreenshotWorker = function2;
    }

    /* JADX INFO: renamed from: a */
    public static EnumEntries m7871a() {
        return $ENTRIES;
    }

    public static Classification valueOf(String str) {
        return (Classification) Enum.valueOf(Classification.class, str);
    }

    public static Classification[] values() {
        return (Classification[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Function0 getSupportAiSelect() {
        return this.supportAiSelect;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Function0 getSupportScreenshot() {
        return this.supportScreenshot;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Function0 getSupportScreenshotWorker() {
        return this.supportScreenshotWorker;
    }
}
