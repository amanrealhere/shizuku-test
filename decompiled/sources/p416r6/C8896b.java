package p416r6;

import android.view.View;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Locale;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: r6.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8896b extends AbstractC8907m {

    /* JADX INFO: renamed from: a */
    public final LinearLayoutManager f37063a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8909o f37064b;

    public C8896b(C8906l c8906l) {
        this.f37063a = c8906l;
    }

    @Override // p416r6.AbstractC8907m
    /* JADX INFO: renamed from: a */
    public final void mo5072a(int i11) {
    }

    @Override // p416r6.AbstractC8907m
    /* JADX INFO: renamed from: b */
    public final void mo14210b(int i11, float f11, int i12) {
        if (this.f37064b == null) {
            return;
        }
        float f12 = -f11;
        int i13 = 0;
        while (true) {
            LinearLayoutManager linearLayoutManager = this.f37063a;
            if (i13 >= linearLayoutManager.m1987w()) {
                return;
            }
            View viewM1985v = linearLayoutManager.m1985v(i13);
            if (viewM1985v == null) {
                Locale locale = Locale.US;
                throw new IllegalStateException(AbstractC6317a.m14167k("LayoutManager returned a null child at pos ", "/", " while transforming pages", i13, linearLayoutManager.m1987w()));
            }
            this.f37064b.mo5071a(viewM1985v, (AbstractC0589d0.m1953N(viewM1985v) - i11) + f12);
            i13++;
        }
    }

    @Override // p416r6.AbstractC8907m
    /* JADX INFO: renamed from: c */
    public final void mo5073c(int i11) {
    }
}
