package p543x7;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import p009a8.C0171f;
import p040c0.C1308v0;
import p048c8.C1577a;
import p048c8.EnumC1601y;
import p087d8.AbstractC3957c;
import p143f9.C4679l;
import p188h8.AbstractC5363f;
import p498v7.C10718w;
import p498v7.InterfaceC10721z;
import p576y7.AbstractC12280e;
import p576y7.C12285j;
import p576y7.InterfaceC12276a;

/* JADX INFO: renamed from: x7.f */
/* JADX INFO: loaded from: classes.dex */
public final class C11633f implements InterfaceC11641n, InterfaceC12276a, InterfaceC11638k {

    /* JADX INFO: renamed from: b */
    public final String f45045b;

    /* JADX INFO: renamed from: c */
    public final C10718w f45046c;

    /* JADX INFO: renamed from: d */
    public final C12285j f45047d;

    /* JADX INFO: renamed from: e */
    public final AbstractC12280e f45048e;

    /* JADX INFO: renamed from: f */
    public final C1577a f45049f;

    /* JADX INFO: renamed from: h */
    public boolean f45051h;

    /* JADX INFO: renamed from: a */
    public final Path f45044a = new Path();

    /* JADX INFO: renamed from: g */
    public final C1308v0 f45050g = new C1308v0(4);

    public C11633f(C10718w c10718w, AbstractC3957c abstractC3957c, C1577a c1577a) {
        this.f45045b = c1577a.f6448a;
        this.f45046c = c10718w;
        AbstractC12280e abstractC12280eMo2684u0 = c1577a.f6450c.mo2684u0();
        this.f45047d = (C12285j) abstractC12280eMo2684u0;
        AbstractC12280e abstractC12280eMo2684u1 = c1577a.f6449b.mo2684u0();
        this.f45048e = abstractC12280eMo2684u1;
        this.f45049f = c1577a;
        abstractC3957c.m11385d(abstractC12280eMo2684u0);
        abstractC3957c.m11385d(abstractC12280eMo2684u1);
        abstractC12280eMo2684u0.m21809a(this);
        abstractC12280eMo2684u1.m21809a(this);
    }

    @Override // p576y7.InterfaceC12276a
    /* JADX INFO: renamed from: a */
    public final void mo11382a() {
        this.f45051h = false;
        this.f45046c.invalidateSelf();
    }

    @Override // p543x7.InterfaceC11630c
    /* JADX INFO: renamed from: b */
    public final void mo11383b(List list, List list2) {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i11 >= arrayList.size()) {
                return;
            }
            InterfaceC11630c interfaceC11630c = (InterfaceC11630c) arrayList.get(i11);
            if (interfaceC11630c instanceof C11649v) {
                C11649v c11649v = (C11649v) interfaceC11630c;
                if (c11649v.f45160c == EnumC1601y.SIMULTANEOUSLY) {
                    this.f45050g.f5413b.add(c11649v);
                    c11649v.m20941d(this);
                }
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
        boolean z9 = this.f45051h;
        Path path = this.f45044a;
        if (z9) {
            return path;
        }
        path.reset();
        C1577a c1577a = this.f45049f;
        if (c1577a.f6452e) {
            this.f45051h = true;
            return path;
        }
        PointF pointF = (PointF) this.f45047d.mo21814f();
        float f11 = pointF.x / 2.0f;
        float f12 = pointF.y / 2.0f;
        float f13 = f11 * 0.55228f;
        float f14 = f12 * 0.55228f;
        path.reset();
        if (c1577a.f6451d) {
            float f15 = -f12;
            path.moveTo(0.0f, f15);
            float f16 = 0.0f - f13;
            float f17 = -f11;
            float f18 = 0.0f - f14;
            path.cubicTo(f16, f15, f17, f18, f17, 0.0f);
            float f19 = f14 + 0.0f;
            path.cubicTo(f17, f19, f16, f12, 0.0f, f12);
            float f21 = f13 + 0.0f;
            path.cubicTo(f21, f12, f11, f19, f11, 0.0f);
            path.cubicTo(f11, f18, f21, f15, 0.0f, f15);
        } else {
            float f22 = -f12;
            path.moveTo(0.0f, f22);
            float f23 = f13 + 0.0f;
            float f24 = 0.0f - f14;
            path.cubicTo(f23, f22, f11, f24, f11, 0.0f);
            float f25 = f14 + 0.0f;
            path.cubicTo(f11, f25, f23, f12, 0.0f, f12);
            float f26 = 0.0f - f13;
            float f27 = -f11;
            path.cubicTo(f26, f12, f27, f25, f27, 0.0f);
            path.cubicTo(f27, f24, f26, f22, 0.0f, f22);
        }
        PointF pointF2 = (PointF) this.f45048e.mo21814f();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.f45050g.m3030c(path);
        this.f45051h = true;
        return path;
    }

    @Override // p543x7.InterfaceC11630c
    public final String getName() {
        return this.f45045b;
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: h */
    public final void mo406h(C4679l c4679l, Object obj) {
        if (obj == InterfaceC10721z.f42811f) {
            this.f45047d.m21819k(c4679l);
        } else if (obj == InterfaceC10721z.f42814i) {
            this.f45048e.m21819k(c4679l);
        }
    }
}
