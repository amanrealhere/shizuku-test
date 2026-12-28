package p260ka;

import android.view.View;
import android.view.WindowInsetsAnimation;
import java.util.Iterator;
import java.util.List;
import p004a3.C0080h;
import p083d4.AbstractC3915v0;
import p083d4.C3896m1;
import p083d4.C3919x0;
import p117ea.AbstractC4220a;

/* JADX INFO: renamed from: ka.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6340b extends AbstractC3915v0 {

    /* JADX INFO: renamed from: b */
    public final View f27969b;

    /* JADX INFO: renamed from: c */
    public int f27970c;

    /* JADX INFO: renamed from: d */
    public int f27971d;

    /* JADX INFO: renamed from: e */
    public final int[] f27972e;

    public C6340b(View view) {
        super(0);
        this.f27972e = new int[2];
        this.f27969b = view;
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: j */
    public final void mo11342j(C3919x0 c3919x0) {
        if ((((WindowInsetsAnimation) c3919x0.f20507a.f36396b).getTypeMask() & 8) != 0) {
            this.f27969b.setTranslationY(0.0f);
        }
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: l */
    public final void mo11343l(C3919x0 c3919x0) {
        if ((((WindowInsetsAnimation) c3919x0.f20507a.f36396b).getTypeMask() & 8) != 0) {
            View view = this.f27969b;
            int[] iArr = this.f27972e;
            view.getLocationOnScreen(iArr);
            this.f27970c = iArr[1];
        }
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: m */
    public final C3896m1 mo11344m(C3896m1 c3896m1, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3919x0 c3919x0 = (C3919x0) it.next();
            if ((((WindowInsetsAnimation) c3919x0.f20507a.f36396b).getTypeMask() & 8) != 0) {
                this.f27969b.setTranslationY(AbstractC4220a.m11689c(((WindowInsetsAnimation) c3919x0.f20507a.f36396b).getInterpolatedFraction(), this.f27971d, 0));
                break;
            }
        }
        return c3896m1;
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: n */
    public final C0080h mo11345n(C3919x0 c3919x0, C0080h c0080h) {
        if ((((WindowInsetsAnimation) c3919x0.f20507a.f36396b).getTypeMask() & 8) != 0) {
            View view = this.f27969b;
            int[] iArr = this.f27972e;
            view.getLocationOnScreen(iArr);
            int i11 = this.f27970c - iArr[1];
            this.f27971d = i11;
            view.setTranslationY(i11);
        }
        return c0080h;
    }
}
