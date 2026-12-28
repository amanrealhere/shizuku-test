package p543x7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p009a8.C0171f;
import p009a8.InterfaceC0172g;
import p031b8.C1082e;
import p048c8.C1595s;
import p048c8.InterfaceC1578b;
import p087d8.AbstractC3957c;
import p087d8.C3967m;
import p143f9.C4679l;
import p188h8.AbstractC5364g;
import p498v7.C10703i;
import p498v7.C10718w;
import p576y7.AbstractC12280e;
import p576y7.C12292q;
import p576y7.InterfaceC12276a;

/* JADX INFO: renamed from: x7.d */
/* JADX INFO: loaded from: classes.dex */
public final class C11631d implements InterfaceC11632e, InterfaceC11641n, InterfaceC12276a, InterfaceC0172g {

    /* JADX INFO: renamed from: a */
    public final C3967m f45033a;

    /* JADX INFO: renamed from: b */
    public final RectF f45034b;

    /* JADX INFO: renamed from: c */
    public final Matrix f45035c;

    /* JADX INFO: renamed from: d */
    public final Path f45036d;

    /* JADX INFO: renamed from: e */
    public final RectF f45037e;

    /* JADX INFO: renamed from: f */
    public final String f45038f;

    /* JADX INFO: renamed from: g */
    public final boolean f45039g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f45040h;

    /* JADX INFO: renamed from: i */
    public final C10718w f45041i;

    /* JADX INFO: renamed from: j */
    public ArrayList f45042j;

    /* JADX INFO: renamed from: k */
    public final C12292q f45043k;

    public C11631d(C10718w c10718w, AbstractC3957c abstractC3957c, C1595s c1595s, C10703i c10703i) {
        C1082e c1082e;
        String str = c1595s.f6510a;
        boolean z9 = c1595s.f6512c;
        List list = c1595s.f6511b;
        ArrayList arrayList = new ArrayList(list.size());
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            InterfaceC11630c interfaceC11630cMo2694a = ((InterfaceC1578b) list.get(i12)).mo2694a(c10718w, c10703i, abstractC3957c);
            if (interfaceC11630cMo2694a != null) {
                arrayList.add(interfaceC11630cMo2694a);
            }
        }
        while (true) {
            if (i11 >= list.size()) {
                c1082e = null;
                break;
            }
            InterfaceC1578b interfaceC1578b = (InterfaceC1578b) list.get(i11);
            if (interfaceC1578b instanceof C1082e) {
                c1082e = (C1082e) interfaceC1578b;
                break;
            }
            i11++;
        }
        this(c10718w, abstractC3957c, str, z9, arrayList, c1082e);
    }

    @Override // p576y7.InterfaceC12276a
    /* JADX INFO: renamed from: a */
    public final void mo11382a() {
        this.f45041i.invalidateSelf();
    }

    @Override // p543x7.InterfaceC11630c
    /* JADX INFO: renamed from: b */
    public final void mo11383b(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.f45040h;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            InterfaceC11630c interfaceC11630c = (InterfaceC11630c) arrayList.get(size2);
            interfaceC11630c.mo11383b(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(interfaceC11630c);
        }
    }

    @Override // p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: c */
    public final void mo11384c(RectF rectF, Matrix matrix, boolean z9) {
        Matrix matrix2 = this.f45035c;
        matrix2.set(matrix);
        C12292q c12292q = this.f45043k;
        if (c12292q != null) {
            matrix2.preConcat(c12292q.m21832e());
        }
        RectF rectF2 = this.f45037e;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.f45040h;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            InterfaceC11630c interfaceC11630c = (InterfaceC11630c) arrayList.get(size);
            if (interfaceC11630c instanceof InterfaceC11632e) {
                ((InterfaceC11632e) interfaceC11630c).mo11384c(rectF2, matrix2, z9);
                rectF.union(rectF2);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final List m20932d() {
        if (this.f45042j == null) {
            this.f45042j = new ArrayList();
            int i11 = 0;
            while (true) {
                ArrayList arrayList = this.f45040h;
                if (i11 >= arrayList.size()) {
                    break;
                }
                InterfaceC11630c interfaceC11630c = (InterfaceC11630c) arrayList.get(i11);
                if (interfaceC11630c instanceof InterfaceC11641n) {
                    this.f45042j.add((InterfaceC11641n) interfaceC11630c);
                }
                i11++;
            }
        }
        return this.f45042j;
    }

    @Override // p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: e */
    public final void mo11386e(Canvas canvas, Matrix matrix, int i11) {
        if (this.f45039g) {
            return;
        }
        Matrix matrix2 = this.f45035c;
        matrix2.set(matrix);
        C12292q c12292q = this.f45043k;
        if (c12292q != null) {
            matrix2.preConcat(c12292q.m21832e());
            AbstractC12280e abstractC12280e = c12292q.f46590j;
            i11 = (int) (((((abstractC12280e == null ? 100 : ((Integer) abstractC12280e.mo21814f()).intValue()) / 100.0f) * i11) / 255.0f) * 255.0f);
        }
        boolean z9 = this.f45041i.f42773l2;
        boolean z11 = false;
        ArrayList arrayList = this.f45040h;
        if (z9) {
            int i12 = 0;
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                if ((arrayList.get(i13) instanceof InterfaceC11632e) && (i12 = i12 + 1) >= 2) {
                    if (i11 == 255) {
                        break;
                    }
                    z11 = true;
                    break;
                }
            }
        }
        if (z11) {
            RectF rectF = this.f45034b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            mo11384c(rectF, matrix2, true);
            C3967m c3967m = this.f45033a;
            c3967m.setAlpha(i11);
            AbstractC5364g.m12858e(canvas, rectF, c3967m);
        }
        if (z11) {
            i11 = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof InterfaceC11632e) {
                ((InterfaceC11632e) obj).mo11386e(canvas, matrix2, i11);
            }
        }
        if (z11) {
            canvas.restore();
        }
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: f */
    public final void mo405f(C0171f c0171f, int i11, ArrayList arrayList, C0171f c0171f2) {
        String str = this.f45038f;
        if (!c0171f.m403c(i11, str) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            C0171f c0171f3 = new C0171f(c0171f2);
            c0171f3.f497a.add(str);
            if (c0171f.m401a(i11, str)) {
                C0171f c0171f4 = new C0171f(c0171f3);
                c0171f4.f498b = this;
                arrayList.add(c0171f4);
            }
            c0171f2 = c0171f3;
        }
        if (!c0171f.m404d(i11, str)) {
            return;
        }
        int iM402b = c0171f.m402b(i11, str) + i11;
        int i12 = 0;
        while (true) {
            ArrayList arrayList2 = this.f45040h;
            if (i12 >= arrayList2.size()) {
                return;
            }
            InterfaceC11630c interfaceC11630c = (InterfaceC11630c) arrayList2.get(i12);
            if (interfaceC11630c instanceof InterfaceC0172g) {
                ((InterfaceC0172g) interfaceC11630c).mo405f(c0171f, iM402b, arrayList, c0171f2);
            }
            i12++;
        }
    }

    @Override // p543x7.InterfaceC11641n
    /* JADX INFO: renamed from: g */
    public final Path mo20933g() {
        Matrix matrix = this.f45035c;
        matrix.reset();
        C12292q c12292q = this.f45043k;
        if (c12292q != null) {
            matrix.set(c12292q.m21832e());
        }
        Path path = this.f45036d;
        path.reset();
        if (!this.f45039g) {
            ArrayList arrayList = this.f45040h;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                InterfaceC11630c interfaceC11630c = (InterfaceC11630c) arrayList.get(size);
                if (interfaceC11630c instanceof InterfaceC11641n) {
                    path.addPath(((InterfaceC11641n) interfaceC11630c).mo20933g(), matrix);
                }
            }
        }
        return path;
    }

    @Override // p543x7.InterfaceC11630c
    public final String getName() {
        throw null;
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: h */
    public final void mo406h(C4679l c4679l, Object obj) {
        C12292q c12292q = this.f45043k;
        if (c12292q != null) {
            c12292q.m21830c(c4679l, obj);
        }
    }

    public C11631d(C10718w c10718w, AbstractC3957c abstractC3957c, String str, boolean z9, ArrayList arrayList, C1082e c1082e) {
        this.f45033a = new C3967m();
        this.f45034b = new RectF();
        this.f45035c = new Matrix();
        this.f45036d = new Path();
        this.f45037e = new RectF();
        this.f45038f = str;
        this.f45041i = c10718w;
        this.f45039g = z9;
        this.f45040h = arrayList;
        if (c1082e != null) {
            C12292q c12292q = new C12292q(c1082e);
            this.f45043k = c12292q;
            c12292q.m21828a(abstractC3957c);
            c12292q.m21829b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            InterfaceC11630c interfaceC11630c = (InterfaceC11630c) arrayList.get(size);
            if (interfaceC11630c instanceof InterfaceC11637j) {
                arrayList2.add((InterfaceC11637j) interfaceC11630c);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((InterfaceC11637j) arrayList2.get(size2)).mo20938d(arrayList.listIterator(arrayList.size()));
        }
    }
}
