package ua;

import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.dynamicanimation.animation.SpringAnimation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mh.RunnableC7272e;
import mu.AbstractC7333p;
import p315n4.C7476g;

/* JADX INFO: renamed from: ua.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10331c {

    /* JADX INFO: renamed from: a */
    public final float f41439a;

    /* JADX INFO: renamed from: b */
    public final RectF f41440b;

    /* JADX INFO: renamed from: c */
    public final SpringAnimation f41441c;

    /* JADX INFO: renamed from: d */
    public final SpringAnimation f41442d;

    /* JADX INFO: renamed from: e */
    public final SpringAnimation f41443e;

    /* JADX INFO: renamed from: f */
    public final SpringAnimation f41444f;

    /* JADX INFO: renamed from: g */
    public final List f41445g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f41446h;

    /* JADX INFO: renamed from: i */
    public final Handler f41447i;

    /* JADX INFO: renamed from: j */
    public boolean f41448j;

    /* JADX INFO: renamed from: k */
    public final List f41449k;

    /* JADX INFO: renamed from: l */
    public final List f41450l;

    public C10331c(RectF rectF, float f11) {
        AbstractC6405j.m14278f(rectF, "rectF");
        this.f41439a = f11;
        this.f41440b = new RectF();
        SpringAnimation springAnimation = new SpringAnimation(rectF, new C10329a(this, this, 0));
        C7476g c7476g = new C7476g(rectF.left * f11);
        c7476g.m16001a(1.0f);
        c7476g.m16002b(1500.0f);
        springAnimation.f1774u = c7476g;
        springAnimation.m1234a(new C10330b(this, 0));
        this.f41441c = springAnimation;
        SpringAnimation springAnimation2 = new SpringAnimation(rectF, new C10329a(this, this, 1));
        C7476g c7476g2 = new C7476g(rectF.top * f11);
        c7476g2.m16001a(1.0f);
        c7476g2.m16002b(1500.0f);
        springAnimation2.f1774u = c7476g2;
        springAnimation2.m1234a(new C10330b(this, 1));
        this.f41442d = springAnimation2;
        SpringAnimation springAnimation3 = new SpringAnimation(rectF, new C10329a(this, this, 2));
        C7476g c7476g3 = new C7476g(rectF.right * f11);
        c7476g3.m16001a(1.0f);
        c7476g3.m16002b(1500.0f);
        springAnimation3.f1774u = c7476g3;
        springAnimation3.m1234a(new C10330b(this, 2));
        this.f41443e = springAnimation3;
        SpringAnimation springAnimation4 = new SpringAnimation(rectF, new C10329a(this, this, 3));
        C7476g c7476g4 = new C7476g(rectF.bottom * f11);
        c7476g4.m16001a(1.0f);
        c7476g4.m16002b(1500.0f);
        springAnimation4.f1774u = c7476g4;
        springAnimation4.m1234a(new C10330b(this, 3));
        this.f41444f = springAnimation4;
        this.f41445g = AbstractC7333p.m15780j(springAnimation, springAnimation2, springAnimation3, springAnimation4);
        this.f41446h = new ArrayList();
        this.f41447i = new Handler(Looper.getMainLooper());
        this.f41449k = Collections.synchronizedList(new ArrayList());
        this.f41450l = Collections.synchronizedList(new ArrayList());
    }

    /* JADX INFO: renamed from: a */
    public static final void m19584a(C10331c c10331c) {
        List list = c10331c.f41445g;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((SpringAnimation) it.next()).f1767f) {
                    return;
                }
            }
        }
        List endListeners = c10331c.f41450l;
        AbstractC6405j.m14277e(endListeners, "endListeners");
        Iterator it2 = endListeners.iterator();
        while (it2.hasNext()) {
            ((Function0) it2.next()).invoke();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m19585b(C10331c c10331c, RectF rectF) {
        c10331c.f41440b.set(rectF);
        if (c10331c.f41448j) {
            return;
        }
        c10331c.f41448j = true;
        c10331c.f41447i.post(new RunnableC7272e(26, c10331c));
    }

    /* JADX INFO: renamed from: c */
    public final void m19586c() {
        Iterator it = this.f41445g.iterator();
        while (it.hasNext()) {
            ((SpringAnimation) it.next()).mo1236c();
        }
        this.f41447i.removeCallbacksAndMessages(null);
        this.f41448j = false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m19587d() {
        List list = this.f41445g;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((SpringAnimation) it.next()).f1767f) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m19588e(Float f11, Float f12) {
        for (SpringAnimation springAnimation : this.f41445g) {
            Log.d("RectFAnimation", "setSpringForce " + springAnimation.f1767f + ' ' + f11 + ' ' + f12);
            C7476g c7476g = springAnimation.f1774u;
            c7476g.m16002b(f12.floatValue());
            c7476g.m16001a(f11.floatValue());
        }
    }
}
