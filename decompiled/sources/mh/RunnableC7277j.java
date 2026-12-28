package mh;

import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScrollInjector;
import com.samsung.android.ocr.AbstractC2834b;
import mu.AbstractC7333p;

/* JADX INFO: renamed from: mh.j */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7277j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30784a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ScrollInjector f30785b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f30786c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f30787d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f30788e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f30789f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f30790s;

    public /* synthetic */ RunnableC7277j(ScrollInjector scrollInjector, float f11, float f12, float f13, float f14, long j11, int i11) {
        this.f30784a = i11;
        this.f30785b = scrollInjector;
        this.f30786c = f11;
        this.f30787d = f12;
        this.f30788e = f13;
        this.f30789f = f14;
        this.f30790s = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f30784a;
        ScrollInjector scrollInjector = this.f30785b;
        switch (i11) {
            case 0:
                float f11 = this.f30786c;
                float f12 = this.f30787d;
                float f13 = this.f30788e;
                float f14 = this.f30789f;
                long j11 = this.f30790s;
                int i12 = ScrollInjector.f11497m;
                try {
                    scrollInjector.m5870c(f11, f12, f13, f14, 3, j11);
                } catch (Throwable th2) {
                    scrollInjector.f11500c.mo6510b(AbstractC2834b.m8492i("cancel failed: ", th2.getMessage()), new Object[0]);
                    return;
                }
                break;
            case 1:
                float f15 = this.f30786c;
                float f16 = this.f30787d;
                float f17 = this.f30788e;
                float f18 = this.f30789f;
                long j12 = this.f30790s;
                int i13 = ScrollInjector.f11497m;
                try {
                    scrollInjector.m5870c(f15, f16, f17, f18, 1, j12);
                } catch (Throwable th3) {
                    scrollInjector.f11500c.mo6510b(AbstractC2834b.m8492i("end failed: ", th3.getMessage()), new Object[0]);
                    return;
                }
                break;
            case 2:
                float f19 = this.f30786c;
                float f21 = this.f30787d;
                float f22 = this.f30788e;
                float f23 = this.f30789f;
                long j13 = this.f30790s;
                int i14 = ScrollInjector.f11497m;
                try {
                    scrollInjector.m5870c(f19, f21, f22, f23, 2, j13);
                } catch (Throwable th4) {
                    scrollInjector.f11500c.mo6510b(AbstractC2834b.m8492i("update failed: ", th4.getMessage()), new Object[0]);
                    return;
                }
                break;
            default:
                float f24 = this.f30786c;
                float f25 = this.f30787d;
                float f26 = this.f30788e;
                float f27 = this.f30789f;
                long j14 = this.f30790s;
                int i15 = ScrollInjector.f11497m;
                try {
                    scrollInjector.m5872e(1, AbstractC7333p.m15779i(new ScrollInjector.TouchPoint(f24, f25, f26, f27, 0)), j14);
                } catch (Throwable th5) {
                    scrollInjector.f11500c.mo6510b(AbstractC2834b.m8492i("endMulti failed: ", th5.getMessage()), new Object[0]);
                }
                break;
        }
    }
}
