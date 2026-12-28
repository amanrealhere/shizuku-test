package p202hx;

import c20.AbstractC1500l;
import kotlin.jvm.internal.AbstractC6405j;
import p010a9.C0178c;
import p432rv.InterfaceC9216o0;
import p489uw.C10469b;
import p489uw.C10470c;
import p522w9.AbstractC11400y1;
import pw.C8315k;
import pw.EnumC8313j;
import rw.AbstractC9242d;
import rw.InterfaceC9244f;

/* JADX INFO: renamed from: hx.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C5512w extends AbstractC1500l {

    /* JADX INFO: renamed from: e */
    public final C8315k f25343e;

    /* JADX INFO: renamed from: f */
    public final C5512w f25344f;

    /* JADX INFO: renamed from: g */
    public final C10469b f25345g;

    /* JADX INFO: renamed from: h */
    public final EnumC8313j f25346h;

    /* JADX INFO: renamed from: i */
    public final boolean f25347i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5512w(C8315k classProto, InterfaceC9244f nameResolver, C0178c c0178c, InterfaceC9216o0 interfaceC9216o0, C5512w c5512w) {
        super(nameResolver, c0178c, interfaceC9216o0, 1);
        AbstractC6405j.m14278f(classProto, "classProto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        this.f25343e = classProto;
        this.f25344f = c5512w;
        this.f25345g = AbstractC11400y1.m20675a(nameResolver, classProto.f35135e);
        EnumC8313j enumC8313j = (EnumC8313j) AbstractC9242d.f38139f.mo337d(classProto.f35134d);
        this.f25346h = enumC8313j == null ? EnumC8313j.CLASS : enumC8313j;
        this.f25347i = AbstractC9242d.f38140g.mo337d(classProto.f35134d).booleanValue();
        AbstractC9242d.f38141h.getClass();
    }

    @Override // c20.AbstractC1500l
    /* JADX INFO: renamed from: b */
    public final C10470c mo3342b() {
        return this.f25345g.m19754a();
    }
}
