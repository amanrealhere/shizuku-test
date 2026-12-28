package p261kb;

import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;
import p416r6.AbstractC8907m;

/* JADX INFO: renamed from: kb.o */
/* JADX INFO: loaded from: classes.dex */
public final class C6355o extends AbstractC8907m {

    /* JADX INFO: renamed from: a */
    public final WeakReference f28025a;

    /* JADX INFO: renamed from: c */
    public int f28027c = 0;

    /* JADX INFO: renamed from: b */
    public int f28026b = 0;

    public C6355o(TabLayout tabLayout) {
        this.f28025a = new WeakReference(tabLayout);
    }

    @Override // p416r6.AbstractC8907m
    /* JADX INFO: renamed from: a */
    public final void mo5072a(int i11) {
        this.f28026b = this.f28027c;
        this.f28027c = i11;
        TabLayout tabLayout = (TabLayout) this.f28025a.get();
        if (tabLayout != null) {
            tabLayout.f7192Q2 = this.f28027c;
        }
    }

    @Override // p416r6.AbstractC8907m
    /* JADX INFO: renamed from: b */
    public final void mo14210b(int i11, float f11, int i12) {
        TabLayout tabLayout = (TabLayout) this.f28025a.get();
        if (tabLayout != null) {
            int i13 = this.f28027c;
            boolean z9 = true;
            if (i13 == 2 && this.f28026b != 1) {
                z9 = false;
            }
            if (i13 == 2 && this.f28026b == 0) {
                z9 = false;
            }
            tabLayout.m3738C(i11, f11, z9, z9, false);
        }
    }

    @Override // p416r6.AbstractC8907m
    /* JADX INFO: renamed from: c */
    public final void mo5073c(int i11) {
        TabLayout tabLayout = (TabLayout) this.f28025a.get();
        if (tabLayout == null || tabLayout.getSelectedTabPosition() == i11 || i11 >= tabLayout.getTabCount()) {
            return;
        }
        int i12 = this.f28027c;
        tabLayout.m3736A(tabLayout.m3757t(i11), i12 == 0 || (i12 == 2 && this.f28026b == 0));
    }
}
