package ua;

import android.view.View;
import androidx.dynamicanimation.animation.SpringAnimation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import la.C6663a;
import mu.AbstractC7333p;
import p279l6.C6647q;
import p315n4.C7476g;

/* JADX INFO: renamed from: ua.f */
/* JADX INFO: loaded from: classes.dex */
public final class C10334f {

    /* JADX INFO: renamed from: a */
    public final SpringAnimation f41460a;

    /* JADX INFO: renamed from: b */
    public final SpringAnimation f41461b;

    /* JADX INFO: renamed from: c */
    public final List f41462c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f41463d;

    public C10334f(View view) {
        AbstractC6405j.m14278f(view, "view");
        SpringAnimation springAnimation = new SpringAnimation(view, new C6663a(this, 1));
        C7476g c7476g = new C7476g(view.getScaleX() * 1000.0f);
        c7476g.m16001a(1.0f);
        c7476g.m16002b(1500.0f);
        springAnimation.f1774u = c7476g;
        springAnimation.m1234a(new C10333e(0));
        this.f41460a = springAnimation;
        SpringAnimation springAnimation2 = new SpringAnimation(view, new C6663a(this, 2));
        C7476g c7476g2 = new C7476g(view.getScaleY() * 1000.0f);
        c7476g2.m16001a(1.0f);
        c7476g2.m16002b(1500.0f);
        springAnimation2.f1774u = c7476g2;
        springAnimation2.m1234a(new C10333e(1));
        this.f41461b = springAnimation2;
        List listM15780j = AbstractC7333p.m15780j(springAnimation, springAnimation2);
        this.f41462c = listM15780j;
        this.f41463d = new ArrayList();
        Iterator it = listM15780j.iterator();
        while (it.hasNext()) {
            ((SpringAnimation) it.next()).m1234a(new C6647q(1, this));
        }
        new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m19594a(float f11, float f12) {
        this.f41460a.m1242j(f11 * 1000.0f);
        this.f41461b.m1242j(f12 * 1000.0f);
    }

    /* JADX INFO: renamed from: b */
    public final void m19595b() {
        Iterator it = this.f41462c.iterator();
        while (it.hasNext()) {
            ((SpringAnimation) it.next()).mo1236c();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m19596c() {
        List list = this.f41462c;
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

    /* JADX INFO: renamed from: d */
    public final void m19597d(Float f11, Float f12) {
        Iterator it = this.f41462c.iterator();
        while (it.hasNext()) {
            C7476g c7476g = ((SpringAnimation) it.next()).f1774u;
            c7476g.m16001a(f11.floatValue());
            c7476g.m16002b(f12.floatValue());
        }
    }
}
