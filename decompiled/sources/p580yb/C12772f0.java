package p580yb;

import ac.C0222h;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p042c2.C1422d1;
import p088d9.C3977g;
import p193hd.C5412a;
import p359ow.C8056e;
import p421rb.C8940a;
import p474u9.AbstractC10177l0;
import p474u9.C10205n6;
import p498v7.CallableC10706k;
import p546xa.C11991n0;
import p609zb.C13081h;
import sb.C9433d;

/* JADX INFO: renamed from: yb.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12772f0 extends AbstractC12781k {

    /* JADX INFO: renamed from: r2 */
    public final C12770e0 f47223r2;

    /* JADX INFO: renamed from: s2 */
    public final C8056e f47224s2;

    public C12772f0(C12768d0 c12768d0) {
        super(c12768d0);
        this.f47223r2 = (C12770e0) c12768d0.f47252H;
        C8056e c8056e = c12768d0.f47218j2;
        if (c8056e != null) {
            this.f47224s2 = c8056e;
        } else {
            this.f47224s2 = new C8056e(25, this.f47295q2);
        }
        this.f47294p2 = m22285n();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e6  */
    @Override // p580yb.AbstractC12798z
    /* JADX INFO: renamed from: h */
    public final C12761a mo22275h() throws IOException {
        C1422d1 c1422d1;
        C12770e0 c12770e0 = this.f47223r2;
        String str = c12770e0.f47220a;
        String str2 = c12770e0.f47222c;
        int i11 = c12770e0.f47221b;
        HashMap map = new HashMap();
        String str3 = this.f47280M;
        map.put("GOOGLE_EXTERNAL_ACCOUNT_AUDIENCE", str3);
        String str4 = this.f47281Q;
        map.put("GOOGLE_EXTERNAL_ACCOUNT_TOKEN_TYPE", str4);
        map.put("GOOGLE_EXTERNAL_ACCOUNT_INTERACTIVE", "0");
        ArrayList arrayList = null;
        String str5 = this.f47287i2;
        if (((str5 == null || str5.isEmpty()) ? null : C12793u.m22292n(str5)) != null) {
            map.put("GOOGLE_EXTERNAL_ACCOUNT_IMPERSONATED_EMAIL", (str5 == null || str5.isEmpty()) ? null : C12793u.m22292n(str5));
        }
        if (str2 != null && !str2.isEmpty()) {
            map.put("GOOGLE_EXTERNAL_ACCOUNT_OUTPUT_FILE", str2);
        }
        ((C12780j0) this.f47224s2.f34116b).getClass();
        if (!"1".equals(System.getenv("GOOGLE_EXTERNAL_ACCOUNT_ALLOW_EXECUTABLES"))) {
            throw new C12774g0("PLUGGABLE_AUTH_DISABLED", "Pluggable Auth executables need to be explicitly allowed to run by setting the GOOGLE_EXTERNAL_ACCOUNT_ALLOW_EXECUTABLES environment variable to 1.", null);
        }
        if (str2 == null || str2.isEmpty()) {
            c1422d1 = null;
        } else {
            try {
                File file = new File(str2);
                if (!file.isFile() || file.length() <= 0) {
                    c1422d1 = null;
                } else {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str2), StandardCharsets.UTF_8));
                    C3977g c3977g = AbstractC12764b0.f47207d;
                    c3977g.getClass();
                    c1422d1 = new C1422d1((C8940a) new C9433d(c3977g, new C5412a(bufferedReader)).m18244j());
                    if (c1422d1.f5702b) {
                        Long l11 = (Long) c1422d1.f5703c;
                        if (l11 != null && l11.longValue() <= Instant.now().getEpochSecond()) {
                            c1422d1 = null;
                        }
                    } else {
                        c1422d1 = null;
                    }
                }
            } catch (Exception e2) {
                throw new C12774g0("INVALID_OUTPUT_FILE", AbstractC10177l0.m19440f(e2, "The output_file specified contains an invalid or malformed response."));
            }
        }
        if (c1422d1 == null) {
            C0222h c0222hM529q = C0222h.m529q(" ");
            str.getClass();
            Iterator itM21398a = ((C11991n0) c0222hM529q.f678d).m21398a(c0222hM529q, str);
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                C13081h c13081h = (C13081h) itM21398a;
                if (!c13081h.hasNext()) {
                    break;
                }
                arrayList2.add((String) c13081h.next());
            }
            ProcessBuilder processBuilder = new ProcessBuilder((List<String>) Collections.unmodifiableList(arrayList2));
            processBuilder.environment().putAll(map);
            processBuilder.redirectErrorStream(true);
            Process processStart = processBuilder.start();
            String str6 = "";
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            try {
                try {
                    Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new CallableC10706k(1, processStart));
                    if (!processStart.waitFor(i11, TimeUnit.MILLISECONDS)) {
                        throw new C12774g0("TIMEOUT_EXCEEDED", "The executable failed to finish within the timeout specified.", null);
                    }
                    int iExitValue = processStart.exitValue();
                    if (iExitValue != 0) {
                        throw new C12774g0("EXIT_CODE", "The executable failed with exit code " + iExitValue + ".", null);
                    }
                    String str7 = (String) futureSubmit.get();
                    try {
                        executorServiceNewSingleThreadExecutor.shutdownNow();
                        C3977g c3977g2 = AbstractC12764b0.f47207d;
                        c3977g2.getClass();
                        C1422d1 c1422d2 = new C1422d1((C8940a) new C9433d(c3977g2, new C5412a(new StringReader(str7))).m18244j());
                        processStart.destroy();
                        c1422d1 = c1422d2;
                    } catch (IOException e11) {
                        e = e11;
                        str6 = str7;
                        processStart.destroy();
                        if (!executorServiceNewSingleThreadExecutor.isShutdown()) {
                            executorServiceNewSingleThreadExecutor.shutdownNow();
                        }
                        if (e instanceof C12774g0) {
                            throw e;
                        }
                        throw new C12774g0("INVALID_RESPONSE", AbstractC2834b.m8493j("The executable returned an invalid response: ", str6, "."), null);
                    }
                } catch (InterruptedException | ExecutionException e12) {
                    processStart.destroy();
                    throw new C12774g0("INTERRUPTED", String.format("The execution was interrupted: %s.", e12), null);
                }
            } catch (IOException e13) {
                e = e13;
            }
        }
        Long l12 = (Long) c1422d1.f5703c;
        boolean z9 = c1422d1.f5702b;
        if (str2 != null && !str2.isEmpty() && z9 && l12 == null) {
            throw new C12774g0("INVALID_EXECUTABLE_RESPONSE", "The executable response must contain the `expiration_time` field for successful responses when an output_file has been specified in the configuration.", null);
        }
        if (c1422d1.f5701a > 1) {
            throw new C12774g0("UNSUPPORTED_VERSION", "The version of the executable response is not supported. The maximum version currently supported is 1.", null);
        }
        if (!z9) {
            throw new C12774g0((String) c1422d1.f5705e, (String) c1422d1.f5706f);
        }
        if (l12 != null && l12.longValue() <= Instant.now().getEpochSecond()) {
            throw new C12774g0("INVALID_RESPONSE", "The executable response is expired.", null);
        }
        String str8 = (String) c1422d1.f5704d;
        Collection collection = this.f47285Z;
        if (collection != null && !collection.isEmpty()) {
            arrayList = new ArrayList(collection);
        }
        return m22286o(new C10205n6(str8, str4, arrayList, str3));
    }

    @Override // p580yb.AbstractC12787o
    /* JADX INFO: renamed from: k */
    public final AbstractC12787o mo22276k(List list) {
        C12768d0 c12768d0 = new C12768d0(this);
        c12768d0.f47218j2 = this.f47224s2;
        c12768d0.f47259Z = list;
        return new C12772f0(c12768d0);
    }
}
