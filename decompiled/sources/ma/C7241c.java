package ma;

import com.google.android.material.carousel.CarouselLayoutManager;
import p083d4.AbstractC3915v0;

/* JADX INFO: renamed from: ma.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7241c extends AbstractC3915v0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f30702b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ CarouselLayoutManager f30703c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7241c(CarouselLayoutManager carouselLayoutManager, int i11) {
        super(1);
        this.f30702b = i11;
        switch (i11) {
            case 1:
                this.f30703c = carouselLayoutManager;
                super(0);
                break;
            default:
                this.f30703c = carouselLayoutManager;
                break;
        }
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: b */
    public final int mo11337b() {
        switch (this.f30702b) {
            case 0:
                return this.f30703c.f2943o;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f30703c;
                return carouselLayoutManager.f2943o - carouselLayoutManager.m1968J();
        }
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: c */
    public final int mo11338c() {
        switch (this.f30702b) {
            case 0:
                return this.f30703c.m1969K();
            default:
                return 0;
        }
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: d */
    public final int mo11339d() {
        switch (this.f30702b) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = this.f30703c;
                return carouselLayoutManager.f2942n - carouselLayoutManager.m1971L();
            default:
                return this.f30703c.f2942n;
        }
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: e */
    public final int mo11340e() {
        switch (this.f30702b) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f30703c;
                if (carouselLayoutManager.m3702O0()) {
                    return carouselLayoutManager.f2942n;
                }
                return 0;
        }
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: f */
    public final int mo11341f() {
        switch (this.f30702b) {
            case 0:
                return 0;
            default:
                return this.f30703c.m1972M();
        }
    }
}
