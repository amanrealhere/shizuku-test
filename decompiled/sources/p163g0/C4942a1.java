package p163g0;

import android.view.View;
import com.samsung.android.app.smartcapture.R;
import java.util.WeakHashMap;
import p080d1.AbstractC3709o;
import p080d1.C3693c;
import p083d4.C3870e;
import p083d4.C3896m1;
import p301m3.C7141d;
import p522w9.AbstractC11309t0;
import p600z.C12958y;

/* JADX INFO: renamed from: g0.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4942a1 {

    /* JADX INFO: renamed from: u */
    public static final WeakHashMap f23432u = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final C4940a f23433a = C4943b.m12381b(4, "captionBar");

    /* JADX INFO: renamed from: b */
    public final C4940a f23434b;

    /* JADX INFO: renamed from: c */
    public final C4940a f23435c;

    /* JADX INFO: renamed from: d */
    public final C4940a f23436d;

    /* JADX INFO: renamed from: e */
    public final C4940a f23437e;

    /* JADX INFO: renamed from: f */
    public final C4940a f23438f;

    /* JADX INFO: renamed from: g */
    public final C4940a f23439g;

    /* JADX INFO: renamed from: h */
    public final C4940a f23440h;

    /* JADX INFO: renamed from: i */
    public final C4940a f23441i;

    /* JADX INFO: renamed from: j */
    public final C4994y0 f23442j;

    /* JADX INFO: renamed from: k */
    public final C4994y0 f23443k;

    /* JADX INFO: renamed from: l */
    public final C4994y0 f23444l;

    /* JADX INFO: renamed from: m */
    public final C4994y0 f23445m;

    /* JADX INFO: renamed from: n */
    public final C4994y0 f23446n;

    /* JADX INFO: renamed from: o */
    public final C4994y0 f23447o;

    /* JADX INFO: renamed from: p */
    public final C4994y0 f23448p;

    /* JADX INFO: renamed from: q */
    public final C4994y0 f23449q;

    /* JADX INFO: renamed from: r */
    public final boolean f23450r;

    /* JADX INFO: renamed from: s */
    public int f23451s;

    /* JADX INFO: renamed from: t */
    public final RunnableC4944b0 f23452t;

    public C4942a1(View view) {
        C4940a c4940aM12381b = C4943b.m12381b(128, "displayCutout");
        this.f23434b = c4940aM12381b;
        C4940a c4940aM12381b2 = C4943b.m12381b(8, "ime");
        this.f23435c = c4940aM12381b2;
        C4940a c4940aM12381b3 = C4943b.m12381b(32, "mandatorySystemGestures");
        this.f23436d = c4940aM12381b3;
        this.f23437e = C4943b.m12381b(2, "navigationBars");
        this.f23438f = C4943b.m12381b(1, "statusBars");
        C4940a c4940aM12381b4 = C4943b.m12381b(519, "systemBars");
        this.f23439g = c4940aM12381b4;
        C4940a c4940aM12381b5 = C4943b.m12381b(16, "systemGestures");
        this.f23440h = c4940aM12381b5;
        C4940a c4940aM12381b6 = C4943b.m12381b(64, "tappableElement");
        this.f23441i = c4940aM12381b6;
        C4994y0 c4994y0 = new C4994y0(new C4953e0(0, 0, 0, 0), "waterfall");
        this.f23442j = c4994y0;
        new C4990w0(new C4990w0(c4940aM12381b4, c4940aM12381b2), c4940aM12381b);
        new C4990w0(new C4990w0(new C4990w0(c4940aM12381b6, c4940aM12381b3), c4940aM12381b5), c4994y0);
        this.f23443k = C4943b.m12382d(4, "captionBarIgnoringVisibility");
        this.f23444l = C4943b.m12382d(2, "navigationBarsIgnoringVisibility");
        this.f23445m = C4943b.m12382d(1, "statusBarsIgnoringVisibility");
        this.f23446n = C4943b.m12382d(519, "systemBarsIgnoringVisibility");
        this.f23447o = C4943b.m12382d(64, "tappableElementIgnoringVisibility");
        this.f23448p = C4943b.m12382d(8, "imeAnimationTarget");
        this.f23449q = C4943b.m12382d(8, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f23450r = bool != null ? bool.booleanValue() : true;
        this.f23452t = new RunnableC4944b0(this);
    }

    /* JADX INFO: renamed from: a */
    public static void m12380a(C4942a1 c4942a1, C3896m1 c3896m1) {
        boolean z9 = false;
        c4942a1.f23433a.m12379f(c3896m1, 0);
        c4942a1.f23435c.m12379f(c3896m1, 0);
        c4942a1.f23434b.m12379f(c3896m1, 0);
        c4942a1.f23437e.m12379f(c3896m1, 0);
        c4942a1.f23438f.m12379f(c3896m1, 0);
        c4942a1.f23439g.m12379f(c3896m1, 0);
        c4942a1.f23440h.m12379f(c3896m1, 0);
        c4942a1.f23441i.m12379f(c3896m1, 0);
        c4942a1.f23436d.m12379f(c3896m1, 0);
        c4942a1.f23443k.m12413f(AbstractC11309t0.m20564a(c3896m1.f20458a.mo11295g(4)));
        c4942a1.f23444l.m12413f(AbstractC11309t0.m20564a(c3896m1.f20458a.mo11295g(2)));
        c4942a1.f23445m.m12413f(AbstractC11309t0.m20564a(c3896m1.f20458a.mo11295g(1)));
        c4942a1.f23446n.m12413f(AbstractC11309t0.m20564a(c3896m1.f20458a.mo11295g(519)));
        c4942a1.f23447o.m12413f(AbstractC11309t0.m20564a(c3896m1.f20458a.mo11295g(64)));
        C3870e c3870eMo11269e = c3896m1.f20458a.mo11269e();
        if (c3870eMo11269e != null) {
            c4942a1.f23442j.m12413f(AbstractC11309t0.m20564a(C7141d.m15478c(c3870eMo11269e.f20439a.getWaterfallInsets())));
        }
        synchronized (AbstractC3709o.f19855b) {
            C12958y c12958y = ((C3693c) AbstractC3709o.f19862i.get()).f19804h;
            if (c12958y != null && c12958y.m22502h()) {
                z9 = true;
            }
        }
        if (z9) {
            AbstractC3709o.m10960a();
        }
    }
}
