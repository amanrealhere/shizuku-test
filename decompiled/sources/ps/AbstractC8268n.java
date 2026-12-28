package ps;

import ca.C1603a;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p359ow.C8055d;
import p404qs.C8687a;
import p404qs.C8688b;
import p404qs.C8690d;
import p404qs.C8691e;
import p404qs.C8696j;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11900u6;
import p545x9.AbstractC11912v6;
import p566xx.AbstractC12165o;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ps.n */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8268n {

    /* JADX INFO: renamed from: a */
    public static final Set f34835a = AbstractC7329l.m15683Q(new Character[]{'/', '?', '#', '@'});

    /* JADX INFO: renamed from: b */
    public static final C8055d f34836b = AbstractC11900u6.m21291a(AbstractC7333p.m15780j("HTTP/1.0", "HTTP/1.1"), C8687a.f36494c, C8688b.f36497c);

    /* JADX INFO: renamed from: a */
    public static final void m17361a(C8691e c8691e, char c11) {
        throw new C1603a("Character with code " + (c11 & 255) + " is not allowed in header names, \n" + ((Object) c8691e));
    }

    /* JADX INFO: renamed from: b */
    public static final int m17362b(C8691e c8691e, C8696j c8696j) {
        int i11 = c8696j.f36525b;
        for (int i12 = c8696j.f36524a; i12 < i11; i12++) {
            char cCharAt = c8691e.charAt(i12);
            if (cCharAt == ':' && i12 != c8696j.f36524a) {
                c8696j.f36524a = i12 + 1;
                return i12;
            }
            if (AbstractC6405j.m14279g(cCharAt, 32) <= 0 || AbstractC12165o.m21673t("\"(),/:;<=>?@[\\]{}", cCharAt)) {
                int i13 = c8696j.f36524a;
                if (cCharAt == ':') {
                    throw new C1603a("Empty header names are not allowed as per RFC7230.", false);
                }
                if (i12 == i13) {
                    throw new C1603a("Multiline headers via line folding is not supported since it is deprecated as per RFC7230.", false);
                }
                m17361a(c8691e, cCharAt);
                throw null;
            }
        }
        throw new C1603a("No colon in HTTP header in " + c8691e.subSequence(c8696j.f36524a, c8696j.f36525b).toString() + " in builder: \n" + ((Object) c8691e));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073 A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:23:0x006a, B:25:0x0073, B:29:0x007b, B:32:0x0086, B:35:0x0096, B:38:0x00a2, B:40:0x00a7, B:58:0x00d5, B:43:0x00af, B:54:0x00c5, B:55:0x00cb, B:56:0x00ce, B:57:0x00cf, B:59:0x00e9, B:60:0x00f0, B:61:0x00f1, B:63:0x00fb), top: B:72:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:29:0x007b A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:23:0x006a, B:25:0x0073, B:29:0x007b, B:32:0x0086, B:35:0x0096, B:38:0x00a2, B:40:0x00a7, B:58:0x00d5, B:43:0x00af, B:54:0x00c5, B:55:0x00cb, B:56:0x00ce, B:57:0x00cf, B:59:0x00e9, B:60:0x00f0, B:61:0x00f1, B:63:0x00fb), top: B:72:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0086 A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:23:0x006a, B:25:0x0073, B:29:0x007b, B:32:0x0086, B:35:0x0096, B:38:0x00a2, B:40:0x00a7, B:58:0x00d5, B:43:0x00af, B:54:0x00c5, B:55:0x00cb, B:56:0x00ce, B:57:0x00cf, B:59:0x00e9, B:60:0x00f0, B:61:0x00f1, B:63:0x00fb), top: B:72:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0096 A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:23:0x006a, B:25:0x0073, B:29:0x007b, B:32:0x0086, B:35:0x0096, B:38:0x00a2, B:40:0x00a7, B:58:0x00d5, B:43:0x00af, B:54:0x00c5, B:55:0x00cb, B:56:0x00ce, B:57:0x00cf, B:59:0x00e9, B:60:0x00f0, B:61:0x00f1, B:63:0x00fb), top: B:72:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7 A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:23:0x006a, B:25:0x0073, B:29:0x007b, B:32:0x0086, B:35:0x0096, B:38:0x00a2, B:40:0x00a7, B:58:0x00d5, B:43:0x00af, B:54:0x00c5, B:55:0x00cb, B:56:0x00ce, B:57:0x00cf, B:59:0x00e9, B:60:0x00f0, B:61:0x00f1, B:63:0x00fb), top: B:72:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:23:0x006a, B:25:0x0073, B:29:0x007b, B:32:0x0086, B:35:0x0096, B:38:0x00a2, B:40:0x00a7, B:58:0x00d5, B:43:0x00af, B:54:0x00c5, B:55:0x00cb, B:56:0x00ce, B:57:0x00cf, B:59:0x00e9, B:60:0x00f0, B:61:0x00f1, B:63:0x00fb), top: B:72:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f1 A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:23:0x006a, B:25:0x0073, B:29:0x007b, B:32:0x0086, B:35:0x0096, B:38:0x00a2, B:40:0x00a7, B:58:0x00d5, B:43:0x00af, B:54:0x00c5, B:55:0x00cb, B:56:0x00ce, B:57:0x00cf, B:59:0x00e9, B:60:0x00f0, B:61:0x00f1, B:63:0x00fb), top: B:72:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #1 {all -> 0x0077, blocks: (B:23:0x006a, B:25:0x0073, B:29:0x007b, B:32:0x0086, B:35:0x0096, B:38:0x00a2, B:40:0x00a7, B:58:0x00d5, B:43:0x00af, B:54:0x00c5, B:55:0x00cb, B:56:0x00ce, B:57:0x00cf, B:59:0x00e9, B:60:0x00f0, B:61:0x00f1, B:63:0x00fb), top: B:72:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00a2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:80:0x00cb A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0066 -> B:72:0x006a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public static final java.lang.Object m17363c(io.ktor.utils.p222io.InterfaceC5753h0 r17, p404qs.C8691e r18, p404qs.C8696j r19, su.AbstractC9529c r20) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ps.AbstractC8268n.m17363c(io.ktor.utils.io.h0, qs.e, qs.j, su.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0091 A[Catch: all -> 0x0058, TRY_LEAVE, TryCatch #0 {all -> 0x0058, blocks: (B:20:0x0054, B:29:0x0087, B:33:0x0091), top: B:50:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6 A[Catch: all -> 0x00cd, TryCatch #3 {all -> 0x00cd, blocks: (B:37:0x00c2, B:39:0x00c6, B:43:0x00d1), top: B:56:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m17364d(InterfaceC5753h0 interfaceC5753h0, AbstractC9529c abstractC9529c) throws Throwable {
        C8267m c8267m;
        Throwable th2;
        C8691e c8691e;
        C8696j c8696j;
        C8691e c8691e2;
        InterfaceC5753h0 interfaceC5753h1;
        String strM17366f;
        int iM17365e;
        CharSequence charSequenceSubSequence;
        Object objM17363c;
        CharSequence charSequence;
        C8691e c8691e3;
        int i11;
        CharSequence charSequence2;
        C8263i c8263i;
        if (abstractC9529c instanceof C8267m) {
            c8267m = (C8267m) abstractC9529c;
            int i12 = c8267m.f34831M;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c8267m.f34831M = i12 - Integer.MIN_VALUE;
            } else {
                c8267m = new C8267m(abstractC9529c);
            }
        } else {
            c8267m = new C8267m(abstractC9529c);
        }
        Object obj = c8267m.f34830L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c8267m.f34831M;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(obj);
            C8691e c8691e4 = new C8691e();
            C8696j c8696j2 = new C8696j();
            c8696j2.f36524a = 0;
            c8696j2.f36525b = 0;
            try {
                c8267m.f34832e = interfaceC5753h0;
                c8267m.f34833f = c8691e4;
                c8267m.f34834s = c8696j2;
                c8267m.f34831M = 1;
                C5743c0 c5743c0 = (C5743c0) interfaceC5753h0;
                Object objM13297U = c5743c0.m13297U(c8691e4, SpenSettingSelectionInfo.FIND_TYPE_PAINTING, c8267m);
                if (objM13297U != enumC9174a) {
                    obj = objM13297U;
                    c8696j = c8696j2;
                    c8691e2 = c8691e4;
                    interfaceC5753h1 = c5743c0;
                    if (!((Boolean) obj).booleanValue()) {
                        return null;
                    }
                    c8696j.f36525b = c8691e2.f36514s;
                    strM17366f = m17366f(c8691e2, c8696j);
                    iM17365e = m17365e(c8691e2, c8696j);
                    AbstractC11912v6.m21304b(c8691e2, c8696j);
                    charSequenceSubSequence = c8691e2.subSequence(c8696j.f36524a, c8696j.f36525b);
                    c8696j.f36524a = c8696j.f36525b;
                    c8267m.f34832e = c8691e2;
                    c8267m.f34833f = strM17366f;
                    c8267m.f34834s = charSequenceSubSequence;
                    c8267m.f34829H = iM17365e;
                    c8267m.f34831M = 2;
                    objM17363c = m17363c(interfaceC5753h1, c8691e2, c8696j, c8267m);
                    if (objM17363c != enumC9174a) {
                        charSequence = strM17366f;
                        c8691e3 = c8691e2;
                        i11 = iM17365e;
                        charSequence2 = charSequenceSubSequence;
                        obj = objM17363c;
                        c8263i = (C8263i) obj;
                        if (c8263i == null) {
                            c8263i = new C8263i(c8691e3);
                        }
                        return new C8270p(charSequence, i11, charSequence2, c8263i, c8691e3);
                    }
                }
                return enumC9174a;
            } catch (Throwable th3) {
                th2 = th3;
                c8691e = c8691e4;
            }
        } else if (i13 == 1) {
            c8696j = (C8696j) c8267m.f34834s;
            c8691e2 = (C8691e) c8267m.f34833f;
            InterfaceC5753h0 interfaceC5753h2 = (InterfaceC5753h0) c8267m.f34832e;
            try {
                AbstractC11267qe.m20542b(obj);
                interfaceC5753h1 = interfaceC5753h2;
                if (!((Boolean) obj).booleanValue()) {
                    return null;
                }
                c8696j.f36525b = c8691e2.f36514s;
                strM17366f = m17366f(c8691e2, c8696j);
                iM17365e = m17365e(c8691e2, c8696j);
                AbstractC11912v6.m21304b(c8691e2, c8696j);
                charSequenceSubSequence = c8691e2.subSequence(c8696j.f36524a, c8696j.f36525b);
                c8696j.f36524a = c8696j.f36525b;
                c8267m.f34832e = c8691e2;
                c8267m.f34833f = strM17366f;
                c8267m.f34834s = charSequenceSubSequence;
                c8267m.f34829H = iM17365e;
                c8267m.f34831M = 2;
                objM17363c = m17363c(interfaceC5753h1, c8691e2, c8696j, c8267m);
                if (objM17363c != enumC9174a) {
                    charSequence = strM17366f;
                    c8691e3 = c8691e2;
                    i11 = iM17365e;
                    charSequence2 = charSequenceSubSequence;
                    obj = objM17363c;
                    c8263i = (C8263i) obj;
                    if (c8263i == null) {
                        c8263i = new C8263i(c8691e3);
                    }
                    return new C8270p(charSequence, i11, charSequence2, c8263i, c8691e3);
                }
                return enumC9174a;
            } catch (Throwable th4) {
                th2 = th4;
                c8691e = c8691e2;
            }
        } else {
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i14 = c8267m.f34829H;
            CharSequence charSequence3 = (CharSequence) c8267m.f34834s;
            CharSequence charSequence4 = c8267m.f34833f;
            c8691e = (C8691e) c8267m.f34832e;
            try {
                AbstractC11267qe.m20542b(obj);
                i11 = i14;
                charSequence2 = charSequence3;
                charSequence = charSequence4;
                c8691e3 = c8691e;
                try {
                    c8263i = (C8263i) obj;
                    if (c8263i == null) {
                        c8263i = new C8263i(c8691e3);
                    }
                    return new C8270p(charSequence, i11, charSequence2, c8263i, c8691e3);
                } catch (Throwable th5) {
                    th2 = th5;
                    c8691e = c8691e3;
                }
            } catch (Throwable th6) {
                th2 = th6;
            }
        }
        c8691e.m17853e();
        throw th2;
    }

    /* JADX INFO: renamed from: e */
    public static final int m17365e(C8691e c8691e, C8696j c8696j) {
        AbstractC11912v6.m21304b(c8691e, c8696j);
        int i11 = c8696j.f36525b;
        int i12 = 0;
        for (int i13 = c8696j.f36524a; i13 < i11; i13++) {
            char cCharAt = c8691e.charAt(i13);
            if (cCharAt == ' ') {
                if (i12 >= 100 && i12 <= 999) {
                    i11 = i13;
                    break;
                }
                throw new C1603a("Status-code must be 3-digit. Status received: " + i12 + '.');
            }
            if ('0' > cCharAt || cCharAt >= ':') {
                throw new NumberFormatException("Illegal digit " + cCharAt + " in status code " + c8691e.subSequence(c8696j.f36524a, AbstractC11912v6.m21303a(c8691e, c8696j)).toString());
            }
            i12 = (i12 * 10) + (cCharAt - '0');
        }
        c8696j.f36524a = i11;
        return i12;
    }

    /* JADX INFO: renamed from: f */
    public static final String m17366f(C8691e c8691e, C8696j c8696j) {
        AbstractC11912v6.m21304b(c8691e, c8696j);
        int i11 = c8696j.f36524a;
        int i12 = c8696j.f36525b;
        if (i11 >= i12) {
            throw new IllegalStateException(("Failed to parse version: " + ((Object) c8691e)).toString());
        }
        String str = (String) AbstractC7332o.m15751m0(C8055d.m17118G(f34836b, c8691e, i11, i12, C8261g.f34810f, 8));
        if (str != null) {
            c8696j.f36524a = str.length() + c8696j.f36524a;
            return str;
        }
        int iM21303a = AbstractC11912v6.m21303a(c8691e, c8696j);
        CharSequence charSequenceSubSequence = c8691e.subSequence(c8696j.f36524a, iM21303a);
        c8696j.f36524a = iM21303a;
        throw new C1603a("Unsupported HTTP version: " + ((Object) charSequenceSubSequence));
    }

    /* JADX INFO: renamed from: g */
    public static final void m17367g(C8690d c8690d) {
        if (AbstractC12165o.m21675v(c8690d, ":")) {
            throw new C1603a("Host header with ':' should contains port: " + ((Object) c8690d));
        }
        for (int i11 = 0; i11 < c8690d.length(); i11++) {
            Character chValueOf = Character.valueOf(c8690d.charAt(i11));
            Set set = f34835a;
            if (set.contains(chValueOf)) {
                throw new C1603a("Host cannot contain any of the following symbols: " + set);
            }
        }
    }
}
