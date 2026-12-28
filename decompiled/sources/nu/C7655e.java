package nu;

import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.AbstractC3871e0;

/* JADX INFO: renamed from: nu.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C7655e extends AbstractC3871e0 implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f32083e;

    public C7655e(C7657g map, int i11) {
        this.f32083e = i11;
        AbstractC6405j.m14278f(map, "map");
        this.f20443d = map;
        this.f20441b = -1;
        this.f20442c = map.f32088H;
        m11260e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f32083e) {
            case 0:
                m11259b();
                int i11 = this.f20440a;
                C7657g c7657g = (C7657g) this.f20443d;
                if (i11 >= c7657g.f32099f) {
                    throw new NoSuchElementException();
                }
                this.f20440a = i11 + 1;
                this.f20441b = i11;
                C7656f c7656f = new C7656f(c7657g, i11);
                m11260e();
                return c7656f;
            case 1:
                m11259b();
                int i12 = this.f20440a;
                C7657g c7657g2 = (C7657g) this.f20443d;
                if (i12 >= c7657g2.f32099f) {
                    throw new NoSuchElementException();
                }
                this.f20440a = i12 + 1;
                this.f20441b = i12;
                Object obj = c7657g2.f32094a[i12];
                m11260e();
                return obj;
            default:
                m11259b();
                int i13 = this.f20440a;
                C7657g c7657g3 = (C7657g) this.f20443d;
                if (i13 >= c7657g3.f32099f) {
                    throw new NoSuchElementException();
                }
                this.f20440a = i13 + 1;
                this.f20441b = i13;
                Object[] objArr = c7657g3.f32095b;
                AbstractC6405j.m14275c(objArr);
                Object obj2 = objArr[this.f20441b];
                m11260e();
                return obj2;
        }
    }
}
