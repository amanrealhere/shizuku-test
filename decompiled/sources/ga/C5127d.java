package ga;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.model.view.ViewPagerAppBarView;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3861b;
import p111e4.C4179e;

/* JADX INFO: renamed from: ga.d */
/* JADX INFO: loaded from: classes.dex */
public final class C5127d extends C3861b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewPagerAppBarView f24058a;

    public C5127d(ViewPagerAppBarView viewPagerAppBarView) {
        this.f24058a = viewPagerAppBarView;
    }

    @Override // p083d4.C3861b
    public final void onInitializeAccessibilityNodeInfo(View host, C4179e c4179e) {
        RecyclerView.Adapter adapter;
        ViewPager2 viewpager;
        AbstractC6405j.m14278f(host, "host");
        super.onInitializeAccessibilityNodeInfo(host, c4179e);
        ViewPagerAppBarView viewPagerAppBarView = this.f24058a;
        ViewPager2 viewpager2 = viewPagerAppBarView.getViewpager();
        if (viewpager2 == null || (adapter = viewpager2.getAdapter()) == null || adapter.getItemCount() != 1 || (viewpager = viewPagerAppBarView.getViewpager()) == null || viewpager.getCurrentItem() != 0) {
            return;
        }
        c4179e.m11583f("");
    }
}
