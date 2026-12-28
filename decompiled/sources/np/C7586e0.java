package np;

import a10.C0009b;
import androidx.fragment.app.C0436e0;
import androidx.room.C0663n0;
import ar.C0759c;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.data.local.C3397t0;
import com.sec.spac.core.data.local.p075db.AppDatabase;
import com.sec.spac.core.data.local.p075db.model.KeyModel;
import com.sec.spac.core.data.local.p075db.model.PolicyModel;
import com.sec.spac.core.data.local.p075db.model.TokenValidationPolicyModel;
import com.sec.spac.core.domain.model.Policies;
import com.sec.spac.core.domain.model.Policy;
import com.sec.spac.core.domain.model.PolicyFetchResult;
import com.sec.spac.core.domain.model.PolicyServiceTypes;
import com.sec.spac.core.domain.model.ProactiveRenewalPolicy;
import com.sec.spac.core.domain.model.PublicKey;
import com.sec.spac.core.domain.model.RenewalWindow;
import com.sec.spac.core.domain.model.tuf.TufConfiguration;
import com.sec.spac.core.infra.transparency.inclusion.model.DsseConfig;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorConfig;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import io.C5692e;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p099dq.AbstractC4012c;
import p127eq.AbstractC4289a;
import p187h7.C5351t;
import p243jn.AbstractC6161j;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p292lp.C6812l;
import p292lp.C6814m;
import p376pp.C8247f;
import p376pp.C8250i;
import p428rp.InterfaceC8967b;
import p428rp.InterfaceC8968c;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11392xb;
import p545x9.AbstractC11881t;
import p554xk.C12033a;
import p559xq.AbstractC12075o;
import p559xq.C12061a;
import p559xq.C12067g;
import p559xq.C12069i;
import p559xq.C12077q;
import p559xq.EnumC12062b;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12327bd;
import p578y9.AbstractC12381ed;
import p578y9.AbstractC12476k1;
import p578y9.AbstractC12548o1;
import ru.EnumC9174a;
import su.AbstractC9529c;
import tm.C9809a;

/* JADX INFO: renamed from: np.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7586e0 implements InterfaceC8967b {

    /* JADX INFO: renamed from: a */
    public final C6814m f31743a;

    /* JADX INFO: renamed from: b */
    public final C0009b f31744b;

    /* JADX INFO: renamed from: c */
    public final C9809a f31745c;

    /* JADX INFO: renamed from: d */
    public final C3397t0 f31746d;

    /* JADX INFO: renamed from: e */
    public final AppDatabase f31747e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC8968c f31748f;

    /* JADX INFO: renamed from: g */
    public final C12077q f31749g;

    public C7586e0(C6814m policyDataSource, C0009b policyLocalDataSource, C9809a keyLocalDataSource, C3397t0 tokenValidationPolicyLocalDataSource, AppDatabase appDatabase, InterfaceC8968c tufUpdateRepository, C12077q userManager) {
        AbstractC6405j.m14278f(policyDataSource, "policyDataSource");
        AbstractC6405j.m14278f(policyLocalDataSource, "policyLocalDataSource");
        AbstractC6405j.m14278f(keyLocalDataSource, "keyLocalDataSource");
        AbstractC6405j.m14278f(tokenValidationPolicyLocalDataSource, "tokenValidationPolicyLocalDataSource");
        AbstractC6405j.m14278f(appDatabase, "appDatabase");
        AbstractC6405j.m14278f(tufUpdateRepository, "tufUpdateRepository");
        AbstractC6405j.m14278f(userManager, "userManager");
        this.f31743a = policyDataSource;
        this.f31744b = policyLocalDataSource;
        this.f31745c = keyLocalDataSource;
        this.f31746d = tokenValidationPolicyLocalDataSource;
        this.f31747e = appDatabase;
        this.f31748f = tufUpdateRepository;
        this.f31749g = userManager;
    }

    /* JADX INFO: renamed from: a */
    public static TokenValidationPolicyModel m16105a(String str, Policy policy) {
        RenewalWindow renewalWindowM10246a = policy.m10246a();
        ProactiveRenewalPolicy proactiveRenewalPolicy = ProactiveRenewalPolicy.INSTANCE;
        long validitySeconds = policy.getValiditySeconds();
        long windowSizeSeconds = policy.getWindowSizeSeconds();
        proactiveRenewalPolicy.getClass();
        RenewalWindow renewalWindowM10263b = ProactiveRenewalPolicy.m10263b(renewalWindowM10246a, validitySeconds, windowSizeSeconds);
        if (!renewalWindowM10246a.m10282f() && !renewalWindowM10263b.m10281e()) {
            long startBeforeExpirySeconds = renewalWindowM10246a.getStartBeforeExpirySeconds();
            long endBeforeExpirySeconds = renewalWindowM10246a.getEndBeforeExpirySeconds();
            long validitySeconds2 = policy.getValiditySeconds();
            StringBuilder sbM19445k = AbstractC10177l0.m19445k("Ignoring unusable renewal window for ", str, ": start=", startBeforeExpirySeconds);
            sbM19445k.append("s, end=");
            sbM19445k.append(endBeforeExpirySeconds);
            sbM19445k.append("s, validity=");
            AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", AbstractC0073a.m157i(validitySeconds2, "s (expected validity > start > end > 0). Falling back to client deadline.", sbM19445k), null);
        } else if (renewalWindowM10263b.m10281e()) {
            long startBeforeExpirySeconds2 = renewalWindowM10263b.getStartBeforeExpirySeconds();
            long endBeforeExpirySeconds2 = renewalWindowM10263b.getEndBeforeExpirySeconds();
            StringBuilder sbM19445k2 = AbstractC10177l0.m19445k("Renewal window for ", str, ": opens ", startBeforeExpirySeconds2);
            sbM19445k2.append("s before expiry, closes ");
            sbM19445k2.append(endBeforeExpirySeconds2);
            sbM19445k2.append("s before expiry");
            AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", sbM19445k2.toString());
        }
        return new TokenValidationPolicyModel(str, policy.getTokenValidationPolicyId(), policy.getValiditySeconds(), policy.getWindowSizeSeconds(), renewalWindowM10263b.getStartBeforeExpirySeconds(), renewalWindowM10263b.getEndBeforeExpirySeconds());
    }

    /* JADX WARN: Code duplicated, block: B:63:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:65:0x0408  */
    /* JADX WARN: Code duplicated, block: B:68:0x0454  */
    /* JADX WARN: Code duplicated, block: B:71:0x046a  */
    /* JADX WARN: Code duplicated, block: B:72:0x046c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x06b6 -> B:124:0x06bb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: d */
    public static final java.lang.Object m16106d(np.C7586e0 r37, com.sec.spac.core.domain.model.Policies r38, su.AbstractC9529c r39) {
        /*
            Method dump skipped, instruction units count: 2450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: np.C7586e0.m16106d(np.e0, com.sec.spac.core.domain.model.Policies, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: f */
    public static String m16107f(String str, String str2) {
        String string = str != null ? AbstractC12165o.m21669X(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return null;
        }
        int i11 = AbstractC4289a.f21542a;
        return (String) AbstractC7332o.m15722J(AbstractC4289a.m11759a(str2, AbstractC7333p.m15779i(string)));
    }

    /* JADX INFO: renamed from: g */
    public static String m16108g(String str, List list) {
        if (str.length() <= 0 || !list.contains(str)) {
            str = null;
        }
        return str == null ? (String) AbstractC7332o.m15720H(list) : str;
    }

    /* JADX INFO: renamed from: h */
    public static void m16109h(C7631x c7631x) {
        List listM15712B = AbstractC7332o.m15712B(c7631x.f32005a);
        if (listM15712B.isEmpty()) {
            listM15712B = null;
        }
        if (listM15712B != null) {
            C12067g c12067g = C12067g.f45921a;
            String selected = m16108g(C12067g.f45928h, listM15712B);
            synchronized (c12067g) {
                AbstractC6405j.m14278f(selected, "selected");
                List listM11759a = AbstractC4289a.m11759a("IDS", listM15712B);
                C12067g.f45927g = listM11759a;
                c12067g.m21504u(C12067g.m21485d(selected, listM11759a));
            }
        }
        List listM15712B2 = AbstractC7332o.m15712B(c7631x.f32006b);
        if (listM15712B2.isEmpty()) {
            listM15712B2 = null;
        }
        if (listM15712B2 != null) {
            C12067g c12067g2 = C12067g.f45921a;
            String selected2 = m16108g(C12067g.f45930j, listM15712B2);
            synchronized (c12067g2) {
                AbstractC6405j.m14278f(selected2, "selected");
                List listM11759a2 = AbstractC4289a.m11759a("TGS", listM15712B2);
                C12067g.f45929i = listM11759a2;
                c12067g2.m21507y(C12067g.m21485d(selected2, listM11759a2));
            }
        }
        String str = c7631x.f32007c;
        if (str != null) {
            C12067g c12067g3 = C12067g.f45921a;
            synchronized (c12067g3) {
                synchronized (c12067g3) {
                    if (str.length() != 0) {
                        if (!str.equals(C12067g.f45942v)) {
                            AbstractC4012c.m11453e("ServiceManager", "updateOhttpGatewayServerTarget : ".concat(str));
                            C12067g.f45942v = str;
                            C12067g.m21488h(C12067g.f45938r);
                        }
                    }
                }
            }
        }
        List listM15712B3 = AbstractC7332o.m15712B(c7631x.f32008d);
        if (listM15712B3.isEmpty()) {
            listM15712B3 = null;
        }
        if (listM15712B3 != null) {
            C12067g c12067g4 = C12067g.f45921a;
            String selected3 = m16108g(C12067g.f45923c, listM15712B3);
            synchronized (c12067g4) {
                AbstractC6405j.m14278f(selected3, "selected");
                List listM11759a3 = AbstractC4289a.m11759a("gateway", listM15712B3);
                C12067g.f45931k = listM11759a3;
                c12067g4.m21503t(C12067g.m21485d(selected3, listM11759a3));
            }
        }
        String str2 = c7631x.f32009e;
        if (str2 != null) {
            C12067g.f45921a.m21505w(str2);
        }
        List listM15712B4 = AbstractC7332o.m15712B(c7631x.f32010f);
        List list = listM15712B4.isEmpty() ? null : listM15712B4;
        if (list != null) {
            C12067g.f45921a.m21497g(m16108g(C12067g.f45933m, list), list);
        }
        byte[] bArr = c7631x.f32014j;
        if (bArr.length != 0 && c7631x.f32022r.length != 0) {
            String strEncodeToString = Base64.getEncoder().encodeToString(bArr);
            AbstractC6405j.m14277e(strEncodeToString, "encodeToString(...)");
            C12067g.f45921a.m21499m(strEncodeToString, AbstractC7329l.m15670D(c7631x.f32022r, "", new C12033a(2), 30));
        }
        byte[] idsEncodedPublicKey = c7631x.f32011g;
        byte[] tgsEncodedPublicKey = c7631x.f32012h;
        byte[] bArr2 = c7631x.f32019o;
        byte[] bArr3 = c7631x.f32020p;
        byte[] fdsEncodedPublicKey = c7631x.f32013i;
        byte[] bArr4 = c7631x.f32021q;
        AbstractC6405j.m14278f(idsEncodedPublicKey, "idsEncodedPublicKey");
        AbstractC6405j.m14278f(tgsEncodedPublicKey, "tgsEncodedPublicKey");
        AbstractC6405j.m14278f(fdsEncodedPublicKey, "fdsEncodedPublicKey");
        AbstractC12327bd.f46632a = AbstractC12381ed.m21899a(idsEncodedPublicKey);
        AbstractC12327bd.f46633b = AbstractC12381ed.m21899a(tgsEncodedPublicKey);
        AbstractC12327bd.f46634c = AbstractC12381ed.m21899a(fdsEncodedPublicKey);
        AbstractC12327bd.f46635d = bArr2;
        AbstractC12327bd.f46636e = bArr3;
        AbstractC12327bd.f46637f = bArr4;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m16110i(PublicKey publicKey) {
        if (publicKey.getNotBefore() == null) {
            return true;
        }
        C3520y1 c3520y1M10272d = publicKey.getNotBefore();
        return Instant.ofEpochSecond(c3520y1M10272d.m10764w(), (long) c3520y1M10272d.m10763v()).isBefore(Instant.now());
    }

    /* JADX WARN: Code duplicated, block: B:109:0x025e  */
    /* JADX WARN: Code duplicated, block: B:116:0x028c  */
    /* JADX WARN: Code duplicated, block: B:119:0x029b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:0x029c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:50:0x0103 A[Catch: Exception -> 0x010c, TryCatch #1 {Exception -> 0x010c, blocks: (B:44:0x00ea, B:48:0x00f8, B:50:0x0103, B:54:0x010f), top: B:121:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:53:0x010e  */
    /* JADX WARN: Code duplicated, block: B:60:0x012a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:74:0x017b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0185  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x019e A[PHI: r1
      0x019e: PHI (r1v25 np.e0) = (r1v21 np.e0), (r1v26 np.e0) binds: [B:78:0x019a, B:20:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cf A[PHI: r0 r1 r5
      0x01cf: PHI (r0v56 java.lang.Object) = (r0v48 java.lang.Object), (r0v1 java.lang.Object) binds: [B:84:0x01cb, B:17:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x01cf: PHI (r1v27 np.e0) = (r1v21 np.e0), (r1v30 np.e0) binds: [B:84:0x01cb, B:17:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x01cf: PHI (r5v22 com.sec.spac.core.domain.model.Policies) = (r5v18 com.sec.spac.core.domain.model.Policies), (r5v25 com.sec.spac.core.domain.model.Policies) binds: [B:84:0x01cb, B:17:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x01ef A[PHI: r0 r1
      0x01ef: PHI (r0v61 java.lang.Object) = (r0v60 java.lang.Object), (r0v1 java.lang.Object) binds: [B:87:0x01eb, B:16:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x01ef: PHI (r1v31 np.e0) = (r1v27 np.e0), (r1v35 np.e0) binds: [B:87:0x01eb, B:16:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:94:0x020a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0228  */
    /* JADX INFO: renamed from: b */
    public final Object m16111b(Policies policies, C5692e c5692e, AbstractC9529c abstractC9529c) {
        C7580c0 c7580c0;
        C5692e c5692e2;
        C8250i e2;
        String message;
        Policies policies2;
        List tlogEndpoints;
        C7608l1 c7608l1;
        C7618q0 c7618q0;
        boolean z9;
        List list;
        TufConfiguration tufConfiguration;
        TufConfiguration tufConfigurationM10333a;
        C7586e0 c7586e0;
        Policies policies3;
        Exception exc;
        C7586e0 c7586e1;
        long j11;
        Policies policies4;
        C7586e0 c7586e2;
        InterfaceC8968c interfaceC8968c;
        C7586e0 c7586e3;
        String message2;
        InterfaceC8968c interfaceC8968c2;
        Object objM10394c;
        C7586e0 c7586e4 = this;
        Unit unit = Unit.f28134a;
        if (abstractC9529c instanceof C7580c0) {
            c7580c0 = (C7580c0) abstractC9529c;
            int i11 = c7580c0.f31712Q;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7580c0.f31712Q = i11 - Integer.MIN_VALUE;
            } else {
                c7580c0 = new C7580c0(c7586e4, abstractC9529c);
            }
        } else {
            c7580c0 = new C7580c0(c7586e4, abstractC9529c);
        }
        Object objM16117a = c7580c0.f31710L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        Continuation continuation = null;
        switch (c7580c0.f31712Q) {
            case 0:
                AbstractC11267qe.m20542b(objM16117a);
                try {
                    InterfaceC8968c interfaceC8968c3 = c7586e4.f31748f;
                    c7580c0.f31713e = c7586e4;
                    c5692e2 = c5692e;
                    c7580c0.f31714f = c5692e2;
                    c7580c0.f31712Q = 1;
                    objM16117a = ((C7608l1) interfaceC8968c3).m16117a(policies, c7580c0);
                    if (objM16117a != enumC9174a) {
                        policies2 = (Policies) objM16117a;
                        InterfaceC8968c interfaceC8968c4 = c7586e4.f31748f;
                        tlogEndpoints = policies2.getTlogEndpoints();
                        c7580c0.f31713e = c7586e4;
                        c7580c0.f31714f = c5692e2;
                        c7580c0.f31715s = policies2;
                        c7580c0.f31712Q = 3;
                        c7608l1 = (C7608l1) interfaceC8968c4;
                        c7618q0 = c7608l1.f31873m;
                        if (c7618q0 == null) {
                            AbstractC4012c.m11454f("TufUpdateRepositoryImpl", "No pending transparency config to apply", null);
                            objM16117a = c7608l1.m16122f(tlogEndpoints, c7580c0);
                        } else {
                            try {
                                RekorConfig rekorConfig = c7618q0.f31927a;
                                DsseConfig dsseConfig = c7618q0.f31928b;
                                list = c7618q0.f31929c;
                                if (list.isEmpty()) {
                                    tlogEndpoints = list;
                                }
                                AbstractC11881t.m21259a(rekorConfig, dsseConfig, tlogEndpoints, c7608l1.f31865e, c7608l1.f31866f);
                                tufConfiguration = c7608l1.f31870j;
                                if (tufConfiguration != null) {
                                    tufConfigurationM10333a = TufConfiguration.m10333a(tufConfiguration, c7618q0.f31927a, c7618q0.f31928b);
                                } else {
                                    tufConfigurationM10333a = null;
                                }
                                c7608l1.f31870j = tufConfigurationM10333a;
                                AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Applied pending transparency config in memory before policy verification");
                                z9 = true;
                            } catch (Exception e11) {
                                AbstractC6317a.m14176t("Failed to apply pending transparency config: ", e11.getMessage(), "TufUpdateRepositoryImpl", e11);
                                z9 = false;
                            }
                            objM16117a = Boolean.valueOf(z9);
                        }
                        if (objM16117a != enumC9174a) {
                            c7586e0 = c7586e4;
                            policies3 = policies2;
                            if (((Boolean) objM16117a).booleanValue()) {
                                try {
                                    AbstractC11392xb.m20660g(c5692e2);
                                    InterfaceC8968c interfaceC8968c5 = c7586e0.f31748f;
                                    c7580c0.f31713e = c7586e0;
                                    c7580c0.f31714f = policies3;
                                    c7580c0.f31715s = null;
                                    c7580c0.f31712Q = 8;
                                    objM16117a = ((C7608l1) interfaceC8968c5).m16131p(c7580c0);
                                    if (objM16117a != enumC9174a) {
                                        policies4 = policies3;
                                        c7586e2 = c7586e0;
                                        if (((Boolean) objM16117a).booleanValue()) {
                                            c7580c0.f31713e = c7586e2;
                                            c7580c0.f31714f = policies4;
                                            c7580c0.f31712Q = 11;
                                            AppDatabase appDatabase = c7586e2.f31747e;
                                            objM16117a = AbstractC6161j.m13954b(appDatabase, c7580c0, new C0663n0(appDatabase, (Continuation) null, new C0663n0(c7586e2, policies4, continuation, 6)));
                                            if (objM16117a != enumC9174a) {
                                                c7586e2.getClass();
                                                m16109h((C7631x) objM16117a);
                                                InterfaceC8968c interfaceC8968c6 = c7586e2.f31748f;
                                                List tlogEndpoints2 = policies4.getTlogEndpoints();
                                                c7580c0.f31713e = c7586e2;
                                                c7580c0.f31714f = null;
                                                c7580c0.f31712Q = 12;
                                                objM16117a = ((C7608l1) interfaceC8968c6).m16122f(tlogEndpoints2, c7580c0);
                                                if (objM16117a != enumC9174a) {
                                                    if (((Boolean) objM16117a).booleanValue()) {
                                                        C12077q c12077q = c7586e2.f31749g;
                                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                                        c7580c0.f31713e = null;
                                                        c7580c0.f31712Q = 14;
                                                        objM10394c = c12077q.f45976b.m10394c(new C0759c(18, jCurrentTimeMillis), c7580c0);
                                                        if (objM10394c != EnumC9174a.COROUTINE_SUSPENDED) {
                                                            objM10394c = unit;
                                                        }
                                                        if (objM10394c != enumC9174a) {
                                                            return unit;
                                                        }
                                                    } else {
                                                        AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Transparency configuration unavailable after policy apply", null);
                                                        c7580c0.f31713e = null;
                                                        c7580c0.f31712Q = 13;
                                                        if (c7586e2.m16112c("Transparency configuration unavailable after policy apply", c7580c0) != enumC9174a) {
                                                            return unit;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Failed to persist transparency configuration, aborting policy apply and clearing staged state", null);
                                            interfaceC8968c2 = c7586e2.f31748f;
                                            c7580c0.f31713e = c7586e2;
                                            c7580c0.f31714f = null;
                                            c7580c0.f31712Q = 9;
                                            if (((C7608l1) interfaceC8968c2).m16129n(c7580c0) != enumC9174a) {
                                                AbstractC12548o1.f46868a = null;
                                                AbstractC12476k1.f46784a = null;
                                                c7580c0.f31713e = null;
                                                c7580c0.f31712Q = 10;
                                                if (c7586e2.m16112c("Failed to persist transparency configuration", c7580c0) == enumC9174a) {
                                                    return unit;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e12) {
                                    exc = e12;
                                    AbstractC2834b.m8480A("Transparency proof verification failed: ", exc.getMessage(), "PolicyServiceRepositoryImpl", null);
                                    AbstractC12548o1.f46868a = null;
                                    AbstractC12476k1.f46784a = null;
                                    InterfaceC8968c interfaceC8968c7 = c7586e0.f31748f;
                                    c7580c0.f31713e = c7586e0;
                                    c7580c0.f31714f = exc;
                                    c7580c0.f31715s = null;
                                    c7580c0.f31709H = 0L;
                                    c7580c0.f31712Q = 6;
                                    if (((C7608l1) interfaceC8968c7).m16129n(c7580c0) != enumC9174a) {
                                        c7586e1 = c7586e0;
                                        j11 = 0;
                                        message2 = exc.getMessage();
                                        if (message2 == null) {
                                            message2 = "Transparency proof verification failed";
                                        }
                                        c7580c0.f31713e = null;
                                        c7580c0.f31714f = null;
                                        c7580c0.f31709H = j11;
                                        c7580c0.f31712Q = 7;
                                        if (c7586e1.m16112c(message2, c7580c0) != enumC9174a) {
                                            return unit;
                                        }
                                    }
                                }
                            } else {
                                AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Failed to apply transparency config before verification", null);
                                AbstractC12548o1.f46868a = null;
                                AbstractC12476k1.f46784a = null;
                                interfaceC8968c = c7586e0.f31748f;
                                c7580c0.f31713e = c7586e0;
                                c7580c0.f31714f = null;
                                c7580c0.f31715s = null;
                                c7580c0.f31712Q = 4;
                                if (((C7608l1) interfaceC8968c).m16129n(c7580c0) != enumC9174a) {
                                    c7586e3 = c7586e0;
                                    c7580c0.f31713e = null;
                                    c7580c0.f31712Q = 5;
                                    if (c7586e3.m16112c("Transparency configuration unavailable for verification", c7580c0) != enumC9174a) {
                                        return unit;
                                    }
                                }
                            }
                        }
                    }
                } catch (C8250i e13) {
                    e2 = e13;
                    AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "TUF policy enrichment failed: " + e2.getMessage(), null);
                    message = e2.getMessage();
                    if (message == null) {
                        message = "TUF enrichment failed";
                    }
                    c7580c0.f31713e = null;
                    c7580c0.f31714f = null;
                    c7580c0.f31712Q = 2;
                    if (c7586e4.m16112c(message, c7580c0) == enumC9174a) {
                        return enumC9174a;
                    }
                }
                return enumC9174a;
            case 1:
                C5692e c5692e3 = (C5692e) c7580c0.f31714f;
                C7586e0 c7586e5 = c7580c0.f31713e;
                try {
                    AbstractC11267qe.m20542b(objM16117a);
                    c5692e2 = c5692e3;
                    c7586e4 = c7586e5;
                    policies2 = (Policies) objM16117a;
                    InterfaceC8968c interfaceC8968c8 = c7586e4.f31748f;
                    tlogEndpoints = policies2.getTlogEndpoints();
                    c7580c0.f31713e = c7586e4;
                    c7580c0.f31714f = c5692e2;
                    c7580c0.f31715s = policies2;
                    c7580c0.f31712Q = 3;
                    c7608l1 = (C7608l1) interfaceC8968c8;
                    c7618q0 = c7608l1.f31873m;
                    if (c7618q0 == null) {
                        AbstractC4012c.m11454f("TufUpdateRepositoryImpl", "No pending transparency config to apply", null);
                        objM16117a = c7608l1.m16122f(tlogEndpoints, c7580c0);
                    } else {
                        RekorConfig rekorConfig2 = c7618q0.f31927a;
                        DsseConfig dsseConfig2 = c7618q0.f31928b;
                        list = c7618q0.f31929c;
                        if (list.isEmpty()) {
                            tlogEndpoints = list;
                        }
                        AbstractC11881t.m21259a(rekorConfig2, dsseConfig2, tlogEndpoints, c7608l1.f31865e, c7608l1.f31866f);
                        tufConfiguration = c7608l1.f31870j;
                        if (tufConfiguration != null) {
                            tufConfigurationM10333a = TufConfiguration.m10333a(tufConfiguration, c7618q0.f31927a, c7618q0.f31928b);
                        } else {
                            tufConfigurationM10333a = null;
                        }
                        c7608l1.f31870j = tufConfigurationM10333a;
                        AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Applied pending transparency config in memory before policy verification");
                        z9 = true;
                        objM16117a = Boolean.valueOf(z9);
                    }
                    if (objM16117a != enumC9174a) {
                        c7586e0 = c7586e4;
                        policies3 = policies2;
                        if (((Boolean) objM16117a).booleanValue()) {
                            AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Failed to apply transparency config before verification", null);
                            AbstractC12548o1.f46868a = null;
                            AbstractC12476k1.f46784a = null;
                            interfaceC8968c = c7586e0.f31748f;
                            c7580c0.f31713e = c7586e0;
                            c7580c0.f31714f = null;
                            c7580c0.f31715s = null;
                            c7580c0.f31712Q = 4;
                            if (((C7608l1) interfaceC8968c).m16129n(c7580c0) != enumC9174a) {
                                c7586e3 = c7586e0;
                                c7580c0.f31713e = null;
                                c7580c0.f31712Q = 5;
                                if (c7586e3.m16112c("Transparency configuration unavailable for verification", c7580c0) != enumC9174a) {
                                    return unit;
                                }
                            }
                        } else {
                            AbstractC11392xb.m20660g(c5692e2);
                            InterfaceC8968c interfaceC8968c9 = c7586e0.f31748f;
                            c7580c0.f31713e = c7586e0;
                            c7580c0.f31714f = policies3;
                            c7580c0.f31715s = null;
                            c7580c0.f31712Q = 8;
                            objM16117a = ((C7608l1) interfaceC8968c9).m16131p(c7580c0);
                            if (objM16117a != enumC9174a) {
                                policies4 = policies3;
                                c7586e2 = c7586e0;
                                if (((Boolean) objM16117a).booleanValue()) {
                                    AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Failed to persist transparency configuration, aborting policy apply and clearing staged state", null);
                                    interfaceC8968c2 = c7586e2.f31748f;
                                    c7580c0.f31713e = c7586e2;
                                    c7580c0.f31714f = null;
                                    c7580c0.f31712Q = 9;
                                    if (((C7608l1) interfaceC8968c2).m16129n(c7580c0) != enumC9174a) {
                                        AbstractC12548o1.f46868a = null;
                                        AbstractC12476k1.f46784a = null;
                                        c7580c0.f31713e = null;
                                        c7580c0.f31712Q = 10;
                                        if (c7586e2.m16112c("Failed to persist transparency configuration", c7580c0) == enumC9174a) {
                                            return unit;
                                        }
                                    }
                                } else {
                                    c7580c0.f31713e = c7586e2;
                                    c7580c0.f31714f = policies4;
                                    c7580c0.f31712Q = 11;
                                    AppDatabase appDatabase2 = c7586e2.f31747e;
                                    objM16117a = AbstractC6161j.m13954b(appDatabase2, c7580c0, new C0663n0(appDatabase2, (Continuation) null, new C0663n0(c7586e2, policies4, continuation, 6)));
                                    if (objM16117a != enumC9174a) {
                                        c7586e2.getClass();
                                        m16109h((C7631x) objM16117a);
                                        InterfaceC8968c interfaceC8968c10 = c7586e2.f31748f;
                                        List tlogEndpoints3 = policies4.getTlogEndpoints();
                                        c7580c0.f31713e = c7586e2;
                                        c7580c0.f31714f = null;
                                        c7580c0.f31712Q = 12;
                                        objM16117a = ((C7608l1) interfaceC8968c10).m16122f(tlogEndpoints3, c7580c0);
                                        if (objM16117a != enumC9174a) {
                                            if (((Boolean) objM16117a).booleanValue()) {
                                                AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Transparency configuration unavailable after policy apply", null);
                                                c7580c0.f31713e = null;
                                                c7580c0.f31712Q = 13;
                                                if (c7586e2.m16112c("Transparency configuration unavailable after policy apply", c7580c0) != enumC9174a) {
                                                    return unit;
                                                }
                                            } else {
                                                C12077q c12077q2 = c7586e2.f31749g;
                                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                c7580c0.f31713e = null;
                                                c7580c0.f31712Q = 14;
                                                objM10394c = c12077q2.f45976b.m10394c(new C0759c(18, jCurrentTimeMillis2), c7580c0);
                                                if (objM10394c != EnumC9174a.COROUTINE_SUSPENDED) {
                                                    objM10394c = unit;
                                                }
                                                if (objM10394c != enumC9174a) {
                                                    return unit;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (C8250i e14) {
                    e2 = e14;
                    c7586e4 = c7586e5;
                    AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "TUF policy enrichment failed: " + e2.getMessage(), null);
                    message = e2.getMessage();
                    if (message == null) {
                        message = "TUF enrichment failed";
                    }
                    c7580c0.f31713e = null;
                    c7580c0.f31714f = null;
                    c7580c0.f31712Q = 2;
                    if (c7586e4.m16112c(message, c7580c0) == enumC9174a) {
                        return enumC9174a;
                    }
                }
                return enumC9174a;
            case 2:
                AbstractC11267qe.m20542b(objM16117a);
                return unit;
            case 3:
                policies3 = c7580c0.f31715s;
                c5692e2 = (C5692e) c7580c0.f31714f;
                c7586e0 = c7580c0.f31713e;
                AbstractC11267qe.m20542b(objM16117a);
                if (((Boolean) objM16117a).booleanValue()) {
                    AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Failed to apply transparency config before verification", null);
                    AbstractC12548o1.f46868a = null;
                    AbstractC12476k1.f46784a = null;
                    interfaceC8968c = c7586e0.f31748f;
                    c7580c0.f31713e = c7586e0;
                    c7580c0.f31714f = null;
                    c7580c0.f31715s = null;
                    c7580c0.f31712Q = 4;
                    if (((C7608l1) interfaceC8968c).m16129n(c7580c0) != enumC9174a) {
                        c7586e3 = c7586e0;
                        c7580c0.f31713e = null;
                        c7580c0.f31712Q = 5;
                        if (c7586e3.m16112c("Transparency configuration unavailable for verification", c7580c0) != enumC9174a) {
                            return unit;
                        }
                    }
                } else {
                    AbstractC11392xb.m20660g(c5692e2);
                    InterfaceC8968c interfaceC8968c11 = c7586e0.f31748f;
                    c7580c0.f31713e = c7586e0;
                    c7580c0.f31714f = policies3;
                    c7580c0.f31715s = null;
                    c7580c0.f31712Q = 8;
                    objM16117a = ((C7608l1) interfaceC8968c11).m16131p(c7580c0);
                    if (objM16117a != enumC9174a) {
                        policies4 = policies3;
                        c7586e2 = c7586e0;
                        if (((Boolean) objM16117a).booleanValue()) {
                            AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Failed to persist transparency configuration, aborting policy apply and clearing staged state", null);
                            interfaceC8968c2 = c7586e2.f31748f;
                            c7580c0.f31713e = c7586e2;
                            c7580c0.f31714f = null;
                            c7580c0.f31712Q = 9;
                            if (((C7608l1) interfaceC8968c2).m16129n(c7580c0) != enumC9174a) {
                                AbstractC12548o1.f46868a = null;
                                AbstractC12476k1.f46784a = null;
                                c7580c0.f31713e = null;
                                c7580c0.f31712Q = 10;
                                if (c7586e2.m16112c("Failed to persist transparency configuration", c7580c0) == enumC9174a) {
                                    return unit;
                                }
                            }
                        } else {
                            c7580c0.f31713e = c7586e2;
                            c7580c0.f31714f = policies4;
                            c7580c0.f31712Q = 11;
                            AppDatabase appDatabase3 = c7586e2.f31747e;
                            objM16117a = AbstractC6161j.m13954b(appDatabase3, c7580c0, new C0663n0(appDatabase3, (Continuation) null, new C0663n0(c7586e2, policies4, continuation, 6)));
                            if (objM16117a != enumC9174a) {
                                c7586e2.getClass();
                                m16109h((C7631x) objM16117a);
                                InterfaceC8968c interfaceC8968c12 = c7586e2.f31748f;
                                List tlogEndpoints4 = policies4.getTlogEndpoints();
                                c7580c0.f31713e = c7586e2;
                                c7580c0.f31714f = null;
                                c7580c0.f31712Q = 12;
                                objM16117a = ((C7608l1) interfaceC8968c12).m16122f(tlogEndpoints4, c7580c0);
                                if (objM16117a != enumC9174a) {
                                    if (((Boolean) objM16117a).booleanValue()) {
                                        AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Transparency configuration unavailable after policy apply", null);
                                        c7580c0.f31713e = null;
                                        c7580c0.f31712Q = 13;
                                        if (c7586e2.m16112c("Transparency configuration unavailable after policy apply", c7580c0) != enumC9174a) {
                                            return unit;
                                        }
                                    } else {
                                        C12077q c12077q3 = c7586e2.f31749g;
                                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                                        c7580c0.f31713e = null;
                                        c7580c0.f31712Q = 14;
                                        objM10394c = c12077q3.f45976b.m10394c(new C0759c(18, jCurrentTimeMillis3), c7580c0);
                                        if (objM10394c != EnumC9174a.COROUTINE_SUSPENDED) {
                                            objM10394c = unit;
                                        }
                                        if (objM10394c != enumC9174a) {
                                            return unit;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return enumC9174a;
            case 4:
                c7586e3 = c7580c0.f31713e;
                AbstractC11267qe.m20542b(objM16117a);
                c7580c0.f31713e = null;
                c7580c0.f31712Q = 5;
                if (c7586e3.m16112c("Transparency configuration unavailable for verification", c7580c0) != enumC9174a) {
                    return enumC9174a;
                }
                return unit;
            case 5:
                AbstractC11267qe.m20542b(objM16117a);
                return unit;
            case 6:
                j11 = c7580c0.f31709H;
                exc = (Exception) c7580c0.f31714f;
                c7586e1 = c7580c0.f31713e;
                AbstractC11267qe.m20542b(objM16117a);
                message2 = exc.getMessage();
                if (message2 == null) {
                    message2 = "Transparency proof verification failed";
                }
                c7580c0.f31713e = null;
                c7580c0.f31714f = null;
                c7580c0.f31709H = j11;
                c7580c0.f31712Q = 7;
                if (c7586e1.m16112c(message2, c7580c0) != enumC9174a) {
                    return enumC9174a;
                }
                return unit;
            case 7:
                AbstractC11267qe.m20542b(objM16117a);
                return unit;
            case 8:
                Policies policies5 = (Policies) c7580c0.f31714f;
                C7586e0 c7586e6 = c7580c0.f31713e;
                AbstractC11267qe.m20542b(objM16117a);
                policies4 = policies5;
                c7586e2 = c7586e6;
                if (((Boolean) objM16117a).booleanValue()) {
                    AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Failed to persist transparency configuration, aborting policy apply and clearing staged state", null);
                    interfaceC8968c2 = c7586e2.f31748f;
                    c7580c0.f31713e = c7586e2;
                    c7580c0.f31714f = null;
                    c7580c0.f31712Q = 9;
                    if (((C7608l1) interfaceC8968c2).m16129n(c7580c0) != enumC9174a) {
                        AbstractC12548o1.f46868a = null;
                        AbstractC12476k1.f46784a = null;
                        c7580c0.f31713e = null;
                        c7580c0.f31712Q = 10;
                        if (c7586e2.m16112c("Failed to persist transparency configuration", c7580c0) == enumC9174a) {
                            return unit;
                        }
                    }
                } else {
                    c7580c0.f31713e = c7586e2;
                    c7580c0.f31714f = policies4;
                    c7580c0.f31712Q = 11;
                    AppDatabase appDatabase4 = c7586e2.f31747e;
                    objM16117a = AbstractC6161j.m13954b(appDatabase4, c7580c0, new C0663n0(appDatabase4, (Continuation) null, new C0663n0(c7586e2, policies4, continuation, 6)));
                    if (objM16117a != enumC9174a) {
                        c7586e2.getClass();
                        m16109h((C7631x) objM16117a);
                        InterfaceC8968c interfaceC8968c13 = c7586e2.f31748f;
                        List tlogEndpoints5 = policies4.getTlogEndpoints();
                        c7580c0.f31713e = c7586e2;
                        c7580c0.f31714f = null;
                        c7580c0.f31712Q = 12;
                        objM16117a = ((C7608l1) interfaceC8968c13).m16122f(tlogEndpoints5, c7580c0);
                        if (objM16117a != enumC9174a) {
                            if (((Boolean) objM16117a).booleanValue()) {
                                AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Transparency configuration unavailable after policy apply", null);
                                c7580c0.f31713e = null;
                                c7580c0.f31712Q = 13;
                                if (c7586e2.m16112c("Transparency configuration unavailable after policy apply", c7580c0) != enumC9174a) {
                                    return unit;
                                }
                            } else {
                                C12077q c12077q4 = c7586e2.f31749g;
                                long jCurrentTimeMillis4 = System.currentTimeMillis();
                                c7580c0.f31713e = null;
                                c7580c0.f31712Q = 14;
                                objM10394c = c12077q4.f45976b.m10394c(new C0759c(18, jCurrentTimeMillis4), c7580c0);
                                if (objM10394c != EnumC9174a.COROUTINE_SUSPENDED) {
                                    objM10394c = unit;
                                }
                                if (objM10394c != enumC9174a) {
                                    return unit;
                                }
                            }
                        }
                    }
                }
                return enumC9174a;
            case 9:
                c7586e2 = c7580c0.f31713e;
                AbstractC11267qe.m20542b(objM16117a);
                AbstractC12548o1.f46868a = null;
                AbstractC12476k1.f46784a = null;
                c7580c0.f31713e = null;
                c7580c0.f31712Q = 10;
                if (c7586e2.m16112c("Failed to persist transparency configuration", c7580c0) == enumC9174a) {
                    return enumC9174a;
                }
                return unit;
            case 10:
                AbstractC11267qe.m20542b(objM16117a);
                return unit;
            case 11:
                Policies policies6 = (Policies) c7580c0.f31714f;
                C7586e0 c7586e7 = c7580c0.f31713e;
                AbstractC11267qe.m20542b(objM16117a);
                policies4 = policies6;
                c7586e2 = c7586e7;
                c7586e2.getClass();
                m16109h((C7631x) objM16117a);
                InterfaceC8968c interfaceC8968c14 = c7586e2.f31748f;
                List tlogEndpoints6 = policies4.getTlogEndpoints();
                c7580c0.f31713e = c7586e2;
                c7580c0.f31714f = null;
                c7580c0.f31712Q = 12;
                objM16117a = ((C7608l1) interfaceC8968c14).m16122f(tlogEndpoints6, c7580c0);
                if (objM16117a != enumC9174a) {
                    if (((Boolean) objM16117a).booleanValue()) {
                        AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Transparency configuration unavailable after policy apply", null);
                        c7580c0.f31713e = null;
                        c7580c0.f31712Q = 13;
                        if (c7586e2.m16112c("Transparency configuration unavailable after policy apply", c7580c0) != enumC9174a) {
                            return unit;
                        }
                    } else {
                        C12077q c12077q5 = c7586e2.f31749g;
                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                        c7580c0.f31713e = null;
                        c7580c0.f31712Q = 14;
                        objM10394c = c12077q5.f45976b.m10394c(new C0759c(18, jCurrentTimeMillis5), c7580c0);
                        if (objM10394c != EnumC9174a.COROUTINE_SUSPENDED) {
                            objM10394c = unit;
                        }
                        if (objM10394c != enumC9174a) {
                            return unit;
                        }
                    }
                }
                return enumC9174a;
            case 12:
                c7586e2 = c7580c0.f31713e;
                AbstractC11267qe.m20542b(objM16117a);
                if (((Boolean) objM16117a).booleanValue()) {
                    AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Transparency configuration unavailable after policy apply", null);
                    c7580c0.f31713e = null;
                    c7580c0.f31712Q = 13;
                    if (c7586e2.m16112c("Transparency configuration unavailable after policy apply", c7580c0) != enumC9174a) {
                        return enumC9174a;
                    }
                    return unit;
                }
                C12077q c12077q6 = c7586e2.f31749g;
                long jCurrentTimeMillis6 = System.currentTimeMillis();
                c7580c0.f31713e = null;
                c7580c0.f31712Q = 14;
                objM10394c = c12077q6.f45976b.m10394c(new C0759c(18, jCurrentTimeMillis6), c7580c0);
                if (objM10394c != EnumC9174a.COROUTINE_SUSPENDED) {
                    objM10394c = unit;
                }
                if (objM10394c != enumC9174a) {
                    return enumC9174a;
                }
                return unit;
            case 13:
                AbstractC11267qe.m20542b(objM16117a);
                return unit;
            case 14:
                AbstractC11267qe.m20542b(objM16117a);
                return unit;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m16112c(String str, AbstractC9529c abstractC9529c) {
        C7635z c7635z;
        if (abstractC9529c instanceof C7635z) {
            c7635z = (C7635z) abstractC9529c;
            int i11 = c7635z.f32040H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7635z.f32040H = i11 - Integer.MIN_VALUE;
            } else {
                c7635z = new C7635z(this, abstractC9529c);
            }
        } else {
            c7635z = new C7635z(this, abstractC9529c);
        }
        Object objM16115k = c7635z.f32042f;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7635z.f32040H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM16115k);
            c7635z.f32041e = str;
            c7635z.f32040H = 1;
            objM16115k = m16115k(c7635z);
            if (objM16115k == obj) {
                return obj;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c7635z.f32041e;
            AbstractC11267qe.m20542b(objM16115k);
        }
        if (((Boolean) objM16115k).booleanValue()) {
            AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "Successfully loaded policy from database as fallback");
            return Unit.f28134a;
        }
        AbstractC4012c.m11452d("PolicyServiceRepositoryImpl", "Failed to load policy from database - initialization failed", null);
        throw new C8247f(AbstractC2834b.m8493j("Error during fetching policy: ", str, " and no valid database available"), 6);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:34:0x0098 A[PHI: r5 r10
      0x0098: PHI (r5v3 long) = (r5v2 long), (r5v4 long) binds: [B:32:0x0094, B:24:0x0044] A[DONT_GENERATE, DONT_INLINE]
      0x0098: PHI (r10v9 'this' np.e0) = (r10v1 'this' np.e0), (r10v15 'this' np.e0) binds: [B:32:0x0094, B:24:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:50:0x0115  */
    /* JADX WARN: Code duplicated, block: B:52:0x0119  */
    /* JADX WARN: Code duplicated, block: B:55:0x0143  */
    /* JADX WARN: Code duplicated, block: B:57:0x0148  */
    /* JADX WARN: Code duplicated, block: B:60:0x0171  */
    /* JADX WARN: Code duplicated, block: B:62:0x0175  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x00bc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x00ea, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x0119, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x0148, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x0175, please report this as an issue */
    /* JADX INFO: renamed from: e */
    public final Object m16113e(AbstractC9529c abstractC9529c) throws Throwable {
        C7633y c7633y;
        PolicyFetchResult policyFetchResult;
        String strM10260b;
        String strM10256b;
        String strM10261a;
        String strM10254b;
        String strM10252a;
        Policies policiesM10257a;
        C5692e c5692eM10258b;
        long j11;
        Object objM10394c;
        if (abstractC9529c instanceof C7633y) {
            c7633y = (C7633y) abstractC9529c;
            int i11 = c7633y.f32032L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7633y.f32032L = i11 - Integer.MIN_VALUE;
            } else {
                c7633y = new C7633y(this, abstractC9529c);
            }
        } else {
            c7633y = new C7633y(this, abstractC9529c);
        }
        Object objM2355M = c7633y.f32035s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7633y.f32032L;
        Unit unit = Unit.f28134a;
        switch (i12) {
            case 0:
                AbstractC11267qe.m20542b(objM2355M);
                c7633y.f32033e = this;
                c7633y.f32032L = 1;
                C6814m c6814m = this.f31743a;
                c6814m.getClass();
                C6237f c6237f = AbstractC0899k0.f3948a;
                objM2355M = AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new C6812l(c6814m, null), c7633y);
                if (objM2355M != enumC9174a) {
                    policyFetchResult = (PolicyFetchResult) objM2355M;
                    if (policyFetchResult instanceof PolicyFetchResult.Success) {
                        AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "Policy fetched from server successfully");
                        PolicyFetchResult.Success success = (PolicyFetchResult.Success) policyFetchResult;
                        policiesM10257a = success.getPolicies();
                        c5692eM10258b = success.getRawResponse();
                        c7633y.f32033e = this;
                        j11 = 0;
                        c7633y.f32034f = 0L;
                        c7633y.f32032L = 2;
                        if (this.m16111b(policiesM10257a, c5692eM10258b, c7633y) != enumC9174a) {
                            C12077q c12077q = this.f31749g;
                            String str = C12067g.f45925e;
                            c7633y.f32033e = null;
                            c7633y.f32034f = j11;
                            c7633y.f32032L = 3;
                            objM10394c = c12077q.f45976b.m10394c(new C5351t(str, 13), c7633y);
                            if (objM10394c != enumC9174a) {
                                objM10394c = unit;
                            }
                            if (objM10394c == enumC9174a) {
                                return unit;
                            }
                        }
                    } else if (policyFetchResult instanceof PolicyFetchResult.CancellationFailure) {
                        PolicyFetchResult.CancellationFailure cancellationFailure = (PolicyFetchResult.CancellationFailure) policyFetchResult;
                        AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "Policy fetch was cancelled: " + cancellationFailure.getMessage());
                        strM10252a = cancellationFailure.getMessage();
                        c7633y.f32033e = null;
                        c7633y.f32032L = 4;
                        if (this.m16112c(strM10252a, c7633y) == enumC9174a) {
                            return unit;
                        }
                    } else if (policyFetchResult instanceof PolicyFetchResult.NetworkFailure) {
                        PolicyFetchResult.NetworkFailure networkFailure = (PolicyFetchResult.NetworkFailure) policyFetchResult;
                        AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Network failure: " + networkFailure.getMessage() + ", attempting to load from database", null);
                        strM10254b = networkFailure.getMessage();
                        c7633y.f32033e = null;
                        c7633y.f32032L = 5;
                        if (this.m16112c(strM10254b, c7633y) == enumC9174a) {
                            return unit;
                        }
                    } else if (policyFetchResult instanceof PolicyFetchResult.VerificationFailure) {
                        PolicyFetchResult.VerificationFailure verificationFailure = (PolicyFetchResult.VerificationFailure) policyFetchResult;
                        AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Verification failure: " + verificationFailure.getMessage() + ", attempting to load from database", null);
                        strM10261a = verificationFailure.getMessage();
                        c7633y.f32033e = null;
                        c7633y.f32032L = 6;
                        if (this.m16112c(strM10261a, c7633y) == enumC9174a) {
                            return unit;
                        }
                    } else if (policyFetchResult instanceof PolicyFetchResult.ParseFailure) {
                        PolicyFetchResult.ParseFailure parseFailure = (PolicyFetchResult.ParseFailure) policyFetchResult;
                        AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Parse failure: " + parseFailure.getMessage() + ", attempting to load from database", null);
                        strM10256b = parseFailure.getMessage();
                        c7633y.f32033e = null;
                        c7633y.f32032L = 7;
                        if (this.m16112c(strM10256b, c7633y) == enumC9174a) {
                            return unit;
                        }
                    } else {
                        if (policyFetchResult instanceof PolicyFetchResult.UnknownFailure) {
                            throw new C0436e0(7);
                        }
                        PolicyFetchResult.UnknownFailure unknownFailure = (PolicyFetchResult.UnknownFailure) policyFetchResult;
                        AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Unknown failure: " + unknownFailure.getMessage() + ", attempting to load from database", null);
                        strM10260b = unknownFailure.getMessage();
                        c7633y.f32033e = null;
                        c7633y.f32032L = 8;
                        if (this.m16112c(strM10260b, c7633y) == enumC9174a) {
                            return unit;
                        }
                    }
                }
                return enumC9174a;
            case 1:
                this = c7633y.f32033e;
                AbstractC11267qe.m20542b(objM2355M);
                policyFetchResult = (PolicyFetchResult) objM2355M;
                if (policyFetchResult instanceof PolicyFetchResult.Success) {
                    AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "Policy fetched from server successfully");
                    PolicyFetchResult.Success success2 = (PolicyFetchResult.Success) policyFetchResult;
                    policiesM10257a = success2.getPolicies();
                    c5692eM10258b = success2.getRawResponse();
                    c7633y.f32033e = this;
                    j11 = 0;
                    c7633y.f32034f = 0L;
                    c7633y.f32032L = 2;
                    if (this.m16111b(policiesM10257a, c5692eM10258b, c7633y) != enumC9174a) {
                        C12077q c12077q2 = this.f31749g;
                        String str2 = C12067g.f45925e;
                        c7633y.f32033e = null;
                        c7633y.f32034f = j11;
                        c7633y.f32032L = 3;
                        objM10394c = c12077q2.f45976b.m10394c(new C5351t(str2, 13), c7633y);
                        if (objM10394c != enumC9174a) {
                            objM10394c = unit;
                        }
                        if (objM10394c == enumC9174a) {
                            return unit;
                        }
                    }
                } else if (policyFetchResult instanceof PolicyFetchResult.CancellationFailure) {
                    PolicyFetchResult.CancellationFailure cancellationFailure2 = (PolicyFetchResult.CancellationFailure) policyFetchResult;
                    AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "Policy fetch was cancelled: " + cancellationFailure2.getMessage());
                    strM10252a = cancellationFailure2.getMessage();
                    c7633y.f32033e = null;
                    c7633y.f32032L = 4;
                    if (this.m16112c(strM10252a, c7633y) == enumC9174a) {
                        return unit;
                    }
                } else if (policyFetchResult instanceof PolicyFetchResult.NetworkFailure) {
                    PolicyFetchResult.NetworkFailure networkFailure2 = (PolicyFetchResult.NetworkFailure) policyFetchResult;
                    AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Network failure: " + networkFailure2.getMessage() + ", attempting to load from database", null);
                    strM10254b = networkFailure2.getMessage();
                    c7633y.f32033e = null;
                    c7633y.f32032L = 5;
                    if (this.m16112c(strM10254b, c7633y) == enumC9174a) {
                        return unit;
                    }
                } else if (policyFetchResult instanceof PolicyFetchResult.VerificationFailure) {
                    PolicyFetchResult.VerificationFailure verificationFailure2 = (PolicyFetchResult.VerificationFailure) policyFetchResult;
                    AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Verification failure: " + verificationFailure2.getMessage() + ", attempting to load from database", null);
                    strM10261a = verificationFailure2.getMessage();
                    c7633y.f32033e = null;
                    c7633y.f32032L = 6;
                    if (this.m16112c(strM10261a, c7633y) == enumC9174a) {
                        return unit;
                    }
                } else if (policyFetchResult instanceof PolicyFetchResult.ParseFailure) {
                    PolicyFetchResult.ParseFailure parseFailure2 = (PolicyFetchResult.ParseFailure) policyFetchResult;
                    AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Parse failure: " + parseFailure2.getMessage() + ", attempting to load from database", null);
                    strM10256b = parseFailure2.getMessage();
                    c7633y.f32033e = null;
                    c7633y.f32032L = 7;
                    if (this.m16112c(strM10256b, c7633y) == enumC9174a) {
                        return unit;
                    }
                } else {
                    if (policyFetchResult instanceof PolicyFetchResult.UnknownFailure) {
                        throw new C0436e0(7);
                    }
                    PolicyFetchResult.UnknownFailure unknownFailure2 = (PolicyFetchResult.UnknownFailure) policyFetchResult;
                    AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Unknown failure: " + unknownFailure2.getMessage() + ", attempting to load from database", null);
                    strM10260b = unknownFailure2.getMessage();
                    c7633y.f32033e = null;
                    c7633y.f32032L = 8;
                    if (this.m16112c(strM10260b, c7633y) == enumC9174a) {
                        return unit;
                    }
                }
                return enumC9174a;
            case 2:
                j11 = c7633y.f32034f;
                this = c7633y.f32033e;
                AbstractC11267qe.m20542b(objM2355M);
                C12077q c12077q3 = this.f31749g;
                String str3 = C12067g.f45925e;
                c7633y.f32033e = null;
                c7633y.f32034f = j11;
                c7633y.f32032L = 3;
                objM10394c = c12077q3.f45976b.m10394c(new C5351t(str3, 13), c7633y);
                if (objM10394c != enumC9174a) {
                    objM10394c = unit;
                }
                if (objM10394c == enumC9174a) {
                    return enumC9174a;
                }
                return unit;
            case 3:
                AbstractC11267qe.m20542b(objM2355M);
                return unit;
            case 4:
                AbstractC11267qe.m20542b(objM2355M);
                return unit;
            case 5:
                AbstractC11267qe.m20542b(objM2355M);
                return unit;
            case 6:
                AbstractC11267qe.m20542b(objM2355M);
                return unit;
            case 7:
                AbstractC11267qe.m20542b(objM2355M);
                return unit;
            case 8:
                AbstractC11267qe.m20542b(objM2355M);
                return unit;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0089  */
    /* JADX WARN: Code duplicated, block: B:43:0x008a A[Catch: Exception -> 0x0038, PHI: r10
      0x008a: PHI (r10v6 'this' np.e0) = (r10v5 'this' np.e0), (r10v12 'this' np.e0) binds: [B:41:0x0087, B:25:0x004b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0038, blocks: (B:15:0x0033, B:52:0x00b4, B:22:0x0045, B:49:0x00a3, B:25:0x004b, B:43:0x008a, B:28:0x0051, B:40:0x007d, B:31:0x0057, B:37:0x0070, B:34:0x0063), top: B:56:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:0x009f  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3 A[Catch: Exception -> 0x0038, PHI: r10
      0x00a3: PHI (r10v7 'this' np.e0) = (r10v6 'this' np.e0), (r10v13 'this' np.e0) binds: [B:47:0x00a0, B:22:0x0045] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0038, blocks: (B:15:0x0033, B:52:0x00b4, B:22:0x0045, B:49:0x00a3, B:25:0x004b, B:43:0x008a, B:28:0x0051, B:40:0x007d, B:31:0x0057, B:37:0x0070, B:34:0x0063), top: B:56:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b1, code lost:
    
        if (r10.m16113e(r0) == r1) goto L51;
     */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16114j(AbstractC9529c abstractC9529c) {
        C7574a0 c7574a0;
        C3397t0 c3397t0;
        Object objM10394c;
        if (abstractC9529c instanceof C7574a0) {
            c7574a0 = (C7574a0) abstractC9529c;
            int i11 = c7574a0.f31676H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7574a0.f31676H = i11 - Integer.MIN_VALUE;
            } else {
                c7574a0 = new C7574a0(this, abstractC9529c);
            }
        } else {
            c7574a0 = new C7574a0(this, abstractC9529c);
        }
        Object obj = c7574a0.f31678f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7574a0.f31676H;
        Unit unit = Unit.f28134a;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "Invalidating local policy and fetching fresh from server");
                C0009b c0009b = this.f31744b;
                c7574a0.f31677e = this;
                c7574a0.f31676H = 1;
                if (c0009b.m37f(c7574a0) == enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 == 1) {
                this = c7574a0.f31677e;
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i12 == 2) {
                    this = c7574a0.f31677e;
                    AbstractC11267qe.m20542b(obj);
                    c3397t0 = this.f31746d;
                    c7574a0.f31677e = this;
                    c7574a0.f31676H = 3;
                    if (c3397t0.m10193c(c7574a0) == enumC9174a) {
                        C12077q c12077q = this.f31749g;
                        c7574a0.f31677e = this;
                        c7574a0.f31676H = 4;
                        objM10394c = c12077q.f45976b.m10394c(new C12033a(4), c7574a0);
                        if (objM10394c != enumC9174a) {
                            objM10394c = unit;
                        }
                        if (objM10394c != enumC9174a) {
                            AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "Local policy cleared, fetching fresh policy");
                            c7574a0.f31677e = null;
                            c7574a0.f31676H = 5;
                        }
                    }
                    return enumC9174a;
                }
                if (i12 == 3) {
                    this = c7574a0.f31677e;
                    AbstractC11267qe.m20542b(obj);
                    C12077q c12077q2 = this.f31749g;
                    c7574a0.f31677e = this;
                    c7574a0.f31676H = 4;
                    objM10394c = c12077q2.f45976b.m10394c(new C12033a(4), c7574a0);
                    if (objM10394c != enumC9174a) {
                        objM10394c = unit;
                    }
                    if (objM10394c != enumC9174a) {
                        AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "Local policy cleared, fetching fresh policy");
                        c7574a0.f31677e = null;
                        c7574a0.f31676H = 5;
                    }
                    return enumC9174a;
                }
                if (i12 == 4) {
                    this = c7574a0.f31677e;
                    AbstractC11267qe.m20542b(obj);
                    AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "Local policy cleared, fetching fresh policy");
                    c7574a0.f31677e = null;
                    c7574a0.f31676H = 5;
                } else {
                    if (i12 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
            }
            AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "Policy successfully refreshed");
            return unit;
            C9809a c9809a = this.f31745c;
            c7574a0.f31677e = this;
            c7574a0.f31676H = 2;
            if (c9809a.m19044r(c7574a0) != enumC9174a) {
                c3397t0 = this.f31746d;
                c7574a0.f31677e = this;
                c7574a0.f31676H = 3;
                if (c3397t0.m10193c(c7574a0) == enumC9174a) {
                    C12077q c12077q3 = this.f31749g;
                    c7574a0.f31677e = this;
                    c7574a0.f31676H = 4;
                    objM10394c = c12077q3.f45976b.m10394c(new C12033a(4), c7574a0);
                    if (objM10394c != enumC9174a) {
                        objM10394c = unit;
                    }
                    if (objM10394c != enumC9174a) {
                        AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "Local policy cleared, fetching fresh policy");
                        c7574a0.f31677e = null;
                        c7574a0.f31676H = 5;
                    }
                }
            }
            return enumC9174a;
        } catch (Exception e2) {
            AbstractC4012c.m11452d("PolicyServiceRepositoryImpl", "Failed to invalidate and refetch policy: " + e2.getMessage(), e2);
            throw new C8247f(AbstractC2834b.m8492i("Failed to refresh policy: ", e2.getMessage()), 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b0 A[Catch: Exception -> 0x0039, TryCatch #0 {Exception -> 0x0039, blocks: (B:14:0x0034, B:166:0x03d9, B:168:0x03e1, B:21:0x004a, B:41:0x00a8, B:43:0x00b0, B:45:0x00b6, B:47:0x00bc, B:48:0x00c5, B:50:0x00cb, B:51:0x00da, B:53:0x00e0, B:55:0x00f4, B:56:0x00f8, B:60:0x0114, B:63:0x011d, B:65:0x0127, B:66:0x0133, B:68:0x013b, B:70:0x0164, B:72:0x016f, B:73:0x0180, B:74:0x0183, B:75:0x0188, B:76:0x0189, B:79:0x0193, B:81:0x019d, B:82:0x01a9, B:84:0x01cc, B:85:0x01d0, B:88:0x01da, B:90:0x0205, B:92:0x022e, B:94:0x0239, B:95:0x024a, B:96:0x024e, B:97:0x0253, B:98:0x0254, B:101:0x025e, B:103:0x0268, B:104:0x0274, B:106:0x027c, B:108:0x02a5, B:110:0x02b0, B:111:0x02c1, B:112:0x02c5, B:113:0x02ca, B:114:0x02cb, B:117:0x02d5, B:119:0x02df, B:120:0x02eb, B:122:0x02f3, B:124:0x031c, B:126:0x0327, B:127:0x0338, B:128:0x033c, B:129:0x0341, B:130:0x0342, B:132:0x035e, B:137:0x036c, B:141:0x0373, B:161:0x039f, B:144:0x0379, B:148:0x0381, B:150:0x0385, B:154:0x038e, B:156:0x0392, B:163:0x03bc, B:133:0x0361, B:135:0x0367, B:136:0x036a, B:171:0x03ec, B:24:0x0052, B:37:0x008e, B:27:0x005d, B:33:0x0077, B:30:0x0064), top: B:176:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x03d6, code lost:
    
        if (r1 == r4) goto L165;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16115k(AbstractC9529c abstractC9529c) {
        C7577b0 c7577b0;
        boolean z9;
        List<PolicyModel> list;
        List list2;
        Object objM10194d;
        C7586e0 c7586e0;
        List list3;
        List list4;
        String str;
        String str2;
        C7586e0 c7586e1 = this;
        if (abstractC9529c instanceof C7577b0) {
            c7577b0 = (C7577b0) abstractC9529c;
            int i11 = c7577b0.f31693M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7577b0.f31693M = i11 - Integer.MIN_VALUE;
            } else {
                c7577b0 = new C7577b0(c7586e1, abstractC9529c);
            }
        } else {
            c7577b0 = new C7577b0(c7586e1, abstractC9529c);
        }
        Object objM39i = c7577b0.f31691H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7577b0.f31693M;
        char c11 = 2;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM39i);
                AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "Loading policy from database");
                C0009b c0009b = c7586e1.f31744b;
                c7577b0.f31694e = c7586e1;
                c7577b0.f31693M = 1;
                objM39i = c0009b.m39i(c7577b0);
                if (objM39i == enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 == 1) {
                c7586e1 = c7577b0.f31694e;
                AbstractC11267qe.m20542b(objM39i);
            } else {
                if (i12 == 2) {
                    List list5 = c7577b0.f31695f;
                    C7586e0 c7586e2 = c7577b0.f31694e;
                    AbstractC11267qe.m20542b(objM39i);
                    list = list5;
                    c7586e1 = c7586e2;
                    list2 = (List) objM39i;
                    C3397t0 c3397t0 = c7586e1.f31746d;
                    c7577b0.f31694e = c7586e1;
                    c7577b0.f31695f = list;
                    c7577b0.f31696s = list2;
                    c7577b0.f31693M = 3;
                    objM10194d = c3397t0.m10194d(c7577b0);
                    if (objM10194d == enumC9174a) {
                        c7586e0 = c7586e1;
                        list3 = list2;
                        objM39i = objM10194d;
                        list4 = (List) objM39i;
                        if (list.isEmpty()) {
                        }
                        AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "No valid policy in database - configs: " + list.size() + ", keys: " + list3.size() + ", policies: " + list4.size());
                        return Boolean.FALSE;
                    }
                    return enumC9174a;
                }
                if (i12 == 3) {
                    list3 = c7577b0.f31696s;
                    list = c7577b0.f31695f;
                    c7586e0 = c7577b0.f31694e;
                    AbstractC11267qe.m20542b(objM39i);
                    list4 = (List) objM39i;
                    if (!list.isEmpty() || list3.isEmpty() || list4.isEmpty()) {
                        AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "No valid policy in database - configs: " + list.size() + ", keys: " + list3.size() + ", policies: " + list4.size());
                        return Boolean.FALSE;
                    }
                    C7631x c7631x = new C7631x();
                    for (PolicyModel policyModel : list) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list3) {
                            if (((KeyModel) obj).getPolicyId() == policyModel.getPolicyId()) {
                                arrayList.add(obj);
                            }
                        }
                        String serviceName = policyModel.getServiceName();
                        char c12 = c11;
                        switch (serviceName.hashCode()) {
                            case -1701331948:
                                if (serviceName.equals(PolicyServiceTypes.IDENTITY_SERVICE)) {
                                    if (policyModel.getEndpointAddress().length() > 0) {
                                        c7631x.f32005a = AbstractC7332o.m15745g0(c7631x.f32005a, policyModel.getEndpointAddress());
                                    }
                                    KeyModel keyModel = (KeyModel) AbstractC7332o.m15722J(arrayList);
                                    if (keyModel != null) {
                                        byte[] bArrDecode = Base64.getDecoder().decode(keyModel.getPublicKey());
                                        AbstractC6405j.m14278f(bArrDecode, "<set-?>");
                                        c7631x.f32011g = bArrDecode;
                                        String algorithm = keyModel.getAlgorithm();
                                        AbstractC6405j.m14278f(algorithm, "<set-?>");
                                        c7631x.f32015k = algorithm;
                                        String hex = keyModel.getKeyId();
                                        AbstractC6405j.m14278f(hex, "hex");
                                        if (hex.length() % 2 != 0) {
                                            throw new IllegalStateException("Must have an even length");
                                        }
                                        int length = hex.length() / 2;
                                        byte[] bArr = new byte[length];
                                        int i13 = 0;
                                        while (i13 < length) {
                                            int i14 = i13 + 1;
                                            bArr[i13] = (byte) Integer.parseInt(hex, i13 * 2, i14 * 2, 16);
                                            i13 = i14;
                                        }
                                        c7631x.f32019o = bArr;
                                    } else {
                                        continue;
                                    }
                                }
                                break;
                            case -491793567:
                                if (serviceName.equals(PolicyServiceTypes.FRAUD_DETECTOR)) {
                                    if (policyModel.getEndpointAddress().length() > 0) {
                                        c7631x.f32010f = AbstractC7332o.m15745g0(c7631x.f32010f, policyModel.getEndpointAddress());
                                    }
                                    KeyModel keyModel2 = (KeyModel) AbstractC7332o.m15722J(arrayList);
                                    if (keyModel2 != null) {
                                        byte[] bArrDecode2 = Base64.getDecoder().decode(keyModel2.getPublicKey());
                                        AbstractC6405j.m14278f(bArrDecode2, "<set-?>");
                                        c7631x.f32013i = bArrDecode2;
                                        String algorithm2 = keyModel2.getAlgorithm();
                                        AbstractC6405j.m14278f(algorithm2, "<set-?>");
                                        c7631x.f32017m = algorithm2;
                                        String hex2 = keyModel2.getKeyId();
                                        AbstractC6405j.m14278f(hex2, "hex");
                                        if (hex2.length() % 2 != 0) {
                                            throw new IllegalStateException("Must have an even length");
                                        }
                                        int length2 = hex2.length() / 2;
                                        byte[] bArr2 = new byte[length2];
                                        int i15 = 0;
                                        while (i15 < length2) {
                                            int i16 = i15 + 1;
                                            bArr2[i15] = (byte) Integer.parseInt(hex2, i15 * 2, i16 * 2, 16);
                                            i15 = i16;
                                        }
                                        c7631x.f32021q = bArr2;
                                    } else {
                                        continue;
                                    }
                                }
                                break;
                            case 1317787463:
                                if (serviceName.equals("TOKEN_SERVICE_OHTTP")) {
                                    String ohttpGatewayEndpoint = policyModel.getOhttpGatewayEndpoint();
                                    String str3 = "restored " + policyModel.getServiceName() + " OHTTP gateway";
                                    c7586e0.getClass();
                                    c7631x.f32007c = m16107f(ohttpGatewayEndpoint, str3);
                                    KeyModel keyModel3 = (KeyModel) AbstractC7332o.m15722J(arrayList);
                                    if (keyModel3 != null) {
                                        byte[] bArrDecode3 = Base64.getDecoder().decode(keyModel3.getPublicKey());
                                        AbstractC6405j.m14278f(bArrDecode3, "<set-?>");
                                        c7631x.f32014j = bArrDecode3;
                                        String algorithm3 = keyModel3.getAlgorithm();
                                        AbstractC6405j.m14278f(algorithm3, "<set-?>");
                                        c7631x.f32018n = algorithm3;
                                        String hex3 = keyModel3.getKeyId();
                                        AbstractC6405j.m14278f(hex3, "hex");
                                        if (hex3.length() % 2 != 0) {
                                            throw new IllegalStateException("Must have an even length");
                                        }
                                        int length3 = hex3.length() / 2;
                                        byte[] bArr3 = new byte[length3];
                                        int i17 = 0;
                                        while (i17 < length3) {
                                            int i18 = i17 + 1;
                                            bArr3[i17] = (byte) Integer.parseInt(hex3, i17 * 2, i18 * 2, 16);
                                            i17 = i18;
                                        }
                                        c7631x.f32022r = bArr3;
                                    } else {
                                        continue;
                                    }
                                }
                                break;
                            case 1421896577:
                                if (serviceName.equals(PolicyServiceTypes.ARCANE_GATEWAY_SERVICE)) {
                                    if (policyModel.getEndpointAddress().length() > 0) {
                                        c7631x.f32008d = AbstractC7332o.m15745g0(c7631x.f32008d, policyModel.getEndpointAddress());
                                    }
                                    String ohttpGatewayEndpoint2 = policyModel.getOhttpGatewayEndpoint();
                                    String str4 = "restored " + policyModel.getServiceName() + " OHTTP gateway";
                                    c7586e0.getClass();
                                    String strM16107f = m16107f(ohttpGatewayEndpoint2, str4);
                                    if (strM16107f != null) {
                                        c7631x.f32009e = strM16107f;
                                    }
                                }
                                break;
                            case 1947521583:
                                if (serviceName.equals(PolicyServiceTypes.TOKEN_SERVICE)) {
                                    if (policyModel.getEndpointAddress().length() > 0) {
                                        c7631x.f32006b = AbstractC7332o.m15745g0(c7631x.f32006b, policyModel.getEndpointAddress());
                                    }
                                    KeyModel keyModel4 = (KeyModel) AbstractC7332o.m15722J(arrayList);
                                    if (keyModel4 != null) {
                                        byte[] bArrDecode4 = Base64.getDecoder().decode(keyModel4.getPublicKey());
                                        AbstractC6405j.m14278f(bArrDecode4, "<set-?>");
                                        c7631x.f32012h = bArrDecode4;
                                        String algorithm4 = keyModel4.getAlgorithm();
                                        AbstractC6405j.m14278f(algorithm4, "<set-?>");
                                        c7631x.f32016l = algorithm4;
                                        String hex4 = keyModel4.getKeyId();
                                        AbstractC6405j.m14278f(hex4, "hex");
                                        if (hex4.length() % 2 != 0) {
                                            throw new IllegalStateException("Must have an even length");
                                        }
                                        int length4 = hex4.length() / 2;
                                        byte[] bArr4 = new byte[length4];
                                        int i19 = 0;
                                        while (i19 < length4) {
                                            int i21 = i19 + 1;
                                            bArr4[i19] = (byte) Integer.parseInt(hex4, i19 * 2, i21 * 2, 16);
                                            i19 = i21;
                                        }
                                        c7631x.f32020p = bArr4;
                                    } else {
                                        continue;
                                    }
                                }
                                break;
                        }
                        c11 = c12;
                    }
                    C12061a c12061a = EnumC12062b.f45907b;
                    C12069i c12069i = AbstractC12075o.f45965a;
                    c12061a.getClass();
                    String lowerCase = "http2".toLowerCase(Locale.ROOT);
                    AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
                    EnumC12062b enumC12062b = (!lowerCase.equals("grpc") && lowerCase.equals("http2")) ? EnumC12062b.HTTP2 : EnumC12062b.GRPC;
                    boolean z11 = enumC12062b == EnumC12062b.GRPC;
                    if (c7631x.f32014j.length != 0 && c7631x.f32022r.length != 0 && ((!z11 || ((str2 = c7631x.f32007c) != null && str2.length() != 0)) && (!z11 || ((str = c7631x.f32009e) != null && str.length() != 0)))) {
                        c7586e0.getClass();
                        m16109h(c7631x);
                        InterfaceC8968c interfaceC8968c = c7586e0.f31748f;
                        c7577b0.f31694e = null;
                        c7577b0.f31695f = null;
                        c7577b0.f31696s = null;
                        c7577b0.f31693M = 4;
                        objM39i = ((C7608l1) interfaceC8968c).m16122f(C7339v.f30921a, c7577b0);
                    }
                    AbstractC4012c.m11454f("PolicyServiceRepositoryImpl", "Local policy is missing OHTTP gateway key" + (z11 ? " or endpoints" : "") + "; forcing refetch", null);
                    return Boolean.FALSE;
                }
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(objM39i);
            }
            if (((Boolean) objM39i).booleanValue()) {
                z9 = true;
                return Boolean.valueOf(z9);
            }
            AbstractC4012c.m11452d("PolicyServiceRepositoryImpl", "Failed to restore transparency configuration while loading policy from database", null);
            return Boolean.FALSE;
            List list6 = (List) objM39i;
            C9809a c9809a = c7586e1.f31745c;
            c7577b0.f31694e = c7586e1;
            c7577b0.f31695f = list6;
            c7577b0.f31693M = 2;
            Object objM19046x = c9809a.m19046x(c7577b0);
            if (objM19046x != enumC9174a) {
                list = list6;
                objM39i = objM19046x;
                list2 = (List) objM39i;
                C3397t0 c3397t1 = c7586e1.f31746d;
                c7577b0.f31694e = c7586e1;
                c7577b0.f31695f = list;
                c7577b0.f31696s = list2;
                c7577b0.f31693M = 3;
                objM10194d = c3397t1.m10194d(c7577b0);
                if (objM10194d == enumC9174a) {
                    c7586e0 = c7586e1;
                    list3 = list2;
                    objM39i = objM10194d;
                    list4 = (List) objM39i;
                    if (list.isEmpty()) {
                    }
                    AbstractC4012c.m11453e("PolicyServiceRepositoryImpl", "No valid policy in database - configs: " + list.size() + ", keys: " + list3.size() + ", policies: " + list4.size());
                    return Boolean.FALSE;
                }
            }
            return enumC9174a;
        } catch (Exception e2) {
            AbstractC6317a.m14177u("Error loading policy from database: ", e2.getMessage(), "PolicyServiceRepositoryImpl", null);
            z9 = false;
        }
    }
}
