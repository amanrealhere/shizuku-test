package p522w9;

import as.C0770b;
import ht.C5470a;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import ls.AbstractC6835b;
import ls.C6837d;
import lt.C6846d;
import p021ay.C0873b1;
import p021ay.C0940y;
import p021ay.InterfaceC0922s;
import p224iv.AbstractC5841f0;
import p224iv.InterfaceC5857u;
import p355os.C7978e;
import p405qu.InterfaceC8701e;
import p545x9.AbstractC11917w;
import p545x9.AbstractC11941y;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: w9.zd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11430zd {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m20689a(AbstractC6835b abstractC6835b, Charset charset, AbstractC9529c abstractC9529c) {
        C6837d c6837d;
        CharsetDecoder decoder;
        if (abstractC9529c instanceof C6837d) {
            c6837d = (C6837d) abstractC9529c;
            int i11 = c6837d.f29777s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6837d.f29777s = i11 - Integer.MIN_VALUE;
            } else {
                c6837d = new C6837d(abstractC9529c);
            }
        } else {
            c6837d = new C6837d(abstractC9529c);
        }
        Object objM2295a = c6837d.f29776f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6837d.f29777s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2295a);
            AbstractC6405j.m14278f(abstractC6835b, "<this>");
            C7978e c7978eM21327a = AbstractC11941y.m21327a(abstractC6835b);
            Charset charsetM21308a = c7978eM21327a != null ? AbstractC11917w.m21308a(c7978eM21327a) : null;
            if (charsetM21308a != null) {
                charset = charsetM21308a;
            }
            CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
            C0770b c0770bMo2303b = abstractC6835b.mo2303b();
            InterfaceC5857u interfaceC5857uM14285a = AbstractC6416u.m14285a(C6846d.class);
            C5470a c5470aM20578a = AbstractC11328u1.m20578a(interfaceC5857uM14285a, AbstractC5841f0.m13401d(interfaceC5857uM14285a), AbstractC6416u.f28156a.mo14287b(C6846d.class));
            c6837d.f29775e = charsetDecoderNewDecoder;
            c6837d.f29777s = 1;
            objM2295a = c0770bMo2303b.m2295a(c5470aM20578a, c6837d);
            if (objM2295a == enumC9174a) {
                return enumC9174a;
            }
            decoder = charsetDecoderNewDecoder;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            decoder = c6837d.f29775e;
            AbstractC11267qe.m20542b(objM2295a);
        }
        if (objM2295a == null) {
            throw new NullPointerException("null cannot be cast to non-null type io.ktor.utils.io.core.ByteReadPacket");
        }
        AbstractC6405j.m14277e(decoder, "decoder");
        return AbstractC11096hd.m20399a(decoder, (C6846d) objM2295a);
    }

    /* JADX INFO: renamed from: b */
    public static final void m20690b(AbstractC6835b abstractC6835b) {
        InterfaceC8701e interfaceC8701eMo2090U = abstractC6835b.mo1514d().mo2090U(C0940y.f3999b);
        AbstractC6405j.m14275c(interfaceC8701eMo2090U);
        ((C0873b1) ((InterfaceC0922s) interfaceC8701eMo2090U)).m2335q0();
    }
}
