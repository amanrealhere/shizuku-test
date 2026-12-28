package p498v7;

import p188h8.AbstractC5363f;
import p188h8.ChoreographerFrameCallbackC5361d;

/* JADX INFO: renamed from: v7.r */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C10713r implements InterfaceC10716u {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42739a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10718w f42740b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f42741c;

    public /* synthetic */ C10713r(C10718w c10718w, float f11, int i11) {
        this.f42739a = i11;
        this.f42740b = c10718w;
        this.f42741c = f11;
    }

    @Override // p498v7.InterfaceC10716u
    public final void run() {
        switch (this.f42739a) {
            case 0:
                C10718w c10718w = this.f42740b;
                C10703i c10703i = c10718w.f42763a;
                float f11 = this.f42741c;
                if (c10703i != null) {
                    ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d = c10718w.f42764b;
                    choreographerFrameCallbackC5361d.m12847k(choreographerFrameCallbackC5361d.f24822M, AbstractC5363f.m12852e(c10703i.f42708l, c10703i.f42709m, f11));
                } else {
                    c10718w.f42780s.add(new C10713r(c10718w, f11, 0));
                }
                break;
            case 1:
                C10718w c10718w2 = this.f42740b;
                C10703i c10703i2 = c10718w2.f42763a;
                float f12 = this.f42741c;
                if (c10703i2 != null) {
                    c10718w2.m20057r((int) AbstractC5363f.m12852e(c10703i2.f42708l, c10703i2.f42709m, f12));
                } else {
                    c10718w2.f42780s.add(new C10713r(c10718w2, f12, 1));
                }
                break;
            default:
                this.f42740b.m20059t(this.f42741c);
                break;
        }
    }
}
