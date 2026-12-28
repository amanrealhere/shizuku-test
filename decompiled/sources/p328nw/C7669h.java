package p328nw;

import bz.C1234h;
import cx.C3576b;
import kotlin.jvm.internal.AbstractC6405j;
import p251jx.EnumC6217j;
import p251jx.InterfaceC6218k;
import p359ow.EnumC8053b;
import p448sw.AbstractC9559j;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p511vw.C10838o;
import p532wv.C11524b;
import p545x9.AbstractC11710e8;
import p564xv.AbstractC12109d;
import p566xx.AbstractC12165o;
import pw.C8303f0;
import q00.AbstractC8471a;
import tw.C9898f;

/* JADX INFO: renamed from: nw.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C7669h implements InterfaceC6218k {

    /* JADX INFO: renamed from: a */
    public final C3576b f32125a;

    /* JADX INFO: renamed from: b */
    public final C3576b f32126b;

    /* JADX INFO: renamed from: c */
    public final C11524b f32127c;

    public C7669h(C11524b kotlinClass, C8303f0 packageProto, C9898f nameResolver, boolean z9, EnumC6217j abiStability) {
        AbstractC6405j.m14278f(kotlinClass, "kotlinClass");
        AbstractC6405j.m14278f(packageProto, "packageProto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(abiStability, "abiStability");
        C3576b c3576b = new C3576b(C3576b.m10791e(AbstractC12109d.m21542a(kotlinClass.f44556a)));
        C1234h c1234h = kotlinClass.f44557b;
        C3576b c3576bM10790c = null;
        String str = ((EnumC8053b) c1234h.f5163c) != EnumC8053b.MULTIFILE_CLASS_PART ? null : (String) c1234h.f5168h;
        if (str != null && str.length() > 0) {
            c3576bM10790c = C3576b.m10790c(str);
        }
        this.f32125a = c3576b;
        this.f32126b = c3576bM10790c;
        this.f32127c = kotlinClass;
        C10838o packageModuleName = AbstractC9559j.f39261m;
        AbstractC6405j.m14277e(packageModuleName, "packageModuleName");
        Integer num = (Integer) AbstractC11710e8.m20983a(packageProto, packageModuleName);
        if (num != null) {
            nameResolver.getString(num.intValue());
        }
    }

    /* JADX INFO: renamed from: a */
    public final C10469b m16213a() {
        C10470c c10470c;
        C3576b c3576b = this.f32125a;
        String str = c3576b.f19405a;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            c10470c = C10470c.f41883c;
            if (c10470c == null) {
                C3576b.m10788a(9);
                throw null;
            }
        } else {
            c10470c = new C10470c(str.substring(0, iLastIndexOf).replace('/', '.'));
        }
        String strM10792d = c3576b.m10792d();
        AbstractC6405j.m14277e(strM10792d, "getInternalName(...)");
        return new C10469b(c10470c, C10473f.m19773e(AbstractC12165o.m21665T('/', strM10792d, strM10792d)));
    }

    @Override // p251jx.InterfaceC6218k
    /* JADX INFO: renamed from: e */
    public final String mo14043e() {
        return AbstractC8471a.m17550k(new StringBuilder("Class '"), m16213a().m19754a().f41884a.f41887a, '\'');
    }

    public final String toString() {
        return C7669h.class.getSimpleName() + ": " + this.f32125a;
    }
}
