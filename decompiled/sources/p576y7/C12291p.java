package p576y7;

import android.graphics.PointF;
import p009a8.C0168c;
import p009a8.EnumC0167b;
import p143f9.C4679l;
import p191hb.C5390v;
import p498v7.C10702h0;

/* JADX INFO: renamed from: y7.p */
/* JADX INFO: loaded from: classes.dex */
public final class C12291p extends C4679l {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5390v f46578d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C4679l f46579e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0168c f46580f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12291p(C5390v c5390v, C4679l c4679l, C0168c c0168c) {
        super(19);
        this.f46578d = c5390v;
        this.f46579e = c4679l;
        this.f46580f = c0168c;
    }

    @Override // p143f9.C4679l
    /* JADX INFO: renamed from: F */
    public final Object mo12134F(C5390v c5390v) {
        float f11 = c5390v.f25002a;
        float f12 = c5390v.f25003b;
        String str = ((C0168c) c5390v.f25007f).f474a;
        String str2 = ((C0168c) c5390v.f25008g).f474a;
        float f13 = c5390v.f25004c;
        float f14 = c5390v.f25005d;
        float f15 = c5390v.f25006e;
        C5390v c5390v2 = this.f46578d;
        c5390v2.f25002a = f11;
        c5390v2.f25003b = f12;
        c5390v2.f25007f = str;
        c5390v2.f25008g = str2;
        c5390v2.f25004c = f13;
        c5390v2.f25005d = f14;
        c5390v2.f25006e = f15;
        String str3 = (String) ((C10702h0) this.f46579e.f22898c);
        C0168c c0168c = (C0168c) (c5390v.f25005d == 1.0f ? c5390v.f25008g : c5390v.f25007f);
        String str4 = c0168c.f475b;
        float f16 = c0168c.f476c;
        EnumC0167b enumC0167b = c0168c.f477d;
        int i11 = c0168c.f478e;
        float f17 = c0168c.f479f;
        float f18 = c0168c.f480g;
        int i12 = c0168c.f481h;
        int i13 = c0168c.f482i;
        float f19 = c0168c.f483j;
        boolean z9 = c0168c.f484k;
        PointF pointF = c0168c.f485l;
        PointF pointF2 = c0168c.f486m;
        C0168c c0168c2 = this.f46580f;
        c0168c2.f474a = str3;
        c0168c2.f475b = str4;
        c0168c2.f476c = f16;
        c0168c2.f477d = enumC0167b;
        c0168c2.f478e = i11;
        c0168c2.f479f = f17;
        c0168c2.f480g = f18;
        c0168c2.f481h = i12;
        c0168c2.f482i = i13;
        c0168c2.f483j = f19;
        c0168c2.f484k = z9;
        c0168c2.f485l = pointF;
        c0168c2.f486m = pointF2;
        return c0168c2;
    }
}
