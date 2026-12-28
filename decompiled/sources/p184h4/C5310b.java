package p184h4;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.Comparator;
import p111e4.C4179e;
import p263kd.C6359a;

/* JADX INFO: renamed from: h4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5310b implements Comparator {

    /* JADX INFO: renamed from: a */
    public final Rect f24630a = new Rect();

    /* JADX INFO: renamed from: b */
    public final Rect f24631b = new Rect();

    /* JADX INFO: renamed from: c */
    public final boolean f24632c;

    /* JADX INFO: renamed from: d */
    public final C6359a f24633d;

    public C5310b(boolean z9, C6359a c6359a) {
        this.f24632c = z9;
        this.f24633d = c6359a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.f24633d.getClass();
        AccessibilityNodeInfo accessibilityNodeInfo = ((C4179e) obj).f21294a;
        Rect rect = this.f24630a;
        accessibilityNodeInfo.getBoundsInScreen(rect);
        AccessibilityNodeInfo accessibilityNodeInfo2 = ((C4179e) obj2).f21294a;
        Rect rect2 = this.f24631b;
        accessibilityNodeInfo2.getBoundsInScreen(rect2);
        int i11 = rect.top;
        int i12 = rect2.top;
        if (i11 < i12) {
            return -1;
        }
        if (i11 > i12) {
            return 1;
        }
        int i13 = rect.left;
        int i14 = rect2.left;
        boolean z9 = this.f24632c;
        if (i13 < i14) {
            return z9 ? 1 : -1;
        }
        if (i13 > i14) {
            return z9 ? -1 : 1;
        }
        int i15 = rect.bottom;
        int i16 = rect2.bottom;
        if (i15 < i16) {
            return -1;
        }
        if (i15 > i16) {
            return 1;
        }
        int i17 = rect.right;
        int i18 = rect2.right;
        if (i17 < i18) {
            return z9 ? 1 : -1;
        }
        if (i17 > i18) {
            return z9 ? -1 : 1;
        }
        return 0;
    }
}
