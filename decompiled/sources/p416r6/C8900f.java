package p416r6;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: renamed from: r6.f */
/* JADX INFO: loaded from: classes.dex */
public final class C8900f extends AbstractC8905k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37085a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f37086b;

    public /* synthetic */ C8900f(int i11, Object obj) {
        this.f37085a = i11;
        this.f37086b = obj;
    }

    @Override // p416r6.AbstractC8905k, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    /* JADX INFO: renamed from: a */
    public final void mo1858a() {
        switch (this.f37085a) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.f37086b;
                viewPager2.f3398e = true;
                viewPager2.f3393V1.f37079l = true;
                break;
            default:
                ((C8908n) this.f37086b).m18181a();
                break;
        }
    }
}
