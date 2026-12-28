package p367p5;

import android.view.View;
import com.samsung.android.ocr.AbstractC2834b;
import h00.AbstractC5233d0;

/* JADX INFO: renamed from: p5.p */
/* JADX INFO: loaded from: classes.dex */
public final class C8153p {

    /* JADX INFO: renamed from: a */
    public AbstractC5233d0 f34473a;

    /* JADX INFO: renamed from: b */
    public int f34474b;

    /* JADX INFO: renamed from: c */
    public int f34475c;

    /* JADX INFO: renamed from: d */
    public boolean f34476d;

    /* JADX INFO: renamed from: e */
    public boolean f34477e;

    public C8153p() {
        m17275d();
    }

    /* JADX INFO: renamed from: a */
    public final void m17272a() {
        this.f34475c = this.f34476d ? this.f34473a.mo12695l() : this.f34473a.mo12699p();
    }

    /* JADX INFO: renamed from: b */
    public final void m17273b(View view, int i11) {
        if (this.f34476d) {
            this.f34475c = this.f34473a.m12701r() + this.f34473a.mo12690g(view);
        } else {
            this.f34475c = this.f34473a.mo12693j(view);
        }
        this.f34474b = i11;
    }

    /* JADX INFO: renamed from: c */
    public final void m17274c(View view, int i11) {
        int iM12701r = this.f34473a.m12701r();
        if (iM12701r >= 0) {
            m17273b(view, i11);
            return;
        }
        this.f34474b = i11;
        if (!this.f34476d) {
            int iMo12693j = this.f34473a.mo12693j(view);
            int iMo12699p = iMo12693j - this.f34473a.mo12699p();
            this.f34475c = iMo12693j;
            if (iMo12699p > 0) {
                int iMo12695l = (this.f34473a.mo12695l() - Math.min(0, (this.f34473a.mo12695l() - iM12701r) - this.f34473a.mo12690g(view))) - (this.f34473a.mo12691h(view) + iMo12693j);
                if (iMo12695l < 0) {
                    this.f34475c -= Math.min(iMo12699p, -iMo12695l);
                    return;
                }
                return;
            }
            return;
        }
        int iMo12695l2 = (this.f34473a.mo12695l() - iM12701r) - this.f34473a.mo12690g(view);
        this.f34475c = this.f34473a.mo12695l() - iMo12695l2;
        if (iMo12695l2 > 0) {
            int iMo12691h = this.f34475c - this.f34473a.mo12691h(view);
            int iMo12699p2 = this.f34473a.mo12699p();
            int iMin = iMo12691h - (Math.min(this.f34473a.mo12693j(view) - iMo12699p2, 0) + iMo12699p2);
            if (iMin < 0) {
                this.f34475c = Math.min(iMo12695l2, -iMin) + this.f34475c;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m17275d() {
        this.f34474b = -1;
        this.f34475c = Integer.MIN_VALUE;
        this.f34476d = false;
        this.f34477e = false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnchorInfo{mPosition=");
        sb2.append(this.f34474b);
        sb2.append(", mCoordinate=");
        sb2.append(this.f34475c);
        sb2.append(", mLayoutFromEnd=");
        sb2.append(this.f34476d);
        sb2.append(", mValid=");
        return AbstractC2834b.m8497n(sb2, this.f34477e, '}');
    }
}
