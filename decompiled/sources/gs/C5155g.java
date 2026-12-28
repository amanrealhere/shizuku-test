package gs;

import ht.C5470a;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import mu.AbstractC7333p;
import p077ct.C3540a;
import p340o9.AbstractC7835a;
import p355os.C7978e;
import p355os.C7983g0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: gs.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5155g {

    /* JADX INFO: renamed from: c */
    public static final C5151c f24133c = new C5151c();

    /* JADX INFO: renamed from: d */
    public static final C3540a f24134d = new C3540a("ContentNegotiation");

    /* JADX INFO: renamed from: a */
    public final List f24135a;

    /* JADX INFO: renamed from: b */
    public final Set f24136b;

    public C5155g(List registrations, Set ignoredTypes) {
        AbstractC6405j.m14278f(registrations, "registrations");
        AbstractC6405j.m14278f(ignoredTypes, "ignoredTypes");
        this.f24135a = registrations;
        this.f24136b = ignoredTypes;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:75:0x0203  */
    /* JADX WARN: Code duplicated, block: B:77:0x021a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x021b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0226  */
    /* JADX WARN: Code duplicated, block: B:83:0x0247  */
    /* JADX WARN: Code duplicated, block: B:84:0x024c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x021b -> B:79:0x0222). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public final java.lang.Object m12616a(p267ks.C6431d r21, java.lang.Object r22, su.AbstractC9529c r23) {
        /*
            Method dump skipped, instruction units count: 695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gs.C5155g.m12616a(ks.d, java.lang.Object, su.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m12617b(C7983g0 c7983g0, C5470a c5470a, Object obj, C7978e c7978e, Charset charset, AbstractC9529c abstractC9529c) {
        C5154f c5154f;
        if (abstractC9529c instanceof C5154f) {
            c5154f = (C5154f) abstractC9529c;
            int i11 = c5154f.f24129H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5154f.f24129H = i11 - Integer.MIN_VALUE;
            } else {
                c5154f = new C5154f(this, abstractC9529c);
            }
        } else {
            c5154f = new C5154f(this, abstractC9529c);
        }
        Object objM16566a = c5154f.f24131f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5154f.f24129H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM16566a);
            if (!(obj instanceof InterfaceC5753h0)) {
                AbstractC5156h.f24137a.mo12798d("Response body is already transformed. Skipping ContentNegotiation for " + c7983g0 + '.');
                return null;
            }
            if (this.f24136b.contains(c5470a.f25209a)) {
                AbstractC5156h.f24137a.mo12798d("Response body type " + c5470a.f25209a + " is in ignored types. Skipping ContentNegotiation for " + c7983g0 + '.');
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : this.f24135a) {
                if (((C5149a) obj2).f24116c.mo32a(c7978e)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C5149a) it.next()).f24114a);
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 == null) {
                AbstractC5156h.f24137a.mo12798d("None of the registered converters match response with Content-Type=" + c7978e + ". Skipping ContentNegotiation for " + c7983g0 + '.');
                return null;
            }
            c5154f.f24130e = c7983g0;
            c5154f.f24129H = 1;
            objM16566a = AbstractC7835a.m16566a(arrayList2, (InterfaceC5753h0) obj, c5470a, charset, c5154f);
            if (objM16566a == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7983g0 = c5154f.f24130e;
            AbstractC11267qe.m20542b(objM16566a);
        }
        if (!(objM16566a instanceof InterfaceC5753h0)) {
            AbstractC5156h.f24137a.mo12798d("Response body was converted to " + AbstractC6416u.f28156a.mo14287b(objM16566a.getClass()) + " for " + c7983g0 + '.');
        }
        return objM16566a;
    }
}
