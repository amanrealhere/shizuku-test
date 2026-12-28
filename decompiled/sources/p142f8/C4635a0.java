package p142f8;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;
import p009a8.C0166a;
import p048c8.C1593q;
import p143f9.C4679l;
import p171g8.AbstractC5092b;
import p171g8.EnumC5091a;
import p188h8.AbstractC5363f;

/* JADX INFO: renamed from: f8.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4635a0 implements InterfaceC4647g0 {

    /* JADX INFO: renamed from: a */
    public static final C4635a0 f22795a = new C4635a0();

    /* JADX INFO: renamed from: b */
    public static final C4679l f22796b = C4679l.m12128I("c", "v", "i", "o");

    @Override // p142f8.InterfaceC4647g0
    /* JADX INFO: renamed from: a */
    public final Object mo12093a(AbstractC5092b abstractC5092b, float f11) {
        if (abstractC5092b.mo12565y() == EnumC5091a.BEGIN_ARRAY) {
            abstractC5092b.mo12555a();
        }
        abstractC5092b.mo12556d();
        ArrayList arrayListM12102c = null;
        ArrayList arrayListM12102c2 = null;
        ArrayList arrayListM12102c3 = null;
        boolean zMo12561r = false;
        while (abstractC5092b.mo12560l()) {
            int iMo12551F = abstractC5092b.mo12551F(f22796b);
            if (iMo12551F == 0) {
                zMo12561r = abstractC5092b.mo12561r();
            } else if (iMo12551F == 1) {
                arrayListM12102c = AbstractC4656p.m12102c(abstractC5092b, f11);
            } else if (iMo12551F == 2) {
                arrayListM12102c2 = AbstractC4656p.m12102c(abstractC5092b, f11);
            } else if (iMo12551F != 3) {
                abstractC5092b.mo12552J();
                abstractC5092b.mo12553L();
            } else {
                arrayListM12102c3 = AbstractC4656p.m12102c(abstractC5092b, f11);
            }
        }
        abstractC5092b.mo12558h();
        if (abstractC5092b.mo12565y() == EnumC5091a.END_ARRAY) {
            abstractC5092b.mo12557e();
        }
        if (arrayListM12102c == null || arrayListM12102c2 == null || arrayListM12102c3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (arrayListM12102c.isEmpty()) {
            return new C1593q(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListM12102c.size();
        PointF pointF = (PointF) arrayListM12102c.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i11 = 1; i11 < size; i11++) {
            PointF pointF2 = (PointF) arrayListM12102c.get(i11);
            int i12 = i11 - 1;
            arrayList.add(new C0166a(AbstractC5363f.m12848a((PointF) arrayListM12102c.get(i12), (PointF) arrayListM12102c3.get(i12)), AbstractC5363f.m12848a(pointF2, (PointF) arrayListM12102c2.get(i11)), pointF2));
        }
        if (zMo12561r) {
            PointF pointF3 = (PointF) arrayListM12102c.get(0);
            int i13 = size - 1;
            arrayList.add(new C0166a(AbstractC5363f.m12848a((PointF) arrayListM12102c.get(i13), (PointF) arrayListM12102c3.get(i13)), AbstractC5363f.m12848a(pointF3, (PointF) arrayListM12102c2.get(0)), pointF3));
        }
        return new C1593q(pointF, zMo12561r, arrayList);
    }
}
