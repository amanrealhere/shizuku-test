package p336o4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import mh.RunnableC7272e;
import p005a4.AbstractC0093e;
import p005a4.C0094f;
import p005a4.C0099k;
import p005a4.C0100l;
import p457t9.C9781v;
import p474u9.AbstractC10299x;
import p545x9.AbstractC11797m;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: o4.n */
/* JADX INFO: loaded from: classes.dex */
public final class C7807n implements InterfaceC7800g {

    /* JADX INFO: renamed from: a */
    public final Context f32607a;

    /* JADX INFO: renamed from: b */
    public final C0094f f32608b;

    /* JADX INFO: renamed from: c */
    public final C9781v f32609c;

    /* JADX INFO: renamed from: d */
    public final Object f32610d = new Object();

    /* JADX INFO: renamed from: e */
    public Handler f32611e;

    /* JADX INFO: renamed from: f */
    public ThreadPoolExecutor f32612f;

    /* JADX INFO: renamed from: g */
    public ThreadPoolExecutor f32613g;

    /* JADX INFO: renamed from: h */
    public AbstractC11797m f32614h;

    public C7807n(Context context, C0094f c0094f) {
        AbstractC10299x.m19558a(context, "Context cannot be null");
        this.f32607a = context.getApplicationContext();
        this.f32608b = c0094f;
        this.f32609c = C7808o.f32615d;
    }

    @Override // p336o4.InterfaceC7800g
    /* JADX INFO: renamed from: a */
    public final void mo16532a(AbstractC11797m abstractC11797m) {
        synchronized (this.f32610d) {
            this.f32614h = abstractC11797m;
        }
        synchronized (this.f32610d) {
            try {
                if (this.f32614h == null) {
                    return;
                }
                if (this.f32612f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC7794a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f32613g = threadPoolExecutor;
                    this.f32612f = threadPoolExecutor;
                }
                this.f32612f.execute(new RunnableC7272e(7, this));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m16541b() {
        synchronized (this.f32610d) {
            try {
                this.f32614h = null;
                Handler handler = this.f32611e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f32611e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f32613g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f32612f = null;
                this.f32613g = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final C0100l m16542c() {
        try {
            C9781v c9781v = this.f32609c;
            Context context = this.f32607a;
            C0094f c0094f = this.f32608b;
            c9781v.getClass();
            C0099k c0099kM300a = AbstractC0093e.m300a(context, List.of(c0094f));
            int i11 = c0099kM300a.f267b;
            if (i11 != 0) {
                throw new RuntimeException(AbstractC8471a.m17546g(i11, "fetchFonts failed (", ")"));
            }
            C0100l[] c0100lArr = (C0100l[]) ((List) c0099kM300a.f268c).get(0);
            if (c0100lArr == null || c0100lArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return c0100lArr[0];
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("provider not found", e2);
        }
    }
}
