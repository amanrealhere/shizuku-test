package p077ct;

import a10.C0009b;
import android.content.Context;
import android.graphics.Typeface;
import android.view.Choreographer;
import android.view.View;
import androidx.fragment.app.C0468m0;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0555p;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import io.ktor.client.engine.cio.C5726n;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.C6413r;
import md.C7247b;
import mu.AbstractC7329l;
import mu.AbstractC7337t;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p021ay.C0904m;
import p023b0.C0960d;
import p024b1.C0972b;
import p028b5.C1004a0;
import p042c2.AbstractC1426f;
import p042c2.C1439j0;
import p079d0.InterfaceC3684z0;
import p081d2.AbstractC3740e1;
import p081d2.C3762k;
import p081d2.C3775n0;
import p081d2.C3793r2;
import p081d2.C3797s2;
import p081d2.C3799t0;
import p081d2.C3807v0;
import p081d2.ChoreographerFrameCallbackC3803u0;
import p081d2.ComponentCallbacks2C3779o0;
import p081d2.ComponentCallbacks2C3783p0;
import p081d2.InterfaceC3820z1;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p083d4.C3917w0;
import p106dy.C4061j;
import p108e0.AbstractC4097b0;
import p108e0.AbstractC4103d0;
import p108e0.C4098b1;
import p108e0.C4100c0;
import p108e0.C4104d1;
import p108e0.C4109f0;
import p108e0.C4114h;
import p108e0.C4138p;
import p108e0.C4143q1;
import p108e0.C4144r;
import p108e0.EnumC4118i0;
import p134f0.C4462i;
import p134f0.InterfaceC4461h;
import p163g0.C4942a1;
import p163g0.C4991x;
import p163g0.InterfaceC4996z0;
import p163g0.RunnableC4944b0;
import p199hs.C5459d;
import p206i0.C5563j0;
import p271kx.C6455o;
import p274l1.C6518c;
import p299m1.AbstractC7044d0;
import p299m1.C7051h;
import p299m1.C7054i0;
import p299m1.C7064p;
import p299m1.C7072x;
import p313n2.C7460b;
import p333o1.C7767f;
import p333o1.C7768g;
import p333o1.InterfaceC7765d;
import p334o2.AbstractC7786q;
import p334o2.C7771b;
import p334o2.C7775f;
import p334o2.C7777h;
import p334o2.C7780k;
import p334o2.C7782m;
import p334o2.C7787r;
import p334o2.C7788s;
import p382q0.AbstractC8460x0;
import p382q0.C8414l2;
import p412r0.C8816f;
import p437s0.AbstractC9373l;
import p450t0.C9636f;
import p450t0.C9639g;
import p450t0.C9653k1;
import p450t0.C9675s;
import p450t0.EnumC9644h1;
import p450t0.InterfaceC9698z1;
import p492v0.C10629d;
import p494v2.C10644e;
import p494v2.C10646g;
import p494v2.C10653n;
import p500v9.C10736h;
import p508vs.C10795j;
import p517w1.C10909n;
import p522w9.AbstractC11229oe;
import p539x1.C11599a;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12378ea;
import p578y9.AbstractC12450ia;
import p578y9.AbstractC12631sc;
import p578y9.AbstractC12687ve;
import p592yp.C12820a;
import p600z.C12958y;
import ws.C11484k0;

/* JADX INFO: renamed from: ct.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3542c extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19344b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19345c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f19346d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3542c(int i11, Object obj, Object obj2) {
        super(1);
        this.f19344b = i11;
        this.f19346d = obj;
        this.f19345c = obj2;
    }

    /* JADX INFO: renamed from: a */
    private final Object m10772a(Object obj) {
        Throwable th2 = (Throwable) obj;
        C9653k1 c9653k1 = (C9653k1) this.f19346d;
        Object obj2 = c9653k1.f39838b;
        Throwable th3 = (Throwable) this.f19345c;
        synchronized (obj2) {
            if (th3 == null) {
                th3 = null;
            } else if (th2 != null) {
                try {
                    if (th2 instanceof CancellationException) {
                        th2 = null;
                    }
                    if (th2 != null) {
                        AbstractC11229oe.m20518a(th3, th2);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            c9653k1.f39840d = th3;
            c9653k1.f39854r.setValue(EnumC9644h1.ShutDown);
        }
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x015d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x015e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Typeface typefaceM15593z;
        C7788s c7788s = null;
        int i11 = 2;
        int i12 = 0;
        char c11 = 1;
        char c12 = 1;
        switch (this.f19344b) {
            case 0:
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    ((InterfaceC5793k0) this.f19346d).mo13305b(th2);
                    ((C5743c0) this.f19345c).mo13305b(th2);
                }
                return Unit.f28134a;
            case 1:
                Throwable th3 = (Throwable) obj;
                if (th3 != null) {
                    ((C5743c0) this.f19345c).mo13305b(th3);
                    ((C5743c0) this.f19346d).mo13305b(th3);
                }
                return Unit.f28134a;
            case 2:
                C1439j0 c1439j0 = (C1439j0) obj;
                c1439j0.m3203a();
                InterfaceC7765d.m16449L(c1439j0, ((C7072x) this.f19346d).f30220a, (AbstractC7044d0) this.f19345c, 0.0f, null, 60);
                return Unit.f28134a;
            case 3:
                C1439j0 c1439j1 = (C1439j0) obj;
                c1439j1.m3203a();
                InterfaceC7765d.m16449L(c1439j1, (C7051h) this.f19346d, (AbstractC7044d0) this.f19345c, 0.0f, null, 60);
                return Unit.f28134a;
            case 4:
                ((C4462i) this.f19346d).m11868b((InterfaceC4461h) this.f19345c);
                return Unit.f28134a;
            case 5:
                Context context = (Context) this.f19346d;
                Context applicationContext = context.getApplicationContext();
                ComponentCallbacks2C3779o0 componentCallbacks2C3779o0 = (ComponentCallbacks2C3779o0) this.f19345c;
                applicationContext.registerComponentCallbacks(componentCallbacks2C3779o0);
                return new C3775n0(i12, context, componentCallbacks2C3779o0);
            case 6:
                Context context2 = (Context) this.f19346d;
                Context applicationContext2 = context2.getApplicationContext();
                ComponentCallbacks2C3783p0 componentCallbacks2C3783p0 = (ComponentCallbacks2C3783p0) this.f19345c;
                applicationContext2.registerComponentCallbacks(componentCallbacks2C3783p0);
                return new C3775n0(c11 == true ? 1 : 0, context2, componentCallbacks2C3783p0);
            case 7:
                C3799t0 c3799t0 = (C3799t0) this.f19346d;
                ChoreographerFrameCallbackC3803u0 choreographerFrameCallbackC3803u0 = (ChoreographerFrameCallbackC3803u0) this.f19345c;
                synchronized (c3799t0.f20276e) {
                    c3799t0.f20278s.remove(choreographerFrameCallbackC3803u0);
                }
                return Unit.f28134a;
            case 8:
                ((Choreographer) ((C3807v0) this.f19346d).f20291b).removeFrameCallback((ChoreographerFrameCallbackC3803u0) this.f19345c);
                return Unit.f28134a;
            case 9:
                C3762k c3762k = (C3762k) obj;
                Function2 function2 = (Function2) this.f19345c;
                C3797s2 c3797s2 = (C3797s2) this.f19346d;
                if (!c3797s2.f20262c) {
                    AbstractC0557q lifecycle = c3762k.f20048a.getLifecycle();
                    c3797s2.f20264e = function2;
                    if (c3797s2.f20263d == null) {
                        c3797s2.f20263d = lifecycle;
                        lifecycle.mo1512a(c3797s2);
                    } else if (((C0573y) lifecycle).f2218d.m1509a(EnumC0555p.CREATED)) {
                        c3797s2.f20261b.m18949j(new C0972b(new C3793r2(c3797s2, function2, c12 == true ? 1 : 0), -2000640158, true));
                    }
                }
                return Unit.f28134a;
            case 10:
                ((C10629d) ((C0009b) this.f19346d).f33b).m19941n((C4114h) this.f19345c);
                return Unit.f28134a;
            case 11:
                C12820a c12820a = (C12820a) this.f19346d;
                C1004a0 c1004a0 = (C1004a0) c12820a.f47410d;
                C1004a0 c1004a1 = (C1004a0) c12820a.f47409c;
                AbstractC12631sc.m22157a(c12820a, (C10909n) obj);
                AbstractC4097b0 abstractC4097b0 = (AbstractC4097b0) this.f19345c;
                float fMo11168b = ((InterfaceC3820z1) AbstractC1426f.m3124i(abstractC4097b0, AbstractC3740e1.f20019q)).mo11168b();
                long jM21957a = AbstractC12450ia.m21957a(fMo11168b, fMo11168b);
                if (C10653n.m19985b(jM21957a) <= 0.0f || C10653n.m19986c(jM21957a) <= 0.0f) {
                    AbstractC12687ve.m22203b("maximumVelocity should be a positive value. You specified=" + ((Object) C10653n.m19990g(jM21957a)));
                    throw null;
                }
                long jM21957a2 = AbstractC12450ia.m21957a(c1004a1.m2575b(C10653n.m19985b(jM21957a)), c1004a0.m2575b(C10653n.m19986c(jM21957a)));
                C11599a[] c11599aArr = (C11599a[]) c1004a1.f4179d;
                AbstractC7329l.m15700q(0, c11599aArr.length, null, c11599aArr);
                c1004a1.f4177b = 0;
                C11599a[] c11599aArr2 = (C11599a[]) c1004a0.f4179d;
                AbstractC7329l.m15700q(0, c11599aArr2.length, null, c11599aArr2);
                c1004a0.f4177b = 0;
                c12820a.f47408b = 0L;
                C4061j c4061j = abstractC4097b0.f21009l2;
                if (c4061j != null) {
                    C4100c0 c4100c0 = AbstractC4103d0.f21023a;
                    c4061j.mo11473c(new C4144r(AbstractC12450ia.m21957a(Float.isNaN(C10653n.m19985b(jM21957a2)) ? 0.0f : C10653n.m19985b(jM21957a2), Float.isNaN(C10653n.m19986c(jM21957a2)) ? 0.0f : C10653n.m19986c(jM21957a2))));
                }
                return Unit.f28134a;
            case 12:
                C8414l2 c8414l2 = (C8414l2) this.f19346d;
                C4109f0 c4109f0 = (C4109f0) this.f19345c;
                long jM14527i = C6518c.m14527i(((C4138p) obj).f21150a, c4109f0.f21055u2 ? -1.0f : 1.0f);
                EnumC4118i0 enumC4118i0 = c4109f0.f21051q2;
                C4100c0 c4100c1 = AbstractC4103d0.f21023a;
                c8414l2.f35684a.m17511a(enumC4118i0 == EnumC4118i0.Vertical ? C6518c.m14523e(jM14527i) : C6518c.m14522d(jM14527i));
                return Unit.f28134a;
            case 13:
                C4098b1 c4098b1 = (C4098b1) this.f19346d;
                C4104d1 c4104d1 = (C4104d1) this.f19345c;
                long j11 = ((C4138p) obj).f21150a;
                long jM14519a = c4104d1.f21028d == EnumC4118i0.Horizontal ? C6518c.m14519a(1, j11) : C6518c.m14519a(2, j11);
                C4104d1 c4104d2 = c4098b1.f21013a;
                c4104d2.f21031g = 1;
                InterfaceC3684z0 interfaceC3684z0 = c4104d2.f21026b;
                if (interfaceC3684z0 == null || !(c4104d2.f21025a.mo10868l() || c4104d2.f21025a.mo10867k())) {
                    C4104d1.m11545a(c4104d2, c4104d2.f21032h, jM14519a, 1);
                } else {
                    interfaceC3684z0.mo10873d(jM14519a, c4104d2.f21031g, c4104d2.f21034j);
                }
                return Unit.f28134a;
            case 14:
                ((Number) obj).longValue();
                C4143q1 c4143q1 = (C4143q1) this.f19346d;
                float f11 = c4143q1.f21161e;
                c4143q1.f21161e = 0.0f;
                ((Function1) this.f19345c).invoke(Float.valueOf(f11));
                return Unit.f28134a;
            case 15:
                C4942a1 c4942a1 = (C4942a1) this.f19346d;
                View view = (View) this.f19345c;
                RunnableC4944b0 runnableC4944b0 = c4942a1.f23452t;
                if (c4942a1.f23451s == 0) {
                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                    AbstractC3880h0.m11279i(view, runnableC4944b0);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(runnableC4944b0);
                    view.setWindowInsetsAnimationCallback(runnableC4944b0 != null ? new C3917w0(runnableC4944b0) : null);
                }
                c4942a1.f23451s++;
                return new C3775n0(i11, c4942a1, view);
            case 16:
                C5459d c5459d = (C5459d) this.f19346d;
                String string = ((StringBuilder) this.f19345c).toString();
                AbstractC6405j.m14277e(string, "requestLog.toString()");
                StringBuilder sb2 = c5459d.f25178b;
                sb2.append(AbstractC12165o.m21669X(string).toString());
                sb2.append('\n');
                c5459d.m13004a();
                return Unit.f28134a;
            case 17:
                C5563j0 c5563j0 = (C5563j0) this.f19346d;
                LinkedHashSet linkedHashSet = c5563j0.f25470c;
                Object obj2 = this.f19345c;
                linkedHashSet.remove(obj2);
                return new C3775n0(3, c5563j0, obj2);
            case 18:
                C11484k0 tls = (C11484k0) obj;
                AbstractC6405j.m14278f(tls, "$this$tls");
                C11484k0 other = ((C5726n) this.f19346d).f25968d.f25910b;
                AbstractC6405j.m14278f(other, "other");
                AbstractC7337t.m15788r(tls.f44480a, other.f44480a);
                List list = other.f44481b;
                AbstractC6405j.m14278f(list, "<set-?>");
                tls.f44481b = list;
                String hostName = other.f44482c;
                tls.f44482c = hostName;
                if (hostName == null) {
                    hostName = ((C10795j) this.f19345c).f43088a.getHostName();
                    AbstractC6405j.m14277e(hostName, "address.hostName");
                }
                tls.f44482c = hostName;
                return Unit.f28134a;
            case 19:
                AbstractC0053r0 abstractC0053r0 = (AbstractC0053r0) obj;
                AbstractC0055s0 abstractC0055s0 = (AbstractC0055s0) this.f19346d;
                C0960d c0960d = ((C7054i0) this.f19345c).f30195q2;
                abstractC0053r0.getClass();
                long jM21897a = AbstractC12378ea.m21897a(0, 0);
                AbstractC0053r0.m126a(abstractC0053r0, abstractC0055s0);
                abstractC0055s0.mo108a0(C10646g.m19973c(jM21897a, abstractC0055s0.f108e), 0.0f, c0960d);
                return Unit.f28134a;
            case 20:
                C7775f c7775f = (C7775f) this.f19346d;
                C7777h c7777h = c7775f.f32534d;
                C7787r c7787r = (C7787r) this.f19345c;
                c7777h.getClass();
                AbstractC7786q abstractC7786q = c7787r.f32550a;
                Object obj3 = c7775f.f32535e.f32546a;
                int i13 = c7787r.f32552c;
                C7780k c7780k = c7787r.f32551b;
                if (!(abstractC7786q != null ? abstractC7786q instanceof C7771b : true)) {
                    if (abstractC7786q instanceof C7782m) {
                        typefaceM15593z = C7247b.m15593z("sans-serif", c7780k, i13);
                    }
                    if (c7788s != null) {
                        return c7788s;
                    }
                    throw new IllegalStateException("Could not load font");
                }
                typefaceM15593z = C7247b.m15593z(null, c7780k, i13);
                c7788s = new C7788s(typefaceM15593z);
                if (c7788s != null) {
                    return c7788s;
                }
                throw new IllegalStateException("Could not load font");
            case 21:
                C7788s c7788s2 = (C7788s) obj;
                C6455o c6455o = (C6455o) this.f19346d;
                C10736h c10736h = (C10736h) c6455o.f28242b;
                C7787r c7787r2 = (C7787r) this.f19345c;
                synchronized (c10736h) {
                    try {
                        if (c7788s2.f32556b) {
                            ((C7460b) c6455o.f28243c).m15989h(c7787r2, c7788s2);
                        } else {
                            ((C7460b) c6455o.f28243c).m15990i(c7787r2);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return Unit.f28134a;
            case 22:
                InterfaceC7765d interfaceC7765d = (InterfaceC7765d) obj;
                float fMo118N = interfaceC7765d.mo118N(AbstractC8460x0.f35890c);
                InterfaceC9698z1 interfaceC9698z1 = (InterfaceC9698z1) this.f19346d;
                long j12 = ((C7064p) interfaceC9698z1.getValue()).f30212a;
                float f12 = 2;
                float fMo118N2 = interfaceC7765d.mo118N(AbstractC9373l.f38545c / f12);
                float f13 = fMo118N / f12;
                InterfaceC7765d.m16447A(interfaceC7765d, j12, fMo118N2 - f13, 0L, new C7768g(fMo118N, 0.0f, 0, 30), OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC);
                InterfaceC9698z1 interfaceC9698z2 = (InterfaceC9698z1) this.f19345c;
                if (Float.compare(((C10644e) interfaceC9698z2.getValue()).f42520a, 0) > 0) {
                    InterfaceC7765d.m16447A(interfaceC7765d, ((C7064p) interfaceC9698z1.getValue()).f30212a, interfaceC7765d.mo118N(((C10644e) interfaceC9698z2.getValue()).f42520a) - f13, 0L, C7767f.f32519b, OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC);
                }
                return Unit.f28134a;
            case 23:
                ((C8816f) this.f19346d).f36763a.setValue(new C4991x((InterfaceC4996z0) this.f19345c, (InterfaceC4996z0) obj));
                return Unit.f28134a;
            case 24:
                C9639g c9639g = (C9639g) this.f19346d;
                Object obj4 = c9639g.f39786b;
                C9636f c9636f = (C9636f) this.f19345c;
                synchronized (obj4) {
                    c9639g.f39788d.remove(c9636f);
                    if (c9639g.f39788d.isEmpty()) {
                        c9639g.f39790f.set(0);
                    }
                    break;
                }
                return Unit.f28134a;
            case 25:
                C0468m0 c0468m0 = (C0468m0) this.f19346d;
                Object obj5 = c0468m0.f1981c;
                C0904m c0904m = (C0904m) this.f19345c;
                synchronized (obj5) {
                    ((ArrayList) c0468m0.f1982d).remove(c0904m);
                }
                return Unit.f28134a;
            case 26:
                return m10772a(obj);
            case 27:
                ((C9675s) this.f19346d).m18962w(obj);
                C12958y c12958y = (C12958y) this.f19345c;
                if (c12958y != null) {
                    c12958y.m22495a(obj);
                }
                return Unit.f28134a;
            default:
                ByteBuffer buffer = (ByteBuffer) obj;
                AbstractC6405j.m14278f(buffer, "buffer");
                ((C6413r) this.f19346d).f28153a = ((ReadableByteChannel) this.f19345c).read(buffer);
                return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3542c(C5743c0 c5743c0, C5743c0 c5743c1) {
        super(1);
        this.f19344b = 1;
        this.f19345c = c5743c0;
        this.f19346d = c5743c1;
    }
}
