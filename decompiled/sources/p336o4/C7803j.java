package p336o4;

import aq.C0726b0;
import java.util.concurrent.ThreadPoolExecutor;
import p545x9.AbstractC11797m;

/* JADX INFO: renamed from: o4.j */
/* JADX INFO: loaded from: classes.dex */
public final class C7803j extends AbstractC11797m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC11797m f32604a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ThreadPoolExecutor f32605b;

    public C7803j(AbstractC11797m abstractC11797m, ThreadPoolExecutor threadPoolExecutor) {
        this.f32604a = abstractC11797m;
        this.f32605b = threadPoolExecutor;
    }

    @Override // p545x9.AbstractC11797m
    /* JADX INFO: renamed from: a */
    public final void mo16528a(Throwable th2) {
        ThreadPoolExecutor threadPoolExecutor = this.f32605b;
        try {
            this.f32604a.mo16528a(th2);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // p545x9.AbstractC11797m
    /* JADX INFO: renamed from: b */
    public final void mo16529b(C0726b0 c0726b0) {
        ThreadPoolExecutor threadPoolExecutor = this.f32605b;
        try {
            this.f32604a.mo16529b(c0726b0);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
