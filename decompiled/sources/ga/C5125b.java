package ga;

import com.google.android.material.appbar.model.view.BasicViewPagerAppBarView;
import p416r6.AbstractC8907m;
import p491v.C10599u2;

/* JADX INFO: renamed from: ga.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5125b extends AbstractC8907m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BasicViewPagerAppBarView f24054a;

    public C5125b(BasicViewPagerAppBarView basicViewPagerAppBarView) {
        this.f24054a = basicViewPagerAppBarView;
    }

    @Override // p416r6.AbstractC8907m
    /* JADX INFO: renamed from: c */
    public final void mo5073c(int i11) {
        C10599u2 indicator;
        BasicViewPagerAppBarView basicViewPagerAppBarView = this.f24054a;
        if (basicViewPagerAppBarView.isDeleteAnimatorRunning || (indicator = basicViewPagerAppBarView.getIndicator()) == null) {
            return;
        }
        indicator.setSelectedPosition(i11);
    }
}
