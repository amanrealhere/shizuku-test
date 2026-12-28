package com.samsung.android.app.smartcapture.aiassist.controller.selectiontype;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.analytics.SALogHandlerType;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SELECTION_METHOD_INVALID' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/SelectionMethod;", "", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/SelectionMethodType;", "type", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/SelectionMethodType;", "getType", "()Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/SelectionMethodType;", "SELECTION_METHOD_INVALID", "SELECTION_METHOD_DRAWING", "SELECTION_METHOD_TAP", "SELECTION_METHOD_AUTO_HIGHLIGHT_TAP", "SELECTION_METHOD_TAP_EMPTY_AREA", "SELECTION_METHOD_TAP_OBJECT", "SELECTION_METHOD_TAP_AGAIN", "SELECTION_METHOD_TAP_NEXT", "SELECTION_METHOD_RESIZE_HANDLER", "SELECTION_METHOD_RESIZE_TEXT_HANDLER", "SELECTION_METHOD_MOVE", "SELECTION_METHOD_RESIZE_LINE", "SELECTION_METHOD_DELAYED_CAPSULE", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SelectionMethod {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SelectionMethod[] $VALUES;
    public static final SelectionMethod SELECTION_METHOD_AUTO_HIGHLIGHT_TAP;
    public static final SelectionMethod SELECTION_METHOD_DELAYED_CAPSULE;
    public static final SelectionMethod SELECTION_METHOD_DRAWING;
    public static final SelectionMethod SELECTION_METHOD_INVALID;
    public static final SelectionMethod SELECTION_METHOD_MOVE;
    public static final SelectionMethod SELECTION_METHOD_RESIZE_HANDLER;
    public static final SelectionMethod SELECTION_METHOD_RESIZE_LINE;
    public static final SelectionMethod SELECTION_METHOD_RESIZE_TEXT_HANDLER;
    public static final SelectionMethod SELECTION_METHOD_TAP;
    public static final SelectionMethod SELECTION_METHOD_TAP_AGAIN;
    public static final SelectionMethod SELECTION_METHOD_TAP_EMPTY_AREA;
    public static final SelectionMethod SELECTION_METHOD_TAP_NEXT;
    public static final SelectionMethod SELECTION_METHOD_TAP_OBJECT;
    private final SelectionMethodType type;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11755a;

        static {
            int[] iArr = new int[SelectionMethod.values().length];
            try {
                iArr[SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelectionMethod.SELECTION_METHOD_MOVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelectionMethod.SELECTION_METHOD_RESIZE_LINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11755a = iArr;
        }
    }

    static {
        SelectionMethodType selectionMethodType = SelectionMethodType.NONE;
        SelectionMethod selectionMethod = new SelectionMethod("SELECTION_METHOD_INVALID", 0, selectionMethodType);
        SELECTION_METHOD_INVALID = selectionMethod;
        SelectionMethod selectionMethod2 = new SelectionMethod("SELECTION_METHOD_DRAWING", 1, SelectionMethodType.DRAW);
        SELECTION_METHOD_DRAWING = selectionMethod2;
        SelectionMethodType selectionMethodType2 = SelectionMethodType.TAP;
        SelectionMethod selectionMethod3 = new SelectionMethod("SELECTION_METHOD_TAP", 2, selectionMethodType2);
        SELECTION_METHOD_TAP = selectionMethod3;
        SelectionMethod selectionMethod4 = new SelectionMethod("SELECTION_METHOD_AUTO_HIGHLIGHT_TAP", 3, selectionMethodType2);
        SELECTION_METHOD_AUTO_HIGHLIGHT_TAP = selectionMethod4;
        SelectionMethod selectionMethod5 = new SelectionMethod("SELECTION_METHOD_TAP_EMPTY_AREA", 4, selectionMethodType2);
        SELECTION_METHOD_TAP_EMPTY_AREA = selectionMethod5;
        SelectionMethod selectionMethod6 = new SelectionMethod("SELECTION_METHOD_TAP_OBJECT", 5, selectionMethodType2);
        SELECTION_METHOD_TAP_OBJECT = selectionMethod6;
        SelectionMethod selectionMethod7 = new SelectionMethod("SELECTION_METHOD_TAP_AGAIN", 6, selectionMethodType2);
        SELECTION_METHOD_TAP_AGAIN = selectionMethod7;
        SelectionMethod selectionMethod8 = new SelectionMethod("SELECTION_METHOD_TAP_NEXT", 7, selectionMethodType2);
        SELECTION_METHOD_TAP_NEXT = selectionMethod8;
        SelectionMethodType selectionMethodType3 = SelectionMethodType.RESIZE;
        SelectionMethod selectionMethod9 = new SelectionMethod("SELECTION_METHOD_RESIZE_HANDLER", 8, selectionMethodType3);
        SELECTION_METHOD_RESIZE_HANDLER = selectionMethod9;
        SelectionMethod selectionMethod10 = new SelectionMethod("SELECTION_METHOD_RESIZE_TEXT_HANDLER", 9, selectionMethodType3);
        SELECTION_METHOD_RESIZE_TEXT_HANDLER = selectionMethod10;
        SelectionMethod selectionMethod11 = new SelectionMethod("SELECTION_METHOD_MOVE", 10, selectionMethodType3);
        SELECTION_METHOD_MOVE = selectionMethod11;
        SelectionMethod selectionMethod12 = new SelectionMethod("SELECTION_METHOD_RESIZE_LINE", 11, selectionMethodType3);
        SELECTION_METHOD_RESIZE_LINE = selectionMethod12;
        SelectionMethod selectionMethod13 = new SelectionMethod("SELECTION_METHOD_DELAYED_CAPSULE", 12, selectionMethodType);
        SELECTION_METHOD_DELAYED_CAPSULE = selectionMethod13;
        SelectionMethod[] selectionMethodArr = {selectionMethod, selectionMethod2, selectionMethod3, selectionMethod4, selectionMethod5, selectionMethod6, selectionMethod7, selectionMethod8, selectionMethod9, selectionMethod10, selectionMethod11, selectionMethod12, selectionMethod13};
        $VALUES = selectionMethodArr;
        $ENTRIES = AbstractC11664aa.m20951a(selectionMethodArr);
    }

    public SelectionMethod(String str, int i11, SelectionMethodType selectionMethodType) {
        super(str, i11);
        this.type = selectionMethodType;
    }

    public static SelectionMethod valueOf(String str) {
        return (SelectionMethod) Enum.valueOf(SelectionMethod.class, str);
    }

    public static SelectionMethod[] values() {
        return (SelectionMethod[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final void m5922a(Context context) {
        if (context == null) {
            return;
        }
        SelectionMethodType selectionMethodType = this.type;
        if (selectionMethodType == SelectionMethodType.TAP || selectionMethodType == SelectionMethodType.DRAW) {
            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context, 901), "9010", selectionMethodType.getValue());
        }
        if (this.type == SelectionMethodType.RESIZE) {
            int i11 = WhenMappings.f11755a[ordinal()];
            if (i11 == 1) {
                SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context, 902), "9022", SALogHandlerType.HANDLER.getValue());
            } else if (i11 == 2) {
                SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context, 902), "9022", SALogHandlerType.MOVE.getValue());
            } else {
                if (i11 != 3) {
                    return;
                }
                SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context, 902), "9022", SALogHandlerType.LINE.getValue());
            }
        }
    }
}
