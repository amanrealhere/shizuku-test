package p158fw;

import aq.C0726b0;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.reflect.KProperty;
import p201hw.C5480a;
import p271kx.C6449i;
import p271kx.C6452l;
import p358ov.AbstractC8046p;
import p522w9.AbstractC11190md;
import p564xv.C12111e;

/* JADX INFO: renamed from: fw.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4901g extends C4896b {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ KProperty[] f23344g = {AbstractC6416u.f28156a.mo14292g(new C6410o(C4901g.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: f */
    public final C6449i f23345f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4901g(C12111e c12111e, C0726b0 c11) {
        super(c11, c12111e, AbstractC8046p.f34074m);
        AbstractC6405j.m14278f(c11, "c");
        C6452l c6452l = (C6452l) ((C5480a) c11.f3519b).f25230a;
        c6452l.getClass();
        this.f23345f = new C6449i(c6452l, C4900f.f23343a);
    }

    @Override // p158fw.C4896b, sv.InterfaceC9536b
    /* JADX INFO: renamed from: b */
    public final Map mo12357b() {
        return (Map) AbstractC11190md.m20489a(this.f23345f, f23344g[0]);
    }
}
