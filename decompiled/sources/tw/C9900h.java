package tw;

import androidx.fragment.app.C0436e0;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p010a9.C0178c;
import p448sw.AbstractC9559j;
import p448sw.C9552c;
import p448sw.C9558i;
import p511vw.AbstractC10811a;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10838o;
import p511vw.C10843t;
import p545x9.AbstractC11710e8;
import p545x9.AbstractC11722f8;
import pw.C8287a;
import pw.C8291b0;
import pw.C8292b1;
import pw.C8303f0;
import pw.C8314j0;
import pw.C8315k;
import pw.C8321n;
import pw.C8334t0;
import rw.C9240b;
import rw.InterfaceC9244f;

/* JADX INFO: renamed from: tw.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C9900h {

    /* JADX INFO: renamed from: a */
    public static final C10823g f40568a;

    static {
        C10823g c10823g = new C10823g();
        c10823g.m20191a(AbstractC9559j.f39249a);
        c10823g.m20191a(AbstractC9559j.f39250b);
        c10823g.m20191a(AbstractC9559j.f39251c);
        c10823g.m20191a(AbstractC9559j.f39252d);
        c10823g.m20191a(AbstractC9559j.f39253e);
        c10823g.m20191a(AbstractC9559j.f39254f);
        c10823g.m20191a(AbstractC9559j.f39255g);
        c10823g.m20191a(AbstractC9559j.f39256h);
        c10823g.m20191a(AbstractC9559j.f39257i);
        c10823g.m20191a(AbstractC9559j.f39258j);
        c10823g.m20191a(AbstractC9559j.f39259k);
        c10823g.m20191a(AbstractC9559j.f39260l);
        c10823g.m20191a(AbstractC9559j.f39261m);
        c10823g.m20191a(AbstractC9559j.f39262n);
        f40568a = c10823g;
    }

    /* JADX INFO: renamed from: a */
    public static C9897e m19130a(C8321n proto, InterfaceC9244f nameResolver, C0178c typeTable) {
        String strM15727O;
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(typeTable, "typeTable");
        C10838o constructorSignature = AbstractC9559j.f39249a;
        AbstractC6405j.m14277e(constructorSignature, "constructorSignature");
        C9552c c9552c = (C9552c) AbstractC11710e8.m20983a(proto, constructorSignature);
        String string = (c9552c == null || (c9552c.f39201b & 1) != 1) ? "<init>" : nameResolver.getString(c9552c.f39202c);
        if (c9552c == null || (c9552c.f39201b & 2) != 2) {
            List<C8292b1> list = proto.f35190e;
            AbstractC6405j.m14277e(list, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            for (C8292b1 c8292b1 : list) {
                AbstractC6405j.m14275c(c8292b1);
                String strM19134e = m19134e(AbstractC11722f8.m21011o(c8292b1, typeTable), nameResolver);
                if (strM19134e == null) {
                    return null;
                }
                arrayList.add(strM19134e);
            }
            strM15727O = AbstractC7332o.m15727O(arrayList, "", "(", ")V", null, 56);
        } else {
            strM15727O = nameResolver.getString(c9552c.f39203d);
        }
        return new C9897e(string, strM15727O);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 java.lang.String, still in use, count: 2, list:
          (r4v2 java.lang.String) from 0x0052: IF  (r4v2 java.lang.String) == (null java.lang.String)  -> B:23:0x0054 A[HIDDEN]
          (r4v2 java.lang.String) from 0x0055: PHI (r4 I:??) = (r4v2 java.lang.String), (r4v5 java.lang.String) binds: [B:22:0x0052, B:20:0x0043] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX INFO: renamed from: b */
    public static tw.C9896d m19131b(pw.C8314j0 r4, rw.InterfaceC9244f r5, p010a9.C0178c r6, boolean r7) {
        /*
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.AbstractC6405j.m14278f(r4, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.AbstractC6405j.m14278f(r5, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.AbstractC6405j.m14278f(r6, r0)
            vw.o r0 = p448sw.AbstractC9559j.f39252d
            java.lang.String r1 = "propertySignature"
            kotlin.jvm.internal.AbstractC6405j.m14277e(r0, r1)
            java.lang.Object r0 = p545x9.AbstractC11710e8.m20983a(r4, r0)
            sw.d r0 = (p448sw.C9553d) r0
            r1 = 0
            if (r0 != 0) goto L20
            goto L54
        L20:
            int r2 = r0.f39211b
            r3 = 1
            r2 = r2 & r3
            if (r2 != r3) goto L29
            sw.b r0 = r0.f39212c
            goto L2a
        L29:
            r0 = r1
        L2a:
            if (r0 != 0) goto L2f
            if (r7 == 0) goto L2f
            goto L54
        L2f:
            if (r0 == 0) goto L39
            int r7 = r0.f39193b
            r7 = r7 & r3
            if (r7 != r3) goto L39
            int r7 = r0.f39194c
            goto L3b
        L39:
            int r7 = r4.f35107f
        L3b:
            if (r0 == 0) goto L4a
            int r2 = r0.f39193b
            r3 = 2
            r2 = r2 & r3
            if (r2 != r3) goto L4a
            int r4 = r0.f39195d
            java.lang.String r4 = r5.getString(r4)
            goto L55
        L4a:
            pw.t0 r4 = p545x9.AbstractC11722f8.m21008l(r4, r6)
            java.lang.String r4 = m19134e(r4, r5)
            if (r4 != 0) goto L55
        L54:
            return r1
        L55:
            tw.d r6 = new tw.d
            java.lang.String r5 = r5.getString(r7)
            r6.<init>(r5, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: tw.C9900h.m19131b(pw.j0, rw.f, a9.c, boolean):tw.d");
    }

    /* JADX INFO: renamed from: c */
    public static C9897e m19132c(C8291b0 proto, InterfaceC9244f nameResolver, C0178c typeTable) {
        String strM167s;
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(typeTable, "typeTable");
        C10838o methodSignature = AbstractC9559j.f39250b;
        AbstractC6405j.m14277e(methodSignature, "methodSignature");
        C9552c c9552c = (C9552c) AbstractC11710e8.m20983a(proto, methodSignature);
        int i11 = (c9552c == null || (c9552c.f39201b & 1) != 1) ? proto.f34915f : c9552c.f39202c;
        if (c9552c == null || (c9552c.f39201b & 2) != 2) {
            List listM15781k = AbstractC7333p.m15781k(AbstractC11722f8.m21005i(proto, typeTable));
            List<C8292b1> list = proto.f34916h2;
            AbstractC6405j.m14277e(list, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            for (C8292b1 c8292b1 : list) {
                AbstractC6405j.m14275c(c8292b1);
                arrayList.add(AbstractC11722f8.m21011o(c8292b1, typeTable));
            }
            ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(listM15781k, arrayList);
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayListM15744f0, 10));
            Iterator it = arrayListM15744f0.iterator();
            while (it.hasNext()) {
                String strM19134e = m19134e((C8334t0) it.next(), nameResolver);
                if (strM19134e == null) {
                    return null;
                }
                arrayList2.add(strM19134e);
            }
            String strM19134e2 = m19134e(AbstractC11722f8.m21007k(proto, typeTable), nameResolver);
            if (strM19134e2 == null) {
                return null;
            }
            strM167s = AbstractC0073a.m167s(new StringBuilder(), AbstractC7332o.m15727O(arrayList2, "", "(", ")", null, 56), strM19134e2);
        } else {
            strM167s = nameResolver.getString(c9552c.f39203d);
        }
        return new C9897e(nameResolver.getString(i11), strM167s);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m19133d(C8314j0 proto) {
        AbstractC6405j.m14278f(proto, "proto");
        C9240b c9240b = AbstractC9895c.f40558a;
        Object objM20213k = proto.m20213k(AbstractC9559j.f39253e);
        AbstractC6405j.m14277e(objM20213k, "getExtension(...)");
        return c9240b.mo337d(((Number) objM20213k).intValue()).booleanValue();
    }

    /* JADX INFO: renamed from: e */
    public static String m19134e(C8334t0 c8334t0, InterfaceC9244f interfaceC9244f) {
        if (c8334t0.m17456q()) {
            return AbstractC9894b.m19128b(interfaceC9244f.mo18489a(c8334t0.f35253L));
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final Pair m19135f(String[] strArr, String[] strings) throws C10843t {
        AbstractC6405j.m14278f(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(AbstractC9893a.m19126a(strArr));
        C9898f c9898fM19136g = m19136g(byteArrayInputStream, strings);
        C8287a c8287a = C8315k.f35123z2;
        c8287a.getClass();
        C10819e c10819e = new C10819e(byteArrayInputStream);
        AbstractC10811a abstractC10811a = (AbstractC10811a) c8287a.mo17376a(c10819e, f40568a);
        try {
            c10819e.m20172a(0);
            if (abstractC10811a.mo17391b()) {
                return new Pair(c9898fM19136g, (C8315k) abstractC10811a);
            }
            C10843t c10843t = new C10843t(new C0436e0().getMessage());
            c10843t.f43168a = abstractC10811a;
            throw c10843t;
        } catch (C10843t e2) {
            e2.f43168a = abstractC10811a;
            throw e2;
        }
    }

    /* JADX INFO: renamed from: g */
    public static C9898f m19136g(ByteArrayInputStream byteArrayInputStream, String[] strArr) {
        C9558i c9558i = (C9558i) C9558i.f39241H.m20151b(byteArrayInputStream, f40568a);
        AbstractC6405j.m14277e(c9558i, "parseDelimitedFrom(...)");
        return new C9898f(c9558i, strArr);
    }

    /* JADX INFO: renamed from: h */
    public static final Pair m19137h(String[] data, String[] strings) throws C10843t {
        AbstractC6405j.m14278f(data, "data");
        AbstractC6405j.m14278f(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(AbstractC9893a.m19126a(data));
        C9898f c9898fM19136g = m19136g(byteArrayInputStream, strings);
        C8287a c8287a = C8303f0.f34991X;
        c8287a.getClass();
        C10819e c10819e = new C10819e(byteArrayInputStream);
        AbstractC10811a abstractC10811a = (AbstractC10811a) c8287a.mo17376a(c10819e, f40568a);
        try {
            c10819e.m20172a(0);
            if (abstractC10811a.mo17391b()) {
                return new Pair(c9898fM19136g, (C8303f0) abstractC10811a);
            }
            C10843t c10843t = new C10843t(new C0436e0().getMessage());
            c10843t.f43168a = abstractC10811a;
            throw c10843t;
        } catch (C10843t e2) {
            e2.f43168a = abstractC10811a;
            throw e2;
        }
    }
}
