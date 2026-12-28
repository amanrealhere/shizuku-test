package cd;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerArray;
import p193hd.C5412a;
import p193hd.C5414c;
import p610zc.AbstractC13102g0;
import p610zc.C13117u;

/* JADX INFO: renamed from: cd.n0 */
/* JADX INFO: loaded from: classes.dex */
public class C1666n0 extends AbstractC13102g0 {
    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        ArrayList arrayList = new ArrayList();
        c5412a.mo3506a();
        while (c5412a.mo3522y()) {
            try {
                arrayList.add(Integer.valueOf(c5412a.mo3502M()));
            } catch (NumberFormatException e2) {
                throw new C13117u(e2);
            }
        }
        c5412a.mo3510j();
        int size = arrayList.size();
        AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
        for (int i11 = 0; i11 < size; i11++) {
            atomicIntegerArray.set(i11, ((Integer) arrayList.get(i11)).intValue());
        }
        return atomicIntegerArray;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
        c5414c.mo3531d();
        int length = atomicIntegerArray.length();
        for (int i11 = 0; i11 < length; i11++) {
            c5414c.mo3524L(atomicIntegerArray.get(i11));
        }
        c5414c.mo3533j();
    }
}
