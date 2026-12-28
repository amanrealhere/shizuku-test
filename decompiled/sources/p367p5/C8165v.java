package p367p5;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.C0591e0;
import h00.AbstractC5233d0;

/* JADX INFO: renamed from: p5.v */
/* JADX INFO: loaded from: classes.dex */
public final class C8165v extends AbstractC5233d0 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f34534d;

    public C8165v(AbstractC0589d0 abstractC0589d0, int i11) {
        this.f34534d = i11;
        this.f24412a = Integer.MIN_VALUE;
        this.f24414c = new Rect();
        this.f24413b = abstractC0589d0;
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: g */
    public final int mo12690g(View view) {
        int iM1951F;
        int i11;
        switch (this.f34534d) {
            case 0:
                C0591e0 c0591e0 = (C0591e0) view.getLayoutParams();
                ((AbstractC0589d0) this.f24413b).getClass();
                iM1951F = AbstractC0589d0.m1951F(view);
                i11 = ((ViewGroup.MarginLayoutParams) c0591e0).rightMargin;
                break;
            default:
                C0591e0 c0591e1 = (C0591e0) view.getLayoutParams();
                ((AbstractC0589d0) this.f24413b).getClass();
                iM1951F = AbstractC0589d0.m1947A(view);
                i11 = ((ViewGroup.MarginLayoutParams) c0591e1).bottomMargin;
                break;
        }
        return iM1951F + i11;
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: h */
    public final int mo12691h(View view) {
        int iM1950E;
        int i11;
        switch (this.f34534d) {
            case 0:
                C0591e0 c0591e0 = (C0591e0) view.getLayoutParams();
                ((AbstractC0589d0) this.f24413b).getClass();
                iM1950E = AbstractC0589d0.m1950E(view) + ((ViewGroup.MarginLayoutParams) c0591e0).leftMargin;
                i11 = ((ViewGroup.MarginLayoutParams) c0591e0).rightMargin;
                break;
            default:
                C0591e0 c0591e1 = (C0591e0) view.getLayoutParams();
                ((AbstractC0589d0) this.f24413b).getClass();
                iM1950E = AbstractC0589d0.m1949D(view) + ((ViewGroup.MarginLayoutParams) c0591e1).topMargin;
                i11 = ((ViewGroup.MarginLayoutParams) c0591e1).bottomMargin;
                break;
        }
        return iM1950E + i11;
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: i */
    public final int mo12692i(View view) {
        int iM1949D;
        int i11;
        switch (this.f34534d) {
            case 0:
                C0591e0 c0591e0 = (C0591e0) view.getLayoutParams();
                ((AbstractC0589d0) this.f24413b).getClass();
                iM1949D = AbstractC0589d0.m1949D(view) + ((ViewGroup.MarginLayoutParams) c0591e0).topMargin;
                i11 = ((ViewGroup.MarginLayoutParams) c0591e0).bottomMargin;
                break;
            default:
                C0591e0 c0591e1 = (C0591e0) view.getLayoutParams();
                ((AbstractC0589d0) this.f24413b).getClass();
                iM1949D = AbstractC0589d0.m1950E(view) + ((ViewGroup.MarginLayoutParams) c0591e1).leftMargin;
                i11 = ((ViewGroup.MarginLayoutParams) c0591e1).rightMargin;
                break;
        }
        return iM1949D + i11;
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: j */
    public final int mo12693j(View view) {
        int iM1948C;
        int i11;
        switch (this.f34534d) {
            case 0:
                C0591e0 c0591e0 = (C0591e0) view.getLayoutParams();
                ((AbstractC0589d0) this.f24413b).getClass();
                iM1948C = AbstractC0589d0.m1948C(view);
                i11 = ((ViewGroup.MarginLayoutParams) c0591e0).leftMargin;
                break;
            default:
                C0591e0 c0591e1 = (C0591e0) view.getLayoutParams();
                ((AbstractC0589d0) this.f24413b).getClass();
                iM1948C = AbstractC0589d0.m1952G(view);
                i11 = ((ViewGroup.MarginLayoutParams) c0591e1).topMargin;
                break;
        }
        return iM1948C - i11;
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: k */
    public final int mo12694k() {
        switch (this.f34534d) {
            case 0:
                return ((AbstractC0589d0) this.f24413b).f2942n;
            default:
                return ((AbstractC0589d0) this.f24413b).f2943o;
        }
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: l */
    public final int mo12695l() {
        int i11;
        int iM1971L;
        switch (this.f34534d) {
            case 0:
                AbstractC0589d0 abstractC0589d0 = (AbstractC0589d0) this.f24413b;
                i11 = abstractC0589d0.f2942n;
                iM1971L = abstractC0589d0.m1971L();
                break;
            default:
                AbstractC0589d0 abstractC0589d1 = (AbstractC0589d0) this.f24413b;
                i11 = abstractC0589d1.f2943o;
                iM1971L = abstractC0589d1.m1968J();
                break;
        }
        return i11 - iM1971L;
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: m */
    public final int mo12696m() {
        switch (this.f34534d) {
            case 0:
                return ((AbstractC0589d0) this.f24413b).m1971L();
            default:
                return ((AbstractC0589d0) this.f24413b).m1968J();
        }
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: n */
    public final int mo12697n() {
        switch (this.f34534d) {
            case 0:
                return ((AbstractC0589d0) this.f24413b).f2940l;
            default:
                return ((AbstractC0589d0) this.f24413b).f2941m;
        }
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: o */
    public final int mo12698o() {
        switch (this.f34534d) {
            case 0:
                return ((AbstractC0589d0) this.f24413b).f2941m;
            default:
                return ((AbstractC0589d0) this.f24413b).f2940l;
        }
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: p */
    public final int mo12699p() {
        switch (this.f34534d) {
            case 0:
                return ((AbstractC0589d0) this.f24413b).m1969K();
            default:
                return ((AbstractC0589d0) this.f24413b).m1972M();
        }
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: q */
    public final int mo12700q() {
        int iM1969K;
        int iM1971L;
        switch (this.f34534d) {
            case 0:
                AbstractC0589d0 abstractC0589d0 = (AbstractC0589d0) this.f24413b;
                iM1969K = abstractC0589d0.f2942n - abstractC0589d0.m1969K();
                iM1971L = abstractC0589d0.m1971L();
                break;
            default:
                AbstractC0589d0 abstractC0589d1 = (AbstractC0589d0) this.f24413b;
                iM1969K = abstractC0589d1.f2943o - abstractC0589d1.m1972M();
                iM1971L = abstractC0589d1.m1968J();
                break;
        }
        return iM1969K - iM1971L;
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: s */
    public final int mo12702s(View view) {
        switch (this.f34534d) {
            case 0:
                AbstractC0589d0 abstractC0589d0 = (AbstractC0589d0) this.f24413b;
                Rect rect = (Rect) this.f24414c;
                abstractC0589d0.m1973Q(rect, view);
                return rect.right;
            default:
                AbstractC0589d0 abstractC0589d1 = (AbstractC0589d0) this.f24413b;
                Rect rect2 = (Rect) this.f24414c;
                abstractC0589d1.m1973Q(rect2, view);
                return rect2.bottom;
        }
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: t */
    public final int mo12703t(View view) {
        switch (this.f34534d) {
            case 0:
                AbstractC0589d0 abstractC0589d0 = (AbstractC0589d0) this.f24413b;
                Rect rect = (Rect) this.f24414c;
                abstractC0589d0.m1973Q(rect, view);
                return rect.left;
            default:
                AbstractC0589d0 abstractC0589d1 = (AbstractC0589d0) this.f24413b;
                Rect rect2 = (Rect) this.f24414c;
                abstractC0589d1.m1973Q(rect2, view);
                return rect2.top;
        }
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: v */
    public final void mo12705v(int i11) {
        switch (this.f34534d) {
            case 0:
                ((AbstractC0589d0) this.f24413b).mo1891V(i11);
                break;
            default:
                ((AbstractC0589d0) this.f24413b).mo1893W(i11);
                break;
        }
    }
}
