package p416r6;

import android.R;
import androidx.viewpager2.widget.ViewPager2;
import p083d4.AbstractC3898n0;
import p111e4.C4176b;
import p20.C8114d;
import r50.C8886s;

/* JADX INFO: renamed from: r6.n */
/* JADX INFO: loaded from: classes.dex */
public final class C8908n extends AbstractC8904j {

    /* JADX INFO: renamed from: a */
    public final C8114d f37092a = new C8114d(5, this);

    /* JADX INFO: renamed from: b */
    public final C8886s f37093b = new C8886s(this);

    /* JADX INFO: renamed from: c */
    public C8900f f37094c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ViewPager2 f37095d;

    public C8908n(ViewPager2 viewPager2) {
        this.f37095d = viewPager2;
    }

    /* JADX INFO: renamed from: a */
    public final void m18181a() {
        int itemCount;
        ViewPager2 viewPager2 = this.f37095d;
        int i11 = R.id.accessibilityActionPageLeft;
        AbstractC3898n0.m11320f(viewPager2, R.id.accessibilityActionPageLeft);
        AbstractC3898n0.m11318d(viewPager2, 0);
        AbstractC3898n0.m11320f(viewPager2, R.id.accessibilityActionPageRight);
        AbstractC3898n0.m11318d(viewPager2, 0);
        AbstractC3898n0.m11320f(viewPager2, R.id.accessibilityActionPageUp);
        AbstractC3898n0.m11318d(viewPager2, 0);
        AbstractC3898n0.m11320f(viewPager2, R.id.accessibilityActionPageDown);
        AbstractC3898n0.m11318d(viewPager2, 0);
        if (viewPager2.getAdapter() == null || (itemCount = viewPager2.getAdapter().getItemCount()) == 0 || !viewPager2.f3405m2) {
            return;
        }
        int orientation = viewPager2.getOrientation();
        C8886s c8886s = this.f37093b;
        C8114d c8114d = this.f37092a;
        if (orientation != 0) {
            if (viewPager2.f3397d < itemCount - 1) {
                AbstractC3898n0.m11321g(viewPager2, new C4176b(R.id.accessibilityActionPageDown, (String) null), c8114d);
            }
            if (viewPager2.f3397d > 0) {
                AbstractC3898n0.m11321g(viewPager2, new C4176b(R.id.accessibilityActionPageUp, (String) null), c8886s);
                return;
            }
            return;
        }
        boolean z9 = viewPager2.f3411s.m1966I() == 1;
        int i12 = z9 ? 16908360 : 16908361;
        if (z9) {
            i11 = 16908361;
        }
        if (viewPager2.f3397d < itemCount - 1) {
            AbstractC3898n0.m11321g(viewPager2, new C4176b(i12, (String) null), c8114d);
        }
        if (viewPager2.f3397d > 0) {
            AbstractC3898n0.m11321g(viewPager2, new C4176b(i11, (String) null), c8886s);
        }
    }
}
