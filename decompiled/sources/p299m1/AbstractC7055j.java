package p299m1;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;
import p312n1.AbstractC7440c;
import p312n1.C7442e;

/* JADX INFO: renamed from: m1.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7055j {
    /* JADX INFO: renamed from: a */
    public static final AbstractC7440c m15294a(Bitmap bitmap) {
        AbstractC7440c abstractC7440cM15316b;
        ColorSpace colorSpace = bitmap.getColorSpace();
        return (colorSpace == null || (abstractC7440cM15316b = AbstractC7067s.m15316b(colorSpace)) == null) ? C7442e.f31144c : abstractC7440cM15316b;
    }

    /* JADX INFO: renamed from: b */
    public static final Bitmap m15295b(int i11, int i12, int i13, boolean z9, AbstractC7440c abstractC7440c) {
        return Bitmap.createBitmap((DisplayMetrics) null, i11, i12, AbstractC7044d0.m15281u(i13), z9, AbstractC7067s.m15315a(abstractC7440c));
    }
}
