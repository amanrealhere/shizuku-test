package p076cs;

import a10.C0009b;
import as.C0770b;
import as.C0775g;
import at.C0776a;
import aw.C0844q;
import com.google.protobuf.EnumC1814f0;
import gt.AbstractC5163e;
import ht.C5470a;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5795l0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import ls.AbstractC6835b;
import ls.C6836c;
import lt.AbstractC6850h;
import lt.C6846d;
import ms.AbstractC7305b;
import mt.AbstractC7309c;
import mt.C7308b;
import mu.AbstractC7333p;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p021ay.C0873b1;
import p021ay.C0940y;
import p077ct.AbstractC3558s;
import p077ct.C3540a;
import p077ct.C3548i;
import p154fs.AbstractC4844b0;
import p154fs.AbstractC4865m;
import p154fs.C4841a;
import p154fs.C4842a0;
import p154fs.C4852f0;
import p154fs.C4854g0;
import p154fs.C4856h0;
import p154fs.C4858i0;
import p154fs.C4860j0;
import p154fs.C4862k0;
import p154fs.C4864l0;
import p154fs.InterfaceC4868n0;
import p199hs.AbstractC5467l;
import p199hs.C5459d;
import p199hs.C5466k;
import p199hs.EnumC5460e;
import p200hv.C5478g;
import p224iv.AbstractC5841f0;
import p224iv.InterfaceC5857u;
import p247jt.AbstractC6191b;
import p257k3.AbstractC6317a;
import p267ks.C6428a;
import p267ks.C6430c;
import p267ks.C6431d;
import p267ks.C6432e;
import p267ks.C6434g;
import p268kt.AbstractC6436a;
import p355os.AbstractC7994r;
import p355os.C7973b0;
import p355os.C7977d0;
import p355os.C7997u;
import p355os.C7999w;
import p355os.InterfaceC7989m;
import p355os.InterfaceC7996t;
import p474u9.AbstractC10204n5;
import p474u9.AbstractC10235q5;
import p522w9.AbstractC11151kc;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11292s1;
import p522w9.AbstractC11328u1;
import p522w9.AbstractC11337ua;
import p522w9.AbstractC11373wa;
import p545x9.AbstractC11941y;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12166p;
import p578y9.AbstractC12602r1;
import p619zr.C13177c;
import rs.AbstractC9154f;
import rs.C9151c;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: cs.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3529c extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f19313H;

    /* JADX INFO: renamed from: L */
    public Object f19314L;

    /* JADX INFO: renamed from: M */
    public Object f19315M;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f19316e;

    /* JADX INFO: renamed from: f */
    public int f19317f;

    /* JADX INFO: renamed from: s */
    public Object f19318s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3529c(int i11, Continuation continuation) {
        super(i11, continuation);
        this.f19316e = 1;
    }

    /* JADX INFO: renamed from: i */
    private final Object m10768i(Object obj) {
        C4864l0 c4864l0 = (C4864l0) this.f19315M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f19317f;
        if (i11 != 0) {
            if (i11 == 1) {
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        InterfaceC4868n0 interfaceC4868n0 = (InterfaceC4868n0) this.f19318s;
        C6431d c6431d = (C6431d) this.f19313H;
        C7973b0 c7973b0 = c6431d.f28186a;
        C3548i c3548i = c6431d.f28191f;
        C7977d0 c7977d0 = c7973b0.f33849a;
        AbstractC6405j.m14278f(c7977d0, "<this>");
        String str = c7977d0.f33865a;
        Continuation continuation = null;
        if (AbstractC6405j.m14274b(str, "ws") || AbstractC6405j.m14274b(str, "wss")) {
            this.f19318s = null;
            this.f19317f = 1;
            Object objMo12332a = interfaceC4868n0.mo12332a(c6431d, this);
            if (objMo12332a != enumC9174a) {
                return objMo12332a;
            }
        } else {
            C4862k0 c4862k0 = C4864l0.f23253d;
            C3540a c3540a = AbstractC3533g.f19323a;
            Map map = (Map) c3548i.m10777e(c3540a);
            C4858i0 c4858i0 = (C4858i0) (map != null ? map.get(c4862k0) : null);
            if (c4858i0 == null && (c4864l0.f23255a != null || c4864l0.f23256b != null || c4864l0.f23257c != null)) {
                c4858i0 = new C4858i0();
                ((Map) c3548i.m10773a(c3540a, C6430c.f28185b)).put(c4862k0, c4858i0);
            }
            if (c4858i0 != null) {
                C13177c c13177c = (C13177c) this.f19314L;
                Long l11 = c4858i0.f23240b;
                if (l11 == null) {
                    l11 = c4864l0.f23256b;
                }
                C4858i0.m12334a(l11);
                c4858i0.f23240b = l11;
                Long l12 = c4858i0.f23241c;
                if (l12 == null) {
                    l12 = c4864l0.f23257c;
                }
                C4858i0.m12334a(l12);
                c4858i0.f23241c = l12;
                Long l13 = c4858i0.f23239a;
                if (l13 == null) {
                    l13 = c4864l0.f23255a;
                }
                C4858i0.m12334a(l13);
                c4858i0.f23239a = l13;
                if (l13 == null) {
                    l13 = c4864l0.f23255a;
                }
                Long l14 = l13;
                if (l14 != null && l14.longValue() != Long.MAX_VALUE) {
                    c6431d.f28190e.mo2405J(new C4860j0(AbstractC0878d0.m2345C(c13177c, null, null, new C0154r0(l14, c6431d, c6431d.f28190e, continuation, 18), 3), 0));
                }
            }
            this.f19318s = null;
            this.f19317f = 2;
            Object objMo12332a2 = interfaceC4868n0.mo12332a(c6431d, this);
            if (objMo12332a2 != enumC9174a) {
                return objMo12332a2;
            }
        }
        return enumC9174a;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f19316e) {
            case 0:
                C3529c c3529c = new C3529c((C13177c) this.f19314L, (InterfaceC3530d) this.f19315M, (Continuation) obj3);
                c3529c.f19318s = (AbstractC5163e) obj;
                c3529c.f19313H = obj2;
                return c3529c.invokeSuspend(Unit.f28134a);
            case 1:
                C3529c c3529c2 = new C3529c(3, (Continuation) obj3);
                c3529c2.f19318s = (AbstractC5163e) obj;
                c3529c2.f19313H = (C6836c) obj2;
                return c3529c2.invokeSuspend(Unit.f28134a);
            case 2:
                C3529c c3529c3 = new C3529c((C4842a0) this.f19315M, (C13177c) this.f19314L, (Continuation) obj3, 2);
                c3529c3.f19318s = (InterfaceC4868n0) obj;
                c3529c3.f19313H = (C6431d) obj2;
                return c3529c3.invokeSuspend(Unit.f28134a);
            case 3:
                C3529c c3529c4 = new C3529c((C4856h0) this.f19315M, (C13177c) this.f19314L, (Continuation) obj3, 3);
                c3529c4.f19318s = (AbstractC5163e) obj;
                c3529c4.f19313H = obj2;
                return c3529c4.invokeSuspend(Unit.f28134a);
            case 4:
                C3529c c3529c5 = new C3529c((C4864l0) this.f19315M, (C13177c) this.f19314L, (Continuation) obj3, 4);
                c3529c5.f19318s = (InterfaceC4868n0) obj;
                c3529c5.f19313H = (C6431d) obj2;
                return c3529c5.invokeSuspend(Unit.f28134a);
            default:
                C3529c c3529c6 = new C3529c((C5466k) this.f19315M, (Continuation) obj3);
                c3529c6.f19313H = (AbstractC5163e) obj;
                c3529c6.f19314L = (AbstractC6835b) obj2;
                return c3529c6.invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0388  */
    /* JADX WARN: Code duplicated, block: B:122:0x038b  */
    /* JADX WARN: Code duplicated, block: B:221:0x0582  */
    /* JADX WARN: Code duplicated, block: B:223:0x0591  */
    /* JADX WARN: Code duplicated, block: B:224:0x0597  */
    /* JADX WARN: Code duplicated, block: B:226:0x059e  */
    /* JADX WARN: Code duplicated, block: B:227:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:230:0x05af A[Catch: all -> 0x05d6, TryCatch #3 {all -> 0x05d6, blocks: (B:228:0x05a6, B:230:0x05af, B:232:0x05be, B:238:0x05cf, B:235:0x05c6, B:241:0x05da, B:242:0x05e0), top: B:495:0x05a6 }] */
    /* JADX WARN: Code duplicated, block: B:232:0x05be A[Catch: all -> 0x05d6, TryCatch #3 {all -> 0x05d6, blocks: (B:228:0x05a6, B:230:0x05af, B:232:0x05be, B:238:0x05cf, B:235:0x05c6, B:241:0x05da, B:242:0x05e0), top: B:495:0x05a6 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:235:0x05c6 A[Catch: all -> 0x05d6, TryCatch #3 {all -> 0x05d6, blocks: (B:228:0x05a6, B:230:0x05af, B:232:0x05be, B:238:0x05cf, B:235:0x05c6, B:241:0x05da, B:242:0x05e0), top: B:495:0x05a6 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x05cf A[Catch: all -> 0x05d6, LOOP:6: B:229:0x05ad->B:238:0x05cf, LOOP_END, TryCatch #3 {all -> 0x05d6, blocks: (B:228:0x05a6, B:230:0x05af, B:232:0x05be, B:238:0x05cf, B:235:0x05c6, B:241:0x05da, B:242:0x05e0), top: B:495:0x05a6 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:246:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:248:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:250:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:258:0x060d  */
    /* JADX WARN: Code duplicated, block: B:260:0x061b  */
    /* JADX WARN: Code duplicated, block: B:261:0x0622  */
    /* JADX WARN: Code duplicated, block: B:267:0x0642 A[Catch: all -> 0x0669, TryCatch #6 {all -> 0x0669, blocks: (B:265:0x0631, B:267:0x0642, B:270:0x0654, B:275:0x0661, B:320:0x0717, B:273:0x0659, B:279:0x066c, B:280:0x0683, B:285:0x068e, B:287:0x0692, B:288:0x069c, B:290:0x06a2, B:292:0x06af, B:294:0x06b8, B:296:0x06bc, B:301:0x06c9, B:299:0x06c1, B:304:0x06da, B:309:0x06ed, B:312:0x06f8, B:316:0x0704, B:307:0x06e5, B:317:0x0711, B:318:0x0714, B:321:0x071f), top: B:501:0x0631, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x0652 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:270:0x0654 A[Catch: all -> 0x0669, TryCatch #6 {all -> 0x0669, blocks: (B:265:0x0631, B:267:0x0642, B:270:0x0654, B:275:0x0661, B:320:0x0717, B:273:0x0659, B:279:0x066c, B:280:0x0683, B:285:0x068e, B:287:0x0692, B:288:0x069c, B:290:0x06a2, B:292:0x06af, B:294:0x06b8, B:296:0x06bc, B:301:0x06c9, B:299:0x06c1, B:304:0x06da, B:309:0x06ed, B:312:0x06f8, B:316:0x0704, B:307:0x06e5, B:317:0x0711, B:318:0x0714, B:321:0x071f), top: B:501:0x0631, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:272:0x0657  */
    /* JADX WARN: Code duplicated, block: B:273:0x0659 A[Catch: all -> 0x0669, TryCatch #6 {all -> 0x0669, blocks: (B:265:0x0631, B:267:0x0642, B:270:0x0654, B:275:0x0661, B:320:0x0717, B:273:0x0659, B:279:0x066c, B:280:0x0683, B:285:0x068e, B:287:0x0692, B:288:0x069c, B:290:0x06a2, B:292:0x06af, B:294:0x06b8, B:296:0x06bc, B:301:0x06c9, B:299:0x06c1, B:304:0x06da, B:309:0x06ed, B:312:0x06f8, B:316:0x0704, B:307:0x06e5, B:317:0x0711, B:318:0x0714, B:321:0x071f), top: B:501:0x0631, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:281:0x0684 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:282:0x0686  */
    /* JADX WARN: Code duplicated, block: B:285:0x068e A[Catch: all -> 0x0669, TryCatch #6 {all -> 0x0669, blocks: (B:265:0x0631, B:267:0x0642, B:270:0x0654, B:275:0x0661, B:320:0x0717, B:273:0x0659, B:279:0x066c, B:280:0x0683, B:285:0x068e, B:287:0x0692, B:288:0x069c, B:290:0x06a2, B:292:0x06af, B:294:0x06b8, B:296:0x06bc, B:301:0x06c9, B:299:0x06c1, B:304:0x06da, B:309:0x06ed, B:312:0x06f8, B:316:0x0704, B:307:0x06e5, B:317:0x0711, B:318:0x0714, B:321:0x071f), top: B:501:0x0631, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:292:0x06af A[Catch: all -> 0x0669, TryCatch #6 {all -> 0x0669, blocks: (B:265:0x0631, B:267:0x0642, B:270:0x0654, B:275:0x0661, B:320:0x0717, B:273:0x0659, B:279:0x066c, B:280:0x0683, B:285:0x068e, B:287:0x0692, B:288:0x069c, B:290:0x06a2, B:292:0x06af, B:294:0x06b8, B:296:0x06bc, B:301:0x06c9, B:299:0x06c1, B:304:0x06da, B:309:0x06ed, B:312:0x06f8, B:316:0x0704, B:307:0x06e5, B:317:0x0711, B:318:0x0714, B:321:0x071f), top: B:501:0x0631, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:294:0x06b8 A[Catch: all -> 0x0669, TryCatch #6 {all -> 0x0669, blocks: (B:265:0x0631, B:267:0x0642, B:270:0x0654, B:275:0x0661, B:320:0x0717, B:273:0x0659, B:279:0x066c, B:280:0x0683, B:285:0x068e, B:287:0x0692, B:288:0x069c, B:290:0x06a2, B:292:0x06af, B:294:0x06b8, B:296:0x06bc, B:301:0x06c9, B:299:0x06c1, B:304:0x06da, B:309:0x06ed, B:312:0x06f8, B:316:0x0704, B:307:0x06e5, B:317:0x0711, B:318:0x0714, B:321:0x071f), top: B:501:0x0631, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:296:0x06bc A[Catch: all -> 0x0669, TryCatch #6 {all -> 0x0669, blocks: (B:265:0x0631, B:267:0x0642, B:270:0x0654, B:275:0x0661, B:320:0x0717, B:273:0x0659, B:279:0x066c, B:280:0x0683, B:285:0x068e, B:287:0x0692, B:288:0x069c, B:290:0x06a2, B:292:0x06af, B:294:0x06b8, B:296:0x06bc, B:301:0x06c9, B:299:0x06c1, B:304:0x06da, B:309:0x06ed, B:312:0x06f8, B:316:0x0704, B:307:0x06e5, B:317:0x0711, B:318:0x0714, B:321:0x071f), top: B:501:0x0631, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:298:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:299:0x06c1 A[Catch: all -> 0x0669, TryCatch #6 {all -> 0x0669, blocks: (B:265:0x0631, B:267:0x0642, B:270:0x0654, B:275:0x0661, B:320:0x0717, B:273:0x0659, B:279:0x066c, B:280:0x0683, B:285:0x068e, B:287:0x0692, B:288:0x069c, B:290:0x06a2, B:292:0x06af, B:294:0x06b8, B:296:0x06bc, B:301:0x06c9, B:299:0x06c1, B:304:0x06da, B:309:0x06ed, B:312:0x06f8, B:316:0x0704, B:307:0x06e5, B:317:0x0711, B:318:0x0714, B:321:0x071f), top: B:501:0x0631, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:302:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:304:0x06da A[Catch: all -> 0x0669, TryCatch #6 {all -> 0x0669, blocks: (B:265:0x0631, B:267:0x0642, B:270:0x0654, B:275:0x0661, B:320:0x0717, B:273:0x0659, B:279:0x066c, B:280:0x0683, B:285:0x068e, B:287:0x0692, B:288:0x069c, B:290:0x06a2, B:292:0x06af, B:294:0x06b8, B:296:0x06bc, B:301:0x06c9, B:299:0x06c1, B:304:0x06da, B:309:0x06ed, B:312:0x06f8, B:316:0x0704, B:307:0x06e5, B:317:0x0711, B:318:0x0714, B:321:0x071f), top: B:501:0x0631, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:306:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:307:0x06e5 A[Catch: all -> 0x0669, TryCatch #6 {all -> 0x0669, blocks: (B:265:0x0631, B:267:0x0642, B:270:0x0654, B:275:0x0661, B:320:0x0717, B:273:0x0659, B:279:0x066c, B:280:0x0683, B:285:0x068e, B:287:0x0692, B:288:0x069c, B:290:0x06a2, B:292:0x06af, B:294:0x06b8, B:296:0x06bc, B:301:0x06c9, B:299:0x06c1, B:304:0x06da, B:309:0x06ed, B:312:0x06f8, B:316:0x0704, B:307:0x06e5, B:317:0x0711, B:318:0x0714, B:321:0x071f), top: B:501:0x0631, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:309:0x06ed A[Catch: all -> 0x0669, TryCatch #6 {all -> 0x0669, blocks: (B:265:0x0631, B:267:0x0642, B:270:0x0654, B:275:0x0661, B:320:0x0717, B:273:0x0659, B:279:0x066c, B:280:0x0683, B:285:0x068e, B:287:0x0692, B:288:0x069c, B:290:0x06a2, B:292:0x06af, B:294:0x06b8, B:296:0x06bc, B:301:0x06c9, B:299:0x06c1, B:304:0x06da, B:309:0x06ed, B:312:0x06f8, B:316:0x0704, B:307:0x06e5, B:317:0x0711, B:318:0x0714, B:321:0x071f), top: B:501:0x0631, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:311:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:312:0x06f8 A[Catch: all -> 0x0669, TryCatch #6 {all -> 0x0669, blocks: (B:265:0x0631, B:267:0x0642, B:270:0x0654, B:275:0x0661, B:320:0x0717, B:273:0x0659, B:279:0x066c, B:280:0x0683, B:285:0x068e, B:287:0x0692, B:288:0x069c, B:290:0x06a2, B:292:0x06af, B:294:0x06b8, B:296:0x06bc, B:301:0x06c9, B:299:0x06c1, B:304:0x06da, B:309:0x06ed, B:312:0x06f8, B:316:0x0704, B:307:0x06e5, B:317:0x0711, B:318:0x0714, B:321:0x071f), top: B:501:0x0631, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:319:0x0715  */
    /* JADX WARN: Code duplicated, block: B:324:0x0725  */
    /* JADX WARN: Code duplicated, block: B:325:0x0727 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:327:0x072a  */
    /* JADX WARN: Code duplicated, block: B:333:0x0739  */
    /* JADX WARN: Code duplicated, block: B:338:0x0748  */
    /* JADX WARN: Code duplicated, block: B:339:0x074a A[Catch: all -> 0x0745, TryCatch #1 {all -> 0x0745, blocks: (B:335:0x0740, B:339:0x074a, B:343:0x0756), top: B:492:0x0740 }] */
    /* JADX WARN: Code duplicated, block: B:343:0x0756 A[Catch: all -> 0x0745, TRY_LEAVE, TryCatch #1 {all -> 0x0745, blocks: (B:335:0x0740, B:339:0x074a, B:343:0x0756), top: B:492:0x0740 }] */
    /* JADX WARN: Code duplicated, block: B:346:0x0762 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:349:0x0769  */
    /* JADX WARN: Code duplicated, block: B:353:0x0771  */
    /* JADX WARN: Code duplicated, block: B:355:0x077c A[LOOP:2: B:494:0x0625->B:355:0x077c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:359:0x078e  */
    /* JADX WARN: Code duplicated, block: B:365:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:367:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:369:0x07dc A[LOOP:5: B:495:0x05a6->B:369:0x07dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:387:0x083e  */
    /* JADX WARN: Code duplicated, block: B:398:0x087a  */
    /* JADX WARN: Code duplicated, block: B:399:0x0883  */
    /* JADX WARN: Code duplicated, block: B:405:0x0896  */
    /* JADX WARN: Code duplicated, block: B:414:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:417:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:422:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:441:0x0987  */
    /* JADX WARN: Code duplicated, block: B:490:0x0600 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x0740 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:0x0631 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:513:0x066c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:514:0x0711 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:515:0x075f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:516:0x0764 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:517:0x071f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:518:0x0661 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:519:0x06a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:520:0x06c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:521:0x0704 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:522:0x0700 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:524:0x0717 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:529:0x05fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:530:0x0606 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:531:0x05e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:532:0x05da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:533:0x05ce A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x0b20, code lost:
    
        if (r2.mo12621e(r6, r31) == r5) goto L485;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:417:0x08c5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:441:0x0987, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v67, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v70 */
    /* JADX WARN: Type inference failed for: r7v71 */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C6432e requestData;
        Object objM19468a;
        AbstractC5163e abstractC5163e;
        AbstractC5163e abstractC5163e2;
        long j11;
        C5470a c5470a;
        EnumC9174a enumC9174a;
        Unit unit;
        boolean z9;
        C6836c c6836c;
        Object objMo12621e;
        AbstractC5163e abstractC5163e3;
        Object objMo12621e2;
        Object objM19495b;
        C5470a c5470a2;
        AbstractC6835b abstractC6835b;
        Object objM13292P;
        AbstractC5163e abstractC5163e4;
        C5470a c5470a3;
        Object objM13292P2;
        AbstractC5163e abstractC5163e5;
        C5470a c5470a4;
        Object objMo12621e3;
        C5470a c5470a5;
        AbstractC6850h abstractC6850h;
        long jM15046l;
        AbstractC5163e abstractC5163e6;
        StringBuilder sb2;
        C7308b c7308bM15633d;
        int i11;
        boolean z11;
        boolean z12;
        ByteBuffer byteBuffer;
        int i12;
        int i13;
        int i14;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        byte b9;
        int i15;
        ByteBuffer byteBuffer2;
        char c11;
        boolean z17;
        int i16;
        int i17;
        C7308b c7308bM15633d2;
        C7308b c7308b;
        int i18;
        int i19;
        boolean z18;
        int i21;
        int i22;
        int i23;
        int i24;
        ByteBuffer byteBuffer3;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i31;
        byte b11;
        int i32;
        int i33;
        ByteBuffer byteBuffer4;
        int i34;
        char c12;
        boolean z19;
        char c13;
        boolean z21;
        char c14;
        boolean z22;
        int i35;
        int i36;
        int i37;
        char c15;
        boolean z23;
        int i38;
        C7308b c7308bM15634e;
        boolean z24;
        int i39;
        String string;
        int iPosition;
        boolean z25;
        int i41;
        int i42;
        int i43;
        C7308b c7308bM15634e2;
        boolean z26;
        boolean z27;
        C5470a c5470a6;
        Object objMo12621e4;
        AbstractC5163e abstractC5163e7;
        Object objMo12621e5;
        AbstractC5163e abstractC5163e8;
        byte[] bArr;
        String strMo10783n;
        Long lValueOf;
        boolean z28;
        Object objMo12621e6;
        InterfaceC4868n0 interfaceC4868n0;
        C6431d c6431d;
        Object objMo12332a;
        AbstractC5163e abstractC5163e9;
        Object objMo12332a2;
        boolean z29;
        AbstractC6835b abstractC6835b2;
        C5459d c5459d;
        int i44 = this.f19316e;
        Unit unit2 = Unit.f28134a;
        StringBuilder sb3 = "call to 'resume' before 'invoke' with coroutine";
        Throwable th2 = null;
        switch (i44) {
            case 0:
                InterfaceC3530d interfaceC3530d = (InterfaceC3530d) this.f19315M;
                C13177c c13177c = (C13177c) this.f19314L;
                C0009b c0009b = c13177c.f48401M;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i45 = this.f19317f;
                if (i45 != 0) {
                    if (i45 == 1) {
                        C6432e c6432e = (C6432e) this.f19313H;
                        abstractC5163e = (AbstractC5163e) this.f19318s;
                        AbstractC11267qe.m20542b(obj);
                        requestData = c6432e;
                        objM19468a = obj;
                    } else {
                        if (i45 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    return unit2;
                }
                AbstractC11267qe.m20542b(obj);
                AbstractC5163e abstractC5163e10 = (AbstractC5163e) this.f19318s;
                Object obj2 = this.f19313H;
                C6431d c6431d2 = new C6431d();
                c6431d2.m14318d((C6431d) abstractC5163e10.f24158a);
                if (obj2 == null) {
                    c6431d2.f28189d = C9151c.f38010a;
                    InterfaceC5857u interfaceC5857uM14285a = AbstractC6416u.m14285a(Object.class);
                    c6431d2.m14317c(AbstractC11328u1.m20578a(interfaceC5857uM14285a, AbstractC5841f0.m13401d(interfaceC5857uM14285a), AbstractC6416u.f28156a.mo14287b(Object.class)));
                } else if (obj2 instanceof AbstractC9154f) {
                    c6431d2.f28189d = obj2;
                    c6431d2.m14317c(null);
                } else {
                    c6431d2.f28189d = obj2;
                    InterfaceC5857u interfaceC5857uM14285a2 = AbstractC6416u.m14285a(Object.class);
                    c6431d2.m14317c(AbstractC11328u1.m20578a(interfaceC5857uM14285a2, AbstractC5841f0.m13401d(interfaceC5857uM14285a2), AbstractC6416u.f28156a.mo14287b(Object.class)));
                }
                c0009b.m26K(AbstractC7305b.f30883b);
                requestData = c6431d2.m14316b();
                requestData.f28197f.m10778f(AbstractC3534h.f19325b, c13177c.f48402Q);
                Set setKeySet = requestData.f28194c.f19392c.keySet();
                AbstractC6405j.m14278f(setKeySet, "<this>");
                Set setUnmodifiableSet = Collections.unmodifiableSet(setKeySet);
                AbstractC6405j.m14277e(setUnmodifiableSet, "unmodifiableSet(this)");
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : setUnmodifiableSet) {
                    if (AbstractC7994r.f33901a.contains((String) obj3)) {
                        arrayList.add(obj3);
                    }
                }
                if (!arrayList.isEmpty()) {
                    String header = arrayList.toString();
                    AbstractC6405j.m14278f(header, "header");
                    throw new C0844q("Header(s) " + header + " are controlled by the engine and cannot be set explicitly");
                }
                for (InterfaceC3532f interfaceC3532f : requestData.f28198g) {
                    if (!interfaceC3530d.mo10770p().contains(interfaceC3532f)) {
                        throw new IllegalArgumentException(("Engine doesn't support " + interfaceC3532f).toString());
                    }
                }
                this.f19318s = abstractC5163e10;
                this.f19313H = requestData;
                this.f19317f = 1;
                objM19468a = AbstractC10204n5.m19468a(interfaceC3530d, requestData, this);
                if (objM19468a != enumC9174a2) {
                    abstractC5163e = abstractC5163e10;
                }
                return enumC9174a2;
                C6434g responseData = (C6434g) objM19468a;
                AbstractC6405j.m14278f(requestData, "requestData");
                AbstractC6405j.m14278f(responseData, "responseData");
                C0770b c0770b = new C0770b(c13177c);
                c0770b.f3739b = new C6428a(c0770b, requestData);
                c0770b.f3740c = new C0775g(c0770b, responseData);
                Object obj4 = responseData.f28215e;
                if (!(obj4 instanceof InterfaceC5753h0)) {
                    c0770b.getAttributes().m10778f(C0770b.f3737e, obj4);
                }
                AbstractC6835b abstractC6835bM2298e = c0770b.m2298e();
                c0009b.m26K(AbstractC7305b.f30884c);
                AbstractC0878d0.m2379u(abstractC6835bM2298e.mo1514d()).mo2405J(new C3528b(c13177c, abstractC6835bM2298e));
                this.f19318s = null;
                this.f19313H = null;
                this.f19317f = 2;
                break;
            case 1:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                switch (this.f19317f) {
                    case 0:
                        AbstractC11267qe.m20542b(obj);
                        abstractC5163e2 = (AbstractC5163e) this.f19318s;
                        C6836c c6836c2 = (C6836c) this.f19313H;
                        j11 = 0;
                        c5470a = c6836c2.f29773a;
                        Object obj5 = c6836c2.f29774b;
                        if (obj5 instanceof InterfaceC5753h0) {
                            AbstractC6835b abstractC6835bM2298e2 = ((C0770b) abstractC5163e2.f24158a).m2298e();
                            KClass kClass = c5470a.f25209a;
                            C6417v c6417v = AbstractC6416u.f28156a;
                            if (!AbstractC6405j.m14274b(kClass, c6417v.mo14287b(Unit.class))) {
                                if (!AbstractC6405j.m14274b(kClass, c6417v.mo14287b(Integer.TYPE))) {
                                    enumC9174a = enumC9174a3;
                                    unit = unit2;
                                    z9 = false;
                                    if (AbstractC6405j.m14274b(kClass, c6417v.mo14287b(C6846d.class)) ? true : AbstractC6405j.m14274b(kClass, c6417v.mo14287b(AbstractC6850h.class))) {
                                        this.f19318s = abstractC5163e2;
                                        this.f19313H = c5470a;
                                        this.f19314L = abstractC5163e2;
                                        this.f19315M = c5470a;
                                        this.f19317f = 4;
                                        objM13292P = ((C5743c0) ((InterfaceC5753h0) obj5)).m13292P(Long.MAX_VALUE, this);
                                        if (objM13292P != enumC9174a) {
                                            abstractC5163e4 = abstractC5163e2;
                                            c5470a3 = c5470a;
                                            c5470a2 = c5470a3;
                                            C6836c c6836c3 = new C6836c(c5470a3, objM13292P);
                                            this.f19318s = abstractC5163e2;
                                            this.f19313H = c5470a2;
                                            this.f19314L = null;
                                            this.f19315M = null;
                                            this.f19317f = 5;
                                            objMo12621e5 = abstractC5163e4.mo12621e(c6836c3, this);
                                            if (objMo12621e5 != enumC9174a) {
                                                abstractC5163e8 = abstractC5163e2;
                                                c6836c = (C6836c) objMo12621e5;
                                                abstractC5163e2 = abstractC5163e8;
                                                c5470a = c5470a2;
                                                if (c6836c != null) {
                                                    AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                                                }
                                            }
                                        }
                                    } else if (AbstractC6405j.m14274b(kClass, c6417v.mo14287b(byte[].class))) {
                                        this.f19318s = abstractC5163e2;
                                        this.f19313H = c5470a;
                                        this.f19314L = abstractC6835bM2298e2;
                                        this.f19317f = 6;
                                        objM19495b = AbstractC10235q5.m19495b((InterfaceC5753h0) obj5, this);
                                        if (objM19495b != enumC9174a) {
                                            c5470a2 = c5470a;
                                            abstractC6835b = abstractC6835bM2298e2;
                                            bArr = (byte[]) objM19495b;
                                            AbstractC6405j.m14278f(abstractC6835b, "<this>");
                                            InterfaceC7989m interfaceC7989mMo2301a = abstractC6835b.mo2301a();
                                            List list = AbstractC7994r.f33901a;
                                            strMo10783n = interfaceC7989mMo2301a.mo10783n("Content-Length");
                                            if (strMo10783n != null) {
                                                lValueOf = Long.valueOf(Long.parseLong(strMo10783n));
                                            } else {
                                                lValueOf = null;
                                            }
                                            if (AbstractC3558s.f19389a && abstractC6835b.mo2301a().mo10783n("Content-Encoding") == null) {
                                                z28 = true;
                                            } else {
                                                z28 = z9;
                                            }
                                            boolean zM14274b = AbstractC6405j.m14274b(((C0770b) abstractC5163e2.f24158a).m2297c().mo2300D(), C7997u.f33904d);
                                            if (z28 && !zM14274b && lValueOf != null && lValueOf.longValue() > j11) {
                                                if (bArr.length == ((int) lValueOf.longValue())) {
                                                    z9 = true;
                                                }
                                                if (!z9) {
                                                    throw new IllegalStateException(("Expected " + lValueOf + ", actual " + bArr.length).toString());
                                                }
                                            }
                                            C6836c c6836c4 = new C6836c(c5470a2, bArr);
                                            this.f19318s = abstractC5163e2;
                                            this.f19313H = c5470a2;
                                            this.f19314L = null;
                                            this.f19317f = 7;
                                            objMo12621e6 = abstractC5163e2.mo12621e(c6836c4, this);
                                            if (objMo12621e6 != enumC9174a) {
                                                abstractC5163e8 = abstractC5163e2;
                                                c6836c = (C6836c) objMo12621e6;
                                                abstractC5163e2 = abstractC5163e8;
                                                c5470a = c5470a2;
                                                if (c6836c != null) {
                                                    AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                                                }
                                            }
                                        }
                                    } else if (AbstractC6405j.m14274b(kClass, c6417v.mo14287b(InterfaceC5753h0.class))) {
                                        C0873b1 c0873b1 = new C0873b1((Job) abstractC6835bM2298e2.mo1514d().mo2090U(C0940y.f3999b));
                                        C5795l0 c5795l0M20616d = AbstractC11373wa.m20616d(abstractC5163e2, abstractC6835bM2298e2.mo1514d(), new C0154r0(obj5, abstractC6835bM2298e2, (Continuation) null, 17), 2);
                                        c5795l0M20616d.f26205a.mo2405J(new C3538l(c0873b1, 1));
                                        C6836c c6836c5 = new C6836c(c5470a, c5795l0M20616d.f26206b);
                                        this.f19318s = abstractC5163e2;
                                        this.f19313H = c5470a;
                                        this.f19317f = 8;
                                        objMo12621e2 = abstractC5163e2.mo12621e(c6836c5, this);
                                        if (objMo12621e2 != enumC9174a) {
                                            abstractC5163e3 = abstractC5163e2;
                                            c6836c = (C6836c) objMo12621e2;
                                            abstractC5163e2 = abstractC5163e3;
                                            if (c6836c != null) {
                                                AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                                            }
                                        }
                                    } else {
                                        if (AbstractC6405j.m14274b(kClass, c6417v.mo14287b(C7999w.class))) {
                                            AbstractC11337ua.m20579a((InterfaceC5753h0) obj5);
                                            C6836c c6836c6 = new C6836c(c5470a, abstractC6835bM2298e2.mo2307g());
                                            this.f19318s = abstractC5163e2;
                                            this.f19313H = c5470a;
                                            this.f19317f = 9;
                                            objMo12621e = abstractC5163e2.mo12621e(c6836c6, this);
                                            if (objMo12621e != enumC9174a) {
                                                abstractC5163e3 = abstractC5163e2;
                                                c6836c = (C6836c) objMo12621e;
                                                abstractC5163e2 = abstractC5163e3;
                                            }
                                        } else {
                                            c6836c = null;
                                        }
                                        if (c6836c != null) {
                                            AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                                        }
                                    }
                                    return enumC9174a;
                                }
                                this.f19318s = abstractC5163e2;
                                this.f19313H = c5470a;
                                this.f19314L = abstractC5163e2;
                                this.f19315M = c5470a;
                                this.f19317f = 2;
                                objM13292P2 = ((C5743c0) ((InterfaceC5753h0) obj5)).m13292P(Long.MAX_VALUE, this);
                                if (objM13292P2 != enumC9174a3) {
                                    abstractC5163e5 = abstractC5163e2;
                                    c5470a4 = c5470a;
                                    abstractC6850h = (AbstractC6850h) objM13292P2;
                                    if (!abstractC6850h.m15044h()) {
                                        abstractC5163e6 = abstractC5163e5;
                                    } else {
                                        jM15046l = abstractC6850h.m15046l();
                                        abstractC5163e6 = abstractC5163e5;
                                        if (jM15046l > j11 || EnumC1814f0.EDITION_MAX_VALUE < jM15046l) {
                                            unit = unit2;
                                            sb2 = new StringBuilder(16);
                                            if (abstractC6850h.m15044h()) {
                                                enumC9174a3 = enumC9174a3;
                                                c5470a4 = c5470a4;
                                            } else {
                                                c7308bM15633d = AbstractC7309c.m15633d(abstractC6850h, 1);
                                                if (c7308bM15633d == null) {
                                                    i11 = 0;
                                                    z16 = false;
                                                } else {
                                                    i11 = 0;
                                                    z11 = false;
                                                    while (true) {
                                                        try {
                                                            byteBuffer = c7308bM15633d.f29794a;
                                                            i12 = c7308bM15633d.f29795b;
                                                            i13 = c7308bM15633d.f29796c;
                                                            i14 = i12;
                                                            while (true) {
                                                                if (i14 < i13) {
                                                                    b9 = byteBuffer.get(i14);
                                                                    z13 = z11;
                                                                    i15 = b9 & 255;
                                                                    byteBuffer2 = byteBuffer;
                                                                    if ((b9 & 128) != 128) {
                                                                        c11 = (char) i15;
                                                                        if (i11 == Integer.MAX_VALUE) {
                                                                            z17 = false;
                                                                        } else {
                                                                            sb2.append(c11);
                                                                            i11++;
                                                                            z17 = true;
                                                                        }
                                                                        if (z17) {
                                                                            i14++;
                                                                            z11 = z13;
                                                                            byteBuffer = byteBuffer2;
                                                                        }
                                                                    }
                                                                    c7308bM15633d.m15022c(i14 - i12);
                                                                    z14 = false;
                                                                } else {
                                                                    z13 = z11;
                                                                    c7308bM15633d.m15022c(i13 - i12);
                                                                    z14 = true;
                                                                }
                                                            }
                                                            if (z14) {
                                                                z11 = z13;
                                                                z15 = true;
                                                            } else {
                                                                if (i11 == Integer.MAX_VALUE) {
                                                                    z11 = z13;
                                                                } else {
                                                                    z11 = true;
                                                                }
                                                                z15 = false;
                                                            }
                                                            if (z15) {
                                                                try {
                                                                    c7308bM15633d = AbstractC7309c.m15634e(abstractC6850h, c7308bM15633d);
                                                                    if (c7308bM15633d != null) {
                                                                        th2 = null;
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    z12 = false;
                                                                    if (z12) {
                                                                        AbstractC7309c.m15630a(abstractC6850h, c7308bM15633d);
                                                                    }
                                                                    throw th;
                                                                }
                                                            } else {
                                                                AbstractC7309c.m15630a(abstractC6850h, c7308bM15633d);
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            z12 = true;
                                                        }
                                                    }
                                                    z16 = z11;
                                                }
                                                if (z16) {
                                                    i16 = 0 - i11;
                                                    i17 = EnumC1814f0.EDITION_MAX_VALUE - i11;
                                                    c7308bM15633d2 = AbstractC7309c.m15633d(abstractC6850h, 1);
                                                    if (c7308bM15633d2 == null) {
                                                        enumC9174a3 = enumC9174a3;
                                                        c5470a4 = c5470a4;
                                                        i39 = 0;
                                                    } else {
                                                        c7308b = c7308bM15633d2;
                                                        i18 = 1;
                                                        i19 = 0;
                                                        while (true) {
                                                            try {
                                                                i21 = c7308b.f29796c;
                                                                i22 = i19;
                                                                i23 = c7308b.f29795b;
                                                                i24 = i21 - i23;
                                                                if (i24 >= i18) {
                                                                    try {
                                                                        byteBuffer3 = c7308b.f29794a;
                                                                        i25 = i22;
                                                                        i26 = i23;
                                                                        i27 = 0;
                                                                        i28 = 0;
                                                                        i29 = 0;
                                                                        while (true) {
                                                                            if (i26 < i21) {
                                                                                i31 = i21;
                                                                                b11 = byteBuffer3.get(i26);
                                                                                i32 = i26;
                                                                                i33 = b11 & 255;
                                                                                byteBuffer4 = byteBuffer3;
                                                                                if ((b11 & 128) != 0) {
                                                                                    if (i27 == 0) {
                                                                                        i28 = i33;
                                                                                        i36 = 128;
                                                                                        for (i35 = 1; i35 < 7 && (i28 & i36) != 0; i35++) {
                                                                                            i28 &= ~i36;
                                                                                            i36 >>= 1;
                                                                                            i27++;
                                                                                        }
                                                                                        i37 = i27 - 1;
                                                                                        if (i27 > i31 - i32) {
                                                                                            c7308b.m15022c(i32 - i23);
                                                                                            i18 = i27;
                                                                                        } else {
                                                                                            i29 = i27;
                                                                                            i27 = i37;
                                                                                        }
                                                                                    } else {
                                                                                        i34 = (i28 << 6) | (b11 & 127);
                                                                                        i27--;
                                                                                        if (i27 != 0) {
                                                                                            i28 = i34;
                                                                                        } else if ((i34 >>> 16) == 0) {
                                                                                            c14 = (char) i34;
                                                                                            if (i25 == i17) {
                                                                                                z22 = false;
                                                                                            } else {
                                                                                                sb2.append(c14);
                                                                                                i25++;
                                                                                                z22 = true;
                                                                                            }
                                                                                            if (!z22) {
                                                                                                c7308b.m15022c(((i32 - i23) - i29) + 1);
                                                                                                i18 = -1;
                                                                                            }
                                                                                            i28 = 0;
                                                                                        } else {
                                                                                            if (i34 > 1114111) {
                                                                                                AbstractC7309c.m15632c(i34);
                                                                                                throw th2;
                                                                                            }
                                                                                            c12 = (char) ((i34 >>> 10) + 55232);
                                                                                            if (i25 == i17) {
                                                                                                z19 = false;
                                                                                            } else {
                                                                                                sb2.append(c12);
                                                                                                i25++;
                                                                                                z19 = true;
                                                                                            }
                                                                                            if (z19) {
                                                                                                c13 = (char) ((i34 & 1023) + 56320);
                                                                                                if (i25 == i17) {
                                                                                                    z21 = false;
                                                                                                } else {
                                                                                                    sb2.append(c13);
                                                                                                    i25++;
                                                                                                    z21 = true;
                                                                                                }
                                                                                                if (!z21) {
                                                                                                }
                                                                                                i28 = 0;
                                                                                            }
                                                                                            c7308b.m15022c(((i32 - i23) - i29) + 1);
                                                                                            i18 = -1;
                                                                                        }
                                                                                    }
                                                                                    i26 = i32 + 1;
                                                                                    i21 = i31;
                                                                                    byteBuffer3 = byteBuffer4;
                                                                                } else {
                                                                                    if (i27 != 0) {
                                                                                        throw new C0776a("Expected " + i27 + " more character bytes", 6);
                                                                                    }
                                                                                    c15 = (char) i33;
                                                                                    if (i25 == i17) {
                                                                                        z23 = false;
                                                                                    } else {
                                                                                        sb2.append(c15);
                                                                                        i25++;
                                                                                        z23 = true;
                                                                                    }
                                                                                    if (z23) {
                                                                                        i26 = i32 + 1;
                                                                                        i21 = i31;
                                                                                        byteBuffer3 = byteBuffer4;
                                                                                    } else {
                                                                                        c7308b.m15022c(i32 - i23);
                                                                                        i18 = -1;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                c7308b.m15022c(i24);
                                                                                i18 = 0;
                                                                            }
                                                                            if (i18 == 0) {
                                                                                i18 = 1;
                                                                            } else if (i18 <= 0) {
                                                                                i18 = 0;
                                                                            }
                                                                            i24 = c7308b.f29796c - c7308b.f29795b;
                                                                            i22 = i25;
                                                                        }
                                                                    } catch (Throwable th5) {
                                                                        throw th5;
                                                                    }
                                                                }
                                                                i38 = i18;
                                                                if (i24 == 0) {
                                                                    try {
                                                                        c7308bM15634e = AbstractC7309c.m15634e(abstractC6850h, c7308b);
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        z18 = false;
                                                                        if (z18) {
                                                                            AbstractC7309c.m15630a(abstractC6850h, c7308b);
                                                                        }
                                                                        throw th;
                                                                    }
                                                                    break;
                                                                } else if (i24 >= i38 || c7308b.f29799f - c7308b.f29798e < 8) {
                                                                    AbstractC7309c.m15630a(abstractC6850h, c7308b);
                                                                    c7308bM15634e = AbstractC7309c.m15633d(abstractC6850h, i38);
                                                                } else {
                                                                    c7308bM15634e = c7308b;
                                                                }
                                                                if (c7308bM15634e == null) {
                                                                    z24 = false;
                                                                } else if (i38 <= 0) {
                                                                    c7308b = c7308bM15634e;
                                                                    z24 = true;
                                                                } else {
                                                                    i18 = i38;
                                                                    c7308b = c7308bM15634e;
                                                                    i19 = i22;
                                                                    enumC9174a3 = enumC9174a3;
                                                                    c5470a4 = c5470a4;
                                                                }
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                z18 = true;
                                                            }
                                                        }
                                                        if (z24) {
                                                            AbstractC7309c.m15630a(abstractC6850h, c7308b);
                                                        }
                                                        i39 = i22;
                                                    }
                                                    if (i39 < i16) {
                                                        throw new C0776a(AbstractC6317a.m14163g(i16, i39, "Premature end of stream: expected at least ", " chars but had only "), 6);
                                                    }
                                                } else {
                                                    enumC9174a3 = enumC9174a3;
                                                    c5470a4 = c5470a4;
                                                    if (i11 < 0) {
                                                        throw new C0776a(AbstractC6317a.m14163g(0, i11, "Premature end of stream: expected at least ", " chars but had only "), 6);
                                                    }
                                                }
                                            }
                                            string = sb2.toString();
                                            AbstractC6405j.m14277e(string, "StringBuilder(capacity).…builderAction).toString()");
                                        } else {
                                            int i46 = (int) jM15046l;
                                            Charset charset = AbstractC12151a.f46090a;
                                            AbstractC6405j.m14278f(charset, "charset");
                                            CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
                                            AbstractC6405j.m14277e(charsetDecoderNewDecoder, "charset.newDecoder()");
                                            CharBuffer charBuffer = AbstractC6436a.f28219a;
                                            if (i46 != 0) {
                                                if (abstractC6850h.f29818e - abstractC6850h.f29817d < i46) {
                                                    CharBuffer charBufferAllocate = CharBuffer.allocate(i46);
                                                    C7308b c7308bM15633d3 = AbstractC7309c.m15633d(abstractC6850h, 1);
                                                    if (c7308bM15633d3 == null) {
                                                        iPosition = i46;
                                                        unit = unit2;
                                                        z27 = false;
                                                    } else {
                                                        int i47 = 1;
                                                        int i48 = 1;
                                                        boolean z31 = false;
                                                        iPosition = i46;
                                                        while (true) {
                                                            try {
                                                                unit = unit2;
                                                                int i49 = c7308bM15633d3.f29796c - c7308bM15633d3.f29795b;
                                                                if (i49 >= i47) {
                                                                    try {
                                                                        if (!charBufferAllocate.hasRemaining() || iPosition == 0) {
                                                                            i41 = i48;
                                                                            iPosition = iPosition;
                                                                            i42 = 0;
                                                                        } else {
                                                                            ByteBuffer byteBuffer5 = c7308bM15633d3.f29794a;
                                                                            int i51 = c7308bM15633d3.f29795b;
                                                                            int i52 = c7308bM15633d3.f29796c - i51;
                                                                            ByteBuffer byteBuffer6 = AbstractC6191b.f27533a;
                                                                            ByteBuffer byteBufferM20443c = AbstractC11151kc.m20443c(byteBuffer5, i51, i52);
                                                                            int iLimit = byteBufferM20443c.limit();
                                                                            int iPosition2 = byteBufferM20443c.position();
                                                                            boolean z32 = iLimit - iPosition2 >= iPosition;
                                                                            if (z32) {
                                                                                i43 = iPosition;
                                                                                byteBufferM20443c.limit(iPosition2 + i43);
                                                                            } else {
                                                                                i43 = iPosition;
                                                                            }
                                                                            CoderResult coderResultDecode = charsetDecoderNewDecoder.decode(byteBufferM20443c, charBufferAllocate, z32);
                                                                            if (coderResultDecode.isMalformed() || coderResultDecode.isUnmappable()) {
                                                                                AbstractC6436a.m14324e(coderResultDecode);
                                                                            }
                                                                            i42 = (coderResultDecode.isUnderflow() && byteBufferM20443c.hasRemaining()) ? i48 + 1 : 1;
                                                                            byteBufferM20443c.limit(iLimit);
                                                                            iPosition = i43 - (byteBufferM20443c.position() - iPosition2);
                                                                            if (byteBufferM20443c.limit() != i52) {
                                                                                throw new IllegalStateException("Buffer's limit change is not allowed");
                                                                            }
                                                                            c7308bM15633d3.m15022c(byteBufferM20443c.position());
                                                                            z31 = z32;
                                                                            i41 = i42;
                                                                        }
                                                                        i49 = c7308bM15633d3.f29796c - c7308bM15633d3.f29795b;
                                                                        i47 = i42;
                                                                        i48 = i41;
                                                                    } catch (Throwable th8) {
                                                                        throw th8;
                                                                    }
                                                                }
                                                                if (i49 == 0) {
                                                                    try {
                                                                        c7308bM15634e2 = AbstractC7309c.m15634e(abstractC6850h, c7308bM15633d3);
                                                                    } catch (Throwable th9) {
                                                                        th = th9;
                                                                        z25 = false;
                                                                        if (z25) {
                                                                            AbstractC7309c.m15630a(abstractC6850h, c7308bM15633d3);
                                                                        }
                                                                        throw th;
                                                                    }
                                                                    break;
                                                                } else if (i49 < i47 || c7308bM15633d3.f29799f - c7308bM15633d3.f29798e < 8) {
                                                                    AbstractC7309c.m15630a(abstractC6850h, c7308bM15633d3);
                                                                    c7308bM15634e2 = AbstractC7309c.m15633d(abstractC6850h, i47);
                                                                } else {
                                                                    c7308bM15634e2 = c7308bM15633d3;
                                                                }
                                                                if (c7308bM15634e2 == null) {
                                                                    z26 = false;
                                                                } else {
                                                                    c7308bM15633d3 = c7308bM15634e2;
                                                                    if (i47 <= 0) {
                                                                        z26 = true;
                                                                    } else {
                                                                        unit2 = unit;
                                                                    }
                                                                }
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                z25 = true;
                                                            }
                                                        }
                                                        if (z26) {
                                                            AbstractC7309c.m15630a(abstractC6850h, c7308bM15633d3);
                                                        }
                                                        z27 = z31;
                                                    }
                                                    if (charBufferAllocate.hasRemaining() && !z27) {
                                                        CoderResult coderResultDecode2 = charsetDecoderNewDecoder.decode(AbstractC6436a.f28220b, charBufferAllocate, true);
                                                        if (coderResultDecode2.isMalformed() || coderResultDecode2.isUnmappable()) {
                                                            AbstractC6436a.m14324e(coderResultDecode2);
                                                        }
                                                    }
                                                    if (iPosition > 0) {
                                                        throw new EOFException("Not enough bytes available: had only " + (i46 - iPosition) + " instead of " + i46);
                                                    }
                                                    if (iPosition < 0) {
                                                        throw new AssertionError("remainingInputBytes < 0");
                                                    }
                                                    charBufferAllocate.flip();
                                                    string = charBufferAllocate.toString();
                                                    AbstractC6405j.m14277e(string, "cb.toString()");
                                                    c5470a4 = c5470a4;
                                                } else if (abstractC6850h.f29816c.hasArray()) {
                                                    ByteBuffer byteBuffer7 = abstractC6850h.f29816c;
                                                    byte[] bArrArray = byteBuffer7.array();
                                                    AbstractC6405j.m14277e(bArrArray, "bb.array()");
                                                    int iPosition3 = byteBuffer7.position() + byteBuffer7.arrayOffset() + abstractC6850h.m15045j().f29795b;
                                                    Charset charset2 = charsetDecoderNewDecoder.charset();
                                                    AbstractC6405j.m14277e(charset2, "charset()");
                                                    String str = new String(bArrArray, iPosition3, i46, charset2);
                                                    abstractC6850h.m15041a(i46);
                                                    enumC9174a3 = enumC9174a3;
                                                    unit = unit2;
                                                    c5470a4 = c5470a4;
                                                    string = str;
                                                } else {
                                                    CharBuffer charBufferAllocate2 = CharBuffer.allocate(i46);
                                                    ByteBuffer byteBuffer8 = abstractC6850h.f29816c;
                                                    int i53 = abstractC6850h.m15045j().f29795b;
                                                    ByteBuffer byteBuffer9 = AbstractC6191b.f27533a;
                                                    ByteBuffer byteBufferM20443c2 = AbstractC11151kc.m20443c(byteBuffer8, i53, i46);
                                                    CoderResult coderResultDecode3 = charsetDecoderNewDecoder.decode(byteBufferM20443c2, charBufferAllocate2, true);
                                                    if (coderResultDecode3.isMalformed() || coderResultDecode3.isUnmappable()) {
                                                        AbstractC6436a.m14324e(coderResultDecode3);
                                                    }
                                                    charBufferAllocate2.flip();
                                                    abstractC6850h.m15041a(byteBufferM20443c2.position());
                                                    string = charBufferAllocate2.toString();
                                                    AbstractC6405j.m14277e(string, "cb.toString()");
                                                }
                                            }
                                            unit = unit2;
                                            c5470a4 = c5470a4;
                                        }
                                        C6836c c6836c7 = new C6836c(c5470a, new Integer(Integer.parseInt(string)));
                                        this.f19318s = abstractC5163e2;
                                        c5470a6 = c5470a4;
                                        this.f19313H = c5470a6;
                                        Throwable th11 = th2;
                                        this.f19314L = th11;
                                        this.f19315M = th11;
                                        this.f19317f = 3;
                                        objMo12621e4 = abstractC5163e6.mo12621e(c6836c7, this);
                                        enumC9174a = enumC9174a3;
                                        if (objMo12621e4 != enumC9174a) {
                                            abstractC5163e7 = abstractC5163e2;
                                            c6836c = (C6836c) objMo12621e4;
                                            abstractC5163e2 = abstractC5163e7;
                                            c5470a = c5470a6;
                                            if (c6836c != null) {
                                                AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                                            }
                                        }
                                    }
                                    string = "";
                                    unit = unit2;
                                    c5470a4 = c5470a4;
                                    C6836c c6836c8 = new C6836c(c5470a, new Integer(Integer.parseInt(string)));
                                    this.f19318s = abstractC5163e2;
                                    c5470a6 = c5470a4;
                                    this.f19313H = c5470a6;
                                    Throwable th12 = th2;
                                    this.f19314L = th12;
                                    this.f19315M = th12;
                                    this.f19317f = 3;
                                    objMo12621e4 = abstractC5163e6.mo12621e(c6836c8, this);
                                    enumC9174a = enumC9174a3;
                                    if (objMo12621e4 != enumC9174a) {
                                        abstractC5163e7 = abstractC5163e2;
                                        c6836c = (C6836c) objMo12621e4;
                                        abstractC5163e2 = abstractC5163e7;
                                        c5470a = c5470a6;
                                        if (c6836c != null) {
                                            AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                                        }
                                    }
                                }
                                return enumC9174a;
                            }
                            AbstractC11337ua.m20579a((InterfaceC5753h0) obj5);
                            C6836c c6836c9 = new C6836c(c5470a, unit2);
                            this.f19318s = abstractC5163e2;
                            this.f19313H = c5470a;
                            this.f19317f = 1;
                            objMo12621e3 = abstractC5163e2.mo12621e(c6836c9, this);
                            if (objMo12621e3 != enumC9174a3) {
                                c5470a5 = c5470a;
                                c6836c = (C6836c) objMo12621e3;
                                c5470a = c5470a5;
                                unit = unit2;
                                if (c6836c != null) {
                                    AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                                }
                            }
                            enumC9174a = enumC9174a3;
                            return enumC9174a;
                        }
                        unit = unit2;
                        return unit;
                    case 1:
                        c5470a5 = (C5470a) this.f19313H;
                        AbstractC5163e abstractC5163e11 = (AbstractC5163e) this.f19318s;
                        AbstractC11267qe.m20542b(obj);
                        abstractC5163e2 = abstractC5163e11;
                        objMo12621e3 = obj;
                        c6836c = (C6836c) objMo12621e3;
                        c5470a = c5470a5;
                        unit = unit2;
                        if (c6836c != null) {
                            AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                        }
                        return unit;
                    case 2:
                        C5470a c5470a7 = (C5470a) this.f19315M;
                        AbstractC5163e abstractC5163e12 = (AbstractC5163e) ((CoroutineScope) this.f19314L);
                        c5470a4 = (C5470a) this.f19313H;
                        AbstractC5163e abstractC5163e13 = (AbstractC5163e) this.f19318s;
                        AbstractC11267qe.m20542b(obj);
                        c5470a = c5470a7;
                        abstractC5163e5 = abstractC5163e12;
                        abstractC5163e2 = abstractC5163e13;
                        j11 = 0;
                        objM13292P2 = obj;
                        abstractC6850h = (AbstractC6850h) objM13292P2;
                        if (!abstractC6850h.m15044h()) {
                            jM15046l = abstractC6850h.m15046l();
                            abstractC5163e6 = abstractC5163e5;
                            if (jM15046l > j11) {
                                unit = unit2;
                                sb2 = new StringBuilder(16);
                                if (abstractC6850h.m15044h()) {
                                    enumC9174a3 = enumC9174a3;
                                    c5470a4 = c5470a4;
                                } else {
                                    c7308bM15633d = AbstractC7309c.m15633d(abstractC6850h, 1);
                                    if (c7308bM15633d == null) {
                                        i11 = 0;
                                        z16 = false;
                                    } else {
                                        i11 = 0;
                                        z11 = false;
                                        while (true) {
                                            byteBuffer = c7308bM15633d.f29794a;
                                            i12 = c7308bM15633d.f29795b;
                                            i13 = c7308bM15633d.f29796c;
                                            i14 = i12;
                                            while (true) {
                                                if (i14 < i13) {
                                                    b9 = byteBuffer.get(i14);
                                                    z13 = z11;
                                                    i15 = b9 & 255;
                                                    byteBuffer2 = byteBuffer;
                                                    if ((b9 & 128) != 128) {
                                                        c11 = (char) i15;
                                                        if (i11 == Integer.MAX_VALUE) {
                                                            z17 = false;
                                                        } else {
                                                            sb2.append(c11);
                                                            i11++;
                                                            z17 = true;
                                                        }
                                                        if (z17) {
                                                            i14++;
                                                            z11 = z13;
                                                            byteBuffer = byteBuffer2;
                                                        }
                                                    }
                                                    c7308bM15633d.m15022c(i14 - i12);
                                                    z14 = false;
                                                } else {
                                                    z13 = z11;
                                                    c7308bM15633d.m15022c(i13 - i12);
                                                    z14 = true;
                                                }
                                            }
                                            if (z14) {
                                                z11 = z13;
                                                z15 = true;
                                            } else {
                                                if (i11 == Integer.MAX_VALUE) {
                                                    z11 = z13;
                                                } else {
                                                    z11 = true;
                                                }
                                                z15 = false;
                                            }
                                            if (z15) {
                                                AbstractC7309c.m15630a(abstractC6850h, c7308bM15633d);
                                            } else {
                                                c7308bM15633d = AbstractC7309c.m15634e(abstractC6850h, c7308bM15633d);
                                                if (c7308bM15633d != null) {
                                                    th2 = null;
                                                }
                                            }
                                        }
                                        z16 = z11;
                                    }
                                    if (z16) {
                                        i16 = 0 - i11;
                                        i17 = EnumC1814f0.EDITION_MAX_VALUE - i11;
                                        c7308bM15633d2 = AbstractC7309c.m15633d(abstractC6850h, 1);
                                        if (c7308bM15633d2 == null) {
                                            enumC9174a3 = enumC9174a3;
                                            c5470a4 = c5470a4;
                                            i39 = 0;
                                        } else {
                                            c7308b = c7308bM15633d2;
                                            i18 = 1;
                                            i19 = 0;
                                            while (true) {
                                                i21 = c7308b.f29796c;
                                                i22 = i19;
                                                i23 = c7308b.f29795b;
                                                i24 = i21 - i23;
                                                if (i24 >= i18) {
                                                    byteBuffer3 = c7308b.f29794a;
                                                    i25 = i22;
                                                    i26 = i23;
                                                    i27 = 0;
                                                    i28 = 0;
                                                    i29 = 0;
                                                    while (true) {
                                                        if (i26 < i21) {
                                                            i31 = i21;
                                                            b11 = byteBuffer3.get(i26);
                                                            i32 = i26;
                                                            i33 = b11 & 255;
                                                            byteBuffer4 = byteBuffer3;
                                                            if ((b11 & 128) != 0) {
                                                                if (i27 == 0) {
                                                                    i28 = i33;
                                                                    i36 = 128;
                                                                    while (i35 < 7) {
                                                                        i28 &= ~i36;
                                                                        i36 >>= 1;
                                                                        i27++;
                                                                    }
                                                                    i37 = i27 - 1;
                                                                    if (i27 > i31 - i32) {
                                                                        c7308b.m15022c(i32 - i23);
                                                                        i18 = i27;
                                                                    } else {
                                                                        i29 = i27;
                                                                        i27 = i37;
                                                                    }
                                                                } else {
                                                                    i34 = (i28 << 6) | (b11 & 127);
                                                                    i27--;
                                                                    if (i27 != 0) {
                                                                        i28 = i34;
                                                                    } else if ((i34 >>> 16) == 0) {
                                                                        c14 = (char) i34;
                                                                        if (i25 == i17) {
                                                                            z22 = false;
                                                                        } else {
                                                                            sb2.append(c14);
                                                                            i25++;
                                                                            z22 = true;
                                                                        }
                                                                        if (!z22) {
                                                                            c7308b.m15022c(((i32 - i23) - i29) + 1);
                                                                            i18 = -1;
                                                                        }
                                                                        i28 = 0;
                                                                    } else {
                                                                        if (i34 > 1114111) {
                                                                            AbstractC7309c.m15632c(i34);
                                                                            throw th2;
                                                                        }
                                                                        c12 = (char) ((i34 >>> 10) + 55232);
                                                                        if (i25 == i17) {
                                                                            z19 = false;
                                                                        } else {
                                                                            sb2.append(c12);
                                                                            i25++;
                                                                            z19 = true;
                                                                        }
                                                                        if (z19) {
                                                                            c13 = (char) ((i34 & 1023) + 56320);
                                                                            if (i25 == i17) {
                                                                                z21 = false;
                                                                            } else {
                                                                                sb2.append(c13);
                                                                                i25++;
                                                                                z21 = true;
                                                                            }
                                                                            if (!z21) {
                                                                            }
                                                                            i28 = 0;
                                                                        }
                                                                        c7308b.m15022c(((i32 - i23) - i29) + 1);
                                                                        i18 = -1;
                                                                    }
                                                                }
                                                                i26 = i32 + 1;
                                                                i21 = i31;
                                                                byteBuffer3 = byteBuffer4;
                                                            } else {
                                                                if (i27 != 0) {
                                                                    throw new C0776a("Expected " + i27 + " more character bytes", 6);
                                                                }
                                                                c15 = (char) i33;
                                                                if (i25 == i17) {
                                                                    z23 = false;
                                                                } else {
                                                                    sb2.append(c15);
                                                                    i25++;
                                                                    z23 = true;
                                                                }
                                                                if (z23) {
                                                                    c7308b.m15022c(i32 - i23);
                                                                    i18 = -1;
                                                                } else {
                                                                    i26 = i32 + 1;
                                                                    i21 = i31;
                                                                    byteBuffer3 = byteBuffer4;
                                                                }
                                                            }
                                                        } else {
                                                            c7308b.m15022c(i24);
                                                            i18 = 0;
                                                        }
                                                        if (i18 == 0) {
                                                            i18 = 1;
                                                        } else if (i18 <= 0) {
                                                            i18 = 0;
                                                        }
                                                        i24 = c7308b.f29796c - c7308b.f29795b;
                                                        i22 = i25;
                                                    }
                                                }
                                                i38 = i18;
                                                if (i24 == 0) {
                                                    c7308bM15634e = AbstractC7309c.m15634e(abstractC6850h, c7308b);
                                                    break;
                                                } else if (i24 >= i38) {
                                                    AbstractC7309c.m15630a(abstractC6850h, c7308b);
                                                    c7308bM15634e = AbstractC7309c.m15633d(abstractC6850h, i38);
                                                } else {
                                                    AbstractC7309c.m15630a(abstractC6850h, c7308b);
                                                    c7308bM15634e = AbstractC7309c.m15633d(abstractC6850h, i38);
                                                }
                                                if (c7308bM15634e == null) {
                                                    z24 = false;
                                                } else if (i38 <= 0) {
                                                    c7308b = c7308bM15634e;
                                                    z24 = true;
                                                } else {
                                                    i18 = i38;
                                                    c7308b = c7308bM15634e;
                                                    i19 = i22;
                                                    enumC9174a3 = enumC9174a3;
                                                    c5470a4 = c5470a4;
                                                }
                                            }
                                            if (z24) {
                                                AbstractC7309c.m15630a(abstractC6850h, c7308b);
                                            }
                                            i39 = i22;
                                        }
                                        if (i39 < i16) {
                                            throw new C0776a(AbstractC6317a.m14163g(i16, i39, "Premature end of stream: expected at least ", " chars but had only "), 6);
                                        }
                                    } else {
                                        enumC9174a3 = enumC9174a3;
                                        c5470a4 = c5470a4;
                                        if (i11 < 0) {
                                            throw new C0776a(AbstractC6317a.m14163g(0, i11, "Premature end of stream: expected at least ", " chars but had only "), 6);
                                        }
                                    }
                                }
                                string = sb2.toString();
                                AbstractC6405j.m14277e(string, "StringBuilder(capacity).…builderAction).toString()");
                            } else {
                                unit = unit2;
                                sb2 = new StringBuilder(16);
                                if (abstractC6850h.m15044h()) {
                                    enumC9174a3 = enumC9174a3;
                                    c5470a4 = c5470a4;
                                } else {
                                    c7308bM15633d = AbstractC7309c.m15633d(abstractC6850h, 1);
                                    if (c7308bM15633d == null) {
                                        i11 = 0;
                                        z16 = false;
                                    } else {
                                        i11 = 0;
                                        z11 = false;
                                        while (true) {
                                            byteBuffer = c7308bM15633d.f29794a;
                                            i12 = c7308bM15633d.f29795b;
                                            i13 = c7308bM15633d.f29796c;
                                            i14 = i12;
                                            while (true) {
                                                if (i14 < i13) {
                                                    b9 = byteBuffer.get(i14);
                                                    z13 = z11;
                                                    i15 = b9 & 255;
                                                    byteBuffer2 = byteBuffer;
                                                    if ((b9 & 128) != 128) {
                                                        c11 = (char) i15;
                                                        if (i11 == Integer.MAX_VALUE) {
                                                            z17 = false;
                                                        } else {
                                                            sb2.append(c11);
                                                            i11++;
                                                            z17 = true;
                                                        }
                                                        if (z17) {
                                                            i14++;
                                                            z11 = z13;
                                                            byteBuffer = byteBuffer2;
                                                        }
                                                    }
                                                    c7308bM15633d.m15022c(i14 - i12);
                                                    z14 = false;
                                                } else {
                                                    z13 = z11;
                                                    c7308bM15633d.m15022c(i13 - i12);
                                                    z14 = true;
                                                }
                                            }
                                            if (z14) {
                                                z11 = z13;
                                                z15 = true;
                                            } else {
                                                if (i11 == Integer.MAX_VALUE) {
                                                    z11 = z13;
                                                } else {
                                                    z11 = true;
                                                }
                                                z15 = false;
                                            }
                                            if (z15) {
                                                AbstractC7309c.m15630a(abstractC6850h, c7308bM15633d);
                                            } else {
                                                c7308bM15633d = AbstractC7309c.m15634e(abstractC6850h, c7308bM15633d);
                                                if (c7308bM15633d != null) {
                                                    th2 = null;
                                                }
                                            }
                                        }
                                        z16 = z11;
                                    }
                                    if (z16) {
                                        i16 = 0 - i11;
                                        i17 = EnumC1814f0.EDITION_MAX_VALUE - i11;
                                        c7308bM15633d2 = AbstractC7309c.m15633d(abstractC6850h, 1);
                                        if (c7308bM15633d2 == null) {
                                            enumC9174a3 = enumC9174a3;
                                            c5470a4 = c5470a4;
                                            i39 = 0;
                                        } else {
                                            c7308b = c7308bM15633d2;
                                            i18 = 1;
                                            i19 = 0;
                                            while (true) {
                                                i21 = c7308b.f29796c;
                                                i22 = i19;
                                                i23 = c7308b.f29795b;
                                                i24 = i21 - i23;
                                                if (i24 >= i18) {
                                                    byteBuffer3 = c7308b.f29794a;
                                                    i25 = i22;
                                                    i26 = i23;
                                                    i27 = 0;
                                                    i28 = 0;
                                                    i29 = 0;
                                                    while (true) {
                                                        if (i26 < i21) {
                                                            i31 = i21;
                                                            b11 = byteBuffer3.get(i26);
                                                            i32 = i26;
                                                            i33 = b11 & 255;
                                                            byteBuffer4 = byteBuffer3;
                                                            if ((b11 & 128) != 0) {
                                                                if (i27 == 0) {
                                                                    i28 = i33;
                                                                    i36 = 128;
                                                                    while (i35 < 7) {
                                                                        i28 &= ~i36;
                                                                        i36 >>= 1;
                                                                        i27++;
                                                                    }
                                                                    i37 = i27 - 1;
                                                                    if (i27 > i31 - i32) {
                                                                        c7308b.m15022c(i32 - i23);
                                                                        i18 = i27;
                                                                    } else {
                                                                        i29 = i27;
                                                                        i27 = i37;
                                                                    }
                                                                } else {
                                                                    i34 = (i28 << 6) | (b11 & 127);
                                                                    i27--;
                                                                    if (i27 != 0) {
                                                                        i28 = i34;
                                                                    } else if ((i34 >>> 16) == 0) {
                                                                        c14 = (char) i34;
                                                                        if (i25 == i17) {
                                                                            z22 = false;
                                                                        } else {
                                                                            sb2.append(c14);
                                                                            i25++;
                                                                            z22 = true;
                                                                        }
                                                                        if (!z22) {
                                                                            c7308b.m15022c(((i32 - i23) - i29) + 1);
                                                                            i18 = -1;
                                                                        }
                                                                        i28 = 0;
                                                                    } else {
                                                                        if (i34 > 1114111) {
                                                                            AbstractC7309c.m15632c(i34);
                                                                            throw th2;
                                                                        }
                                                                        c12 = (char) ((i34 >>> 10) + 55232);
                                                                        if (i25 == i17) {
                                                                            z19 = false;
                                                                        } else {
                                                                            sb2.append(c12);
                                                                            i25++;
                                                                            z19 = true;
                                                                        }
                                                                        if (z19) {
                                                                            c13 = (char) ((i34 & 1023) + 56320);
                                                                            if (i25 == i17) {
                                                                                z21 = false;
                                                                            } else {
                                                                                sb2.append(c13);
                                                                                i25++;
                                                                                z21 = true;
                                                                            }
                                                                            if (!z21) {
                                                                            }
                                                                            i28 = 0;
                                                                        }
                                                                        c7308b.m15022c(((i32 - i23) - i29) + 1);
                                                                        i18 = -1;
                                                                    }
                                                                }
                                                                i26 = i32 + 1;
                                                                i21 = i31;
                                                                byteBuffer3 = byteBuffer4;
                                                            } else {
                                                                if (i27 != 0) {
                                                                    throw new C0776a("Expected " + i27 + " more character bytes", 6);
                                                                }
                                                                c15 = (char) i33;
                                                                if (i25 == i17) {
                                                                    z23 = false;
                                                                } else {
                                                                    sb2.append(c15);
                                                                    i25++;
                                                                    z23 = true;
                                                                }
                                                                if (z23) {
                                                                    c7308b.m15022c(i32 - i23);
                                                                    i18 = -1;
                                                                } else {
                                                                    i26 = i32 + 1;
                                                                    i21 = i31;
                                                                    byteBuffer3 = byteBuffer4;
                                                                }
                                                            }
                                                        } else {
                                                            c7308b.m15022c(i24);
                                                            i18 = 0;
                                                        }
                                                        if (i18 == 0) {
                                                            i18 = 1;
                                                        } else if (i18 <= 0) {
                                                            i18 = 0;
                                                        }
                                                        i24 = c7308b.f29796c - c7308b.f29795b;
                                                        i22 = i25;
                                                    }
                                                }
                                                i38 = i18;
                                                if (i24 == 0) {
                                                    c7308bM15634e = AbstractC7309c.m15634e(abstractC6850h, c7308b);
                                                    break;
                                                } else if (i24 >= i38) {
                                                    AbstractC7309c.m15630a(abstractC6850h, c7308b);
                                                    c7308bM15634e = AbstractC7309c.m15633d(abstractC6850h, i38);
                                                } else {
                                                    AbstractC7309c.m15630a(abstractC6850h, c7308b);
                                                    c7308bM15634e = AbstractC7309c.m15633d(abstractC6850h, i38);
                                                }
                                                if (c7308bM15634e == null) {
                                                    z24 = false;
                                                } else if (i38 <= 0) {
                                                    c7308b = c7308bM15634e;
                                                    z24 = true;
                                                } else {
                                                    i18 = i38;
                                                    c7308b = c7308bM15634e;
                                                    i19 = i22;
                                                    enumC9174a3 = enumC9174a3;
                                                    c5470a4 = c5470a4;
                                                }
                                            }
                                            if (z24) {
                                                AbstractC7309c.m15630a(abstractC6850h, c7308b);
                                            }
                                            i39 = i22;
                                        }
                                        if (i39 < i16) {
                                            throw new C0776a(AbstractC6317a.m14163g(i16, i39, "Premature end of stream: expected at least ", " chars but had only "), 6);
                                        }
                                    } else {
                                        enumC9174a3 = enumC9174a3;
                                        c5470a4 = c5470a4;
                                        if (i11 < 0) {
                                            throw new C0776a(AbstractC6317a.m14163g(0, i11, "Premature end of stream: expected at least ", " chars but had only "), 6);
                                        }
                                    }
                                }
                                string = sb2.toString();
                                AbstractC6405j.m14277e(string, "StringBuilder(capacity).…builderAction).toString()");
                            }
                            C6836c c6836c10 = new C6836c(c5470a, new Integer(Integer.parseInt(string)));
                            this.f19318s = abstractC5163e2;
                            c5470a6 = c5470a4;
                            this.f19313H = c5470a6;
                            Throwable th13 = th2;
                            this.f19314L = th13;
                            this.f19315M = th13;
                            this.f19317f = 3;
                            objMo12621e4 = abstractC5163e6.mo12621e(c6836c10, this);
                            enumC9174a = enumC9174a3;
                            if (objMo12621e4 != enumC9174a) {
                                abstractC5163e7 = abstractC5163e2;
                                c6836c = (C6836c) objMo12621e4;
                                abstractC5163e2 = abstractC5163e7;
                                c5470a = c5470a6;
                                if (c6836c != null) {
                                    AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                                }
                                return unit;
                            }
                            return enumC9174a;
                        }
                        abstractC5163e6 = abstractC5163e5;
                        string = "";
                        unit = unit2;
                        c5470a4 = c5470a4;
                        C6836c c6836c11 = new C6836c(c5470a, new Integer(Integer.parseInt(string)));
                        this.f19318s = abstractC5163e2;
                        c5470a6 = c5470a4;
                        this.f19313H = c5470a6;
                        Throwable th14 = th2;
                        this.f19314L = th14;
                        this.f19315M = th14;
                        this.f19317f = 3;
                        objMo12621e4 = abstractC5163e6.mo12621e(c6836c11, this);
                        enumC9174a = enumC9174a3;
                        if (objMo12621e4 != enumC9174a) {
                            abstractC5163e7 = abstractC5163e2;
                            c6836c = (C6836c) objMo12621e4;
                            abstractC5163e2 = abstractC5163e7;
                            c5470a = c5470a6;
                            if (c6836c != null) {
                                AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                            }
                            return unit;
                        }
                        return enumC9174a;
                    case 3:
                        C5470a c5470a8 = (C5470a) this.f19313H;
                        abstractC5163e7 = (AbstractC5163e) this.f19318s;
                        AbstractC11267qe.m20542b(obj);
                        c5470a6 = c5470a8;
                        unit = unit2;
                        objMo12621e4 = obj;
                        c6836c = (C6836c) objMo12621e4;
                        abstractC5163e2 = abstractC5163e7;
                        c5470a = c5470a6;
                        if (c6836c != null) {
                            AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                        }
                        return unit;
                    case 4:
                        c5470a3 = (C5470a) this.f19315M;
                        abstractC5163e4 = (AbstractC5163e) ((CoroutineScope) this.f19314L);
                        c5470a2 = (C5470a) this.f19313H;
                        abstractC5163e2 = (AbstractC5163e) this.f19318s;
                        AbstractC11267qe.m20542b(obj);
                        enumC9174a = enumC9174a3;
                        unit = unit2;
                        objM13292P = obj;
                        C6836c c6836c12 = new C6836c(c5470a3, objM13292P);
                        this.f19318s = abstractC5163e2;
                        this.f19313H = c5470a2;
                        this.f19314L = null;
                        this.f19315M = null;
                        this.f19317f = 5;
                        objMo12621e5 = abstractC5163e4.mo12621e(c6836c12, this);
                        if (objMo12621e5 != enumC9174a) {
                            abstractC5163e8 = abstractC5163e2;
                            c6836c = (C6836c) objMo12621e5;
                            abstractC5163e2 = abstractC5163e8;
                            c5470a = c5470a2;
                            if (c6836c != null) {
                                AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                            }
                            return unit;
                        }
                        return enumC9174a;
                    case 5:
                        C5470a c5470a9 = (C5470a) this.f19313H;
                        abstractC5163e8 = (AbstractC5163e) this.f19318s;
                        AbstractC11267qe.m20542b(obj);
                        c5470a2 = c5470a9;
                        unit = unit2;
                        objMo12621e5 = obj;
                        c6836c = (C6836c) objMo12621e5;
                        abstractC5163e2 = abstractC5163e8;
                        c5470a = c5470a2;
                        if (c6836c != null) {
                            AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                        }
                        return unit;
                    case 6:
                        abstractC6835b = (AbstractC6835b) ((CoroutineScope) this.f19314L);
                        c5470a2 = (C5470a) this.f19313H;
                        abstractC5163e2 = (AbstractC5163e) this.f19318s;
                        AbstractC11267qe.m20542b(obj);
                        enumC9174a = enumC9174a3;
                        unit = unit2;
                        z9 = false;
                        j11 = 0;
                        objM19495b = obj;
                        bArr = (byte[]) objM19495b;
                        AbstractC6405j.m14278f(abstractC6835b, "<this>");
                        InterfaceC7989m interfaceC7989mMo2301a2 = abstractC6835b.mo2301a();
                        List list2 = AbstractC7994r.f33901a;
                        strMo10783n = interfaceC7989mMo2301a2.mo10783n("Content-Length");
                        if (strMo10783n != null) {
                            lValueOf = Long.valueOf(Long.parseLong(strMo10783n));
                        } else {
                            lValueOf = null;
                        }
                        if (AbstractC3558s.f19389a) {
                            z28 = z9;
                        } else {
                            z28 = z9;
                        }
                        boolean zM14274b2 = AbstractC6405j.m14274b(((C0770b) abstractC5163e2.f24158a).m2297c().mo2300D(), C7997u.f33904d);
                        if (z28) {
                            if (bArr.length == ((int) lValueOf.longValue())) {
                                z9 = true;
                            }
                            if (!z9) {
                                throw new IllegalStateException(("Expected " + lValueOf + ", actual " + bArr.length).toString());
                            }
                        }
                        C6836c c6836c13 = new C6836c(c5470a2, bArr);
                        this.f19318s = abstractC5163e2;
                        this.f19313H = c5470a2;
                        this.f19314L = null;
                        this.f19317f = 7;
                        objMo12621e6 = abstractC5163e2.mo12621e(c6836c13, this);
                        if (objMo12621e6 != enumC9174a) {
                            abstractC5163e8 = abstractC5163e2;
                            c6836c = (C6836c) objMo12621e6;
                            abstractC5163e2 = abstractC5163e8;
                            c5470a = c5470a2;
                            if (c6836c != null) {
                                AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                            }
                            return unit;
                        }
                        return enumC9174a;
                    case 7:
                        C5470a c5470a10 = (C5470a) this.f19313H;
                        abstractC5163e8 = (AbstractC5163e) this.f19318s;
                        AbstractC11267qe.m20542b(obj);
                        c5470a2 = c5470a10;
                        unit = unit2;
                        objMo12621e6 = obj;
                        c6836c = (C6836c) objMo12621e6;
                        abstractC5163e2 = abstractC5163e8;
                        c5470a = c5470a2;
                        if (c6836c != null) {
                            AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                        }
                        return unit;
                    case 8:
                        C5470a c5470a11 = (C5470a) this.f19313H;
                        abstractC5163e3 = (AbstractC5163e) this.f19318s;
                        AbstractC11267qe.m20542b(obj);
                        c5470a = c5470a11;
                        unit = unit2;
                        objMo12621e2 = obj;
                        c6836c = (C6836c) objMo12621e2;
                        abstractC5163e2 = abstractC5163e3;
                        if (c6836c != null) {
                            AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                        }
                        return unit;
                    case 9:
                        C5470a c5470a12 = (C5470a) this.f19313H;
                        abstractC5163e3 = (AbstractC5163e) this.f19318s;
                        AbstractC11267qe.m20542b(obj);
                        c5470a = c5470a12;
                        unit = unit2;
                        objMo12621e = obj;
                        c6836c = (C6836c) objMo12621e;
                        abstractC5163e2 = abstractC5163e3;
                        if (c6836c != null) {
                            AbstractC4865m.f23258a.mo12798d("Transformed with default transformers response body for " + ((C0770b) abstractC5163e2.f24158a).m2297c().mo2302s() + " to " + c5470a.f25209a);
                        }
                        return unit;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            case 2:
                C4842a0 c4842a0 = (C4842a0) this.f19315M;
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                int i54 = this.f19317f;
                if (i54 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    interfaceC4868n0 = (InterfaceC4868n0) this.f19318s;
                    c6431d = (C6431d) this.f19313H;
                    this.f19318s = interfaceC4868n0;
                    this.f19313H = c6431d;
                    this.f19317f = 1;
                    objMo12332a = interfaceC4868n0.mo12332a(c6431d, this);
                    if (objMo12332a != enumC9174a4) {
                    }
                    return enumC9174a4;
                }
                if (i54 != 1) {
                    if (i54 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                c6431d = (C6431d) this.f19313H;
                interfaceC4868n0 = (InterfaceC4868n0) this.f19318s;
                AbstractC11267qe.m20542b(obj);
                objMo12332a = obj;
                C0770b c0770b2 = (C0770b) objMo12332a;
                c4842a0.getClass();
                if (!AbstractC4844b0.f23207a.contains(c0770b2.m2297c().mo2300D())) {
                    return c0770b2;
                }
                C4841a c4841a = C4842a0.f23200a;
                C13177c c13177c2 = (C13177c) this.f19314L;
                this.f19318s = null;
                this.f19313H = null;
                this.f19317f = 2;
                Object objM12327c = C4841a.m12327c(interfaceC4868n0, c6431d, c0770b2, c13177c2, this);
                if (objM12327c != enumC9174a4) {
                    return objM12327c;
                }
                return enumC9174a4;
            case 3:
                C4856h0 c4856h0 = (C4856h0) this.f19315M;
                EnumC9174a enumC9174a5 = EnumC9174a.COROUTINE_SUSPENDED;
                int i55 = this.f19317f;
                if (i55 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    abstractC5163e9 = (AbstractC5163e) this.f19318s;
                    Object obj6 = this.f19313H;
                    if (!(obj6 instanceof AbstractC9154f)) {
                        throw new IllegalStateException(AbstractC12166p.m21683d("\n|Fail to prepare request body for sending. \n|The body type is: " + AbstractC6416u.f28156a.mo14287b(obj6.getClass()) + ", with Content-Type: " + AbstractC11941y.m21328b((InterfaceC7996t) abstractC5163e9.f24158a) + ".\n|\n|If you expect serialized body, please check that you have installed the corresponding plugin(like `ContentNegotiation`) and set `Content-Type` header.").toString());
                    }
                    C6431d c6431d3 = (C6431d) abstractC5163e9.f24158a;
                    c6431d3.getClass();
                    c6431d3.f28189d = obj6;
                    c6431d3.m14317c(null);
                    c4856h0.getClass();
                    ArrayList arrayList2 = c4856h0.f23237a;
                    InterfaceC4868n0 c4852f0 = new C4852f0((C13177c) this.f19314L);
                    int iM15778h = AbstractC7333p.m15778h(arrayList2);
                    C5478g c5478g = new C5478g(iM15778h, AbstractC12602r1.m22135a(iM15778h, 0, -1), -1);
                    while (c5478g.f25227c) {
                        c4852f0 = new C4854g0((Function3) arrayList2.get(c5478g.nextInt()), c4852f0);
                    }
                    C6431d c6431d4 = (C6431d) abstractC5163e9.f24158a;
                    this.f19318s = abstractC5163e9;
                    this.f19317f = 1;
                    objMo12332a2 = c4852f0.mo12332a(c6431d4, this);
                    if (objMo12332a2 != enumC9174a5) {
                    }
                    return enumC9174a5;
                }
                if (i55 != 1) {
                    if (i55 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit2;
                }
                AbstractC5163e abstractC5163e14 = (AbstractC5163e) this.f19318s;
                AbstractC11267qe.m20542b(obj);
                abstractC5163e9 = abstractC5163e14;
                objMo12332a2 = obj;
                this.f19318s = null;
                this.f19317f = 2;
                if (abstractC5163e9.mo12621e((C0770b) objMo12332a2, this) != enumC9174a5) {
                    return unit2;
                }
                return enumC9174a5;
            case 4:
                return m10768i(obj);
            default:
                C5466k c5466k = (C5466k) this.f19315M;
                EnumC9174a enumC9174a6 = EnumC9174a.COROUTINE_SUSPENDED;
                int i56 = this.f19317f;
                try {
                    if (i56 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        AbstractC5163e abstractC5163e15 = (AbstractC5163e) this.f19313H;
                        abstractC6835b2 = (AbstractC6835b) this.f19314L;
                        if (c5466k.f25196b == EnumC5460e.NONE || abstractC6835b2.mo2303b().getAttributes().m10774b(AbstractC5467l.f25200b)) {
                            return unit2;
                        }
                        c5459d = (C5459d) abstractC6835b2.mo2303b().getAttributes().m10775c(AbstractC5467l.f25199a);
                        StringBuilder sb4 = new StringBuilder();
                        AbstractC11292s1.m20557d(sb4, abstractC6835b2.mo2303b().m2298e(), c5466k.f25196b, c5466k.f25198d);
                        Object objMo12619b = abstractC5163e15.mo12619b();
                        this.f19313H = abstractC6835b2;
                        this.f19314L = c5459d;
                        this.f19318s = sb4;
                        this.f19317f = 1;
                        sb3 = sb4;
                        if (abstractC5163e15.mo12621e(objMo12619b, this) != enumC9174a6) {
                        }
                        return enumC9174a6;
                    }
                    if (i56 != 1) {
                        if (i56 == 2) {
                            AbstractC11267qe.m20542b(obj);
                            return unit2;
                        }
                        if (i56 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th15 = (Throwable) this.f19313H;
                        AbstractC11267qe.m20542b(obj);
                        throw th15;
                    }
                    StringBuilder sb5 = (StringBuilder) this.f19318s;
                    c5459d = (C5459d) this.f19314L;
                    abstractC6835b2 = (AbstractC6835b) this.f19313H;
                    AbstractC11267qe.m20542b(obj);
                    sb3 = sb5;
                    String string2 = sb3.toString();
                    AbstractC6405j.m14277e(string2, "header.toString()");
                    c5459d.m13008e(string2);
                    if (c5466k.f25196b.m13009a()) {
                        return unit2;
                    }
                    this.f19313H = null;
                    this.f19314L = null;
                    this.f19318s = null;
                    this.f19317f = 2;
                    if (c5459d.m13005b(this) != enumC9174a6) {
                        return unit2;
                    }
                    return enumC9174a6;
                } catch (Throwable th16) {
                    try {
                        C5466k.m13013b(c5466k, sb3, abstractC6835b2.mo2303b().m2297c(), th16);
                        try {
                            throw th16;
                        } catch (Throwable th17) {
                            th = th17;
                            z29 = true;
                            String string3 = sb3.toString();
                            AbstractC6405j.m14277e(string3, "header.toString()");
                            c5459d.m13008e(string3);
                            if (!z29 && c5466k.f25196b.m13009a()) {
                                throw th;
                            }
                            this.f19313H = th;
                            this.f19314L = null;
                            this.f19318s = null;
                            this.f19317f = 3;
                            if (c5459d.m13005b(this) != enumC9174a6) {
                                throw th;
                            }
                            return enumC9174a6;
                        }
                    } catch (Throwable th18) {
                        th = th18;
                        z29 = false;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3529c(C5466k c5466k, Continuation continuation) {
        super(3, continuation);
        this.f19316e = 5;
        this.f19315M = c5466k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3529c(Object obj, C13177c c13177c, Continuation continuation, int i11) {
        super(3, continuation);
        this.f19316e = i11;
        this.f19315M = obj;
        this.f19314L = c13177c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3529c(C13177c c13177c, InterfaceC3530d interfaceC3530d, Continuation continuation) {
        super(3, continuation);
        this.f19316e = 0;
        this.f19314L = c13177c;
        this.f19315M = interfaceC3530d;
    }
}
