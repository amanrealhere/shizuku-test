package p522w9;

import com.samsung.android.ocr.AbstractC2834b;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import ls.AbstractC6835b;
import lt.AbstractC6850h;
import mu.AbstractC7332o;
import p004a3.C0079g;
import p199hs.C5468m;
import p199hs.EnumC5460e;
import p355os.C7978e;
import p545x9.AbstractC11917w;
import p566xx.AbstractC12151a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: w9.s1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11292s1 {
    /* JADX INFO: renamed from: a */
    public static final void m20554a(StringBuilder sb2, String key, String value) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(value, "value");
        Appendable appendableAppend = sb2.append((CharSequence) ("-> " + key + ": " + value));
        AbstractC6405j.m14277e(appendableAppend, "append(value)");
        AbstractC6405j.m14277e(appendableAppend.append('\n'), "append('\\n')");
    }

    /* JADX INFO: renamed from: b */
    public static final void m20555b(StringBuilder sb2, Set headers, List sanitizedHeaders) {
        AbstractC6405j.m14278f(headers, "headers");
        AbstractC6405j.m14278f(sanitizedHeaders, "sanitizedHeaders");
        for (Map.Entry entry : AbstractC7332o.m15754p0(AbstractC7332o.m15762v0(headers), new C0079g(11))) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            Iterator it = sanitizedHeaders.iterator();
            if (it.hasNext()) {
                throw AbstractC2834b.m8490g(it);
            }
            m20554a(sb2, str, AbstractC7332o.m15727O(list, "; ", null, null, null, 62));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m20556c(StringBuilder sb2, C7978e c7978e, InterfaceC5753h0 interfaceC5753h0, AbstractC9529c abstractC9529c) {
        C5468m c5468m;
        Charset charsetM21308a;
        StringBuilder sb3;
        Charset charset;
        String strM20508d;
        if (abstractC9529c instanceof C5468m) {
            c5468m = (C5468m) abstractC9529c;
            int i11 = c5468m.f25201H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5468m.f25201H = i11 - Integer.MIN_VALUE;
            } else {
                c5468m = new C5468m(abstractC9529c);
            }
        } else {
            c5468m = new C5468m(abstractC9529c);
        }
        Object objM13292P = c5468m.f25204s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5468m.f25201H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM13292P);
            sb2.append("BODY Content-Type: " + c7978e);
            sb2.append('\n');
            sb2.append("BODY START");
            sb2.append('\n');
            if (c7978e == null || (charsetM21308a = AbstractC11917w.m21308a(c7978e)) == null) {
                charsetM21308a = AbstractC12151a.f46090a;
            }
            try {
                c5468m.f25202e = sb2;
                c5468m.f25203f = charsetM21308a;
                c5468m.f25201H = 1;
                objM13292P = ((C5743c0) interfaceC5753h0).m13292P(Long.MAX_VALUE, c5468m);
                if (objM13292P == enumC9174a) {
                    return enumC9174a;
                }
                Charset charset2 = charsetM21308a;
                sb3 = sb2;
                charset = charset2;
            } catch (Throwable unused) {
                sb3 = sb2;
                strM20508d = null;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            charset = c5468m.f25203f;
            sb3 = c5468m.f25202e;
            try {
                AbstractC11267qe.m20542b(objM13292P);
            } catch (Throwable unused2) {
                sb2 = sb3;
                sb3 = sb2;
                strM20508d = null;
            }
        }
        strM20508d = AbstractC11210ne.m20508d((AbstractC6850h) objM13292P, charset);
        if (strM20508d == null) {
            strM20508d = "[response body omitted]";
        }
        sb3.append(strM20508d);
        sb3.append("\nBODY END");
        return Unit.f28134a;
    }

    /* JADX INFO: renamed from: d */
    public static final void m20557d(StringBuilder sb2, AbstractC6835b abstractC6835b, EnumC5460e level, List sanitizedHeaders) {
        AbstractC6405j.m14278f(level, "level");
        AbstractC6405j.m14278f(sanitizedHeaders, "sanitizedHeaders");
        if (level.m13011c()) {
            sb2.append("RESPONSE: " + abstractC6835b.mo2307g());
            sb2.append('\n');
            sb2.append("METHOD: " + abstractC6835b.mo2303b().m2297c().mo2300D());
            sb2.append('\n');
            sb2.append("FROM: " + abstractC6835b.mo2303b().m2297c().mo2302s());
            sb2.append('\n');
        }
        if (level.m13010b()) {
            sb2.append("COMMON HEADERS");
            sb2.append('\n');
            m20555b(sb2, abstractC6835b.mo2301a().entries(), sanitizedHeaders);
        }
    }
}
