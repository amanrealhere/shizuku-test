package p491v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import p036bq.C1194e;

/* JADX INFO: renamed from: v.u */
/* JADX INFO: loaded from: classes.dex */
public final class C10596u {

    /* JADX INFO: renamed from: b */
    public static C10596u f42336b;

    /* JADX INFO: renamed from: a */
    public C10513d2 f42337a;

    static {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C10596u m19902a() {
        try {
            if (f42336b == null) {
                m19903c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f42336b;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized void m19903c() {
        if (f42336b == null) {
            C10596u c10596u = new C10596u();
            f42336b = c10596u;
            c10596u.f42337a = C10513d2.m19799a();
            synchronized (f42336b.f42337a) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m19904d(Drawable drawable, C1194e c1194e, int[] iArr) {
        PorterDuff.Mode mode = C10513d2.f42035d;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z9 = c1194e.f5079b;
        if (!z9 && !c1194e.f5078a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterM19800e = null;
        ColorStateList colorStateList = z9 ? (ColorStateList) c1194e.f5080c : null;
        PorterDuff.Mode mode2 = c1194e.f5078a ? (PorterDuff.Mode) c1194e.f5081d : C10513d2.f42035d;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterM19800e = C10513d2.m19800e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterM19800e);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized Drawable m19905b(Context context, int i11) {
        return this.f42337a.m19802c(context, i11);
    }
}
