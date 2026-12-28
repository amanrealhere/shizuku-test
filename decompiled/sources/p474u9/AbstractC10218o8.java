package p474u9;

import java.util.ArrayList;
import java.util.Arrays;
import p031b8.C1078a;
import p031b8.C1079b;
import p048c8.C1579c;
import p142f8.AbstractC4658r;
import p142f8.C4644f;
import p142f8.C4652l;
import p171g8.AbstractC5092b;
import p171g8.C5093c;
import p188h8.AbstractC5364g;
import p214i8.C5662a;
import p498v7.C10703i;

/* JADX INFO: renamed from: u9.o8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10218o8 {
    /* JADX INFO: renamed from: a */
    public static C1078a m19483a(C5093c c5093c, C10703i c10703i) {
        return new C1078a(0, AbstractC4658r.m12106a(c5093c, c10703i, 1.0f, C4644f.f22809b, false));
    }

    /* JADX INFO: renamed from: b */
    public static C1079b m19484b(AbstractC5092b abstractC5092b, C10703i c10703i, boolean z9) {
        return new C1079b(0, AbstractC4658r.m12106a(abstractC5092b, c10703i, z9 ? AbstractC5364g.m12856c() : 1.0f, C4644f.f22810c, false));
    }

    /* JADX INFO: renamed from: c */
    public static C1078a m19485c(C5093c c5093c, C10703i c10703i, int i11) {
        C4652l c4652l = new C4652l(0);
        c4652l.f22831b = i11;
        ArrayList arrayListM12106a = AbstractC4658r.m12106a(c5093c, c10703i, 1.0f, c4652l, false);
        for (int i12 = 0; i12 < arrayListM12106a.size(); i12++) {
            C5662a c5662a = (C5662a) arrayListM12106a.get(i12);
            C1579c c1579c = (C1579c) c5662a.f25770b;
            C1579c c1579c2 = (C1579c) c5662a.f25771c;
            if (c1579c != null && c1579c2 != null) {
                float[] fArr = c1579c.f6453a;
                int length = fArr.length;
                float[] fArr2 = c1579c2.f6453a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f11 = Float.NaN;
                    int i13 = 0;
                    for (int i14 = 0; i14 < length2; i14++) {
                        float f12 = fArr3[i14];
                        if (f12 != f11) {
                            fArr3[i13] = f12;
                            i13++;
                            f11 = fArr3[i14];
                        }
                    }
                    float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i13);
                    c5662a = new C5662a(c1579c.m3449b(fArrCopyOfRange), c1579c2.m3449b(fArrCopyOfRange));
                }
            }
            arrayListM12106a.set(i12, c5662a);
        }
        return new C1078a(1, arrayListM12106a);
    }

    /* JADX INFO: renamed from: d */
    public static C1078a m19486d(C5093c c5093c, C10703i c10703i) {
        return new C1078a(2, AbstractC4658r.m12106a(c5093c, c10703i, 1.0f, C4644f.f22811d, false));
    }

    /* JADX INFO: renamed from: e */
    public static C1078a m19487e(C5093c c5093c, C10703i c10703i) {
        return new C1078a(3, AbstractC4658r.m12106a(c5093c, c10703i, AbstractC5364g.m12856c(), C4644f.f22813f, true));
    }
}
