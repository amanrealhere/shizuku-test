package p573y3;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p104dv.AbstractC4040a;
import p200hv.C5478g;
import p200hv.C5479h;
import p522w9.AbstractC11346v1;
import p540x3.C11607b;

/* JADX INFO: renamed from: y3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12263a {
    /* JADX INFO: renamed from: a */
    public static boolean m21795a(View view) {
        AbstractC6405j.m14278f(view, "view");
        return m21797c(view, -1.0f, 0, 0, 0, 0);
    }

    /* JADX INFO: renamed from: b */
    public static final void m21796b(View view, float f11, int i11, int i12, int i13) {
        AbstractC6405j.m14278f(view, "view");
        float f12 = 2 * f11;
        int iM11465b = AbstractC4040a.m11465b((i11 - f12) / 2.0f);
        int iM11465b2 = AbstractC4040a.m11465b((i12 - f12) / 2.0f);
        m21797c(view, f11, i13 + iM11465b, iM11465b2, iM11465b - i13, iM11465b2);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m21797c(View view, float f11, int i11, int i12, int i13, int i14) {
        Drawable insetDrawable;
        AbstractC6405j.m14278f(view, "view");
        if (m21798d(view) == null) {
            Drawable foreground = view.getForeground();
            if (foreground != null && foreground.isProjected()) {
                return false;
            }
            Context context = view.getContext();
            Pair pair = null;
            SeslStrokeDrawable seslStrokeDrawable = new SeslStrokeDrawable(context, (Drawable) null);
            seslStrokeDrawable.f1491Z.f44975u = (int[]) SeslStrokeDrawable.f1483o2.clone();
            seslStrokeDrawable.f1498h2 = StateSet.stateSetMatches(seslStrokeDrawable.f1491Z.f44975u, seslStrokeDrawable.getState());
            seslStrokeDrawable.invalidateSelf();
            if (f11 < 0.0f) {
                f11 = Math.max(0.0f, SeslStrokeDrawable.m820a(view.getBackground(), 0));
            }
            seslStrokeDrawable.m838p(f11);
            AbstractC6405j.m14275c(context);
            TypedValue typedValue = new TypedValue();
            int color = context.getColor((context.getTheme().resolveAttribute(R.attr.isLightTheme, typedValue, true) && typedValue.data == 0) ? com.samsung.android.app.smartcapture.R.color.sesl_focus_stroke_inner_color_dark : com.samsung.android.app.smartcapture.R.color.sesl_focus_stroke_inner_color_light);
            C11607b c11607b = seslStrokeDrawable.f1491Z;
            if (c11607b.f44958d != color) {
                c11607b.f44958d = color;
                seslStrokeDrawable.m840t();
                seslStrokeDrawable.invalidateSelf();
            }
            seslStrokeDrawable.m836n(context.getResources().getDimension(com.samsung.android.app.smartcapture.R.dimen.sesl_focus_stroke_width));
            if (foreground == null) {
                insetDrawable = seslStrokeDrawable;
            } else {
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{foreground, seslStrokeDrawable});
                layerDrawable.setId(1, com.samsung.android.app.smartcapture.R.id.sesl_focus_stroke);
                pair = new Pair(foreground, layerDrawable);
                insetDrawable = layerDrawable;
            }
            if (i11 != 0 || i12 != 0 || i13 != 0 || i14 != 0) {
                insetDrawable = new InsetDrawable(insetDrawable, i11, i12, i13, i14);
            }
            view.setForeground(insetDrawable);
            if (pair != null) {
                ((Drawable) pair.f28131a).setCallback((LayerDrawable) pair.f28132b);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static final SeslStrokeDrawable m21798d(View view) {
        AbstractC6405j.m14278f(view, "view");
        SeslStrokeDrawable seslStrokeDrawableM21799e = m21799e(view.getForeground(), true);
        return seslStrokeDrawableM21799e == null ? m21799e(view.getBackground(), true) : seslStrokeDrawableM21799e;
    }

    /* JADX INFO: renamed from: e */
    public static SeslStrokeDrawable m21799e(Drawable drawable, boolean z9) {
        Object next;
        if (drawable != null) {
            if (drawable instanceof InsetDrawable) {
                return m21799e(((InsetDrawable) drawable).getDrawable(), z9);
            }
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(com.samsung.android.app.smartcapture.R.id.sesl_focus_stroke);
                if (drawableFindDrawableByLayerId == null) {
                    C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, layerDrawable.getNumberOfLayers());
                    ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g, 10));
                    C5478g it = c5479hM20600g.iterator();
                    while (it.f25227c) {
                        arrayList.add(layerDrawable.getDrawable(it.nextInt()));
                    }
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!(((Drawable) next) instanceof SeslStrokeDrawable));
                    drawableFindDrawableByLayerId = (Drawable) next;
                }
                if (drawableFindDrawableByLayerId instanceof SeslStrokeDrawable) {
                    return z9 ? SeslStrokeDrawable.m822d(drawableFindDrawableByLayerId) : (SeslStrokeDrawable) drawableFindDrawableByLayerId;
                }
            } else {
                SeslStrokeDrawable seslStrokeDrawableM822d = z9 ? SeslStrokeDrawable.m822d(drawable) : SeslStrokeDrawable.m821c(drawable);
                if (seslStrokeDrawableM822d != null) {
                    for (int i11 : (int[]) seslStrokeDrawableM822d.f1491Z.f44975u.clone()) {
                        if (i11 == 16842908) {
                            return seslStrokeDrawableM822d;
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m21800f(View view) {
        boolean z9;
        if (view.getVisibility() == 0) {
            SeslStrokeDrawable seslStrokeDrawableM21799e = m21799e(view.getForeground(), false);
            if (seslStrokeDrawableM21799e == null) {
                seslStrokeDrawableM21799e = m21799e(view.getBackground(), false);
            }
            if (seslStrokeDrawableM21799e != null && seslStrokeDrawableM21799e.f1501k2 != 0) {
                int[] iArr = seslStrokeDrawableM21799e.f1491Z.f44975u;
                int length = iArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        z9 = seslStrokeDrawableM21799e.f1498h2;
                        break;
                    }
                    if (iArr[i11] == 16842908) {
                        if (!SeslStrokeDrawable.m823g() || !seslStrokeDrawableM21799e.f1498h2) {
                            z9 = false;
                            break;
                        }
                        z9 = true;
                        break;
                    }
                    i11++;
                }
                if (z9) {
                    C11607b c11607b = seslStrokeDrawableM21799e.f1491Z;
                    boolean z11 = c11607b.f44959e > 0.0f && !(c11607b.f44968n == null && Color.alpha(c11607b.f44957c) == 0);
                    C11607b c11607b2 = seslStrokeDrawableM21799e.f1491Z;
                    boolean z12 = c11607b2.f44960f > 0.0f && !(c11607b2.f44971q == null && Color.alpha(c11607b2.f44958d) == 0);
                    if (z11 || z12) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final void m21801g(View view) {
        AbstractC6405j.m14278f(view, "view");
        Drawable foreground = view.getForeground();
        if (foreground == null) {
            return;
        }
        if (foreground instanceof InsetDrawable) {
            foreground = ((InsetDrawable) foreground).getDrawable();
        }
        Object obj = null;
        if (!(foreground instanceof LayerDrawable)) {
            if (foreground instanceof SeslStrokeDrawable) {
                for (int i11 : (int[]) ((SeslStrokeDrawable) foreground).f1491Z.f44975u.clone()) {
                    if (i11 == 16842908) {
                        view.setForeground(null);
                        return;
                    }
                }
                return;
            }
            return;
        }
        LayerDrawable layerDrawable = (LayerDrawable) foreground;
        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(com.samsung.android.app.smartcapture.R.id.sesl_focus_stroke);
        if (drawableFindDrawableByLayerId instanceof SeslStrokeDrawable) {
            C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, layerDrawable.getNumberOfLayers());
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g, 10));
            C5478g it = c5479hM20600g.iterator();
            while (it.f25227c) {
                arrayList.add(layerDrawable.getDrawable(it.nextInt()));
            }
            for (Object obj2 : arrayList) {
                if (((Drawable) obj2) != drawableFindDrawableByLayerId) {
                    obj = obj2;
                    break;
                }
            }
            view.setForeground((Drawable) obj);
        }
    }
}
