package p413r2;

import android.graphics.Typeface;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p020av.InterfaceC0796l;
import p306m8.C7238b;
import p334o2.AbstractC7786q;
import p334o2.C7775f;
import p334o2.C7778i;
import p334o2.C7779j;
import p334o2.C7780k;
import p334o2.C7788s;

/* JADX INFO: renamed from: r2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C8826c extends AbstractC6406k implements InterfaceC0796l {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8827d f36817b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8826c(C8827d c8827d) {
        super(4);
        this.f36817b = c8827d;
    }

    @Override // p020av.InterfaceC0796l
    /* JADX INFO: renamed from: f */
    public final Object mo373f(Object obj, Object obj2, Object obj3, Object obj4) {
        int i11 = ((C7778i) obj3).f32538a;
        int i12 = ((C7779j) obj4).f32539a;
        C8827d c8827d = this.f36817b;
        C7788s c7788sM16454b = ((C7775f) c8827d.f36827e).m16454b((AbstractC7786q) obj, (C7780k) obj2, i11, i12);
        if (c7788sM16454b instanceof C7788s) {
            Object obj5 = c7788sM16454b.f32555a;
            AbstractC6405j.m14276d(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
            return (Typeface) obj5;
        }
        C7238b c7238b = new C7238b(c7788sM16454b, c8827d.f36820M);
        c8827d.f36820M = c7238b;
        Object obj6 = c7238b.f30699d;
        AbstractC6405j.m14276d(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj6;
    }
}
