package ua;

import android.graphics.RectF;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p233j4.C6078q0;
import p426rm.C8956d;
import p434ry.C9275a1;

/* JADX INFO: renamed from: ua.d */
/* JADX INFO: loaded from: classes.dex */
public final class C10332d {

    /* JADX INFO: renamed from: a */
    public final float f41451a;

    /* JADX INFO: renamed from: d */
    public float f41454d;

    /* JADX INFO: renamed from: e */
    public float f41455e;

    /* JADX INFO: renamed from: h */
    public final C10331c f41458h;

    /* JADX INFO: renamed from: b */
    public Function1 f41452b = new C8956d(16);

    /* JADX INFO: renamed from: c */
    public final RectF f41453c = new RectF();

    /* JADX INFO: renamed from: f */
    public final RectF f41456f = new RectF();

    /* JADX INFO: renamed from: g */
    public final ArrayList f41457g = new ArrayList();

    public C10332d(float f11) {
        this.f41451a = f11;
        C10331c c10331c = new C10331c(this.f41453c, this.f41451a);
        c10331c.m19588e(Float.valueOf(1.0f), Float.valueOf(361.0f));
        c10331c.f41446h.add(new C9275a1(3, this));
        c10331c.f41450l.add(new C6078q0(15, this));
        this.f41458h = c10331c;
    }

    /* JADX INFO: renamed from: a */
    public final void m19589a(RectF rectF) {
        RectF rectF2 = new RectF(rectF);
        rectF2.offset(-this.f41454d, -this.f41455e);
        RectF rectF3 = new RectF(rectF2);
        C10331c c10331c = this.f41458h;
        float f11 = c10331c.f41439a;
        Log.d("RectFAnimation", "animateToFinalPosition " + rectF3);
        List startListeners = c10331c.f41449k;
        AbstractC6405j.m14277e(startListeners, "startListeners");
        Iterator it = startListeners.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        c10331c.f41441c.m1242j(rectF3.left * f11);
        c10331c.f41442d.m1242j(rectF3.top * f11);
        c10331c.f41443e.m1242j(rectF3.right * f11);
        c10331c.f41444f.m1242j(rectF3.bottom * f11);
    }

    /* JADX INFO: renamed from: b */
    public final void m19590b(RectF rectF) {
        if (this.f41454d == 0.0f && this.f41455e == 0.0f) {
            this.f41452b.invoke(rectF);
            return;
        }
        RectF rectF2 = this.f41456f;
        rectF2.set(rectF);
        rectF2.offset(this.f41454d, this.f41455e);
        this.f41452b.invoke(rectF2);
    }

    /* JADX INFO: renamed from: c */
    public final void m19591c(RectF rectF) {
        this.f41453c.set(rectF);
        this.f41454d = 0.0f;
        this.f41455e = 0.0f;
    }
}
