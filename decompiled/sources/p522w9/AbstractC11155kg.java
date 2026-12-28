package p522w9;

import c20.AbstractC1500l;
import cx.C3576b;
import kotlin.jvm.internal.AbstractC6405j;
import p202hx.C5512w;
import p202hx.C5513x;
import p328nw.C7669h;
import p328nw.C7678q;
import p359ow.C8055d;
import p432rv.InterfaceC9216o0;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p532wv.C11524b;
import p566xx.AbstractC12172v;
import pw.EnumC8313j;
import rw.C9243e;

/* JADX INFO: renamed from: w9.kg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11155kg {
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static C11524b m20448a(AbstractC1500l container, boolean z9, boolean z11, Boolean bool, boolean z12, C8055d c8055d, C9243e metadataVersion) {
        C7669h c7669h;
        C11524b c11524b;
        C5512w c5512w;
        EnumC8313j enumC8313j;
        AbstractC6405j.m14278f(container, "container");
        InterfaceC9216o0 interfaceC9216o0 = (InterfaceC9216o0) container.f6034d;
        AbstractC6405j.m14278f(metadataVersion, "metadataVersion");
        if (z9) {
            if (bool == null) {
                throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
            }
            if (container instanceof C5512w) {
                C5512w c5512w2 = (C5512w) container;
                if (c5512w2.f25346h == EnumC8313j.INTERFACE) {
                    return AbstractC11250pg.m20530a(c8055d, c5512w2.f25345g.m19756d(C10473f.m19773e("DefaultImpls")), metadataVersion);
                }
            }
            if (bool.booleanValue() && (container instanceof C5513x)) {
                C7669h c7669h2 = interfaceC9216o0 instanceof C7669h ? (C7669h) interfaceC9216o0 : null;
                C3576b c3576b = c7669h2 != null ? c7669h2.f32126b : null;
                if (c3576b != null) {
                    String strM10792d = c3576b.m10792d();
                    AbstractC6405j.m14277e(strM10792d, "getInternalName(...)");
                    C10470c c10470c = new C10470c(AbstractC12172v.m21692m(strM10792d, '/', '.'));
                    return AbstractC11250pg.m20530a(c8055d, new C10469b(c10470c.m19761b(), c10470c.f41884a.m19768g()), metadataVersion);
                }
            }
        }
        if (z11 && (container instanceof C5512w)) {
            C5512w c5512w3 = (C5512w) container;
            if (c5512w3.f25346h == EnumC8313j.COMPANION_OBJECT && (c5512w = c5512w3.f25344f) != null && ((enumC8313j = c5512w.f25346h) == EnumC8313j.CLASS || enumC8313j == EnumC8313j.ENUM_CLASS || (z12 && (enumC8313j == EnumC8313j.INTERFACE || enumC8313j == EnumC8313j.ANNOTATION_CLASS)))) {
                InterfaceC9216o0 interfaceC9216o1 = (InterfaceC9216o0) c5512w.f6034d;
                C7678q c7678q = interfaceC9216o1 instanceof C7678q ? (C7678q) interfaceC9216o1 : null;
                if (c7678q != null) {
                    return c7678q.f32140a;
                }
            } else if (container instanceof C5513x) {
                c7669h = (C7669h) interfaceC9216o0;
                c11524b = c7669h.f32127c;
                if (c11524b == null) {
                    return AbstractC11250pg.m20530a(c8055d, c7669h.m16213a(), metadataVersion);
                }
                return c11524b;
            }
        } else if ((container instanceof C5513x) && (interfaceC9216o0 instanceof C7669h)) {
            c7669h = (C7669h) interfaceC9216o0;
            c11524b = c7669h.f32127c;
            if (c11524b == null) {
                return AbstractC11250pg.m20530a(c8055d, c7669h.m16213a(), metadataVersion);
            }
            return c11524b;
        }
        return null;
    }
}
