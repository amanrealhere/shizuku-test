package p543x7;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p009a8.C0171f;
import p040c0.C1308v0;
import p048c8.C1596t;
import p048c8.EnumC1601y;
import p087d8.AbstractC3957c;
import p143f9.C4679l;
import p188h8.AbstractC5363f;
import p498v7.C10718w;
import p498v7.InterfaceC10721z;
import p576y7.C12289n;
import p576y7.InterfaceC12276a;

/* JADX INFO: renamed from: x7.t */
/* JADX INFO: loaded from: classes.dex */
public final class C11647t implements InterfaceC11641n, InterfaceC12276a, InterfaceC11638k {

    /* JADX INFO: renamed from: b */
    public final String f45147b;

    /* JADX INFO: renamed from: c */
    public final boolean f45148c;

    /* JADX INFO: renamed from: d */
    public final C10718w f45149d;

    /* JADX INFO: renamed from: e */
    public final C12289n f45150e;

    /* JADX INFO: renamed from: f */
    public boolean f45151f;

    /* JADX INFO: renamed from: a */
    public final Path f45146a = new Path();

    /* JADX INFO: renamed from: g */
    public final C1308v0 f45152g = new C1308v0(4);

    public C11647t(C10718w c10718w, AbstractC3957c abstractC3957c, C1596t c1596t) {
        this.f45147b = c1596t.f6513a;
        this.f45148c = c1596t.f6516d;
        this.f45149d = c10718w;
        C12289n c12289n = new C12289n((List) c1596t.f6515c.f4851b);
        this.f45150e = c12289n;
        abstractC3957c.m11385d(c12289n);
        c12289n.m21809a(this);
    }

    @Override // p576y7.InterfaceC12276a
    /* JADX INFO: renamed from: a */
    public final void mo11382a() {
        this.f45151f = false;
        this.f45149d.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:12:0x002d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0039 A[SYNTHETIC] */
    @Override // p543x7.InterfaceC11630c
    /* JADX INFO: renamed from: b */
    public final void mo11383b(List list, List list2) {
        ArrayList arrayList = null;
        int i11 = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i11 >= arrayList2.size()) {
                this.f45150e.f46571m = arrayList;
                return;
            }
            InterfaceC11630c interfaceC11630c = (InterfaceC11630c) arrayList2.get(i11);
            if (interfaceC11630c instanceof C11649v) {
                C11649v c11649v = (C11649v) interfaceC11630c;
                if (c11649v.f45160c == EnumC1601y.SIMULTANEOUSLY) {
                    this.f45152g.f5413b.add(c11649v);
                    c11649v.m20941d(this);
                } else if (!(interfaceC11630c instanceof C11646s)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((C11646s) interfaceC11630c);
                }
            } else if (!(interfaceC11630c instanceof C11646s)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((C11646s) interfaceC11630c);
            }
            i11++;
        }
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: f */
    public final void mo405f(C0171f c0171f, int i11, ArrayList arrayList, C0171f c0171f2) {
        AbstractC5363f.m12853f(c0171f, i11, arrayList, c0171f2, this);
    }

    @Override // p543x7.InterfaceC11641n
    /* JADX INFO: renamed from: g */
    public final Path mo20933g() {
        boolean z9 = this.f45151f;
        C12289n c12289n = this.f45150e;
        Path path = this.f45146a;
        if (z9 && c12289n.f46545e == null) {
            return path;
        }
        path.reset();
        if (this.f45148c) {
            this.f45151f = true;
            return path;
        }
        Path path2 = (Path) c12289n.mo21814f();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f45152g.m3030c(path);
        this.f45151f = true;
        return path;
    }

    @Override // p543x7.InterfaceC11630c
    public final String getName() {
        return this.f45147b;
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: h */
    public final void mo406h(C4679l c4679l, Object obj) {
        if (obj == InterfaceC10721z.f42805K) {
            this.f45150e.m21819k(c4679l);
        }
    }
}
