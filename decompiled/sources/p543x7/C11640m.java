package p543x7;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p048c8.C1588l;
import p576y7.C12292q;

/* JADX INFO: renamed from: x7.m */
/* JADX INFO: loaded from: classes.dex */
public final class C11640m implements InterfaceC11641n, InterfaceC11637j {

    /* JADX INFO: renamed from: a */
    public final Path f45098a = new Path();

    /* JADX INFO: renamed from: b */
    public final Path f45099b = new Path();

    /* JADX INFO: renamed from: c */
    public final Path f45100c = new Path();

    /* JADX INFO: renamed from: d */
    public final ArrayList f45101d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final C1588l f45102e;

    public C11640m(C1588l c1588l) {
        this.f45102e = c1588l;
    }

    /* JADX INFO: renamed from: a */
    public final void m20939a(Path.Op op2) {
        Path path = this.f45099b;
        path.reset();
        Path path2 = this.f45098a;
        path2.reset();
        ArrayList arrayList = this.f45101d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            InterfaceC11641n interfaceC11641n = (InterfaceC11641n) arrayList.get(size);
            if (interfaceC11641n instanceof C11631d) {
                C11631d c11631d = (C11631d) interfaceC11641n;
                ArrayList arrayList2 = (ArrayList) c11631d.m20932d();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path pathMo20933g = ((InterfaceC11641n) arrayList2.get(size2)).mo20933g();
                    Matrix matrixM21832e = c11631d.f45035c;
                    C12292q c12292q = c11631d.f45043k;
                    if (c12292q != null) {
                        matrixM21832e = c12292q.m21832e();
                    } else {
                        matrixM21832e.reset();
                    }
                    pathMo20933g.transform(matrixM21832e);
                    path.addPath(pathMo20933g);
                }
            } else {
                path.addPath(interfaceC11641n.mo20933g());
            }
        }
        int i11 = 0;
        InterfaceC11641n interfaceC11641n2 = (InterfaceC11641n) arrayList.get(0);
        if (interfaceC11641n2 instanceof C11631d) {
            C11631d c11631d2 = (C11631d) interfaceC11641n2;
            List listM20932d = c11631d2.m20932d();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listM20932d;
                if (i11 >= arrayList3.size()) {
                    break;
                }
                Path pathMo20933g2 = ((InterfaceC11641n) arrayList3.get(i11)).mo20933g();
                Matrix matrixM21832e2 = c11631d2.f45035c;
                C12292q c12292q2 = c11631d2.f45043k;
                if (c12292q2 != null) {
                    matrixM21832e2 = c12292q2.m21832e();
                } else {
                    matrixM21832e2.reset();
                }
                pathMo20933g2.transform(matrixM21832e2);
                path2.addPath(pathMo20933g2);
                i11++;
            }
        } else {
            path2.set(interfaceC11641n2.mo20933g());
        }
        this.f45100c.op(path2, path, op2);
    }

    @Override // p543x7.InterfaceC11630c
    /* JADX INFO: renamed from: b */
    public final void mo11383b(List list, List list2) {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f45101d;
            if (i11 >= arrayList.size()) {
                return;
            }
            ((InterfaceC11641n) arrayList.get(i11)).mo11383b(list, list2);
            i11++;
        }
    }

    @Override // p543x7.InterfaceC11637j
    /* JADX INFO: renamed from: d */
    public final void mo20938d(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC11630c interfaceC11630c = (InterfaceC11630c) listIterator.previous();
            if (interfaceC11630c instanceof InterfaceC11641n) {
                this.f45101d.add((InterfaceC11641n) interfaceC11630c);
                listIterator.remove();
            }
        }
    }

    @Override // p543x7.InterfaceC11641n
    /* JADX INFO: renamed from: g */
    public final Path mo20933g() {
        Path path = this.f45100c;
        path.reset();
        C1588l c1588l = this.f45102e;
        if (!c1588l.f6482b) {
            int i11 = AbstractC11639l.f45097a[c1588l.f6481a.ordinal()];
            if (i11 == 1) {
                int i12 = 0;
                while (true) {
                    ArrayList arrayList = this.f45101d;
                    if (i12 >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((InterfaceC11641n) arrayList.get(i12)).mo20933g());
                    i12++;
                }
            } else {
                if (i11 == 2) {
                    m20939a(Path.Op.UNION);
                    return path;
                }
                if (i11 == 3) {
                    m20939a(Path.Op.REVERSE_DIFFERENCE);
                    return path;
                }
                if (i11 == 4) {
                    m20939a(Path.Op.INTERSECT);
                    return path;
                }
                if (i11 == 5) {
                    m20939a(Path.Op.XOR);
                    return path;
                }
            }
        }
        return path;
    }
}
