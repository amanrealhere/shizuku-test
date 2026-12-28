package p461tq;

import com.samsung.android.security.keystore.AttestationUtils;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6414s;
import lu.C6864m;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import p086d7.C3951i;
import p086d7.C3952j;
import p099dq.AbstractC4012c;
import p100dr.C4034v;
import p126ep.C4288c;
import p126ep.EnumC4286a;
import p126ep.EnumC4287b;
import p131ey.AbstractC4374e1;
import p233j4.InterfaceC6057g;
import p257k3.AbstractC6317a;
import p302m4.C7149a;
import p302m4.C7151c;
import p302m4.C7154f;
import p522w9.AbstractC11079gf;
import p522w9.AbstractC11098hf;
import p522w9.AbstractC11267qe;
import p563xu.AbstractC12102j;
import p566xx.AbstractC12165o;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C9844k {

    /* JADX INFO: renamed from: a */
    public static final C9844k f40375a = new C9844k();

    /* JADX INFO: renamed from: b */
    public static final long f40376b;

    static {
        TimeUnit timeUnit = TimeUnit.DAYS;
        timeUnit.toMillis(7L);
        timeUnit.toMillis(1L);
        f40376b = TimeUnit.MINUTES.toMillis(5L);
    }

    /* JADX INFO: renamed from: d */
    public static Object m19060d(InterfaceC6057g interfaceC6057g, String str, long j11, AbstractC9529c abstractC9529c) {
        Object objM20403a = AbstractC11098hf.m20403a(interfaceC6057g, new C9840i(m19061e(str), j11, null, 2), abstractC9529c);
        return objM20403a == EnumC9174a.COROUTINE_SUSPENDED ? objM20403a : Unit.f28134a;
    }

    /* JADX INFO: renamed from: e */
    public static C7154f m19061e(String logPrefix) {
        AbstractC6405j.m14278f(logPrefix, "logPrefix");
        return AbstractC11079gf.m20392a("tlog_consistency_failure_since_" + m19063g(logPrefix));
    }

    /* JADX INFO: renamed from: f */
    public static C7154f m19062f(String logPrefix) {
        AbstractC6405j.m14278f(logPrefix, "logPrefix");
        return AbstractC11079gf.m20392a("tlog_consistency_pending_binding_expired_at_" + m19063g(logPrefix));
    }

    /* JADX INFO: renamed from: g */
    public static String m19063g(String str) {
        String strM21670Y = AbstractC12165o.m21670Y(str, '/');
        MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrDigest = messageDigest.digest(AbstractC8471a.m17564y(charset, "UTF_8", strM21670Y, charset, "getBytes(...)"));
        StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
        for (byte b9 : bArrDigest) {
            sb2.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b9)}, 1)));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: h */
    public static Object m19064h(InterfaceC6057g interfaceC6057g, String logPrefix, long j11, AbstractC9529c abstractC9529c) {
        AbstractC6405j.m14278f(logPrefix, "logPrefix");
        Object objM20403a = AbstractC11098hf.m20403a(interfaceC6057g, new C4034v(AbstractC11079gf.m20392a("tlog_consistency_verified_at_" + m19063g(logPrefix)), Math.min(j11, System.currentTimeMillis() + f40376b), m19061e(logPrefix), null), abstractC9529c);
        return objM20403a == EnumC9174a.COROUTINE_SUSPENDED ? objM20403a : Unit.f28134a;
    }

    /* JADX INFO: renamed from: i */
    public static C7154f m19065i(String logPrefix) {
        AbstractC6405j.m14278f(logPrefix, "logPrefix");
        return AbstractC11079gf.m20392a("tlog_consistency_store_integrity_lost_at_" + m19063g(logPrefix));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m19066a(InterfaceC6057g interfaceC6057g, String logPrefix, long j11, AbstractC9529c abstractC9529c) {
        C9829e c9829e;
        C7154f c7154f;
        C6414s c6414s;
        if (abstractC9529c instanceof C9829e) {
            c9829e = (C9829e) abstractC9529c;
            int i11 = c9829e.f40315M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9829e.f40315M = i11 - Integer.MIN_VALUE;
            } else {
                c9829e = new C9829e(this, abstractC9529c);
            }
        } else {
            c9829e = new C9829e(this, abstractC9529c);
        }
        Object obj = c9829e.f40313H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c9829e.f40315M;
        if (i12 != 0) {
            if (i12 == 1) {
                j11 = c9829e.f40318s;
                C7154f c7154f2 = c9829e.f40317f;
                InterfaceC6057g interfaceC6057g2 = (InterfaceC6057g) c9829e.f40316e;
                AbstractC11267qe.m20542b(obj);
                c7154f = c7154f2;
                interfaceC6057g = interfaceC6057g2;
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6414s = (C6414s) c9829e.f40316e;
                AbstractC11267qe.m20542b(obj);
            }
            return new Long(c6414s.f28154a);
        }
        AbstractC11267qe.m20542b(obj);
        AbstractC6405j.m14278f(logPrefix, "logPrefix");
        C7154f c7154fM20392a = AbstractC11079gf.m20392a("tlog_consistency_bootstrap_at_" + m19063g(logPrefix));
        C9826d c9826d = new C9826d(interfaceC6057g.getData(), c7154fM20392a, 0);
        c9829e.f40316e = interfaceC6057g;
        c9829e.f40317f = c7154fM20392a;
        c9829e.f40318s = j11;
        c9829e.f40315M = 1;
        Object objM11846m = AbstractC4374e1.m11846m(c9826d, c9829e);
        if (objM11846m != enumC9174a) {
            c7154f = c7154fM20392a;
            obj = objM11846m;
        }
        return enumC9174a;
        long j12 = j11;
        Long l11 = (Long) obj;
        if (l11 != null) {
            return l11;
        }
        C6414s c6414s2 = new C6414s();
        c6414s2.f28154a = j12;
        C4034v c4034v = new C4034v(1, j12, c6414s2, c7154f, null);
        c9829e.f40316e = c6414s2;
        c9829e.f40317f = null;
        c9829e.f40315M = 2;
        if (AbstractC11098hf.m20403a(interfaceC6057g, c4034v, c9829e) != enumC9174a) {
            c6414s = c6414s2;
            return new Long(c6414s.f28154a);
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0425  */
    /* JADX WARN: Code duplicated, block: B:102:0x0428  */
    /* JADX WARN: Code duplicated, block: B:104:0x042b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0436  */
    /* JADX WARN: Code duplicated, block: B:110:0x0452  */
    /* JADX WARN: Code duplicated, block: B:112:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0166  */
    /* JADX WARN: Code duplicated, block: B:28:0x016a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0172 A[Catch: all -> 0x017f, TryCatch #0 {all -> 0x017f, blocks: (B:29:0x016c, B:31:0x0172), top: B:112:0x016c }] */
    /* JADX WARN: Code duplicated, block: B:33:0x017c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0181  */
    /* JADX WARN: Code duplicated, block: B:41:0x018b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0190  */
    /* JADX WARN: Code duplicated, block: B:47:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:57:0x029f  */
    /* JADX WARN: Code duplicated, block: B:58:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:62:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:63:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:65:0x030d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0353  */
    /* JADX WARN: Code duplicated, block: B:72:0x036d  */
    /* JADX WARN: Code duplicated, block: B:73:0x036f  */
    /* JADX WARN: Code duplicated, block: B:78:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:80:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:82:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:84:0x03d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:87:0x03f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:93:0x0403  */
    /* JADX WARN: Code duplicated, block: B:96:0x0414  */
    /* JADX WARN: Code duplicated, block: B:98:0x041e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0421  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01fb, code lost:
    
        if (r1 == r6) goto L21;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x0190, please report this as an issue */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19067b(C7151c c7151c, String str, long j11, long j12, long j13, AbstractC9529c abstractC9529c) {
        C9838h c9838h;
        long j14;
        long j15;
        InterfaceC6057g interfaceC6057g;
        String str2;
        long j16;
        Object obj;
        C9844k c9844k;
        long jLongValue;
        String str3;
        C9844k c9844k2;
        long j17;
        long j18;
        long j19;
        long j21;
        String logPrefix;
        Continuation continuation;
        File file;
        Object objM20541a;
        boolean z9;
        Object obj2;
        boolean zM21648C;
        Object objM20403a;
        C7154f c7154fM20392a;
        C7154f c7154fM19061e;
        long j22;
        C7154f c7154fM20392a2;
        C7154f c7154fM20392a3;
        C7154f c7154fM19062f;
        C7154f c7154fM19065i;
        long j23;
        long j24;
        String str4;
        Object objM11846m;
        EnumC9174a enumC9174a;
        C9844k c9844k3;
        C7154f c7154f;
        C7154f c7154f2;
        Object obj3;
        String str5;
        C7154f c7154f3;
        long j25;
        long j26;
        long j27;
        C7154f c7154f4;
        long j28;
        long j29;
        C7154f c7154f5;
        long j31;
        C7154f c7154f6;
        C9844k c9844k4;
        C7154f c7154f7;
        C7154f c7154f8;
        long j32;
        long j33;
        EnumC9174a enumC9174a2;
        C9844k c9844k5;
        InterfaceC6057g interfaceC6057g2;
        C7154f c7154f9;
        C7154f c7154f10;
        long j34;
        C7154f c7154f11;
        long j35;
        long j36;
        long j37;
        C7154f c7154f12;
        long j38;
        long j39;
        Object objM11846m2;
        EnumC9174a enumC9174a3;
        C9844k c9844k6;
        C7154f c7154f13;
        C7154f c7154f14;
        long j41;
        C7154f c7154f15;
        long j42;
        C7154f c7154f16;
        Long l11;
        Long l12;
        Long l13;
        Long l14;
        Long l15;
        Long l16;
        Long l17;
        long j43;
        long jLongValue2;
        Long lValueOf;
        Long l18;
        long j44;
        EnumC4287b enumC4287b;
        EnumC4286a enumC4286a;
        if (abstractC9529c instanceof C9838h) {
            c9838h = (C9838h) abstractC9529c;
            int i11 = c9838h.f40362l2;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9838h.f40362l2 = i11 - Integer.MIN_VALUE;
            } else {
                c9838h = new C9838h(this, abstractC9529c);
            }
        } else {
            c9838h = new C9838h(this, abstractC9529c);
        }
        C9838h c9838h2 = c9838h;
        Object obj4 = c9838h2.f40360j2;
        EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
        switch (c9838h2.f40362l2) {
            case 0:
                AbstractC11267qe.m20542b(obj4);
                c9838h2.f40356e = this;
                c9838h2.f40357f = c7151c;
                c9838h2.f40363s = str;
                j14 = j11;
                c9838h2.f40355Z = j14;
                c9838h2.f40352V1 = j12;
                j15 = j13;
                c9838h2.f40358h2 = j15;
                c9838h2.f40362l2 = 1;
                Object objM19066a = m19066a(c7151c, str, j12, c9838h2);
                if (objM19066a != enumC9174a4) {
                    interfaceC6057g = c7151c;
                    str2 = str;
                    j16 = j12;
                    obj = objM19066a;
                    c9844k = this;
                    jLongValue = ((Number) obj).longValue();
                    str3 = AbstractC9875z0.f40500d;
                    if (str3 == null) {
                        file = AbstractC9875z0.f40501e;
                        if (file == null) {
                            str3 = null;
                        } else {
                            try {
                                if (file.isFile()) {
                                    String strM21535e = AbstractC12102j.m21535e(file);
                                    zM21648C = AbstractC12165o.m21648C(strM21535e);
                                    objM20541a = strM21535e;
                                    if (zM21648C) {
                                        objM20541a = "checkpoint trust state was lost";
                                    }
                                } else {
                                    objM20541a = null;
                                }
                            } catch (Throwable th2) {
                                objM20541a = AbstractC11267qe.m20541a(th2);
                            }
                            z9 = objM20541a instanceof C6864m;
                            obj2 = objM20541a;
                            if (z9) {
                                obj2 = null;
                            }
                            str3 = (String) obj2;
                        }
                    }
                    if (str3 != null) {
                        continuation = null;
                        AbstractC4012c.m11452d("TiledLogConsistencyTrustStore", "Checkpoint trust state was lost (" + str3 + "); recording a consistency failure", null);
                        c9838h2.f40356e = c9844k;
                        c9838h2.f40357f = interfaceC6057g;
                        c9838h2.f40363s = str2;
                        c9838h2.f40355Z = j14;
                        c9838h2.f40352V1 = j16;
                        c9838h2.f40358h2 = j15;
                        c9838h2.f40359i2 = jLongValue;
                        c9838h2.f40362l2 = 2;
                        if (m19060d(interfaceC6057g, str2, j16, c9838h2) != enumC9174a4) {
                            c9844k2 = c9844k;
                            j17 = j14;
                            j18 = j15;
                            j19 = j16;
                            j21 = jLongValue;
                            logPrefix = str2;
                            c9838h2.f40356e = c9844k2;
                            c9838h2.f40357f = interfaceC6057g;
                            c9838h2.f40363s = logPrefix;
                            c9838h2.f40355Z = j17;
                            c9838h2.f40352V1 = j19;
                            c9838h2.f40358h2 = j18;
                            c9838h2.f40359i2 = j21;
                            c9838h2.f40362l2 = 3;
                            objM20403a = AbstractC11098hf.m20403a(interfaceC6057g, new C9840i(m19065i(logPrefix), j19, continuation, 4), c9838h2);
                            if (objM20403a != enumC9174a4) {
                                objM20403a = Unit.f28134a;
                            }
                        }
                        break;
                    } else {
                        c9844k2 = c9844k;
                        j17 = j14;
                        j18 = j15;
                        j19 = j16;
                        j21 = jLongValue;
                        logPrefix = str2;
                    }
                    c9844k2.getClass();
                    AbstractC6405j.m14278f(logPrefix, "logPrefix");
                    c7154fM20392a = AbstractC11079gf.m20392a("tlog_consistency_verified_at_" + m19063g(logPrefix));
                    c7154fM19061e = m19061e(logPrefix);
                    j22 = j21;
                    c7154fM20392a2 = AbstractC11079gf.m20392a("tlog_consistency_binding_disproved_at_" + m19063g(logPrefix));
                    c7154fM20392a3 = AbstractC11079gf.m20392a("tlog_consistency_proof_disproved_at_" + m19063g(logPrefix));
                    c7154fM19062f = m19062f(logPrefix);
                    c7154fM19065i = m19065i(logPrefix);
                    j23 = j18;
                    j24 = j19;
                    C9826d c9826d = new C9826d(interfaceC6057g.getData(), c7154fM19065i, 1);
                    c9838h2.f40356e = c9844k2;
                    c9838h2.f40357f = interfaceC6057g;
                    c9838h2.f40363s = logPrefix;
                    c9838h2.f40348H = c7154fM20392a;
                    c9838h2.f40349L = c7154fM19061e;
                    c9838h2.f40350M = c7154fM20392a2;
                    c9838h2.f40351Q = c7154fM20392a3;
                    c9838h2.f40353X = c7154fM19062f;
                    c9838h2.f40354Y = c7154fM19065i;
                    c9838h2.f40355Z = j17;
                    c9838h2.f40352V1 = j24;
                    str4 = logPrefix;
                    c9838h2.f40358h2 = j23;
                    c9838h2.f40359i2 = j22;
                    c9838h2.f40362l2 = 4;
                    objM11846m = AbstractC4374e1.m11846m(c9826d, c9838h2);
                    if (objM11846m == enumC9174a4) {
                        return enumC9174a4;
                    }
                    enumC9174a = enumC9174a4;
                    c9844k3 = c9844k2;
                    c7154f = c7154fM20392a3;
                    c7154f2 = c7154fM20392a;
                    obj3 = objM11846m;
                    str5 = str4;
                    c7154f3 = c7154fM20392a2;
                    j25 = j17;
                    j26 = j23;
                    j27 = j22;
                    c7154f4 = c7154fM19061e;
                    j28 = j24;
                    if (obj3 != null) {
                        c9838h2.f40356e = c9844k3;
                        c9838h2.f40357f = interfaceC6057g;
                        c9838h2.f40363s = c7154f2;
                        c9838h2.f40348H = c7154f4;
                        c9838h2.f40349L = c7154f3;
                        c9838h2.f40350M = c7154f;
                        c9838h2.f40351Q = c7154fM19062f;
                        c9838h2.f40353X = c7154fM19065i;
                        c9838h2.f40354Y = null;
                        c9838h2.f40355Z = j25;
                        c9838h2.f40352V1 = j28;
                        c9838h2.f40358h2 = j26;
                        c7154f5 = c7154f2;
                        j32 = j25;
                        j33 = j27;
                        c9838h2.f40359i2 = j33;
                        c9838h2.f40362l2 = 5;
                        enumC9174a2 = enumC9174a;
                        if (c9844k3.m19068c(interfaceC6057g, str5, c9838h2) == enumC9174a2) {
                            return enumC9174a2;
                        }
                        c9844k5 = c9844k3;
                        interfaceC6057g2 = interfaceC6057g;
                        c7154f9 = c7154f3;
                        c7154f10 = c7154f4;
                        j34 = j33;
                        c7154f11 = c7154f;
                        j35 = j26;
                        j36 = j32;
                        j29 = j34;
                        c7154f6 = c7154f9;
                        interfaceC6057g = interfaceC6057g2;
                        enumC9174a = enumC9174a2;
                        c7154f7 = c7154fM19065i;
                        c7154f8 = c7154f10;
                        long j45 = j35;
                        c9844k4 = c9844k5;
                        c7154f = c7154f11;
                        j31 = j36;
                        j26 = j45;
                    } else {
                        j29 = j27;
                        c7154f5 = c7154f2;
                        j31 = j25;
                        c7154f6 = c7154f3;
                        c9844k4 = c9844k3;
                        c7154f7 = c7154fM19065i;
                        c7154f8 = c7154f4;
                    }
                    C3952j c3952j = new C3952j(6, interfaceC6057g.getData());
                    c9838h2.f40356e = c9844k4;
                    c9838h2.f40357f = c7154f5;
                    c9838h2.f40363s = c7154f8;
                    c9838h2.f40348H = c7154f6;
                    c9838h2.f40349L = c7154f;
                    c9838h2.f40350M = c7154fM19062f;
                    c9838h2.f40351Q = c7154f7;
                    c9838h2.f40353X = null;
                    c9838h2.f40354Y = null;
                    c9838h2.f40355Z = j31;
                    c9838h2.f40352V1 = j28;
                    j37 = j26;
                    c9838h2.f40358h2 = j37;
                    c7154f12 = c7154f7;
                    j38 = j31;
                    j39 = j29;
                    c9838h2.f40359i2 = j39;
                    c9838h2.f40362l2 = 6;
                    objM11846m2 = AbstractC4374e1.m11846m(c3952j, c9838h2);
                    enumC9174a3 = enumC9174a;
                    if (objM11846m2 == enumC9174a3) {
                        return enumC9174a3;
                    }
                    c9844k6 = c9844k4;
                    c7154f13 = c7154f5;
                    c7154f14 = c7154f8;
                    j41 = j38;
                    c7154f15 = c7154f6;
                    obj4 = objM11846m2;
                    j42 = j39;
                    c7154f16 = c7154f12;
                    C7149a c7149a = (C7149a) obj4;
                    l11 = (Long) c7149a.m15494c(c7154f13);
                    c9844k6.getClass();
                    if (l11 == null) {
                        l11 = null;
                    } else {
                        if (l11.longValue() > j28 + f40376b) {
                            l11 = null;
                        }
                    }
                    l12 = (Long) c7149a.m15494c(c7154f14);
                    l13 = new Long(j42);
                    l14 = (Long) c7149a.m15494c(c7154f15);
                    l15 = (Long) c7149a.m15494c(c7154f);
                    l16 = (Long) c7149a.m15494c(c7154fM19062f);
                    l17 = (Long) c7149a.m15494c(c7154f16);
                    if (l14 != null) {
                        return new C4288c(EnumC4287b.ENFORCEMENT, l11, l14, j41, l14, EnumC4286a.BINDING_DISPROVED);
                    }
                    j43 = j41;
                    if (l15 != null) {
                        return new C4288c(EnumC4287b.ENFORCEMENT, l11, l15, j43, l15, EnumC4286a.CONSISTENCY_PROOF_DISPROVED);
                    }
                    if (l16 != null) {
                        return new C4288c(EnumC4287b.ENFORCEMENT, l11, l16, j43, l16, EnumC4286a.PENDING_BINDING_EXPIRED);
                    }
                    if (l11 != null) {
                        l13 = l11;
                    }
                    jLongValue2 = l13.longValue() + j37;
                    lValueOf = Long.valueOf(jLongValue2);
                    if (j28 <= jLongValue2) {
                        lValueOf = null;
                    }
                    l18 = (Long) AbstractC7332o.m15735W(AbstractC7329l.m15704u(new Long[]{l12, lValueOf, l17}));
                    if (l18 != null) {
                        return new C4288c(EnumC4287b.HEALTHY, l11, null, j43, null, EnumC4286a.NONE);
                    }
                    long jLongValue3 = l18.longValue();
                    j44 = jLongValue3 + j43;
                    if (j28 >= j44) {
                        enumC4287b = EnumC4287b.ENFORCEMENT;
                    } else {
                        enumC4287b = EnumC4287b.DEGRADED;
                    }
                    if (l17 != null) {
                        enumC4286a = EnumC4286a.STORE_INTEGRITY_LOST;
                    } else if (l12 == null && jLongValue3 == l12.longValue()) {
                        enumC4286a = EnumC4286a.VERIFICATION_FAILURE;
                    } else {
                        enumC4286a = EnumC4286a.NO_RECENT_VERIFICATION;
                    }
                    return new C4288c(enumC4287b, l11, l18, j43, Long.valueOf(j44), enumC4286a);
                }
                return enumC9174a4;
            case 1:
                long j46 = c9838h2.f40358h2;
                long j47 = c9838h2.f40352V1;
                long j48 = c9838h2.f40355Z;
                String str6 = (String) c9838h2.f40363s;
                interfaceC6057g = (InterfaceC6057g) c9838h2.f40357f;
                c9844k = c9838h2.f40356e;
                AbstractC11267qe.m20542b(obj4);
                str2 = str6;
                obj = obj4;
                j15 = j46;
                j16 = j47;
                j14 = j48;
                jLongValue = ((Number) obj).longValue();
                str3 = AbstractC9875z0.f40500d;
                if (str3 == null) {
                    file = AbstractC9875z0.f40501e;
                    if (file == null) {
                        str3 = null;
                    } else {
                        if (file.isFile()) {
                            String strM21535e2 = AbstractC12102j.m21535e(file);
                            zM21648C = AbstractC12165o.m21648C(strM21535e2);
                            objM20541a = strM21535e2;
                            if (zM21648C) {
                                objM20541a = "checkpoint trust state was lost";
                            }
                        } else {
                            objM20541a = null;
                        }
                        z9 = objM20541a instanceof C6864m;
                        obj2 = objM20541a;
                        if (z9) {
                            obj2 = null;
                        }
                        str3 = (String) obj2;
                    }
                }
                if (str3 != null) {
                    continuation = null;
                    AbstractC4012c.m11452d("TiledLogConsistencyTrustStore", "Checkpoint trust state was lost (" + str3 + "); recording a consistency failure", null);
                    c9838h2.f40356e = c9844k;
                    c9838h2.f40357f = interfaceC6057g;
                    c9838h2.f40363s = str2;
                    c9838h2.f40355Z = j14;
                    c9838h2.f40352V1 = j16;
                    c9838h2.f40358h2 = j15;
                    c9838h2.f40359i2 = jLongValue;
                    c9838h2.f40362l2 = 2;
                    if (m19060d(interfaceC6057g, str2, j16, c9838h2) != enumC9174a4) {
                        c9844k2 = c9844k;
                        j17 = j14;
                        j18 = j15;
                        j19 = j16;
                        j21 = jLongValue;
                        logPrefix = str2;
                        c9838h2.f40356e = c9844k2;
                        c9838h2.f40357f = interfaceC6057g;
                        c9838h2.f40363s = logPrefix;
                        c9838h2.f40355Z = j17;
                        c9838h2.f40352V1 = j19;
                        c9838h2.f40358h2 = j18;
                        c9838h2.f40359i2 = j21;
                        c9838h2.f40362l2 = 3;
                        objM20403a = AbstractC11098hf.m20403a(interfaceC6057g, new C9840i(m19065i(logPrefix), j19, continuation, 4), c9838h2);
                        if (objM20403a != enumC9174a4) {
                            objM20403a = Unit.f28134a;
                        }
                        break;
                    }
                    return enumC9174a4;
                }
                c9844k2 = c9844k;
                j17 = j14;
                j18 = j15;
                j19 = j16;
                j21 = jLongValue;
                logPrefix = str2;
                c9844k2.getClass();
                AbstractC6405j.m14278f(logPrefix, "logPrefix");
                c7154fM20392a = AbstractC11079gf.m20392a("tlog_consistency_verified_at_" + m19063g(logPrefix));
                c7154fM19061e = m19061e(logPrefix);
                j22 = j21;
                c7154fM20392a2 = AbstractC11079gf.m20392a("tlog_consistency_binding_disproved_at_" + m19063g(logPrefix));
                c7154fM20392a3 = AbstractC11079gf.m20392a("tlog_consistency_proof_disproved_at_" + m19063g(logPrefix));
                c7154fM19062f = m19062f(logPrefix);
                c7154fM19065i = m19065i(logPrefix);
                j23 = j18;
                j24 = j19;
                C9826d c9826d2 = new C9826d(interfaceC6057g.getData(), c7154fM19065i, 1);
                c9838h2.f40356e = c9844k2;
                c9838h2.f40357f = interfaceC6057g;
                c9838h2.f40363s = logPrefix;
                c9838h2.f40348H = c7154fM20392a;
                c9838h2.f40349L = c7154fM19061e;
                c9838h2.f40350M = c7154fM20392a2;
                c9838h2.f40351Q = c7154fM20392a3;
                c9838h2.f40353X = c7154fM19062f;
                c9838h2.f40354Y = c7154fM19065i;
                c9838h2.f40355Z = j17;
                c9838h2.f40352V1 = j24;
                str4 = logPrefix;
                c9838h2.f40358h2 = j23;
                c9838h2.f40359i2 = j22;
                c9838h2.f40362l2 = 4;
                objM11846m = AbstractC4374e1.m11846m(c9826d2, c9838h2);
                if (objM11846m == enumC9174a4) {
                    return enumC9174a4;
                }
                enumC9174a = enumC9174a4;
                c9844k3 = c9844k2;
                c7154f = c7154fM20392a3;
                c7154f2 = c7154fM20392a;
                obj3 = objM11846m;
                str5 = str4;
                c7154f3 = c7154fM20392a2;
                j25 = j17;
                j26 = j23;
                j27 = j22;
                c7154f4 = c7154fM19061e;
                j28 = j24;
                if (obj3 != null) {
                    c9838h2.f40356e = c9844k3;
                    c9838h2.f40357f = interfaceC6057g;
                    c9838h2.f40363s = c7154f2;
                    c9838h2.f40348H = c7154f4;
                    c9838h2.f40349L = c7154f3;
                    c9838h2.f40350M = c7154f;
                    c9838h2.f40351Q = c7154fM19062f;
                    c9838h2.f40353X = c7154fM19065i;
                    c9838h2.f40354Y = null;
                    c9838h2.f40355Z = j25;
                    c9838h2.f40352V1 = j28;
                    c9838h2.f40358h2 = j26;
                    c7154f5 = c7154f2;
                    j32 = j25;
                    j33 = j27;
                    c9838h2.f40359i2 = j33;
                    c9838h2.f40362l2 = 5;
                    enumC9174a2 = enumC9174a;
                    if (c9844k3.m19068c(interfaceC6057g, str5, c9838h2) == enumC9174a2) {
                        return enumC9174a2;
                    }
                    c9844k5 = c9844k3;
                    interfaceC6057g2 = interfaceC6057g;
                    c7154f9 = c7154f3;
                    c7154f10 = c7154f4;
                    j34 = j33;
                    c7154f11 = c7154f;
                    j35 = j26;
                    j36 = j32;
                    j29 = j34;
                    c7154f6 = c7154f9;
                    interfaceC6057g = interfaceC6057g2;
                    enumC9174a = enumC9174a2;
                    c7154f7 = c7154fM19065i;
                    c7154f8 = c7154f10;
                    long j49 = j35;
                    c9844k4 = c9844k5;
                    c7154f = c7154f11;
                    j31 = j36;
                    j26 = j49;
                } else {
                    j29 = j27;
                    c7154f5 = c7154f2;
                    j31 = j25;
                    c7154f6 = c7154f3;
                    c9844k4 = c9844k3;
                    c7154f7 = c7154fM19065i;
                    c7154f8 = c7154f4;
                }
                C3952j c3952j2 = new C3952j(6, interfaceC6057g.getData());
                c9838h2.f40356e = c9844k4;
                c9838h2.f40357f = c7154f5;
                c9838h2.f40363s = c7154f8;
                c9838h2.f40348H = c7154f6;
                c9838h2.f40349L = c7154f;
                c9838h2.f40350M = c7154fM19062f;
                c9838h2.f40351Q = c7154f7;
                c9838h2.f40353X = null;
                c9838h2.f40354Y = null;
                c9838h2.f40355Z = j31;
                c9838h2.f40352V1 = j28;
                j37 = j26;
                c9838h2.f40358h2 = j37;
                c7154f12 = c7154f7;
                j38 = j31;
                j39 = j29;
                c9838h2.f40359i2 = j39;
                c9838h2.f40362l2 = 6;
                objM11846m2 = AbstractC4374e1.m11846m(c3952j2, c9838h2);
                enumC9174a3 = enumC9174a;
                if (objM11846m2 == enumC9174a3) {
                    return enumC9174a3;
                }
                c9844k6 = c9844k4;
                c7154f13 = c7154f5;
                c7154f14 = c7154f8;
                j41 = j38;
                c7154f15 = c7154f6;
                obj4 = objM11846m2;
                j42 = j39;
                c7154f16 = c7154f12;
                C7149a c7149a2 = (C7149a) obj4;
                l11 = (Long) c7149a2.m15494c(c7154f13);
                c9844k6.getClass();
                if (l11 == null) {
                    l11 = null;
                } else {
                    if (l11.longValue() > j28 + f40376b) {
                        l11 = null;
                    }
                }
                l12 = (Long) c7149a2.m15494c(c7154f14);
                l13 = new Long(j42);
                l14 = (Long) c7149a2.m15494c(c7154f15);
                l15 = (Long) c7149a2.m15494c(c7154f);
                l16 = (Long) c7149a2.m15494c(c7154fM19062f);
                l17 = (Long) c7149a2.m15494c(c7154f16);
                if (l14 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l14, j41, l14, EnumC4286a.BINDING_DISPROVED);
                }
                j43 = j41;
                if (l15 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l15, j43, l15, EnumC4286a.CONSISTENCY_PROOF_DISPROVED);
                }
                if (l16 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l16, j43, l16, EnumC4286a.PENDING_BINDING_EXPIRED);
                }
                if (l11 != null) {
                    l13 = l11;
                }
                jLongValue2 = l13.longValue() + j37;
                lValueOf = Long.valueOf(jLongValue2);
                if (j28 <= jLongValue2) {
                    lValueOf = null;
                }
                l18 = (Long) AbstractC7332o.m15735W(AbstractC7329l.m15704u(new Long[]{l12, lValueOf, l17}));
                if (l18 != null) {
                    return new C4288c(EnumC4287b.HEALTHY, l11, null, j43, null, EnumC4286a.NONE);
                }
                long jLongValue4 = l18.longValue();
                j44 = jLongValue4 + j43;
                if (j28 >= j44) {
                    enumC4287b = EnumC4287b.ENFORCEMENT;
                } else {
                    enumC4287b = EnumC4287b.DEGRADED;
                }
                if (l17 != null) {
                    enumC4286a = EnumC4286a.STORE_INTEGRITY_LOST;
                } else if (l12 == null) {
                    enumC4286a = EnumC4286a.NO_RECENT_VERIFICATION;
                } else {
                    enumC4286a = EnumC4286a.VERIFICATION_FAILURE;
                }
                return new C4288c(enumC4287b, l11, l18, j43, Long.valueOf(j44), enumC4286a);
            case 2:
                j21 = c9838h2.f40359i2;
                j18 = c9838h2.f40358h2;
                j19 = c9838h2.f40352V1;
                j17 = c9838h2.f40355Z;
                logPrefix = (String) c9838h2.f40363s;
                interfaceC6057g = (InterfaceC6057g) c9838h2.f40357f;
                c9844k2 = c9838h2.f40356e;
                AbstractC11267qe.m20542b(obj4);
                continuation = null;
                c9838h2.f40356e = c9844k2;
                c9838h2.f40357f = interfaceC6057g;
                c9838h2.f40363s = logPrefix;
                c9838h2.f40355Z = j17;
                c9838h2.f40352V1 = j19;
                c9838h2.f40358h2 = j18;
                c9838h2.f40359i2 = j21;
                c9838h2.f40362l2 = 3;
                objM20403a = AbstractC11098hf.m20403a(interfaceC6057g, new C9840i(m19065i(logPrefix), j19, continuation, 4), c9838h2);
                if (objM20403a != enumC9174a4) {
                    objM20403a = Unit.f28134a;
                }
                break;
            case 3:
                j21 = c9838h2.f40359i2;
                j18 = c9838h2.f40358h2;
                j19 = c9838h2.f40352V1;
                j17 = c9838h2.f40355Z;
                logPrefix = (String) c9838h2.f40363s;
                interfaceC6057g = (InterfaceC6057g) c9838h2.f40357f;
                c9844k2 = c9838h2.f40356e;
                AbstractC11267qe.m20542b(obj4);
                c9844k2.getClass();
                AbstractC6405j.m14278f(logPrefix, "logPrefix");
                c7154fM20392a = AbstractC11079gf.m20392a("tlog_consistency_verified_at_" + m19063g(logPrefix));
                c7154fM19061e = m19061e(logPrefix);
                j22 = j21;
                c7154fM20392a2 = AbstractC11079gf.m20392a("tlog_consistency_binding_disproved_at_" + m19063g(logPrefix));
                c7154fM20392a3 = AbstractC11079gf.m20392a("tlog_consistency_proof_disproved_at_" + m19063g(logPrefix));
                c7154fM19062f = m19062f(logPrefix);
                c7154fM19065i = m19065i(logPrefix);
                j23 = j18;
                j24 = j19;
                C9826d c9826d3 = new C9826d(interfaceC6057g.getData(), c7154fM19065i, 1);
                c9838h2.f40356e = c9844k2;
                c9838h2.f40357f = interfaceC6057g;
                c9838h2.f40363s = logPrefix;
                c9838h2.f40348H = c7154fM20392a;
                c9838h2.f40349L = c7154fM19061e;
                c9838h2.f40350M = c7154fM20392a2;
                c9838h2.f40351Q = c7154fM20392a3;
                c9838h2.f40353X = c7154fM19062f;
                c9838h2.f40354Y = c7154fM19065i;
                c9838h2.f40355Z = j17;
                c9838h2.f40352V1 = j24;
                str4 = logPrefix;
                c9838h2.f40358h2 = j23;
                c9838h2.f40359i2 = j22;
                c9838h2.f40362l2 = 4;
                objM11846m = AbstractC4374e1.m11846m(c9826d3, c9838h2);
                if (objM11846m == enumC9174a4) {
                    return enumC9174a4;
                }
                enumC9174a = enumC9174a4;
                c9844k3 = c9844k2;
                c7154f = c7154fM20392a3;
                c7154f2 = c7154fM20392a;
                obj3 = objM11846m;
                str5 = str4;
                c7154f3 = c7154fM20392a2;
                j25 = j17;
                j26 = j23;
                j27 = j22;
                c7154f4 = c7154fM19061e;
                j28 = j24;
                if (obj3 != null) {
                    c9838h2.f40356e = c9844k3;
                    c9838h2.f40357f = interfaceC6057g;
                    c9838h2.f40363s = c7154f2;
                    c9838h2.f40348H = c7154f4;
                    c9838h2.f40349L = c7154f3;
                    c9838h2.f40350M = c7154f;
                    c9838h2.f40351Q = c7154fM19062f;
                    c9838h2.f40353X = c7154fM19065i;
                    c9838h2.f40354Y = null;
                    c9838h2.f40355Z = j25;
                    c9838h2.f40352V1 = j28;
                    c9838h2.f40358h2 = j26;
                    c7154f5 = c7154f2;
                    j32 = j25;
                    j33 = j27;
                    c9838h2.f40359i2 = j33;
                    c9838h2.f40362l2 = 5;
                    enumC9174a2 = enumC9174a;
                    if (c9844k3.m19068c(interfaceC6057g, str5, c9838h2) == enumC9174a2) {
                        return enumC9174a2;
                    }
                    c9844k5 = c9844k3;
                    interfaceC6057g2 = interfaceC6057g;
                    c7154f9 = c7154f3;
                    c7154f10 = c7154f4;
                    j34 = j33;
                    c7154f11 = c7154f;
                    j35 = j26;
                    j36 = j32;
                    j29 = j34;
                    c7154f6 = c7154f9;
                    interfaceC6057g = interfaceC6057g2;
                    enumC9174a = enumC9174a2;
                    c7154f7 = c7154fM19065i;
                    c7154f8 = c7154f10;
                    long j410 = j35;
                    c9844k4 = c9844k5;
                    c7154f = c7154f11;
                    j31 = j36;
                    j26 = j410;
                } else {
                    j29 = j27;
                    c7154f5 = c7154f2;
                    j31 = j25;
                    c7154f6 = c7154f3;
                    c9844k4 = c9844k3;
                    c7154f7 = c7154fM19065i;
                    c7154f8 = c7154f4;
                }
                C3952j c3952j3 = new C3952j(6, interfaceC6057g.getData());
                c9838h2.f40356e = c9844k4;
                c9838h2.f40357f = c7154f5;
                c9838h2.f40363s = c7154f8;
                c9838h2.f40348H = c7154f6;
                c9838h2.f40349L = c7154f;
                c9838h2.f40350M = c7154fM19062f;
                c9838h2.f40351Q = c7154f7;
                c9838h2.f40353X = null;
                c9838h2.f40354Y = null;
                c9838h2.f40355Z = j31;
                c9838h2.f40352V1 = j28;
                j37 = j26;
                c9838h2.f40358h2 = j37;
                c7154f12 = c7154f7;
                j38 = j31;
                j39 = j29;
                c9838h2.f40359i2 = j39;
                c9838h2.f40362l2 = 6;
                objM11846m2 = AbstractC4374e1.m11846m(c3952j3, c9838h2);
                enumC9174a3 = enumC9174a;
                if (objM11846m2 == enumC9174a3) {
                    return enumC9174a3;
                }
                c9844k6 = c9844k4;
                c7154f13 = c7154f5;
                c7154f14 = c7154f8;
                j41 = j38;
                c7154f15 = c7154f6;
                obj4 = objM11846m2;
                j42 = j39;
                c7154f16 = c7154f12;
                C7149a c7149a3 = (C7149a) obj4;
                l11 = (Long) c7149a3.m15494c(c7154f13);
                c9844k6.getClass();
                if (l11 == null) {
                    l11 = null;
                } else {
                    if (l11.longValue() > j28 + f40376b) {
                        l11 = null;
                    }
                }
                l12 = (Long) c7149a3.m15494c(c7154f14);
                l13 = new Long(j42);
                l14 = (Long) c7149a3.m15494c(c7154f15);
                l15 = (Long) c7149a3.m15494c(c7154f);
                l16 = (Long) c7149a3.m15494c(c7154fM19062f);
                l17 = (Long) c7149a3.m15494c(c7154f16);
                if (l14 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l14, j41, l14, EnumC4286a.BINDING_DISPROVED);
                }
                j43 = j41;
                if (l15 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l15, j43, l15, EnumC4286a.CONSISTENCY_PROOF_DISPROVED);
                }
                if (l16 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l16, j43, l16, EnumC4286a.PENDING_BINDING_EXPIRED);
                }
                if (l11 != null) {
                    l13 = l11;
                }
                jLongValue2 = l13.longValue() + j37;
                lValueOf = Long.valueOf(jLongValue2);
                if (j28 <= jLongValue2) {
                    lValueOf = null;
                }
                l18 = (Long) AbstractC7332o.m15735W(AbstractC7329l.m15704u(new Long[]{l12, lValueOf, l17}));
                if (l18 != null) {
                    return new C4288c(EnumC4287b.HEALTHY, l11, null, j43, null, EnumC4286a.NONE);
                }
                long jLongValue5 = l18.longValue();
                j44 = jLongValue5 + j43;
                if (j28 >= j44) {
                    enumC4287b = EnumC4287b.ENFORCEMENT;
                } else {
                    enumC4287b = EnumC4287b.DEGRADED;
                }
                if (l17 != null) {
                    enumC4286a = EnumC4286a.STORE_INTEGRITY_LOST;
                } else if (l12 == null) {
                    enumC4286a = EnumC4286a.NO_RECENT_VERIFICATION;
                } else {
                    enumC4286a = EnumC4286a.VERIFICATION_FAILURE;
                }
                return new C4288c(enumC4287b, l11, l18, j43, Long.valueOf(j44), enumC4286a);
            case 4:
                long j51 = c9838h2.f40359i2;
                long j52 = c9838h2.f40358h2;
                long j53 = c9838h2.f40352V1;
                long j54 = c9838h2.f40355Z;
                C7154f c7154f17 = c9838h2.f40354Y;
                C7154f c7154f18 = c9838h2.f40353X;
                C7154f c7154f19 = c9838h2.f40351Q;
                C7154f c7154f20 = c9838h2.f40350M;
                C7154f c7154f21 = c9838h2.f40349L;
                C7154f c7154f22 = c9838h2.f40348H;
                String str7 = (String) c9838h2.f40363s;
                InterfaceC6057g interfaceC6057g3 = (InterfaceC6057g) c9838h2.f40357f;
                c9844k3 = c9838h2.f40356e;
                AbstractC11267qe.m20542b(obj4);
                enumC9174a = enumC9174a4;
                c7154fM19062f = c7154f18;
                interfaceC6057g = interfaceC6057g3;
                c7154fM19065i = c7154f17;
                obj3 = obj4;
                c7154f2 = c7154f22;
                str5 = str7;
                j27 = j51;
                j25 = j54;
                j26 = j52;
                c7154f = c7154f19;
                c7154f3 = c7154f20;
                j28 = j53;
                c7154f4 = c7154f21;
                if (obj3 != null) {
                    c9838h2.f40356e = c9844k3;
                    c9838h2.f40357f = interfaceC6057g;
                    c9838h2.f40363s = c7154f2;
                    c9838h2.f40348H = c7154f4;
                    c9838h2.f40349L = c7154f3;
                    c9838h2.f40350M = c7154f;
                    c9838h2.f40351Q = c7154fM19062f;
                    c9838h2.f40353X = c7154fM19065i;
                    c9838h2.f40354Y = null;
                    c9838h2.f40355Z = j25;
                    c9838h2.f40352V1 = j28;
                    c9838h2.f40358h2 = j26;
                    c7154f5 = c7154f2;
                    j32 = j25;
                    j33 = j27;
                    c9838h2.f40359i2 = j33;
                    c9838h2.f40362l2 = 5;
                    enumC9174a2 = enumC9174a;
                    if (c9844k3.m19068c(interfaceC6057g, str5, c9838h2) == enumC9174a2) {
                        return enumC9174a2;
                    }
                    c9844k5 = c9844k3;
                    interfaceC6057g2 = interfaceC6057g;
                    c7154f9 = c7154f3;
                    c7154f10 = c7154f4;
                    j34 = j33;
                    c7154f11 = c7154f;
                    j35 = j26;
                    j36 = j32;
                    j29 = j34;
                    c7154f6 = c7154f9;
                    interfaceC6057g = interfaceC6057g2;
                    enumC9174a = enumC9174a2;
                    c7154f7 = c7154fM19065i;
                    c7154f8 = c7154f10;
                    long j411 = j35;
                    c9844k4 = c9844k5;
                    c7154f = c7154f11;
                    j31 = j36;
                    j26 = j411;
                } else {
                    j29 = j27;
                    c7154f5 = c7154f2;
                    j31 = j25;
                    c7154f6 = c7154f3;
                    c9844k4 = c9844k3;
                    c7154f7 = c7154fM19065i;
                    c7154f8 = c7154f4;
                }
                C3952j c3952j4 = new C3952j(6, interfaceC6057g.getData());
                c9838h2.f40356e = c9844k4;
                c9838h2.f40357f = c7154f5;
                c9838h2.f40363s = c7154f8;
                c9838h2.f40348H = c7154f6;
                c9838h2.f40349L = c7154f;
                c9838h2.f40350M = c7154fM19062f;
                c9838h2.f40351Q = c7154f7;
                c9838h2.f40353X = null;
                c9838h2.f40354Y = null;
                c9838h2.f40355Z = j31;
                c9838h2.f40352V1 = j28;
                j37 = j26;
                c9838h2.f40358h2 = j37;
                c7154f12 = c7154f7;
                j38 = j31;
                j39 = j29;
                c9838h2.f40359i2 = j39;
                c9838h2.f40362l2 = 6;
                objM11846m2 = AbstractC4374e1.m11846m(c3952j4, c9838h2);
                enumC9174a3 = enumC9174a;
                if (objM11846m2 == enumC9174a3) {
                    return enumC9174a3;
                }
                c9844k6 = c9844k4;
                c7154f13 = c7154f5;
                c7154f14 = c7154f8;
                j41 = j38;
                c7154f15 = c7154f6;
                obj4 = objM11846m2;
                j42 = j39;
                c7154f16 = c7154f12;
                C7149a c7149a4 = (C7149a) obj4;
                l11 = (Long) c7149a4.m15494c(c7154f13);
                c9844k6.getClass();
                if (l11 == null) {
                    l11 = null;
                } else {
                    if (l11.longValue() > j28 + f40376b) {
                        l11 = null;
                    }
                }
                l12 = (Long) c7149a4.m15494c(c7154f14);
                l13 = new Long(j42);
                l14 = (Long) c7149a4.m15494c(c7154f15);
                l15 = (Long) c7149a4.m15494c(c7154f);
                l16 = (Long) c7149a4.m15494c(c7154fM19062f);
                l17 = (Long) c7149a4.m15494c(c7154f16);
                if (l14 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l14, j41, l14, EnumC4286a.BINDING_DISPROVED);
                }
                j43 = j41;
                if (l15 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l15, j43, l15, EnumC4286a.CONSISTENCY_PROOF_DISPROVED);
                }
                if (l16 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l16, j43, l16, EnumC4286a.PENDING_BINDING_EXPIRED);
                }
                if (l11 != null) {
                    l13 = l11;
                }
                jLongValue2 = l13.longValue() + j37;
                lValueOf = Long.valueOf(jLongValue2);
                if (j28 <= jLongValue2) {
                    lValueOf = null;
                }
                l18 = (Long) AbstractC7332o.m15735W(AbstractC7329l.m15704u(new Long[]{l12, lValueOf, l17}));
                if (l18 != null) {
                    return new C4288c(EnumC4287b.HEALTHY, l11, null, j43, null, EnumC4286a.NONE);
                }
                long jLongValue6 = l18.longValue();
                j44 = jLongValue6 + j43;
                if (j28 >= j44) {
                    enumC4287b = EnumC4287b.ENFORCEMENT;
                } else {
                    enumC4287b = EnumC4287b.DEGRADED;
                }
                if (l17 != null) {
                    enumC4286a = EnumC4286a.STORE_INTEGRITY_LOST;
                } else if (l12 == null) {
                    enumC4286a = EnumC4286a.NO_RECENT_VERIFICATION;
                } else {
                    enumC4286a = EnumC4286a.VERIFICATION_FAILURE;
                }
                return new C4288c(enumC4287b, l11, l18, j43, Long.valueOf(j44), enumC4286a);
            case 5:
                long j55 = c9838h2.f40359i2;
                j35 = c9838h2.f40358h2;
                long j56 = c9838h2.f40352V1;
                j36 = c9838h2.f40355Z;
                C7154f c7154f23 = c9838h2.f40353X;
                C7154f c7154f24 = c9838h2.f40351Q;
                C7154f c7154f25 = c9838h2.f40350M;
                C7154f c7154f26 = c9838h2.f40349L;
                C7154f c7154f27 = c9838h2.f40348H;
                C7154f c7154f28 = (C7154f) c9838h2.f40363s;
                InterfaceC6057g interfaceC6057g4 = (InterfaceC6057g) c9838h2.f40357f;
                C9844k c9844k7 = c9838h2.f40356e;
                AbstractC11267qe.m20542b(obj4);
                enumC9174a2 = enumC9174a4;
                c7154f9 = c7154f26;
                c7154f10 = c7154f27;
                c7154fM19065i = c7154f23;
                c7154fM19062f = c7154f24;
                j34 = j55;
                c9844k5 = c9844k7;
                interfaceC6057g2 = interfaceC6057g4;
                c7154f5 = c7154f28;
                c7154f11 = c7154f25;
                j28 = j56;
                j29 = j34;
                c7154f6 = c7154f9;
                interfaceC6057g = interfaceC6057g2;
                enumC9174a = enumC9174a2;
                c7154f7 = c7154fM19065i;
                c7154f8 = c7154f10;
                long j412 = j35;
                c9844k4 = c9844k5;
                c7154f = c7154f11;
                j31 = j36;
                j26 = j412;
                C3952j c3952j5 = new C3952j(6, interfaceC6057g.getData());
                c9838h2.f40356e = c9844k4;
                c9838h2.f40357f = c7154f5;
                c9838h2.f40363s = c7154f8;
                c9838h2.f40348H = c7154f6;
                c9838h2.f40349L = c7154f;
                c9838h2.f40350M = c7154fM19062f;
                c9838h2.f40351Q = c7154f7;
                c9838h2.f40353X = null;
                c9838h2.f40354Y = null;
                c9838h2.f40355Z = j31;
                c9838h2.f40352V1 = j28;
                j37 = j26;
                c9838h2.f40358h2 = j37;
                c7154f12 = c7154f7;
                j38 = j31;
                j39 = j29;
                c9838h2.f40359i2 = j39;
                c9838h2.f40362l2 = 6;
                objM11846m2 = AbstractC4374e1.m11846m(c3952j5, c9838h2);
                enumC9174a3 = enumC9174a;
                if (objM11846m2 == enumC9174a3) {
                    return enumC9174a3;
                }
                c9844k6 = c9844k4;
                c7154f13 = c7154f5;
                c7154f14 = c7154f8;
                j41 = j38;
                c7154f15 = c7154f6;
                obj4 = objM11846m2;
                j42 = j39;
                c7154f16 = c7154f12;
                C7149a c7149a5 = (C7149a) obj4;
                l11 = (Long) c7149a5.m15494c(c7154f13);
                c9844k6.getClass();
                if (l11 == null) {
                    l11 = null;
                } else {
                    if (l11.longValue() > j28 + f40376b) {
                        l11 = null;
                    }
                }
                l12 = (Long) c7149a5.m15494c(c7154f14);
                l13 = new Long(j42);
                l14 = (Long) c7149a5.m15494c(c7154f15);
                l15 = (Long) c7149a5.m15494c(c7154f);
                l16 = (Long) c7149a5.m15494c(c7154fM19062f);
                l17 = (Long) c7149a5.m15494c(c7154f16);
                if (l14 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l14, j41, l14, EnumC4286a.BINDING_DISPROVED);
                }
                j43 = j41;
                if (l15 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l15, j43, l15, EnumC4286a.CONSISTENCY_PROOF_DISPROVED);
                }
                if (l16 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l16, j43, l16, EnumC4286a.PENDING_BINDING_EXPIRED);
                }
                if (l11 != null) {
                    l13 = l11;
                }
                jLongValue2 = l13.longValue() + j37;
                lValueOf = Long.valueOf(jLongValue2);
                if (j28 <= jLongValue2) {
                    lValueOf = null;
                }
                l18 = (Long) AbstractC7332o.m15735W(AbstractC7329l.m15704u(new Long[]{l12, lValueOf, l17}));
                if (l18 != null) {
                    return new C4288c(EnumC4287b.HEALTHY, l11, null, j43, null, EnumC4286a.NONE);
                }
                long jLongValue7 = l18.longValue();
                j44 = jLongValue7 + j43;
                if (j28 >= j44) {
                    enumC4287b = EnumC4287b.ENFORCEMENT;
                } else {
                    enumC4287b = EnumC4287b.DEGRADED;
                }
                if (l17 != null) {
                    enumC4286a = EnumC4286a.STORE_INTEGRITY_LOST;
                } else if (l12 == null) {
                    enumC4286a = EnumC4286a.NO_RECENT_VERIFICATION;
                } else {
                    enumC4286a = EnumC4286a.VERIFICATION_FAILURE;
                }
                return new C4288c(enumC4287b, l11, l18, j43, Long.valueOf(j44), enumC4286a);
            case 6:
                j42 = c9838h2.f40359i2;
                long j57 = c9838h2.f40358h2;
                long j58 = c9838h2.f40352V1;
                long j59 = c9838h2.f40355Z;
                c7154f16 = c9838h2.f40351Q;
                C7154f c7154f29 = c9838h2.f40350M;
                C7154f c7154f30 = c9838h2.f40349L;
                C7154f c7154f31 = c9838h2.f40348H;
                C7154f c7154f32 = (C7154f) c9838h2.f40363s;
                c7154f13 = (C7154f) c9838h2.f40357f;
                c9844k6 = c9838h2.f40356e;
                AbstractC11267qe.m20542b(obj4);
                c7154fM19062f = c7154f29;
                c7154f14 = c7154f32;
                c7154f15 = c7154f31;
                c7154f = c7154f30;
                j37 = j57;
                j28 = j58;
                j41 = j59;
                C7149a c7149a6 = (C7149a) obj4;
                l11 = (Long) c7149a6.m15494c(c7154f13);
                c9844k6.getClass();
                if (l11 == null) {
                    l11 = null;
                } else {
                    if (l11.longValue() > j28 + f40376b) {
                        l11 = null;
                    }
                }
                l12 = (Long) c7149a6.m15494c(c7154f14);
                l13 = new Long(j42);
                l14 = (Long) c7149a6.m15494c(c7154f15);
                l15 = (Long) c7149a6.m15494c(c7154f);
                l16 = (Long) c7149a6.m15494c(c7154fM19062f);
                l17 = (Long) c7149a6.m15494c(c7154f16);
                if (l14 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l14, j41, l14, EnumC4286a.BINDING_DISPROVED);
                }
                j43 = j41;
                if (l15 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l15, j43, l15, EnumC4286a.CONSISTENCY_PROOF_DISPROVED);
                }
                if (l16 != null) {
                    return new C4288c(EnumC4287b.ENFORCEMENT, l11, l16, j43, l16, EnumC4286a.PENDING_BINDING_EXPIRED);
                }
                if (l11 != null) {
                    l13 = l11;
                }
                jLongValue2 = l13.longValue() + j37;
                lValueOf = Long.valueOf(jLongValue2);
                if (j28 <= jLongValue2) {
                    lValueOf = null;
                }
                l18 = (Long) AbstractC7332o.m15735W(AbstractC7329l.m15704u(new Long[]{l12, lValueOf, l17}));
                if (l18 != null) {
                    return new C4288c(EnumC4287b.HEALTHY, l11, null, j43, null, EnumC4286a.NONE);
                }
                long jLongValue8 = l18.longValue();
                j44 = jLongValue8 + j43;
                if (j28 >= j44) {
                    enumC4287b = EnumC4287b.ENFORCEMENT;
                } else {
                    enumC4287b = EnumC4287b.DEGRADED;
                }
                if (l17 != null) {
                    enumC4286a = EnumC4286a.STORE_INTEGRITY_LOST;
                } else if (l12 == null) {
                    enumC4286a = EnumC4286a.NO_RECENT_VERIFICATION;
                } else {
                    enumC4286a = EnumC4286a.VERIFICATION_FAILURE;
                }
                return new C4288c(enumC4287b, l11, l18, j43, Long.valueOf(j44), enumC4286a);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        if (r8 == r2) goto L32;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19068c(InterfaceC6057g interfaceC6057g, String str, AbstractC9529c abstractC9529c) {
        C9842j c9842j;
        Unit unit = Unit.f28134a;
        if (abstractC9529c instanceof C9842j) {
            c9842j = (C9842j) abstractC9529c;
            int i11 = c9842j.f40371M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9842j.f40371M = i11 - Integer.MIN_VALUE;
            } else {
                c9842j = new C9842j(this, abstractC9529c);
            }
        } else {
            c9842j = new C9842j(this, abstractC9529c);
        }
        Object obj = c9842j.f40369H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c9842j.f40371M;
        try {
            if (i12 != 0) {
                if (i12 == 1) {
                    str = c9842j.f40374s;
                    interfaceC6057g = c9842j.f40373f;
                    this = c9842j.f40372e;
                    AbstractC11267qe.m20542b(obj);
                } else {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                AbstractC9875z0.m19098q();
                AbstractC4012c.m11453e("TiledLogConsistencyTrustStore", "Checkpoint store integrity loss remediated; cached material purged");
                return unit;
            }
            AbstractC11267qe.m20542b(obj);
            C3951i c3951i = AbstractC9875z0.f40499c;
            if (c3951i == null) {
                return unit;
            }
            Set setM15659g = AbstractC7325h0.m15659g("STORE_INTEGRITY_LOSS");
            c9842j.f40372e = this;
            c9842j.f40373f = interfaceC6057g;
            c9842j.f40374s = str;
            c9842j.f40371M = 1;
            if (c3951i.invoke(null, setM15659g, c9842j) == enumC9174a) {
            }
            return enumC9174a;
            c9842j.f40372e = null;
            c9842j.f40373f = null;
            c9842j.f40374s = null;
            c9842j.f40371M = 2;
            this.getClass();
            Object objM20403a = AbstractC11098hf.m20403a(interfaceC6057g, new C9817a(m19065i(str), null, 1), c9842j);
            if (objM20403a != enumC9174a) {
                objM20403a = unit;
            }
        } catch (Exception e2) {
            AbstractC6317a.m14177u("Failed to remediate checkpoint store integrity loss, staying unhealthy: ", e2.getMessage(), "TiledLogConsistencyTrustStore", null);
            return unit;
        }
    }
}
