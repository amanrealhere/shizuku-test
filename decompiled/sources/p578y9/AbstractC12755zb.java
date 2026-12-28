package p578y9;

import android.graphics.Rect;

/* JADX INFO: renamed from: y9.zb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12755zb {
    /* JADX INFO: renamed from: a */
    public static final boolean m22256a(Rect rect, Rect rect2) {
        int i11 = rect.left;
        int i12 = rect2.left;
        int i13 = (i11 >= i12 && (i11 = rect.right) <= (i12 = rect2.right)) ? 0 : i12 - i11;
        int i14 = rect.top;
        int i15 = rect2.top;
        int i16 = (i14 >= i15 && (i14 = rect.bottom) <= (i15 = rect2.bottom)) ? 0 : i15 - i14;
        if (i13 == 0 && i16 == 0) {
            return false;
        }
        rect.offset(i13, i16);
        rect.setIntersect(rect, rect2);
        return true;
    }
}
