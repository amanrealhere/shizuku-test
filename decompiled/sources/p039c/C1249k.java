package p039c;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.C0574y0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p008a7.RunnableC0129f;

/* JADX INFO: renamed from: c.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1249k extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5202b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractActivityC1250l f5203c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1249k(AbstractActivityC1250l abstractActivityC1250l, int i11) {
        super(0);
        this.f5202b = i11;
        this.f5203c = abstractActivityC1250l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f5202b) {
            case 0:
                AbstractActivityC1250l abstractActivityC1250l = this.f5203c;
                return new C0574y0(abstractActivityC1250l.getApplication(), abstractActivityC1250l, abstractActivityC1250l.getIntent() != null ? abstractActivityC1250l.getIntent().getExtras() : null);
            case 1:
                this.f5203c.reportFullyDrawn();
                return Unit.f28134a;
            case 2:
                AbstractActivityC1250l abstractActivityC1250l2 = this.f5203c;
                return new C1257s(abstractActivityC1250l2.f5218f, new C1249k(abstractActivityC1250l2, 1));
            default:
                AbstractActivityC1250l abstractActivityC1250l3 = this.f5203c;
                C1264z c1264z = new C1264z(new RunnableC1239c(abstractActivityC1250l3, 1));
                if (AbstractC6405j.m14274b(Looper.myLooper(), Looper.getMainLooper())) {
                    abstractActivityC1250l3.f5213a.mo1512a(new C1244f(c1264z, abstractActivityC1250l3));
                } else {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0129f(8, abstractActivityC1250l3, c1264z));
                }
                return c1264z;
        }
    }
}
