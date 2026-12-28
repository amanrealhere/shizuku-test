package p040c0;

import android.graphics.Path;
import az.C0948c;
import java.util.ArrayList;
import mu.AbstractC7333p;
import p188h8.AbstractC5364g;
import p200hv.C5478g;
import p200hv.C5479h;
import p456t7.C9759a;
import p522w9.AbstractC11346v1;
import p543x7.C11649v;

/* JADX INFO: renamed from: c0.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1308v0 implements InterfaceC1303t {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5412a;

    /* JADX INFO: renamed from: b */
    public ArrayList f5413b;

    public C1308v0(int i11) {
        this.f5412a = i11;
        switch (i11) {
            case 2:
                this.f5413b = new ArrayList();
                break;
            case 3:
                break;
            case 4:
                this.f5413b = new ArrayList();
                break;
            default:
                this.f5413b = new ArrayList();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m3028a(C9759a c9759a) {
        this.f5413b.add(c9759a);
    }

    /* JADX INFO: renamed from: b */
    public void m3029b(Object obj, String str) {
        this.f5413b.add(str + "=" + obj);
    }

    /* JADX INFO: renamed from: c */
    public void m3030c(Path path) {
        ArrayList arrayList = this.f5413b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C11649v c11649v = (C11649v) arrayList.get(size);
            C0948c c0948c = AbstractC5364g.f24836a;
            if (c11649v != null && !c11649v.f45158a) {
                AbstractC5364g.m12854a(c11649v.f45161d.m21823l() / 100.0f, c11649v.f45162e.m21823l() / 100.0f, c11649v.f45163f.m21823l() / 360.0f, path);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public C9759a m3031d(int i11) {
        return (C9759a) this.f5413b.get(i11);
    }

    @Override // p040c0.InterfaceC1303t
    public InterfaceC1268b0 get(int i11) {
        return (C1270c0) this.f5413b.get(i11);
    }

    public String toString() {
        int i11;
        switch (this.f5412a) {
            case 1:
                return this.f5413b.toString();
            case 2:
            default:
                return super.toString();
            case 3:
                ArrayList arrayList = this.f5413b;
                StringBuffer stringBuffer = new StringBuffer();
                for (int i12 = 1; i12 < arrayList.size(); i12++) {
                    stringBuffer.append(m3031d(i12));
                    if (i12 < arrayList.size() - 1 && ((i11 = m3031d(i12 + 1).f40132b) == 1 || i11 == 2)) {
                        stringBuffer.append('/');
                    }
                }
                return stringBuffer.toString();
        }
    }

    public C1308v0(float f11, AbstractC1301s abstractC1301s) {
        this.f5412a = 0;
        C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, abstractC1301s.mo3024b());
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g, 10));
        C5478g it = c5479hM20600g.iterator();
        while (it.f25227c) {
            arrayList.add(new C1270c0(f11, abstractC1301s.mo3023a(it.nextInt())));
        }
        this.f5413b = arrayList;
    }
}
