package p416r6;

import android.view.View;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.AbstractC0609n0;
import androidx.viewpager2.widget.ViewPager2;
import com.google.protobuf.EnumC1814f0;
import h00.AbstractC5233d0;
import p367p5.C8165v;

/* JADX INFO: renamed from: r6.p */
/* JADX INFO: loaded from: classes.dex */
public final class C8910p extends AbstractC0609n0 {

    /* JADX INFO: renamed from: c */
    public C8165v f37096c;

    /* JADX INFO: renamed from: d */
    public C8165v f37097d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ViewPager2 f37098e;

    public C8910p(ViewPager2 viewPager2) {
        this.f37098e = viewPager2;
    }

    /* JADX INFO: renamed from: d */
    public static int m18182d(View view, AbstractC5233d0 abstractC5233d0) {
        return ((abstractC5233d0.mo12691h(view) / 2) + abstractC5233d0.mo12693j(view)) - ((abstractC5233d0.mo12700q() / 2) + abstractC5233d0.mo12699p());
    }

    /* JADX INFO: renamed from: e */
    public static View m18183e(AbstractC0589d0 abstractC0589d0, AbstractC5233d0 abstractC5233d0) {
        int iM1987w = abstractC0589d0.m1987w();
        View view = null;
        if (iM1987w == 0) {
            return null;
        }
        int iMo12700q = (abstractC5233d0.mo12700q() / 2) + abstractC5233d0.mo12699p();
        int i11 = EnumC1814f0.EDITION_MAX_VALUE;
        for (int i12 = 0; i12 < iM1987w; i12++) {
            View viewM1985v = abstractC0589d0.m1985v(i12);
            int iAbs = Math.abs(((abstractC5233d0.mo12691h(viewM1985v) / 2) + abstractC5233d0.mo12693j(viewM1985v)) - iMo12700q);
            if (iAbs < i11) {
                view = viewM1985v;
                i11 = iAbs;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.AbstractC0609n0
    /* JADX INFO: renamed from: a */
    public final int[] mo2013a(AbstractC0589d0 abstractC0589d0, View view) {
        int[] iArr = new int[2];
        if (abstractC0589d0.mo1733e()) {
            iArr[0] = m18182d(view, m18184f(abstractC0589d0));
        } else {
            iArr[0] = 0;
        }
        if (abstractC0589d0.mo1735f()) {
            iArr[1] = m18182d(view, m18185g(abstractC0589d0));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC0609n0
    /* JADX INFO: renamed from: b */
    public final View mo2014b(AbstractC0589d0 abstractC0589d0) {
        Object obj = this.f37098e.f3401i2.f32546a;
        if (abstractC0589d0.mo1735f()) {
            return m18183e(abstractC0589d0, m18185g(abstractC0589d0));
        }
        if (abstractC0589d0.mo1733e()) {
            return m18183e(abstractC0589d0, m18184f(abstractC0589d0));
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC5233d0 m18184f(AbstractC0589d0 abstractC0589d0) {
        C8165v c8165v = this.f37097d;
        if (c8165v == null || ((AbstractC0589d0) c8165v.f24413b) != abstractC0589d0) {
            this.f37097d = new C8165v(abstractC0589d0, 0);
        }
        return this.f37097d;
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC5233d0 m18185g(AbstractC0589d0 abstractC0589d0) {
        C8165v c8165v = this.f37096c;
        if (c8165v == null || ((AbstractC0589d0) c8165v.f24413b) != abstractC0589d0) {
            this.f37096c = new C8165v(abstractC0589d0, 1);
        }
        return this.f37096c;
    }
}
