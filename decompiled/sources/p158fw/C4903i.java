package p158fw;

import aq.C0726b0;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.reflect.KProperty;
import p086d7.C3950h;
import p201hw.C5480a;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p358ov.AbstractC8046p;
import p522w9.AbstractC11190md;
import p564xv.C12111e;

/* JADX INFO: renamed from: fw.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C4903i extends C4896b {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ KProperty[] f23349g = {AbstractC6416u.f28156a.mo14292g(new C6410o(C4903i.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: f */
    public final C6449i f23350f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4903i(C12111e annotation, C0726b0 c11) {
        super(c11, annotation, AbstractC8046p.f34084w);
        AbstractC6405j.m14278f(annotation, "annotation");
        AbstractC6405j.m14278f(c11, "c");
        InterfaceC6456p interfaceC6456p = ((C5480a) c11.f3519b).f25230a;
        C3950h c3950h = new C3950h(5, this);
        C6452l c6452l = (C6452l) interfaceC6456p;
        c6452l.getClass();
        this.f23350f = new C6449i(c6452l, c3950h);
    }

    @Override // p158fw.C4896b, sv.InterfaceC9536b
    /* JADX INFO: renamed from: b */
    public final Map mo12357b() {
        return (Map) AbstractC11190md.m20489a(this.f23350f, f23349g[0]);
    }
}
