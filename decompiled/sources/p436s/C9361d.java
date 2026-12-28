package p436s;

import android.graphics.Canvas;
import android.graphics.Rect;

/* JADX INFO: renamed from: s.d */
/* JADX INFO: loaded from: classes.dex */
public final class C9361d extends C9360c {
    /* JADX INFO: renamed from: d */
    public final void m18528d(Canvas canvas) {
        Rect rect = this.f38404k;
        int i11 = rect.left;
        int i12 = rect.right;
        int i13 = rect.top;
        int i14 = rect.bottom;
        int i15 = this.f38403j & 1;
        int i16 = this.f38394a;
        if (i15 != 0) {
            C9359b c9359b = this.f38395b;
            c9359b.setBounds(i11, i14, i11 + i16, i14 + i16);
            c9359b.draw(canvas);
        }
        if ((this.f38403j & 2) != 0) {
            C9359b c9359b2 = this.f38396c;
            c9359b2.setBounds(i12 - i16, i14, i12, i14 + i16);
            c9359b2.draw(canvas);
        }
        if ((this.f38403j & 4) != 0) {
            C9359b c9359b3 = this.f38397d;
            c9359b3.setBounds(i11, i13 - i16, i11 + i16, i13);
            c9359b3.draw(canvas);
        }
        if ((this.f38403j & 8) != 0) {
            C9359b c9359b4 = this.f38398e;
            c9359b4.setBounds(i12 - i16, i13 - i16, i12, i13);
            c9359b4.draw(canvas);
        }
    }
}
