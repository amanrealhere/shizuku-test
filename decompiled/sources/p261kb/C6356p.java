package p261kb;

import af.C0254l;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.samsung.android.aidrawing.view.indicator.IndicatorDelegate;

/* JADX INFO: renamed from: kb.p */
/* JADX INFO: loaded from: classes.dex */
public final class C6356p {

    /* JADX INFO: renamed from: a */
    public final TabLayout f28028a;

    /* JADX INFO: renamed from: b */
    public final ViewPager2 f28029b;

    /* JADX INFO: renamed from: c */
    public final C0254l f28030c;

    /* JADX INFO: renamed from: d */
    public RecyclerView.Adapter f28031d;

    /* JADX INFO: renamed from: e */
    public boolean f28032e;

    public C6356p(TabLayout tabLayout, ViewPager2 viewPager2, C0254l c0254l) {
        this.f28028a = tabLayout;
        this.f28029b = viewPager2;
        this.f28030c = c0254l;
    }

    /* JADX INFO: renamed from: a */
    public final void m14211a() {
        TabLayout tabLayout = this.f28028a;
        tabLayout.m3762y();
        RecyclerView.Adapter adapter = this.f28031d;
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            for (int i11 = 0; i11 < itemCount; i11++) {
                C6349i c6349iM3760w = tabLayout.m3760w();
                c6349iM3760w.f27989f.setBackground(((IndicatorDelegate) this.f28030c.f754b).f9744c);
                tabLayout.m3748j(c6349iM3760w, false);
            }
            if (itemCount > 0) {
                int iMin = Math.min(this.f28029b.getCurrentItem(), tabLayout.getTabCount() - 1);
                if (iMin != tabLayout.getSelectedTabPosition()) {
                    tabLayout.m3736A(tabLayout.m3757t(iMin), true);
                }
            }
        }
    }
}
