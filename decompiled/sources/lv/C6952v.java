package lv;

import androidx.fragment.app.C0436e0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import mu.AbstractC7333p;
import p021ay.C0875c0;
import p130ex.InterfaceC4354o;
import p202hx.C5500k;
import p359ow.EnumC8053b;
import p432rv.AbstractC9231w;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9207k;
import p489uw.C10469b;
import p532wv.C11524b;
import p532wv.C11527e;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12541nc;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: lv.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C6952v implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30006a;

    /* JADX INFO: renamed from: b */
    public final C6891d0 f30007b;

    public /* synthetic */ C6952v(C6891d0 c6891d0, int i11) {
        this.f30006a = i11;
        this.f30007b = c6891d0;
    }

    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f30006a;
        C6891d0 c6891d0 = this.f30007b;
        switch (i11) {
            case 0:
                return new C6879a0(c6891d0);
            case 1:
                return c6891d0.m15081s(c6891d0.getDescriptor().mo14055n().mo14019O(), EnumC6903g0.DECLARED);
            case 2:
                InterfaceC4354o interfaceC4354oMo13442L = c6891d0.getDescriptor().mo13442L();
                AbstractC6405j.m14277e(interfaceC4354oMo13442L, "getStaticScope(...)");
                return c6891d0.m15081s(interfaceC4354oMo13442L, EnumC6903g0.DECLARED);
            case 3:
                return c6891d0.m15081s(c6891d0.getDescriptor().mo14055n().mo14019O(), EnumC6903g0.INHERITED);
            case 4:
                InterfaceC4354o interfaceC4354oMo13442L2 = c6891d0.getDescriptor().mo13442L();
                AbstractC6405j.m14277e(interfaceC4354oMo13442L2, "getStaticScope(...)");
                return c6891d0.m15081s(interfaceC4354oMo13442L2, EnumC6903g0.INHERITED);
            case 5:
                HashSet hashSet = C6891d0.f29899d;
                C10469b c10469bM15061A = c6891d0.m15061A();
                Class cls = c6891d0.f29900b;
                C6889c2 c6889c2 = ((C6879a0) c6891d0.f29901c.getValue()).f29910a;
                KProperty kProperty = AbstractC6899f0.f29909b[0];
                Object objInvoke = c6889c2.invoke();
                AbstractC6405j.m14277e(objInvoke, "getValue(...)");
                C11527e c11527e = (C11527e) objInvoke;
                C5500k c5500k = c11527e.f44561a;
                InterfaceC9196f interfaceC9196fM13026b = (c10469bM15061A.f41882c && cls.isAnnotationPresent(Metadata.class)) ? c5500k.m13026b(c10469bM15061A) : AbstractC9231w.m18477d(c5500k.f25282b, c10469bM15061A);
                if (interfaceC9196fM13026b != null) {
                    return interfaceC9196fM13026b;
                }
                if (cls.isSynthetic()) {
                    return C6891d0.m15060z(c10469bM15061A, c11527e);
                }
                C11524b c11524bM22064a = AbstractC12541nc.m22064a(cls);
                EnumC8053b enumC8053b = c11524bM22064a != null ? (EnumC8053b) c11524bM22064a.f44557b.f5163c : null;
                switch (enumC8053b == null ? -1 : AbstractC6883b0.f29872a[enumC8053b.ordinal()]) {
                    case -1:
                    case 6:
                        throw new C0875c0("Unresolved class: " + cls + " (kind = " + enumC8053b + ')');
                    case 0:
                    default:
                        throw new C0436e0(7);
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        return C6891d0.m15060z(c10469bM15061A, c11527e);
                    case 5:
                        throw new C0875c0("Unknown class: " + cls + " (kind = " + enumC8053b + ')');
                }
            case 6:
                Annotation[] annotations = c6891d0.f29900b.getAnnotations();
                AbstractC6405j.m14277e(annotations, "getAnnotations(...)");
                ArrayList arrayList = new ArrayList();
                for (Annotation annotation : annotations) {
                    if (!C6891d0.f29899d.contains(AbstractC12670uf.m22192b(AbstractC12670uf.m22191a(annotation)).getName())) {
                        arrayList.add(annotation);
                    }
                }
                return AbstractC6917j2.m15096l(arrayList);
            case 7:
                Class cls2 = c6891d0.f29900b;
                if (cls2.isAnonymousClass()) {
                    return null;
                }
                C10469b c10469bM15061A2 = c6891d0.m15061A();
                if (!c10469bM15061A2.f41882c) {
                    String strM19776b = c10469bM15061A2.m19758f().m19776b();
                    AbstractC6405j.m14277e(strM19776b, "asString(...)");
                    return strM19776b;
                }
                String simpleName = cls2.getSimpleName();
                Method enclosingMethod = cls2.getEnclosingMethod();
                if (enclosingMethod != null) {
                    return AbstractC12165o.m21664S(simpleName, enclosingMethod.getName() + '$', simpleName);
                }
                Constructor<?> enclosingConstructor = cls2.getEnclosingConstructor();
                if (enclosingConstructor == null) {
                    return AbstractC12165o.m21663R('$', simpleName, simpleName);
                }
                return AbstractC12165o.m21664S(simpleName, enclosingConstructor.getName() + '$', simpleName);
            case 8:
                if (c6891d0.f29900b.isAnonymousClass()) {
                    return null;
                }
                C10469b c10469bM15061A3 = c6891d0.m15061A();
                if (c10469bM15061A3.f41882c) {
                    return null;
                }
                return c10469bM15061A3.m19754a().f41884a.f41887a;
            default:
                Collection collectionMo15064p = c6891d0.mo15064p();
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(collectionMo15064p, 10));
                Iterator it = collectionMo15064p.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C6919k0(c6891d0, (InterfaceC9207k) it.next()));
                }
                return arrayList2;
        }
    }

    public C6952v(C6891d0 c6891d0, C6879a0 c6879a0) {
        this.f30006a = 7;
        this.f30007b = c6891d0;
    }
}
