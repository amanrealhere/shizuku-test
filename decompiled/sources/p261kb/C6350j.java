package p261kb;

import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;
import p368p6.InterfaceC8179e;

/* JADX INFO: renamed from: kb.j */
/* JADX INFO: loaded from: classes.dex */
public final class C6350j implements InterfaceC8179e {

    /* JADX INFO: renamed from: a */
    public final WeakReference f27990a;

    /* JADX INFO: renamed from: b */
    public int f27991b;

    /* JADX INFO: renamed from: c */
    public int f27992c;

    public C6350j(TabLayout tabLayout) {
        this.f27990a = new WeakReference(tabLayout);
    }

    @Override // p368p6.InterfaceC8179e
    /* JADX INFO: renamed from: a */
    public final void mo14193a(float f11, int i11) {
        TabLayout tabLayout = (TabLayout) this.f27990a.get();
        if (tabLayout != null) {
            int i12 = this.f27992c;
            boolean z9 = true;
            if (i12 == 2 && this.f27991b != 1) {
                z9 = false;
            }
            if (i12 == 2 && this.f27991b == 0) {
                z9 = false;
            }
            tabLayout.m3738C(i11, f11, z9, z9, false);
        }
    }

    @Override // p368p6.InterfaceC8179e
    /* JADX INFO: renamed from: b */
    public final void mo14194b(int i11) {
        this.f27991b = this.f27992c;
        this.f27992c = i11;
        TabLayout tabLayout = (TabLayout) this.f27990a.get();
        if (tabLayout != null) {
            tabLayout.f7192Q2 = this.f27992c;
        }
    }

    @Override // p368p6.InterfaceC8179e
    /* JADX INFO: renamed from: c */
    public final void mo14195c(int i11) {
        TabLayout tabLayout = (TabLayout) this.f27990a.get();
        if (tabLayout == null || tabLayout.getSelectedTabPosition() == i11 || i11 >= tabLayout.getTabCount()) {
            return;
        }
        int i12 = this.f27992c;
        tabLayout.m3736A(tabLayout.m3757t(i11), i12 == 0 || (i12 == 2 && this.f27991b == 0));
    }
}
