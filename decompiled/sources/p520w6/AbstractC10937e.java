package p520w6;

import android.graphics.Rect;
import android.view.WindowManager;
import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3896m1;
import p257k3.AbstractC6317a;
import p455t6.C9749b;
import p471u6.C10037b;
import p471u6.C10038c;
import p471u6.C10044i;
import p471u6.C10045j;
import p471u6.C10046k;

/* JADX INFO: renamed from: w6.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10937e {
    /* JADX INFO: renamed from: a */
    public static C10038c m20312a(C10045j c10045j, FoldingFeature foldingFeature) {
        C10037b c10037b;
        C10037b c10037b2;
        int type = foldingFeature.getType();
        if (type == 1) {
            c10037b = C10037b.f41067h;
        } else {
            if (type != 2) {
                return null;
            }
            c10037b = C10037b.f41068i;
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            c10037b2 = C10037b.f41065f;
        } else {
            if (state != 2) {
                return null;
            }
            c10037b2 = C10037b.f41066g;
        }
        Rect bounds = foldingFeature.getBounds();
        AbstractC6405j.m14277e(bounds, "oemFeature.bounds");
        int i11 = bounds.left;
        int i12 = bounds.top;
        int i13 = bounds.right;
        int i14 = bounds.bottom;
        if (i11 > i13) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(i11, i13, "Left must be less than or equal to right, left: ", ", right: ").toString());
        }
        if (i12 > i14) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(i12, i14, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
        C9749b c9749b = c10045j.f41085a;
        c9749b.getClass();
        Rect rect = new Rect(c9749b.f40107a, c9749b.f40108b, c9749b.f40109c, c9749b.f40110d);
        int i15 = i14 - i12;
        if (i15 == 0 && i13 - i11 == 0) {
            return null;
        }
        int i16 = i13 - i11;
        if (i16 != rect.width() && i15 != rect.height()) {
            return null;
        }
        if (i16 < rect.width() && i15 < rect.height()) {
            return null;
        }
        if (i16 == rect.width() && i15 == rect.height()) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        AbstractC6405j.m14277e(bounds2, "oemFeature.bounds");
        return new C10038c(new C9749b(bounds2), c10037b, c10037b2);
    }

    /* JADX INFO: renamed from: b */
    public static C10044i m20313b(AbstractActivityC0464l0 abstractActivityC0464l0, WindowLayoutInfo info) {
        AbstractC6405j.m14278f(info, "info");
        int i11 = C10046k.f41087a;
        WindowManager windowManager = (WindowManager) abstractActivityC0464l0.getSystemService(WindowManager.class);
        C3896m1 c3896m1M11308f = C3896m1.m11308f(null, windowManager.getCurrentWindowMetrics().getWindowInsets());
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        AbstractC6405j.m14277e(bounds, "wm.currentWindowMetrics.bounds");
        return m20314c(new C10045j(bounds, c3896m1M11308f), info);
    }

    /* JADX INFO: renamed from: c */
    public static C10044i m20314c(C10045j c10045j, WindowLayoutInfo info) {
        C10038c c10038cM20312a;
        AbstractC6405j.m14278f(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        AbstractC6405j.m14277e(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature feature : displayFeatures) {
            if (feature instanceof FoldingFeature) {
                AbstractC6405j.m14277e(feature, "feature");
                c10038cM20312a = m20312a(c10045j, feature);
            } else {
                c10038cM20312a = null;
            }
            if (c10038cM20312a != null) {
                arrayList.add(c10038cM20312a);
            }
        }
        return new C10044i(arrayList);
    }
}
