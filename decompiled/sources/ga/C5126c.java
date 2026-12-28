package ga;

import android.animation.Animator;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.model.view.BasicViewPagerAppBarView;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ga.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5126c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BasicViewPagerAppBarView f24055a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewPager2 f24056b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f24057c;

    public C5126c(BasicViewPagerAppBarView basicViewPagerAppBarView, ViewPager2 viewPager2, int i11) {
        this.f24055a = basicViewPagerAppBarView;
        this.f24056b = viewPager2;
        this.f24057c = i11;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
        BasicViewPagerAppBarView basicViewPagerAppBarView = this.f24055a;
        ViewPager2 viewPager2 = this.f24056b;
        int i11 = this.f24057c;
        basicViewPagerAppBarView.moveNextAndRemove(viewPager2, i11);
        basicViewPagerAppBarView.removeIndicator(i11);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
    }
}
