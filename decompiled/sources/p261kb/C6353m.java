package p261kb;

import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: renamed from: kb.m */
/* JADX INFO: loaded from: classes.dex */
public final class C6353m implements InterfaceC6346f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28022a;

    /* JADX INFO: renamed from: b */
    public final ViewGroup f28023b;

    public /* synthetic */ C6353m(ViewGroup viewGroup, int i11) {
        this.f28022a = i11;
        this.f28023b = viewGroup;
    }

    /* JADX INFO: renamed from: c */
    private final void m14208c(C6349i c6349i) {
    }

    /* JADX INFO: renamed from: d */
    private final void m14209d(C6349i c6349i) {
    }

    @Override // p261kb.InterfaceC6345e
    /* JADX INFO: renamed from: a */
    public final void mo5093a(C6349i c6349i) {
        int i11 = this.f28022a;
    }

    @Override // p261kb.InterfaceC6345e
    /* JADX INFO: renamed from: b */
    public final void mo5094b(C6349i c6349i) {
        switch (this.f28022a) {
            case 0:
                ((ViewPager) this.f28023b).setCurrentItem(c6349i.f27984a);
                break;
            default:
                ((ViewPager2) this.f28023b).m2129f(c6349i.f27984a, true);
                break;
        }
    }
}
