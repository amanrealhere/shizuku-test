package p463ty;

import com.samsung.android.sdk.cover.ScoverState;
import g10.C5031p;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6868q;
import lu.C6870s;
import lu.C6872u;
import lu.C6875x;
import p004a3.AbstractC0073a;
import p191hb.C5374f;
import p545x9.AbstractC11721f7;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12560od;
import py.InterfaceC8354g;
import sy.AbstractC9564c;

/* JADX INFO: renamed from: ty.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C9909h extends AbstractC11721f7 {

    /* JADX INFO: renamed from: a */
    public final C5031p f40582a;

    /* JADX INFO: renamed from: b */
    public final C5374f f40583b;

    public C9909h(C5031p c5031p, AbstractC9564c json) {
        AbstractC6405j.m14278f(json, "json");
        this.f40582a = c5031p;
        this.f40583b = json.f39265b;
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: B */
    public final int mo17878B(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: a */
    public final C5374f mo17880a() {
        return this.f40583b;
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: n */
    public final int mo17913n() {
        C5031p c5031p = this.f40582a;
        String strM12508t = c5031p.m12508t();
        try {
            AbstractC6405j.m14278f(strM12508t, "<this>");
            C6870s c6870sM22082a = AbstractC12560od.m22082a(strM12508t);
            if (c6870sM22082a != null) {
                return c6870sM22082a.f29843a;
            }
            AbstractC12172v.m21688i(strM12508t);
            throw null;
        } catch (IllegalArgumentException unused) {
            C5031p.m12479z(c5031p, AbstractC0073a.m155g('\'', "Failed to parse type 'UInt' for input '", strM12508t), 0, null, 6);
            throw null;
        }
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: p */
    public final long mo17915p() {
        C5031p c5031p = this.f40582a;
        String strM12508t = c5031p.m12508t();
        try {
            AbstractC6405j.m14278f(strM12508t, "<this>");
            C6872u c6872uM22083b = AbstractC12560od.m22083b(strM12508t);
            if (c6872uM22083b != null) {
                return c6872uM22083b.f29845a;
            }
            AbstractC12172v.m21688i(strM12508t);
            throw null;
        } catch (IllegalArgumentException unused) {
            C5031p.m12479z(c5031p, AbstractC0073a.m155g('\'', "Failed to parse type 'ULong' for input '", strM12508t), 0, null, 6);
            throw null;
        }
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: w */
    public final byte mo17919w() {
        C6868q c6868q;
        C5031p c5031p = this.f40582a;
        String strM12508t = c5031p.m12508t();
        try {
            AbstractC6405j.m14278f(strM12508t, "<this>");
            C6870s c6870sM22082a = AbstractC12560od.m22082a(strM12508t);
            if (c6870sM22082a != null) {
                int i11 = c6870sM22082a.f29843a;
                c6868q = Integer.compareUnsigned(i11, ScoverState.TYPE_NFC_SMART_COVER) > 0 ? null : new C6868q((byte) i11);
            }
            if (c6868q != null) {
                return c6868q.f29841a;
            }
            AbstractC12172v.m21688i(strM12508t);
            throw null;
        } catch (IllegalArgumentException unused) {
            C5031p.m12479z(c5031p, AbstractC0073a.m155g('\'', "Failed to parse type 'UByte' for input '", strM12508t), 0, null, 6);
            throw null;
        }
    }

    @Override // p545x9.AbstractC11721f7, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: z */
    public final short mo17920z() {
        C6875x c6875x;
        C5031p c5031p = this.f40582a;
        String strM12508t = c5031p.m12508t();
        try {
            AbstractC6405j.m14278f(strM12508t, "<this>");
            C6870s c6870sM22082a = AbstractC12560od.m22082a(strM12508t);
            if (c6870sM22082a != null) {
                int i11 = c6870sM22082a.f29843a;
                c6875x = Integer.compareUnsigned(i11, 65535) > 0 ? null : new C6875x((short) i11);
            }
            if (c6875x != null) {
                return c6875x.f29848a;
            }
            AbstractC12172v.m21688i(strM12508t);
            throw null;
        } catch (IllegalArgumentException unused) {
            C5031p.m12479z(c5031p, AbstractC0073a.m155g('\'', "Failed to parse type 'UShort' for input '", strM12508t), 0, null, 6);
            throw null;
        }
    }
}
