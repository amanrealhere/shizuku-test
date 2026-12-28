package lv;

import androidx.fragment.app.C0436e0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6398c;
import kotlin.jvm.internal.AbstractC6402g;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.C6407l;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6417v;
import kotlin.jvm.internal.InterfaceC6399d;
import kotlin.jvm.internal.InterfaceC6401f;
import kotlin.reflect.KClass;
import mu.AbstractC7332o;
import mu.C7339v;
import p010a9.C0178c;
import p081d2.C3778o;
import p180h0.C5210j;
import p224iv.EnumC5849m;
import p224iv.InterfaceC5838e;
import p224iv.InterfaceC5840f;
import p224iv.InterfaceC5845i;
import p224iv.InterfaceC5847k;
import p224iv.InterfaceC5850n;
import p224iv.InterfaceC5854r;
import p224iv.InterfaceC5856t;
import p224iv.InterfaceC5857u;
import p270kv.C6440a;
import p488uv.C10444k0;
import p511vw.AbstractC10811a;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;
import p522w9.AbstractC11170lc;
import p522w9.AbstractC11189mc;
import p522w9.AbstractC11395xe;
import pw.C8287a;
import pw.C8291b0;
import pw.C8346z0;
import rw.C9243e;
import tw.AbstractC9893a;
import tw.C9898f;
import tw.C9900h;

/* JADX INFO: renamed from: lv.e2 */
/* JADX INFO: loaded from: classes2.dex */
public class C6897e2 extends C6417v {
    /* JADX INFO: renamed from: k */
    public static AbstractC6911i0 m15071k(AbstractC6398c abstractC6398c) {
        InterfaceC5838e owner = abstractC6398c.getOwner();
        return owner instanceof AbstractC6911i0 ? (AbstractC6911i0) owner : C6898f.f29908b;
    }

    @Override // kotlin.jvm.internal.C6417v
    /* JADX INFO: renamed from: a */
    public final InterfaceC5840f mo14286a(AbstractC6402g abstractC6402g) {
        AbstractC6911i0 abstractC6911i0M15071k = m15071k(abstractC6402g);
        String name = abstractC6402g.getName();
        String signature = abstractC6402g.getSignature();
        Object boundReceiver = abstractC6402g.getBoundReceiver();
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(signature, "signature");
        return new C6919k0(abstractC6911i0M15071k, name, signature, null, boundReceiver);
    }

    @Override // kotlin.jvm.internal.C6417v
    /* JADX INFO: renamed from: b */
    public final KClass mo14287b(Class cls) {
        return AbstractC6890d.m15059a(cls);
    }

    @Override // kotlin.jvm.internal.C6417v
    /* JADX INFO: renamed from: c */
    public final InterfaceC5838e mo14288c(Class jClass) {
        C6894e c6894e = AbstractC6890d.f29895a;
        AbstractC6405j.m14278f(jClass, "jClass");
        return (InterfaceC5838e) AbstractC6890d.f29896b.m15069a(jClass);
    }

    @Override // kotlin.jvm.internal.C6417v
    /* JADX INFO: renamed from: d */
    public final InterfaceC5845i mo14289d(C3778o c3778o) {
        return new C6926m0(m15071k(c3778o), c3778o.getName(), c3778o.getSignature(), c3778o.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C6417v
    /* JADX INFO: renamed from: e */
    public final InterfaceC5847k mo14290e(C6407l c6407l) {
        return new C6932o0(m15071k(c6407l), c6407l.getName(), c6407l.getSignature(), c6407l.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C6417v
    /* JADX INFO: renamed from: f */
    public final InterfaceC5854r mo14291f(C5210j c5210j) {
        return new C6892d1(m15071k(c5210j), c5210j.getName(), c5210j.getSignature(), c5210j.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C6417v
    /* JADX INFO: renamed from: g */
    public final InterfaceC5856t mo14292g(C6410o c6410o) {
        return new C6904g1(m15071k(c6410o), c6410o.getName(), c6410o.getSignature(), c6410o.getBoundReceiver());
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0011  */
    @Override // kotlin.jvm.internal.C6417v
    /* JADX INFO: renamed from: h */
    public final String mo14293h(InterfaceC6401f interfaceC6401f) throws IOException {
        C6919k0 c6919k0;
        C6919k0 c6919k0M15086b;
        Metadata metadata = (Metadata) interfaceC6401f.getClass().getAnnotation(Metadata.class);
        boolean z9 = false;
        Object obj = null;
        if (metadata == null) {
            c6919k0 = null;
        } else {
            String[] strArrM14255d1 = metadata.m14255d1();
            if (strArrM14255d1.length == 0) {
                strArrM14255d1 = null;
            }
            if (strArrM14255d1 == null) {
                c6919k0 = null;
            } else {
                String[] strings = metadata.m14256d2();
                C10823g c10823g = C9900h.f40568a;
                AbstractC6405j.m14278f(strings, "strings");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(AbstractC9893a.m19126a(strArrM14255d1));
                C10823g c10823g2 = C9900h.f40568a;
                C9898f c9898fM19136g = C9900h.m19136g(byteArrayInputStream, strings);
                C10823g c10823g3 = C9900h.f40568a;
                C8287a c8287a = C8291b0.f34902r2;
                c8287a.getClass();
                C10819e c10819e = new C10819e(byteArrayInputStream);
                AbstractC10811a abstractC10811a = (AbstractC10811a) c8287a.mo17376a(c10819e, c10823g3);
                try {
                    c10819e.m20172a(0);
                    if (!abstractC10811a.mo17391b()) {
                        C10843t c10843t = new C10843t(new C0436e0().getMessage());
                        c10843t.f43168a = abstractC10811a;
                        throw c10843t;
                    }
                    C8291b0 c8291b0 = (C8291b0) abstractC10811a;
                    C9243e c9243e = new C9243e(metadata.m14258mv(), (metadata.m14260xi() & 8) != 0);
                    Class<?> cls = interfaceC6401f.getClass();
                    C8346z0 c8346z0 = c8291b0.f34917i2;
                    AbstractC6405j.m14277e(c8346z0, "getTypeTable(...)");
                    c6919k0 = new C6919k0(C6898f.f29908b, (C10444k0) AbstractC6917j2.m15090f(cls, c8291b0, c9898fM19136g, new C0178c(c8346z0), c9243e, C6440a.f28222a));
                } catch (C10843t e2) {
                    e2.f43168a = abstractC10811a;
                    throw e2;
                }
            }
        }
        if (c6919k0 == null || (c6919k0M15086b = AbstractC6917j2.m15086b(c6919k0)) == null) {
            return super.mo14293h(interfaceC6401f);
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = c6919k0M15086b.getParameters().iterator();
        Object obj2 = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z9) {
                    break;
                }
                obj = obj2;
                break;
            }
            Object next = it.next();
            if (((C6880a1) ((InterfaceC5850n) next)).f29869c == EnumC5849m.EXTENSION_RECEIVER) {
                if (z9) {
                    break;
                }
                z9 = true;
                obj2 = next;
            }
        }
        InterfaceC5850n interfaceC5850n = (InterfaceC5850n) obj;
        if (interfaceC5850n != null) {
            sb2.append(AbstractC11395xe.m20665d(((C6880a1) interfaceC5850n).m15054g()));
            sb2.append(".");
        }
        AbstractC7332o.m15726N(AbstractC11170lc.m20469a(c6919k0M15086b), sb2, ArcCommonLog.TAG_COMMA, "(", ")", C6886c.f29882Y, 48);
        sb2.append(" -> ");
        sb2.append(AbstractC11395xe.m20665d(c6919k0M15086b.getReturnType()));
        return sb2.toString();
    }

    @Override // kotlin.jvm.internal.C6417v
    /* JADX INFO: renamed from: i */
    public final String mo14294i(AbstractC6406k abstractC6406k) {
        return mo14293h(abstractC6406k);
    }

    @Override // kotlin.jvm.internal.C6417v
    /* JADX INFO: renamed from: j */
    public final InterfaceC5857u mo14295j(KClass kClass) {
        List arguments = Collections.EMPTY_LIST;
        if (!(kClass instanceof InterfaceC6399d)) {
            return AbstractC11189mc.m20488a(kClass, arguments, false, arguments);
        }
        Class jClass = ((InterfaceC6399d) kClass).mo14264f();
        C6894e c6894e = AbstractC6890d.f29895a;
        AbstractC6405j.m14278f(jClass, "jClass");
        AbstractC6405j.m14278f(arguments, "arguments");
        if (arguments.isEmpty()) {
            return (InterfaceC5857u) AbstractC6890d.f29897c.m15069a(jClass);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) AbstractC6890d.f29898d.m15069a(jClass);
        Pair pair = new Pair(arguments, Boolean.FALSE);
        Object obj = concurrentHashMap.get(pair);
        if (obj == null) {
            C6960x1 c6960x1M20488a = AbstractC11189mc.m20488a(AbstractC6890d.m15059a(jClass), arguments, false, C7339v.f30921a);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(pair, c6960x1M20488a);
            obj = objPutIfAbsent == null ? c6960x1M20488a : objPutIfAbsent;
        }
        return (InterfaceC5857u) obj;
    }
}
