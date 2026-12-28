package az;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import cz.C3585a;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.AbstractC6405j;
import okhttp3.Response;
import p227iz.AbstractC5901b;
import p227iz.C5917r;
import p244jq.C6181a;
import p457t9.AbstractC9779t;
import p504vm.C10762a;
import p513vy.AbstractC10860e0;
import p513vy.AbstractC10866h0;
import p513vy.AbstractC10876o;
import p513vy.C10862f0;
import p513vy.C10880s;
import p513vy.InterfaceC10883v;
import p522w9.AbstractC11229oe;
import p535wy.AbstractC11571b;
import p624zy.C13219d;
import p624zy.C13224i;
import p624zy.C13226k;

/* JADX INFO: renamed from: az.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C0947b implements InterfaceC10883v {

    /* JADX INFO: renamed from: a */
    public final boolean f4006a;

    public C0947b(boolean z9) {
        this.f4006a = z9;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0165 A[Catch: IOException -> 0x0105, TryCatch #8 {IOException -> 0x0105, blocks: (B:80:0x00f7, B:82:0x0100, B:85:0x0108, B:93:0x012b, B:95:0x0134, B:96:0x0137, B:97:0x014b, B:101:0x0158, B:103:0x0173, B:105:0x0183, B:112:0x019c, B:114:0x01a0, B:118:0x01ad, B:120:0x01c0, B:122:0x01ca, B:123:0x01d4, B:107:0x018d, B:102:0x0165), top: B:145:0x00f7 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x018d A[Catch: IOException -> 0x0105, TryCatch #8 {IOException -> 0x0105, blocks: (B:80:0x00f7, B:82:0x0100, B:85:0x0108, B:93:0x012b, B:95:0x0134, B:96:0x0137, B:97:0x014b, B:101:0x0158, B:103:0x0173, B:105:0x0183, B:112:0x019c, B:114:0x01a0, B:118:0x01ad, B:120:0x01c0, B:122:0x01ca, B:123:0x01d4, B:107:0x018d, B:102:0x0165), top: B:145:0x00f7 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x019c A[Catch: IOException -> 0x0105, TryCatch #8 {IOException -> 0x0105, blocks: (B:80:0x00f7, B:82:0x0100, B:85:0x0108, B:93:0x012b, B:95:0x0134, B:96:0x0137, B:97:0x014b, B:101:0x0158, B:103:0x0173, B:105:0x0183, B:112:0x019c, B:114:0x01a0, B:118:0x01ad, B:120:0x01c0, B:122:0x01ca, B:123:0x01d4, B:107:0x018d, B:102:0x0165), top: B:145:0x00f7 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01a0 A[Catch: IOException -> 0x0105, TryCatch #8 {IOException -> 0x0105, blocks: (B:80:0x00f7, B:82:0x0100, B:85:0x0108, B:93:0x012b, B:95:0x0134, B:96:0x0137, B:97:0x014b, B:101:0x0158, B:103:0x0173, B:105:0x0183, B:112:0x019c, B:114:0x01a0, B:118:0x01ad, B:120:0x01c0, B:122:0x01ca, B:123:0x01d4, B:107:0x018d, B:102:0x0165), top: B:145:0x00f7 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ad A[Catch: IOException -> 0x0105, TryCatch #8 {IOException -> 0x0105, blocks: (B:80:0x00f7, B:82:0x0100, B:85:0x0108, B:93:0x012b, B:95:0x0134, B:96:0x0137, B:97:0x014b, B:101:0x0158, B:103:0x0173, B:105:0x0183, B:112:0x019c, B:114:0x01a0, B:118:0x01ad, B:120:0x01c0, B:122:0x01ca, B:123:0x01d4, B:107:0x018d, B:102:0x0165), top: B:145:0x00f7 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01c0 A[Catch: IOException -> 0x0105, TryCatch #8 {IOException -> 0x0105, blocks: (B:80:0x00f7, B:82:0x0100, B:85:0x0108, B:93:0x012b, B:95:0x0134, B:96:0x0137, B:97:0x014b, B:101:0x0158, B:103:0x0173, B:105:0x0183, B:112:0x019c, B:114:0x01a0, B:118:0x01ad, B:120:0x01c0, B:122:0x01ca, B:123:0x01d4, B:107:0x018d, B:102:0x0165), top: B:145:0x00f7 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:130:0x01de A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:139:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:82:0x0100 A[Catch: IOException -> 0x0105, TryCatch #8 {IOException -> 0x0105, blocks: (B:80:0x00f7, B:82:0x0100, B:85:0x0108, B:93:0x012b, B:95:0x0134, B:96:0x0137, B:97:0x014b, B:101:0x0158, B:103:0x0173, B:105:0x0183, B:112:0x019c, B:114:0x01a0, B:118:0x01ad, B:120:0x01c0, B:122:0x01ca, B:123:0x01d4, B:107:0x018d, B:102:0x0165), top: B:145:0x00f7 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0120  */
    /* JADX WARN: Code duplicated, block: B:95:0x0134 A[Catch: IOException -> 0x0105, TryCatch #8 {IOException -> 0x0105, blocks: (B:80:0x00f7, B:82:0x0100, B:85:0x0108, B:93:0x012b, B:95:0x0134, B:96:0x0137, B:97:0x014b, B:101:0x0158, B:103:0x0173, B:105:0x0183, B:112:0x019c, B:114:0x01a0, B:118:0x01ad, B:120:0x01c0, B:122:0x01ca, B:123:0x01d4, B:107:0x018d, B:102:0x0165), top: B:145:0x00f7 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v9, types: [vy.f0] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v6 */
    @Override // p513vy.InterfaceC10883v
    /* JADX INFO: renamed from: a */
    public final Response mo2483a(C0952g c0952g) throws Throwable {
        Object objM22676d;
        InterfaceC0950e interfaceC0950e;
        ?? r12;
        Object obj;
        boolean z9;
        ?? r1;
        Response responseM20246a;
        int i11;
        Response responseM20246a2;
        AbstractC10866h0 abstractC10866h0;
        long jMo2498d;
        AbstractC10866h0 abstractC10866h1;
        Object objValueOf;
        C10862f0 c10862f0M22676d;
        boolean z11;
        C13219d c13219d = c0952g.f4012d;
        AbstractC6405j.m14275c(c13219d);
        C13224i c13224i = c13219d.f48457a;
        InterfaceC0950e interfaceC0950e2 = c13219d.f48460d;
        C13226k c13226k = c13219d.f48463g;
        AbstractC10876o abstractC10876o = c13219d.f48458b;
        C10762a c10762a = c0952g.f4013e;
        AbstractC10860e0 abstractC10860e0 = (AbstractC10860e0) c10762a.f42937e;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z12 = true;
        try {
            try {
                abstractC10876o.getClass();
                interfaceC0950e2.mo2488c(c10762a);
                try {
                    if (!AbstractC9779t.m19014a((String) c10762a.f42934b) || abstractC10860e0 == null) {
                        interfaceC0950e = interfaceC0950e2;
                        interfaceC0950e2 = null;
                        c13224i.m22689k(c13219d, true, false, null);
                        objM22676d = null;
                    } else {
                        try {
                            try {
                                if ("100-continue".equalsIgnoreCase(((C10880s) c10762a.f42936d).m20260e("Expect"))) {
                                    try {
                                        interfaceC0950e2.mo2492g();
                                        objM22676d = c13219d.m22676d(true);
                                        try {
                                            abstractC10876o.getClass();
                                            z11 = false;
                                        } catch (IOException e2) {
                                            e = e2;
                                            interfaceC0950e = interfaceC0950e2;
                                            interfaceC0950e2 = null;
                                            if (e instanceof C3585a) {
                                                throw e;
                                            }
                                            throw e;
                                        }
                                    } catch (IOException e11) {
                                        abstractC10876o.getClass();
                                        c13219d.m22677e(e11);
                                        throw e11;
                                    }
                                } else {
                                    z11 = true;
                                    objM22676d = null;
                                }
                                if (objM22676d == null) {
                                    try {
                                        if (abstractC10860e0 instanceof C6181a) {
                                            try {
                                                interfaceC0950e2.mo2492g();
                                                abstractC10860e0.mo13988e(AbstractC5901b.m13492b(c13219d.m22674b(c10762a, true)));
                                            } catch (IOException e12) {
                                                abstractC10876o.getClass();
                                                c13219d.m22677e(e12);
                                                throw e12;
                                            }
                                        } else {
                                            C5917r c5917rM13492b = AbstractC5901b.m13492b(c13219d.m22674b(c10762a, false));
                                            abstractC10860e0.mo13988e(c5917rM13492b);
                                            c5917rM13492b.close();
                                        }
                                        interfaceC0950e = interfaceC0950e2;
                                    } catch (IOException e13) {
                                        e = e13;
                                        interfaceC0950e = interfaceC0950e2;
                                        z12 = z11;
                                        interfaceC0950e2 = null;
                                        if (e instanceof C3585a) {
                                            throw e;
                                        }
                                        throw e;
                                    }
                                } else {
                                    interfaceC0950e = interfaceC0950e2;
                                    try {
                                        c13224i.m22689k(c13219d, true, false, null);
                                        if (c13226k.f48503g == null) {
                                            z12 = false;
                                        }
                                        if (!z12) {
                                            interfaceC0950e.mo2490e().m22700k();
                                        }
                                    } catch (IOException e14) {
                                        e = e14;
                                        z12 = z11;
                                        interfaceC0950e2 = null;
                                        if (e instanceof C3585a) {
                                            throw e;
                                        }
                                        throw e;
                                    }
                                }
                                z12 = z11;
                                interfaceC0950e2 = null;
                            } catch (IOException e15) {
                                e = e15;
                                interfaceC0950e = interfaceC0950e2;
                                interfaceC0950e2 = null;
                                objM22676d = null;
                                if (e instanceof C3585a) {
                                    throw e;
                                }
                                throw e;
                            }
                        } catch (IOException e16) {
                            e = e16;
                        }
                    }
                    if (abstractC10860e0 != null) {
                        try {
                            if (!(abstractC10860e0 instanceof C6181a)) {
                                try {
                                    interfaceC0950e.mo2486a();
                                } catch (IOException e17) {
                                    c13219d.m22677e(e17);
                                    throw e17;
                                }
                            }
                            obj = objM22676d;
                            r12 = interfaceC0950e2;
                        } catch (IOException e18) {
                            e = e18;
                            if (e instanceof C3585a) {
                                throw e;
                            }
                            throw e;
                        }
                    } else {
                        interfaceC0950e.mo2486a();
                        obj = objM22676d;
                        r12 = interfaceC0950e2;
                    }
                } catch (IOException e19) {
                    e = e19;
                    interfaceC0950e = interfaceC0950e2;
                    interfaceC0950e2 = null;
                    objM22676d = interfaceC0950e2;
                    if ((e instanceof C3585a) || !c13219d.f48462f) {
                        throw e;
                    }
                    Object obj2 = objM22676d;
                    r12 = e;
                    obj = obj2;
                    z9 = z12;
                    r1 = obj;
                    if (obj == null) {
                        try {
                            c10862f0M22676d = c13219d.m22676d(false);
                            AbstractC6405j.m14275c(c10862f0M22676d);
                            r1 = c10862f0M22676d;
                            if (z9) {
                                abstractC10876o.getClass();
                                z9 = false;
                                r1 = c10862f0M22676d;
                            }
                        } catch (IOException e21) {
                            if (r12 == 0) {
                                throw e21;
                            }
                            AbstractC11229oe.m20518a(r12, e21);
                            throw r12;
                        }
                    }
                    r1.f43240a = c10762a;
                    r1.f43244e = c13226k.f48501e;
                    r1.f43250k = jCurrentTimeMillis;
                    r1.f43251l = System.currentTimeMillis();
                    responseM20246a = r1.m20246a();
                    i11 = responseM20246a.f32778d;
                    if (i11 != 100) {
                        C10862f0 c10862f0M22676d2 = c13219d.m22676d(false);
                        AbstractC6405j.m14275c(c10862f0M22676d2);
                        if (z9) {
                            abstractC10876o.getClass();
                        }
                        c10862f0M22676d2.f43240a = c10762a;
                        c10862f0M22676d2.f43244e = c13226k.f48501e;
                        c10862f0M22676d2.f43250k = jCurrentTimeMillis;
                        c10862f0M22676d2.f43251l = System.currentTimeMillis();
                        responseM20246a = c10862f0M22676d2.m20246a();
                        i11 = responseM20246a.f32778d;
                    } else {
                        C10862f0 c10862f0M22676d3 = c13219d.m22676d(false);
                        AbstractC6405j.m14275c(c10862f0M22676d3);
                        if (z9) {
                            abstractC10876o.getClass();
                        }
                        c10862f0M22676d3.f43240a = c10762a;
                        c10862f0M22676d3.f43244e = c13226k.f48501e;
                        c10862f0M22676d3.f43250k = jCurrentTimeMillis;
                        c10862f0M22676d3.f43251l = System.currentTimeMillis();
                        responseM20246a = c10862f0M22676d3.m20246a();
                        i11 = responseM20246a.f32778d;
                    }
                    abstractC10876o.getClass();
                    if (this.f4006a) {
                        C10862f0 c10862f0M16617e = responseM20246a.m16617e();
                        c10862f0M16617e.f43246g = c13219d.m22675c(responseM20246a);
                        responseM20246a2 = c10862f0M16617e.m20246a();
                    } else {
                        C10862f0 c10862f0M16617e2 = responseM20246a.m16617e();
                        c10862f0M16617e2.f43246g = c13219d.m22675c(responseM20246a);
                        responseM20246a2 = c10862f0M16617e2.m20246a();
                    }
                    if (ExtensionConst.VALUE_SCS_OP_CLOSE.equalsIgnoreCase(((C10880s) responseM20246a2.f32775a.f42936d).m20260e("Connection"))) {
                        interfaceC0950e.mo2490e().m22700k();
                    } else {
                        interfaceC0950e.mo2490e().m22700k();
                    }
                    if (i11 != 204) {
                        abstractC10866h0 = responseM20246a2.f32781s;
                        if (abstractC10866h0 != null) {
                            jMo2498d = abstractC10866h0.mo2498d();
                        } else {
                            jMo2498d = -1;
                        }
                        if (jMo2498d > 0) {
                            StringBuilder sb2 = new StringBuilder("HTTP ");
                            sb2.append(i11);
                            sb2.append(" had non-zero Content-Length: ");
                            abstractC10866h1 = responseM20246a2.f32781s;
                            if (abstractC10866h1 != null) {
                                objValueOf = Long.valueOf(abstractC10866h1.mo2498d());
                            } else {
                                objValueOf = interfaceC0950e2;
                            }
                            sb2.append(objValueOf);
                            throw new ProtocolException(sb2.toString());
                        }
                    } else {
                        abstractC10866h0 = responseM20246a2.f32781s;
                        if (abstractC10866h0 != null) {
                            jMo2498d = abstractC10866h0.mo2498d();
                        } else {
                            jMo2498d = -1;
                        }
                        if (jMo2498d > 0) {
                            StringBuilder sb3 = new StringBuilder("HTTP ");
                            sb3.append(i11);
                            sb3.append(" had non-zero Content-Length: ");
                            abstractC10866h1 = responseM20246a2.f32781s;
                            if (abstractC10866h1 != null) {
                                objValueOf = Long.valueOf(abstractC10866h1.mo2498d());
                            } else {
                                objValueOf = interfaceC0950e2;
                            }
                            sb3.append(objValueOf);
                            throw new ProtocolException(sb3.toString());
                        }
                    }
                    return responseM20246a2;
                }
            } catch (IOException e22) {
                e = e22;
            }
            z9 = z12;
            r1 = obj;
            if (obj == null) {
                c10862f0M22676d = c13219d.m22676d(false);
                AbstractC6405j.m14275c(c10862f0M22676d);
                r1 = c10862f0M22676d;
                if (z9) {
                    abstractC10876o.getClass();
                    z9 = false;
                    r1 = c10862f0M22676d;
                }
            }
            r1.f43240a = c10762a;
            r1.f43244e = c13226k.f48501e;
            r1.f43250k = jCurrentTimeMillis;
            r1.f43251l = System.currentTimeMillis();
            responseM20246a = r1.m20246a();
            i11 = responseM20246a.f32778d;
            if (i11 != 100 || (102 <= i11 && i11 < 200)) {
                C10862f0 c10862f0M22676d4 = c13219d.m22676d(false);
                AbstractC6405j.m14275c(c10862f0M22676d4);
                if (z9) {
                    abstractC10876o.getClass();
                }
                c10862f0M22676d4.f43240a = c10762a;
                c10862f0M22676d4.f43244e = c13226k.f48501e;
                c10862f0M22676d4.f43250k = jCurrentTimeMillis;
                c10862f0M22676d4.f43251l = System.currentTimeMillis();
                responseM20246a = c10862f0M22676d4.m20246a();
                i11 = responseM20246a.f32778d;
            }
            abstractC10876o.getClass();
            if (this.f4006a || i11 != 101) {
                C10862f0 c10862f0M16617e3 = responseM20246a.m16617e();
                c10862f0M16617e3.f43246g = c13219d.m22675c(responseM20246a);
                responseM20246a2 = c10862f0M16617e3.m20246a();
            } else {
                C10862f0 c10862f0M16617e4 = responseM20246a.m16617e();
                c10862f0M16617e4.f43246g = AbstractC11571b.f44692c;
                responseM20246a2 = c10862f0M16617e4.m20246a();
            }
            if (ExtensionConst.VALUE_SCS_OP_CLOSE.equalsIgnoreCase(((C10880s) responseM20246a2.f32775a.f42936d).m20260e("Connection")) || ExtensionConst.VALUE_SCS_OP_CLOSE.equalsIgnoreCase(Response.m16615a("Connection", responseM20246a2))) {
                interfaceC0950e.mo2490e().m22700k();
            }
            if (i11 != 204 || i11 == 205) {
                abstractC10866h0 = responseM20246a2.f32781s;
                if (abstractC10866h0 != null) {
                    jMo2498d = abstractC10866h0.mo2498d();
                } else {
                    jMo2498d = -1;
                }
                if (jMo2498d > 0) {
                    StringBuilder sb4 = new StringBuilder("HTTP ");
                    sb4.append(i11);
                    sb4.append(" had non-zero Content-Length: ");
                    abstractC10866h1 = responseM20246a2.f32781s;
                    if (abstractC10866h1 != null) {
                        objValueOf = Long.valueOf(abstractC10866h1.mo2498d());
                    } else {
                        objValueOf = interfaceC0950e2;
                    }
                    sb4.append(objValueOf);
                    throw new ProtocolException(sb4.toString());
                }
            }
            return responseM20246a2;
        } catch (IOException e23) {
            abstractC10876o.getClass();
            c13219d.m22677e(e23);
            throw e23;
        }
    }
}
