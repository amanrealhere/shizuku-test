package cd;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p193hd.C5412a;
import p193hd.C5414c;
import p610zc.AbstractC13102g0;

/* JADX INFO: renamed from: cd.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1669o0 extends AbstractC13102g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6658a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC13102g0 f6659b;

    public /* synthetic */ C1669o0(AbstractC13102g0 abstractC13102g0, int i11) {
        this.f6658a = i11;
        this.f6659b = abstractC13102g0;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        switch (this.f6658a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                c5412a.mo3506a();
                while (c5412a.mo3522y()) {
                    arrayList.add(Long.valueOf(((Number) this.f6659b.mo2771b(c5412a)).longValue()));
                }
                c5412a.mo3510j();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i11 = 0; i11 < size; i11++) {
                    atomicLongArray.set(i11, ((Long) arrayList.get(i11)).longValue());
                }
                return atomicLongArray;
            default:
                return new AtomicLong(((Number) this.f6659b.mo2771b(c5412a)).longValue());
        }
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        switch (this.f6658a) {
            case 0:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                c5414c.mo3531d();
                int length = atomicLongArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    this.f6659b.mo2772c(c5414c, Long.valueOf(atomicLongArray.get(i11)));
                }
                c5414c.mo3533j();
                break;
            default:
                this.f6659b.mo2772c(c5414c, Long.valueOf(((AtomicLong) obj).get()));
                break;
        }
    }
}
