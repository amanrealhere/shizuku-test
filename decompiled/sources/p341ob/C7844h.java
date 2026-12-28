package p341ob;

import ac.C0222h;
import bd.C1106b;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.ResultCode;
import g10.C5031p;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import p004a3.AbstractC0073a;
import p115e8.C4206c;
import p372pb.C8213a;
import p372pb.C8214b;
import p372pb.C8215c;
import p403qr.C8647m1;
import p403qr.C8657q;
import p403qr.InterfaceC8653o1;
import p431rt.AbstractC9159c;
import p431rt.AbstractC9163g;
import p431rt.C9160d;
import p431rt.C9164h;
import p431rt.C9171o;
import p431rt.EnumC9161e;
import p474u9.C10099e;
import p475ub.AbstractC10365z;
import p475ub.C10353n;
import p475ub.C10354o;
import p475ub.C10355p;
import p475ub.C10356q;
import p475ub.InterfaceC10364y;
import p486ut.AbstractC10419a;
import p486ut.AbstractC10421c;
import p509vt.C10806c;
import p545x9.AbstractC11857r;
import p545x9.AbstractC11936x6;
import p578y9.AbstractC12297a1;
import p578y9.AbstractC12315b1;
import p578y9.AbstractC12333c1;
import p578y9.AbstractC12580pf;
import pt.C8271a;
import q00.C8473c;
import r50.C8886s;

/* JADX INFO: renamed from: ob.h */
/* JADX INFO: loaded from: classes.dex */
public final class C7844h {

    /* JADX INFO: renamed from: s */
    public static final String f32679s;

    /* JADX INFO: renamed from: g */
    public AbstractC7837a f32686g;

    /* JADX INFO: renamed from: h */
    public final AbstractC7848l f32687h;

    /* JADX INFO: renamed from: i */
    public String f32688i;

    /* JADX INFO: renamed from: j */
    public C7839c f32689j;

    /* JADX INFO: renamed from: m */
    public InterfaceC7849m f32692m;

    /* JADX INFO: renamed from: n */
    public C4206c f32693n;

    /* JADX INFO: renamed from: o */
    public C8473c f32694o;

    /* JADX INFO: renamed from: a */
    public C7842f f32680a = new C7842f();

    /* JADX INFO: renamed from: b */
    public final C7842f f32681b = new C7842f();

    /* JADX INFO: renamed from: c */
    public int f32682c = 10;

    /* JADX INFO: renamed from: d */
    public final int f32683d = 16384;

    /* JADX INFO: renamed from: e */
    public final boolean f32684e = true;

    /* JADX INFO: renamed from: f */
    public final boolean f32685f = true;

    /* JADX INFO: renamed from: k */
    public final int f32690k = 20000;

    /* JADX INFO: renamed from: l */
    public final int f32691l = 20000;

    /* JADX INFO: renamed from: p */
    public final boolean f32695p = true;

    /* JADX INFO: renamed from: q */
    public final boolean f32696q = true;

    /* JADX INFO: renamed from: r */
    public final C9171o f32697r = AbstractC7850n.f32718c;

    static {
        String property = "unknown-version";
        try {
            InputStream resourceAsStream = C7844h.class.getResourceAsStream("/com/google/api/client/http/google-http-client.properties");
            if (resourceAsStream != null) {
                try {
                    Properties properties = new Properties();
                    properties.load(resourceAsStream);
                    property = properties.getProperty("google-http-client.version");
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        try {
                            resourceAsStream.close();
                        } catch (Throwable th4) {
                            th2.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
            }
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
        } catch (IOException unused) {
        }
        f32679s = AbstractC2834b.m8493j("Google-HTTP-Java-Client/", property, " (gzip)");
    }

    public C7844h(AbstractC7848l abstractC7848l) {
        this.f32687h = abstractC7848l;
        m16594d(null);
    }

    /* JADX INFO: renamed from: a */
    public static void m16591a(AbstractC9163g abstractC9163g, String str, String str2) {
        if (str2 != null) {
            abstractC9163g.getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:104:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:109:0x030e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0329 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x032b  */
    /* JADX WARN: Code duplicated, block: B:120:0x033b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0355  */
    /* JADX WARN: Code duplicated, block: B:125:0x036d  */
    /* JADX WARN: Code duplicated, block: B:128:0x037a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0383  */
    /* JADX WARN: Code duplicated, block: B:132:0x0396  */
    /* JADX WARN: Code duplicated, block: B:135:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:136:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:139:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:140:0x03da  */
    /* JADX WARN: Code duplicated, block: B:144:0x0404  */
    /* JADX WARN: Code duplicated, block: B:145:0x0405 A[Catch: all -> 0x042c, IOException -> 0x042f, TryCatch #5 {IOException -> 0x042f, blocks: (B:142:0x03f4, B:146:0x0408, B:150:0x0422, B:152:0x0428, B:157:0x0431, B:145:0x0405), top: B:230:0x03f4, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x044d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x044f A[Catch: all -> 0x042c, TRY_LEAVE, TryCatch #6 {all -> 0x042c, blocks: (B:142:0x03f4, B:146:0x0408, B:150:0x0422, B:152:0x0428, B:157:0x0431, B:145:0x0405, B:158:0x0432, B:167:0x044f, B:162:0x043a, B:164:0x0443, B:216:0x04ef, B:217:0x04f2), top: B:230:0x03f4, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x046d A[Catch: all -> 0x0476, TryCatch #3 {all -> 0x0476, blocks: (B:170:0x0465, B:172:0x046d, B:174:0x0471, B:179:0x047b, B:182:0x0488, B:184:0x048b), top: B:226:0x0465 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0471 A[Catch: all -> 0x0476, TryCatch #3 {all -> 0x0476, blocks: (B:170:0x0465, B:172:0x046d, B:174:0x0471, B:179:0x047b, B:182:0x0488, B:184:0x048b), top: B:226:0x0465 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0478  */
    /* JADX WARN: Code duplicated, block: B:179:0x047b A[Catch: all -> 0x0476, TryCatch #3 {all -> 0x0476, blocks: (B:170:0x0465, B:172:0x046d, B:174:0x0471, B:179:0x047b, B:182:0x0488, B:184:0x048b), top: B:226:0x0465 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x048b A[Catch: all -> 0x0476, TRY_LEAVE, TryCatch #3 {all -> 0x0476, blocks: (B:170:0x0465, B:172:0x046d, B:174:0x0471, B:179:0x047b, B:182:0x0488, B:184:0x048b), top: B:226:0x0465 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x049c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x049e  */
    /* JADX WARN: Code duplicated, block: B:190:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:195:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:196:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:199:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:201:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:214:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:215:0x04e8 A[LOOP:0: B:16:0x0057->B:215:0x04e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:226:0x0465 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x04ef A[EDGE_INSN: B:235:0x04ef->B:216:0x04ef BREAK  A[LOOP:0: B:16:0x0057->B:215:0x04e8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x04a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x02de A[EDGE_INSN: B:237:0x02de->B:99:0x02de BREAK  A[LOOP:1: B:82:0x027e->B:242:0x027e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x027e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x015a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0169  */
    /* JADX WARN: Code duplicated, block: B:59:0x0188  */
    /* JADX WARN: Code duplicated, block: B:60:0x018b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0267  */
    /* JADX WARN: Code duplicated, block: B:84:0x0287  */
    /* JADX WARN: Code duplicated, block: B:88:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d6 A[LOOP:2: B:96:0x02d0->B:98:0x02d6, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:120:0x033b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:123:0x0355, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [ob.i] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [ob.i] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [ub.y] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v6, types: [ob.a, ub.y] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v33, types: [ob.m] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v55, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r4v73 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public final C7845i m16592b() throws IOException {
        String string;
        StringBuilder sb2;
        StringBuilder sb3;
        String strM16579m;
        Integer num;
        int i11;
        C7842f c7842f;
        ?? r11;
        C7842f c7842f2;
        HashSet hashSet;
        Iterator it;
        C10355p c10355p;
        ?? c0222h;
        ?? r5;
        ?? r12;
        C1106b c1106b;
        InterfaceC8653o1 interfaceC8653o1;
        C9160d c9160d;
        boolean z9;
        int i12;
        InterfaceC8653o1 interfaceC8653o1Mo17815b;
        C8657q c8657qM17822a;
        ?? M21835a;
        ?? r13;
        ?? r1;
        ?? r14;
        ?? Mo14350a;
        int i13;
        int i14;
        Integer numValueOf;
        int i15;
        C5031p c5031pM17311a;
        String headerField;
        C7843g c7843g;
        ?? M16588a;
        AbstractC7837a abstractC7837a;
        long j11;
        String strConcat;
        C10099e c10099e;
        String str;
        Object value;
        C10354o c10354oM19606a;
        String str2;
        Iterator it2;
        String str3;
        int i16 = 0;
        AbstractC12580pf.m22107d(this.f32682c >= 0);
        int i17 = this.f32682c;
        this.f32688i.getClass();
        this.f32689j.getClass();
        C9171o c9171o = this.f32697r;
        String str4 = AbstractC7850n.f32717b;
        c9171o.getClass();
        C8886s c8886sM19679a = AbstractC10419a.m19679a();
        AbstractC10419a.f41680b.getClass();
        C8657q c8657q = (C8657q) c8886sM19679a.f37036a;
        C1106b c1106b2 = AbstractC10421c.f41681a;
        AbstractC11936x6.m21322a(c8657q, "context");
        c1106b2.getClass();
        InterfaceC8653o1 interfaceC8653o2 = c8657q.f36424a;
        Object objMo17814a = interfaceC8653o2 == null ? null : interfaceC8653o2.mo17814a(c1106b2.hashCode(), 0, c1106b2);
        if (objMo17814a == null) {
            objMo17814a = null;
        }
        if (((AbstractC9163g) objMo17814a) == null) {
            C9160d c9160d2 = C9160d.f38020c;
        }
        AbstractC11936x6.m21322a(str4, "name");
        C9160d c9160d3 = C9160d.f38020c;
        int i18 = i17;
        ?? r15 = 0;
        while (true) {
            String str5 = "retry #" + (this.f32682c - i18);
            c9160d3.getClass();
            AbstractC11936x6.m21322a(str5, "description");
            AbstractC11936x6.m21322a(AbstractC9163g.f38021b, "attributes");
            if (r15 != 0) {
                r15.m16597c();
            }
            String strM16571f = this.f32689j.m16571f();
            m16591a(c9160d3, "http.method", this.f32688i);
            m16591a(c9160d3, "http.host", this.f32689j.f32664d);
            C7839c c7839c = this.f32689j;
            if (c7839c.f32667s == null) {
                string = null;
            } else {
                StringBuilder sb4 = new StringBuilder();
                c7839c.m16570e(sb4);
                string = sb4.toString();
            }
            m16591a(c9160d3, "http.path", string);
            m16591a(c9160d3, "http.url", strM16571f);
            AbstractC7848l abstractC7848l = this.f32687h;
            String str6 = this.f32688i;
            C8215c c8215c = (C8215c) abstractC7848l;
            c8215c.getClass();
            AbstractC12315b1.m21845a(Arrays.binarySearch(C8215c.f34642d, str6) >= 0 ? 1 : i16, "HTTP method %s not supported", str6);
            URL url = new URL(strM16571f);
            Proxy proxy = (Proxy) c8215c.f34643b.f32546a;
            HttpURLConnection httpURLConnection = (HttpURLConnection) (proxy == null ? url.openConnection() : url.openConnection(proxy));
            httpURLConnection.setRequestMethod(str6);
            if (httpURLConnection instanceof HttpsURLConnection) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
                SSLSocketFactory sSLSocketFactory = c8215c.f34644c;
                if (sSLSocketFactory != null) {
                    httpsURLConnection.setSSLSocketFactory(sSLSocketFactory);
                }
            }
            C8213a c8213a = new C8213a(httpURLConnection);
            Logger logger = AbstractC7848l.f32715a;
            int i19 = (this.f32684e && logger.isLoggable(Level.CONFIG)) ? 1 : i16;
            try {
                try {
                    try {
                        if (i19 != 0) {
                            StringBuilder sbM170v = AbstractC0073a.m170v("-------------- REQUEST  --------------");
                            String str7 = AbstractC10365z.f41541a;
                            sbM170v.append(str7);
                            sbM170v.append(this.f32688i);
                            sbM170v.append(' ');
                            sbM170v.append(strM16571f);
                            sbM170v.append(str7);
                            if (this.f32685f) {
                                StringBuilder sb5 = new StringBuilder("curl -v --compressed");
                                if (!this.f32688i.equals("GET")) {
                                    sb5.append(" -X ");
                                    sb5.append(this.f32688i);
                                }
                                sb3 = sb5;
                                sb2 = sbM170v;
                            } else {
                                sb2 = sbM170v;
                            }
                            strM16579m = this.f32680a.m16579m();
                            if (strM16579m == null) {
                                num = null;
                                C7842f c7842f3 = this.f32680a;
                                i11 = 1;
                                String str8 = f32679s;
                                c7842f3.m16587z(str8);
                                m16591a(c9160d3, "http.user_agent", str8);
                            } else {
                                num = null;
                                i11 = 1;
                                StringBuilder sbM8500q = AbstractC2834b.m8500q(strM16579m, " ");
                                sbM8500q.append(f32679s);
                                String string2 = sbM8500q.toString();
                                this.f32680a.m16587z(string2);
                                m16591a(c9160d3, "http.user_agent", string2);
                            }
                            c7842f = this.f32680a;
                            if (c7842f != null) {
                                r11 = i11;
                            } else {
                                r11 = i16;
                            }
                            AbstractC12580pf.m22108e(r11, "headers should not be null.");
                            if (AbstractC7850n.f32720e != null || AbstractC7850n.f32721f == null || c9160d3.equals(C9160d.f38020c)) {
                                i18 = i18;
                            } else {
                                C8271a c8271a = AbstractC7850n.f32720e;
                                C9164h c9164h = c9160d3.f38022a;
                                C10806c c10806c = AbstractC7850n.f32721f;
                                c8271a.getClass();
                                AbstractC12580pf.m22112i(c9164h, "spanContext");
                                AbstractC12580pf.m22112i(c10806c, "setter");
                                AbstractC12580pf.m22112i(c7842f, "carrier");
                                StringBuilder sb6 = new StringBuilder();
                                char[] cArr = new char[32];
                                AbstractC9159c.m18452b(cArr, i16);
                                AbstractC9159c.m18452b(cArr, 16);
                                sb6.append(new String(cArr));
                                sb6.append('/');
                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                byte[] bArr = new byte[8];
                                int i21 = i16;
                                byte b9 = (byte) 0;
                                bArr[7] = b9;
                                bArr[6] = b9;
                                bArr[5] = b9;
                                bArr[4] = b9;
                                bArr[3] = b9;
                                bArr[2] = b9;
                                bArr[i11] = b9;
                                bArr[i21] = b9;
                                byteBufferAllocate.put(bArr);
                                long j12 = byteBufferAllocate.getLong(i21);
                                if (j12 == 0) {
                                    str3 = "0";
                                } else {
                                    if (j12 > 0) {
                                        str3 = Long.toString(j12, 10);
                                    } else {
                                        char[] cArr2 = new char[64];
                                        long j13 = (j12 >>> i11) / ((long) 5);
                                        long j14 = 10;
                                        int i22 = 63;
                                        cArr2[63] = Character.forDigit((int) (j12 - (j13 * j14)), 10);
                                        while (j13 > 0) {
                                            i22--;
                                            long j15 = j14;
                                            cArr2[i22] = Character.forDigit((int) (j13 % j15), 10);
                                            j13 /= j15;
                                            j14 = j15;
                                        }
                                        str3 = new String(cArr2, i22, 64 - i22);
                                    }
                                    sb6.append(str3);
                                    sb6.append(";o=0");
                                    c7842f.m16580n(sb6.toString(), "X-Cloud-Trace-Context");
                                }
                                sb6.append(str3);
                                sb6.append(";o=0");
                                c7842f.m16580n(sb6.toString(), "X-Cloud-Trace-Context");
                            }
                            c7842f2 = this.f32680a;
                            hashSet = new HashSet();
                            c7842f2.getClass();
                            it = new C10356q(c7842f2).iterator();
                            while (true) {
                                c10355p = (C10355p) it;
                                if (c10355p.hasNext()) {
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) c10355p.next();
                                str = (String) entry.getKey();
                                AbstractC12315b1.m21845a(hashSet.add(str), "multiple headers of the same name (headers are case insensitive): %s", str);
                                value = entry.getValue();
                                if (value == null) {
                                    c10354oM19606a = c7842f2.f41531b.m19606a(str);
                                    if (c10354oM19606a != null) {
                                        str = c10354oM19606a.f41524d;
                                    }
                                    str2 = str;
                                    Class<?> cls = value.getClass();
                                    if (!(value instanceof Iterable) || cls.isArray()) {
                                        it2 = AbstractC12333c1.m21868h(value).iterator();
                                        while (it2.hasNext()) {
                                            C7842f.m16573d(logger, sb2, sb3, c8213a, str2, it2.next());
                                        }
                                    } else {
                                        C7842f.m16573d(logger, sb2, sb3, c8213a, str2, value);
                                    }
                                }
                            }
                            this.f32680a.m16587z(strM16579m);
                            c0222h = this.f32686g;
                            r5 = c0222h;
                            if (c0222h != 0) {
                                c7843g = c0222h.f32658a;
                                if (c7843g == null) {
                                    M16588a = num;
                                } else {
                                    M16588a = c7843g.m16588a();
                                }
                                if (i19 != 0) {
                                    Logger logger2 = AbstractC7848l.f32715a;
                                    Level level = Level.CONFIG;
                                    c0222h = new C0222h((InterfaceC10364y) c0222h, logger2, this.f32683d);
                                }
                                abstractC7837a = this.f32686g;
                                if (abstractC7837a.f32659b == -1) {
                                    c10099e = new C10099e(i11);
                                    try {
                                        abstractC7837a.mo532c(c10099e);
                                        c10099e.close();
                                        abstractC7837a.f32659b = c10099e.f41152b;
                                    } catch (Throwable th2) {
                                        c10099e.close();
                                        throw th2;
                                    }
                                }
                                j11 = abstractC7837a.f32659b;
                                if (i19 != 0) {
                                    if (M16588a != 0) {
                                        strConcat = "Content-Type: ".concat(M16588a);
                                        sb2.append(strConcat);
                                        sb2.append(AbstractC10365z.f41541a);
                                        if (sb3 != null) {
                                            sb3.append(" -H '" + strConcat + "'");
                                        }
                                    }
                                    if (j11 >= 0) {
                                        sb2.append("Content-Length: " + j11);
                                        sb2.append(AbstractC10365z.f41541a);
                                    }
                                }
                                if (sb3 != null) {
                                    sb3.append(" -d '@-'");
                                }
                                c8213a.f34637b = M16588a;
                                c8213a.f34636a = j11;
                                c8213a.f34638c = c0222h;
                                r5 = c0222h;
                            }
                            if (i19 != 0) {
                                logger.config(sb2.toString());
                                if (sb3 != null) {
                                    sb3.append(" -- '");
                                    sb3.append(strM16571f.replaceAll("'", "'\"'\"'"));
                                    sb3.append("'");
                                    if (r5 != 0) {
                                        sb3.append(" << $$$");
                                    }
                                    logger.config(sb3.toString());
                                }
                            }
                            if (i18 > 0) {
                                r12 = 1;
                            } else {
                                r12 = 0;
                            }
                            int i23 = this.f32690k;
                            int i24 = this.f32691l;
                            HttpURLConnection httpURLConnection2 = c8213a.f34639d;
                            httpURLConnection2.setReadTimeout(i24);
                            httpURLConnection2.setConnectTimeout(i23);
                            this.f32697r.getClass();
                            C8886s c8886sM19679a2 = AbstractC10419a.m19679a();
                            AbstractC10419a.f41680b.getClass();
                            C8657q c8657q2 = (C8657q) c8886sM19679a2.f37036a;
                            C1106b c1106b3 = AbstractC10421c.f41681a;
                            AbstractC11936x6.m21322a(c8657q2, "context");
                            c1106b = AbstractC10421c.f41681a;
                            interfaceC8653o1 = c8657q2.f36424a;
                            if (interfaceC8653o1 == null) {
                                c9160d = c9160d3;
                                z9 = true;
                                interfaceC8653o1Mo17815b = new C8647m1(1, c1106b, c9160d);
                                i12 = 0;
                            } else {
                                c9160d = c9160d3;
                                z9 = true;
                                i12 = 0;
                                interfaceC8653o1Mo17815b = interfaceC8653o1.mo17815b(c1106b, c1106b.hashCode(), c9160d, 0);
                            }
                            c8657qM17822a = new C8657q(c8657q2, interfaceC8653o1Mo17815b).m17822a();
                            AbstractC7850n.m16601b(c9160d, EnumC9161e.SENT);
                            c5031pM17311a = c8213a.m17311a();
                            headerField = ((HttpURLConnection) c5031pM17311a.f23747c).getHeaderField("Content-Length");
                            if (headerField == null) {
                                Long.parseLong(headerField);
                            }
                            AbstractC7850n.m16601b(c9160d, EnumC9161e.RECEIVED);
                            C7845i c7845i = new C7845i(this, c5031pM17311a);
                            ((C8657q) AbstractC10419a.m19679a().f37036a).m17823c(c8657qM17822a);
                            r13 = c7845i;
                            r1 = num;
                            if (r13 != 0) {
                                try {
                                    if (AbstractC11857r.m21190a(r13.f32702e)) {
                                        if (r13 == 0) {
                                            i15 = z9 ? 1 : 0;
                                        } else {
                                            i15 = i12;
                                        }
                                        i13 = r12 & i15;
                                    } else {
                                        r14 = this.f32692m;
                                        if (r14 != 0) {
                                            Mo14350a = r14.mo14350a(this, r13, r12);
                                        } else {
                                            Mo14350a = i12;
                                        }
                                        if (Mo14350a == 0 && m16593c(r13.f32702e, r13.f32704g.f32681b)) {
                                            Mo14350a = z9 ? 1 : 0;
                                        }
                                        i13 = r12 & Mo14350a;
                                        if (i13 != 0) {
                                            r13.m16597c();
                                        }
                                    }
                                } catch (Throwable th3) {
                                    r13.m16597c();
                                    ((HttpURLConnection) r13.f32701d.f23747c).disconnect();
                                    throw th3;
                                }
                            } else {
                                if (r13 == 0) {
                                    i15 = z9 ? 1 : 0;
                                } else {
                                    i15 = i12;
                                }
                                i13 = r12 & i15;
                            }
                            i14 = i18 - 1;
                            if (i13 == 0) {
                                if (r13 == 0) {
                                    numValueOf = num;
                                } else {
                                    numValueOf = Integer.valueOf(r13.f32702e);
                                }
                                AbstractC7850n.m16600a(numValueOf);
                                if (r13 == 0) {
                                    throw r1;
                                }
                                if (this.f32696q || AbstractC11857r.m21190a(r13.f32702e)) {
                                    return r13;
                                }
                                try {
                                    C7846j c7846j = new C7846j(r13);
                                    AbstractC12580pf.m22107d(this.f32682c - i14 >= 0 ? z9 : i12);
                                    throw new C7847k(c7846j);
                                } catch (Throwable th4) {
                                    r13.m16597c();
                                    ((HttpURLConnection) r13.f32701d.f23747c).disconnect();
                                    throw th4;
                                }
                            }
                            C9160d c9160d4 = c9160d;
                            i18 = i14;
                            c9160d3 = c9160d4;
                            r15 = r13;
                            i16 = i12;
                        } else {
                            sb2 = null;
                        }
                        C7845i c7845i2 = new C7845i(this, c5031pM17311a);
                        ((C8657q) AbstractC10419a.m19679a().f37036a).m17823c(c8657qM17822a);
                        r13 = c7845i2;
                        r1 = num;
                    } catch (Throwable th5) {
                        C8214b c8214bM12483D = c5031pM17311a.m12483D();
                        if (c8214bM12483D != null) {
                            c8214bM12483D.close();
                        }
                        throw th5;
                    }
                    c5031pM17311a = c8213a.m17311a();
                    headerField = ((HttpURLConnection) c5031pM17311a.f23747c).getHeaderField("Content-Length");
                    if (headerField == null) {
                        Long.parseLong(headerField);
                    }
                    AbstractC7850n.m16601b(c9160d, EnumC9161e.RECEIVED);
                } catch (IOException e2) {
                    C4206c c4206c = this.f32693n;
                    if (c4206c != null) {
                        if (r12 != 0) {
                            try {
                                M21835a = AbstractC12297a1.m21835a((C10353n) c4206c.f21320b);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                M21835a = i12;
                                if (M21835a == 0) {
                                    break;
                                    AbstractC7850n.m16600a(num);
                                    throw e2;
                                }
                                if (i19 != 0) {
                                    logger.log(Level.WARNING, "exception thrown while executing request", (Throwable) e2);
                                }
                                ((C8657q) AbstractC10419a.m19679a().f37036a).m17823c(c8657qM17822a);
                                r13 = num;
                                r1 = e2;
                                if (r13 != 0) {
                                    if (r13 == 0) {
                                        i15 = z9 ? 1 : 0;
                                    } else {
                                        i15 = i12;
                                    }
                                    i13 = r12 & i15;
                                } else if (AbstractC11857r.m21190a(r13.f32702e)) {
                                    r14 = this.f32692m;
                                    if (r14 != 0) {
                                        Mo14350a = r14.mo14350a(this, r13, r12);
                                    } else {
                                        Mo14350a = i12;
                                    }
                                    if (Mo14350a == 0) {
                                        Mo14350a = z9 ? 1 : 0;
                                    }
                                    i13 = r12 & Mo14350a;
                                    if (i13 != 0) {
                                        r13.m16597c();
                                    }
                                } else {
                                    if (r13 == 0) {
                                        i15 = z9 ? 1 : 0;
                                    } else {
                                        i15 = i12;
                                    }
                                    i13 = r12 & i15;
                                }
                                i14 = i18 - 1;
                                if (i13 == 0) {
                                    if (r13 == 0) {
                                        numValueOf = num;
                                    } else {
                                        numValueOf = Integer.valueOf(r13.f32702e);
                                    }
                                    AbstractC7850n.m16600a(numValueOf);
                                    if (r13 == 0) {
                                        throw r1;
                                    }
                                    if (this.f32696q) {
                                    }
                                    return r13;
                                }
                                C9160d c9160d5 = c9160d;
                                i18 = i14;
                                c9160d3 = c9160d5;
                                r15 = r13;
                                i16 = i12;
                            }
                            if (M21835a == 0) {
                                break;
                            }
                            if (i19 != 0) {
                                logger.log(Level.WARNING, "exception thrown while executing request", (Throwable) e2);
                            }
                            ((C8657q) AbstractC10419a.m19679a().f37036a).m17823c(c8657qM17822a);
                            r13 = num;
                            r1 = e2;
                        }
                        M21835a = i12;
                        if (M21835a == 0) {
                            break;
                            break;
                        }
                        if (i19 != 0) {
                            logger.log(Level.WARNING, "exception thrown while executing request", (Throwable) e2);
                        }
                        ((C8657q) AbstractC10419a.m19679a().f37036a).m17823c(c8657qM17822a);
                        r13 = num;
                        r1 = e2;
                    } else {
                        break;
                    }
                    AbstractC7850n.m16600a(num);
                    throw e2;
                }
                if (r13 != 0) {
                    if (r13 == 0) {
                        i15 = z9 ? 1 : 0;
                    } else {
                        i15 = i12;
                    }
                    i13 = r12 & i15;
                } else if (AbstractC11857r.m21190a(r13.f32702e)) {
                    r14 = this.f32692m;
                    if (r14 != 0) {
                        Mo14350a = r14.mo14350a(this, r13, r12);
                    } else {
                        Mo14350a = i12;
                    }
                    if (Mo14350a == 0) {
                        Mo14350a = z9 ? 1 : 0;
                    }
                    i13 = r12 & Mo14350a;
                    if (i13 != 0) {
                        r13.m16597c();
                    }
                } else {
                    if (r13 == 0) {
                        i15 = z9 ? 1 : 0;
                    } else {
                        i15 = i12;
                    }
                    i13 = r12 & i15;
                }
                i14 = i18 - 1;
                if (i13 == 0) {
                    if (r13 == 0) {
                        numValueOf = num;
                    } else {
                        numValueOf = Integer.valueOf(r13.f32702e);
                    }
                    AbstractC7850n.m16600a(numValueOf);
                    if (r13 == 0) {
                        throw r1;
                    }
                    if (this.f32696q) {
                    }
                    return r13;
                }
                C9160d c9160d6 = c9160d;
                i18 = i14;
                c9160d3 = c9160d6;
                r15 = r13;
                i16 = i12;
            } catch (Throwable th6) {
                ((C8657q) AbstractC10419a.m19679a().f37036a).m17823c(c8657qM17822a);
                throw th6;
            }
            sb3 = null;
            strM16579m = this.f32680a.m16579m();
            if (strM16579m == null) {
                num = null;
                C7842f c7842f4 = this.f32680a;
                i11 = 1;
                String str9 = f32679s;
                c7842f4.m16587z(str9);
                m16591a(c9160d3, "http.user_agent", str9);
            } else {
                num = null;
                i11 = 1;
                StringBuilder sbM8500q2 = AbstractC2834b.m8500q(strM16579m, " ");
                sbM8500q2.append(f32679s);
                String string3 = sbM8500q2.toString();
                this.f32680a.m16587z(string3);
                m16591a(c9160d3, "http.user_agent", string3);
            }
            c7842f = this.f32680a;
            if (c7842f != null) {
                r11 = i11;
            } else {
                r11 = i16;
            }
            AbstractC12580pf.m22108e(r11, "headers should not be null.");
            if (AbstractC7850n.f32720e != null) {
                i18 = i18;
            } else {
                i18 = i18;
            }
            c7842f2 = this.f32680a;
            hashSet = new HashSet();
            c7842f2.getClass();
            it = new C10356q(c7842f2).iterator();
            while (true) {
                c10355p = (C10355p) it;
                if (c10355p.hasNext()) {
                    break;
                    break;
                }
                Map.Entry entry2 = (Map.Entry) c10355p.next();
                str = (String) entry2.getKey();
                AbstractC12315b1.m21845a(hashSet.add(str), "multiple headers of the same name (headers are case insensitive): %s", str);
                value = entry2.getValue();
                if (value == null) {
                    c10354oM19606a = c7842f2.f41531b.m19606a(str);
                    if (c10354oM19606a != null) {
                        str = c10354oM19606a.f41524d;
                    }
                    str2 = str;
                    Class<?> cls2 = value.getClass();
                    if (value instanceof Iterable) {
                    }
                    it2 = AbstractC12333c1.m21868h(value).iterator();
                    while (it2.hasNext()) {
                        C7842f.m16573d(logger, sb2, sb3, c8213a, str2, it2.next());
                    }
                }
            }
            this.f32680a.m16587z(strM16579m);
            c0222h = this.f32686g;
            r5 = c0222h;
            if (c0222h != 0) {
                c7843g = c0222h.f32658a;
                if (c7843g == null) {
                    M16588a = num;
                } else {
                    M16588a = c7843g.m16588a();
                }
                if (i19 != 0) {
                    Logger logger3 = AbstractC7848l.f32715a;
                    Level level2 = Level.CONFIG;
                    c0222h = new C0222h((InterfaceC10364y) c0222h, logger3, this.f32683d);
                }
                abstractC7837a = this.f32686g;
                if (abstractC7837a.f32659b == -1) {
                    c10099e = new C10099e(i11);
                    abstractC7837a.mo532c(c10099e);
                    c10099e.close();
                    abstractC7837a.f32659b = c10099e.f41152b;
                }
                j11 = abstractC7837a.f32659b;
                if (i19 != 0) {
                    if (M16588a != 0) {
                        strConcat = "Content-Type: ".concat(M16588a);
                        sb2.append(strConcat);
                        sb2.append(AbstractC10365z.f41541a);
                        if (sb3 != null) {
                            sb3.append(" -H '" + strConcat + "'");
                        }
                    }
                    if (j11 >= 0) {
                        sb2.append("Content-Length: " + j11);
                        sb2.append(AbstractC10365z.f41541a);
                    }
                }
                if (sb3 != null) {
                    sb3.append(" -d '@-'");
                }
                c8213a.f34637b = M16588a;
                c8213a.f34636a = j11;
                c8213a.f34638c = c0222h;
                r5 = c0222h;
            }
            if (i19 != 0) {
                logger.config(sb2.toString());
                if (sb3 != null) {
                    sb3.append(" -- '");
                    sb3.append(strM16571f.replaceAll("'", "'\"'\"'"));
                    sb3.append("'");
                    if (r5 != 0) {
                        sb3.append(" << $$$");
                    }
                    logger.config(sb3.toString());
                }
            }
            if (i18 > 0) {
                r12 = 1;
            } else {
                r12 = 0;
            }
            int i25 = this.f32690k;
            int i26 = this.f32691l;
            HttpURLConnection httpURLConnection3 = c8213a.f34639d;
            httpURLConnection3.setReadTimeout(i26);
            httpURLConnection3.setConnectTimeout(i25);
            this.f32697r.getClass();
            C8886s c8886sM19679a3 = AbstractC10419a.m19679a();
            AbstractC10419a.f41680b.getClass();
            C8657q c8657q3 = (C8657q) c8886sM19679a3.f37036a;
            C1106b c1106b4 = AbstractC10421c.f41681a;
            AbstractC11936x6.m21322a(c8657q3, "context");
            c1106b = AbstractC10421c.f41681a;
            interfaceC8653o1 = c8657q3.f36424a;
            if (interfaceC8653o1 == null) {
                c9160d = c9160d3;
                z9 = true;
                interfaceC8653o1Mo17815b = new C8647m1(1, c1106b, c9160d);
                i12 = 0;
            } else {
                c9160d = c9160d3;
                z9 = true;
                i12 = 0;
                interfaceC8653o1Mo17815b = interfaceC8653o1.mo17815b(c1106b, c1106b.hashCode(), c9160d, 0);
            }
            c8657qM17822a = new C8657q(c8657q3, interfaceC8653o1Mo17815b).m17822a();
            AbstractC7850n.m16601b(c9160d, EnumC9161e.SENT);
        }
        AbstractC7850n.m16600a(num);
        throw e2;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m16593c(int i11, C7842f c7842f) {
        String strM16578k = c7842f.m16578k();
        if (!this.f32695p) {
            return false;
        }
        if (i11 != 307 && i11 != 308) {
            switch (i11) {
                case ResultCode.RESULT_TERMS_NOT_ACCEPTED /* 301 */:
                case 302:
                case 303:
                    break;
                default:
                    return false;
            }
        }
        if (strM16578k == null) {
            return false;
        }
        C7839c c7839c = this.f32689j;
        c7839c.getClass();
        try {
            try {
                this.f32689j = new C7839c(new URL(new URL(c7839c.m16571f()), strM16578k));
                if (i11 == 303) {
                    m16594d("GET");
                    this.f32686g = null;
                }
                this.f32680a.m16581o(null);
                this.f32680a.m16582p();
                this.f32680a.m16584u();
                this.f32680a.m16583q();
                this.f32680a.m16586w();
                this.f32680a.m16585v();
                return true;
            } catch (MalformedURLException e2) {
                throw new IllegalArgumentException(e2);
            }
        } catch (MalformedURLException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m16594d(String str) {
        AbstractC12580pf.m22107d(str == null || C7843g.f32672f.matcher(str).matches());
        this.f32688i = str;
    }
}
