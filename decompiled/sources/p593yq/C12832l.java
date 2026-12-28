package p593yq;

import a10.C0009b;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Looper;
import androidx.room.C0637e1;
import aq.C0726b0;
import bo.AbstractC1160i;
import com.google.gson.JsonElement;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.security.keystore.AttestationUtils;
import com.sec.spac.core.data.local.C3298b;
import com.sec.spac.core.data.local.C3397t0;
import com.sec.spac.core.data.local.p075db.AppDatabase;
import com.sec.spac.core.data.local.p075db.dao.FPTDao;
import com.sec.spac.core.data.local.p075db.model.LTTModel;
import com.sec.spac.core.domain.model.CertificateContents;
import com.sec.spac.core.domain.model.Trace;
import com.sec.spac.core.infra.storage.AbstractC3407d;
import com.sec.spac.core.infra.storage.C3404a;
import com.sec.spac.core.infra.storage.C3409f;
import com.sec.spac.core.infra.storage.C3417n;
import com.sec.spac.internal.worker.PrefetchAttestationWorker;
import com.sec.spac.internal.worker.TiledLogConsistencyWorker;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.security.PublicKey;
import java.security.UnrecoverableKeyException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import ls.C6840g;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import np.C7582d;
import np.C7586e0;
import np.C7608l1;
import np.C7612n0;
import np.C7629w;
import p004a3.C0080h;
import p008a7.C0120a0;
import p008a7.C0154r0;
import p008a7.C0155s;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p035bp.C1187d;
import p035bp.C1188e;
import p035bp.C1189f;
import p077ct.C3550k;
import p086d7.C3951i;
import p099dq.AbstractC4012c;
import p115e8.C4206c;
import p115e8.C4208e;
import p127eq.AbstractC4289a;
import p143f9.C4679l;
import p157fv.AbstractC4891a;
import p157fv.AbstractC4894d;
import p198hp.AbstractC5454b;
import p223ip.AbstractC5824b;
import p233j4.C6054f;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p292lp.C6800f;
import p292lp.C6814m;
import p292lp.C6815m0;
import p292lp.C6819o0;
import p316n5.ExecutorC7483d;
import p321nd.C7539a;
import p334o2.C7783n;
import p350op.C7889b;
import p359ow.C8055d;
import p359ow.C8056e;
import p376pp.C8243b;
import p401qp.C8604a;
import p403qr.C8642l;
import p446sp.C9480a;
import p461tq.AbstractC9875z0;
import p461tq.C9847l0;
import p461tq.C9848m;
import p461tq.EnumC9856q;
import p491v.RunnableC10523f1;
import p522w9.AbstractC11229oe;
import p522w9.AbstractC11267qe;
import p534wx.AbstractC11564l;
import p534wx.C11556d;
import p534wx.C11557e;
import p534wx.InterfaceC11562j;
import p554xk.C12033a;
import p559xq.AbstractC12074n;
import p559xq.AbstractC12075o;
import p559xq.C12067g;
import p559xq.C12069i;
import p559xq.C12073m;
import p559xq.C12077q;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12490kf;
import p578y9.AbstractC12584q1;
import p578y9.AbstractC12634sf;
import p578y9.AbstractC12737ya;
import p602z2.C12975k;
import p606z6.C13035f0;
import p606z6.C13041i0;
import p606z6.C13043j0;
import p606z6.EnumC13024a;
import p606z6.EnumC13046l;
import p606z6.EnumC13048m;
import p610zc.C13107k;
import p610zc.C13113q;
import ru.EnumC9174a;
import su.AbstractC9529c;
import tm.C9809a;

/* JADX INFO: renamed from: yq.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C12832l {

    /* JADX INFO: renamed from: A */
    public static C9809a f47451A;

    /* JADX INFO: renamed from: B */
    public static C4206c f47452B;

    /* JADX INFO: renamed from: C */
    public static C4208e f47453C;

    /* JADX INFO: renamed from: D */
    public static C0080h f47454D;

    /* JADX INFO: renamed from: E */
    public static C3397t0 f47455E;

    /* JADX INFO: renamed from: F */
    public static C8642l f47456F;

    /* JADX INFO: renamed from: G */
    public static AppDatabase f47457G;

    /* JADX INFO: renamed from: H */
    public static Trace f47458H;

    /* JADX INFO: renamed from: I */
    public static C9847l0 f47459I;

    /* JADX INFO: renamed from: J */
    public static boolean f47460J;

    /* JADX INFO: renamed from: K */
    public static C12827g f47461K;

    /* JADX INFO: renamed from: e */
    public static Context f47467e;

    /* JADX INFO: renamed from: f */
    public static C12077q f47468f;

    /* JADX INFO: renamed from: g */
    public static C0726b0 f47469g;

    /* JADX INFO: renamed from: h */
    public static C6814m f47470h;

    /* JADX INFO: renamed from: i */
    public static C6819o0 f47471i;

    /* JADX INFO: renamed from: j */
    public static C4208e f47472j;

    /* JADX INFO: renamed from: k */
    public static C3298b f47473k;

    /* JADX INFO: renamed from: l */
    public static C6800f f47474l;

    /* JADX INFO: renamed from: m */
    public static CertificateContents f47475m;

    /* JADX INFO: renamed from: n */
    public static C6815m0 f47476n;

    /* JADX INFO: renamed from: o */
    public static C7629w f47477o;

    /* JADX INFO: renamed from: p */
    public static C7582d f47478p;

    /* JADX INFO: renamed from: q */
    public static C7586e0 f47479q;

    /* JADX INFO: renamed from: r */
    public static C7608l1 f47480r;

    /* JADX INFO: renamed from: s */
    public static C7612n0 f47481s;

    /* JADX INFO: renamed from: t */
    public static C4679l f47482t;

    /* JADX INFO: renamed from: u */
    public static C8055d f47483u;

    /* JADX INFO: renamed from: v */
    public static C9480a f47484v;

    /* JADX INFO: renamed from: w */
    public static C8056e f47485w;

    /* JADX INFO: renamed from: x */
    public static C7783n f47486x;

    /* JADX INFO: renamed from: y */
    public static C8642l f47487y;

    /* JADX INFO: renamed from: z */
    public static C0009b f47488z;

    /* JADX INFO: renamed from: a */
    public static final C12832l f47463a = new C12832l();

    /* JADX INFO: renamed from: b */
    public static final Object f47464b = new Object();

    /* JADX INFO: renamed from: c */
    public static final AtomicBoolean f47465c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    public static final AtomicBoolean f47466d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: L */
    public static final Object f47462L = new Object();

    /* JADX INFO: renamed from: a */
    public static void m22308a() {
        f47470h = new C6814m();
        f47471i = new C6819o0();
        f47472j = new C4208e(25);
        C12077q c12077q = f47468f;
        if (c12077q == null) {
            AbstractC6405j.m14283k("userManager");
            throw null;
        }
        f47474l = new C6800f(c12077q);
        C3397t0 c3397t0 = f47455E;
        if (c3397t0 == null) {
            AbstractC6405j.m14283k("tokenValidationPolicyLocalDataSource");
            throw null;
        }
        C4206c c4206c = f47452B;
        if (c4206c == null) {
            AbstractC6405j.m14283k("lttLocalDataSource");
            throw null;
        }
        C0080h c0080h = f47454D;
        if (c0080h == null) {
            AbstractC6405j.m14283k("fptLocalDataSource");
            throw null;
        }
        C12077q c12077q2 = f47468f;
        if (c12077q2 == null) {
            AbstractC6405j.m14283k("userManager");
            throw null;
        }
        f47476n = new C6815m0(c3397t0, c4206c, c0080h, c12077q2);
        CertificateContents certificateContents = C7889b.f32807a;
        CertificateContents certificateContents2 = f47475m;
        if (certificateContents2 != null) {
            C7889b.m16626e(certificateContents2);
        } else {
            AbstractC6405j.m14283k("certificateContents");
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m22309b() throws C3404a {
        Object objM20541a;
        String str;
        byte[] bArrM2222F;
        AppDatabase appDatabaseM13394a;
        AppDatabase appDatabase = f47457G;
        AppDatabase appDatabase2 = null;
        if (appDatabase != null) {
            try {
                appDatabase.close();
                objM20541a = Unit.f28134a;
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                AbstractC2834b.m8480A("Failed to close previous AppDatabase: ", thM14262a.getMessage(), "SpacRuntime", null);
            }
        }
        C13107k c13107k = new C13107k();
        Context context = f47467e;
        if (context == null) {
            AbstractC6405j.m14283k("applicationContext");
            throw null;
        }
        try {
            System.loadLibrary("sqlcipher");
            Context applicationContext = context.getApplicationContext();
            AbstractC6405j.m14275c(applicationContext);
            File file = new File(applicationContext.getNoBackupFilesDir(), "com.sec.spac.sdk.db");
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File databasePath = applicationContext.getDatabasePath("com.sec.spac.sdk.db");
            if (!AbstractC6405j.m14274b(databasePath.getAbsolutePath(), file.getAbsolutePath())) {
                applicationContext.deleteDatabase("com.sec.spac.sdk.db");
                for (File file2 : AbstractC5824b.m13395b(databasePath)) {
                    if (file2.exists()) {
                        file2.delete();
                    }
                }
            }
            String absolutePath = file.getAbsolutePath();
            AbstractC6405j.m14277e(absolutePath, "getAbsolutePath(...)");
            C0726b0 c0726b0 = new C0726b0(applicationContext, new File(absolutePath));
            for (int i11 = 0; i11 < 2; i11++) {
                synchronized (c0726b0.f3522e) {
                    try {
                        File parentFile2 = c0726b0.m2225J().getParentFile();
                        if (parentFile2 != null) {
                            parentFile2.mkdirs();
                        }
                        if (c0726b0.m2225J().exists()) {
                            try {
                                bArrM2222F = c0726b0.m2222F(c0726b0.m2225J());
                            } catch (Exception e2) {
                                if (!(e2 instanceof AEADBadTagException) && !(e2 instanceof BadPaddingException) && !(e2 instanceof IOException) && !(e2 instanceof UnrecoverableKeyException) && !(e2 instanceof InvalidKeyException) && !(e2 instanceof ProviderException) && !(e2 instanceof KeyStoreException)) {
                                    AbstractC4012c.m11452d("DatabaseKeyStore", "Unexpected failure unwrapping database key; propagating", e2);
                                    throw e2;
                                }
                                if ((e2 instanceof AEADBadTagException) || (e2 instanceof BadPaddingException)) {
                                    str = "authentication failure";
                                } else if (e2 instanceof IOException) {
                                    str = "unreadable/invalid wrapped key";
                                } else if ((e2 instanceof InvalidKeyException) || (e2 instanceof UnrecoverableKeyException) || (e2 instanceof KeyStoreException)) {
                                    str = "keystore key unavailable";
                                } else {
                                    str = e2 instanceof ProviderException ? "keystore provider error" : "unexpected error";
                                }
                                AbstractC4012c.m11454f("DatabaseKeyStore", "Failed to unwrap database key (" + str + "); resetting storage", e2);
                                c0726b0.m2240Z();
                                bArrM2222F = c0726b0.m2224H();
                            }
                        } else {
                            List listM13395b = AbstractC5824b.m13395b((File) c0726b0.f3519b);
                            if (!listM13395b.isEmpty()) {
                                Iterator it = listM13395b.iterator();
                                while (it.hasNext()) {
                                    if (((File) it.next()).exists()) {
                                        AbstractC4012c.m11454f("DatabaseKeyStore", "Wrapped database key is missing but database artifacts exist; resetting storage", null);
                                        c0726b0.m2240Z();
                                        break;
                                    }
                                }
                            }
                        }
                        bArrM2222F = c0726b0.m2224H();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                try {
                    appDatabaseM13394a = AbstractC5824b.m13394a(applicationContext, c13107k, absolutePath, bArrM2222F);
                    try {
                        AbstractC5824b.m13396c(appDatabaseM13394a);
                        Arrays.fill(bArrM2222F, (byte) 0);
                        f47457G = appDatabaseM13394a;
                        return;
                    } catch (SQLiteException e11) {
                        e = e11;
                        if (appDatabaseM13394a != null) {
                            try {
                                appDatabaseM13394a.close();
                            } catch (Throwable th4) {
                                Arrays.fill(bArrM2222F, (byte) 0);
                                throw th4;
                            }
                        }
                        if (i11 == 1) {
                            throw new C3404a("Failed to open encrypted database", e);
                        }
                        AbstractC4012c.m11454f("AppDatabase", "Failed to open encrypted database; resetting storage and retrying once", e);
                        synchronized (c0726b0.f3522e) {
                            c0726b0.m2240Z();
                        }
                        Arrays.fill(bArrM2222F, (byte) 0);
                    } catch (Throwable th5) {
                        th = th5;
                        appDatabase2 = appDatabaseM13394a;
                        if (appDatabase2 != null) {
                            appDatabase2.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e12) {
                    e = e12;
                    appDatabaseM13394a = null;
                } catch (Throwable th6) {
                    th = th6;
                }
            }
            throw new C3404a("Failed to open encrypted database", 0);
        } catch (UnsatisfiedLinkError e13) {
            throw new C3404a("Failed to load SQLCipher native library", e13);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m22310c() {
        AppDatabase appDatabase = f47457G;
        Continuation continuation = null;
        if (appDatabase == null) {
            AbstractC6405j.m14283k("appDatabase");
            throw null;
        }
        f47488z = new C0009b(appDatabase.mo10076g());
        AppDatabase appDatabase2 = f47457G;
        if (appDatabase2 == null) {
            AbstractC6405j.m14283k("appDatabase");
            throw null;
        }
        f47451A = new C9809a(appDatabase2.mo10073d());
        AppDatabase appDatabase3 = f47457G;
        if (appDatabase3 == null) {
            AbstractC6405j.m14283k("appDatabase");
            throw null;
        }
        f47452B = new C4206c(appDatabase3.mo10074e());
        AppDatabase appDatabase4 = f47457G;
        if (appDatabase4 == null) {
            AbstractC6405j.m14283k("appDatabase");
            throw null;
        }
        f47487y = new C8642l(appDatabase4.mo10071b());
        AppDatabase appDatabase5 = f47457G;
        if (appDatabase5 == null) {
            AbstractC6405j.m14283k("appDatabase");
            throw null;
        }
        f47453C = new C4208e(appDatabase5.mo10075f());
        AppDatabase appDatabase6 = f47457G;
        if (appDatabase6 == null) {
            AbstractC6405j.m14283k("appDatabase");
            throw null;
        }
        FPTDao fPTDaoMo10072c = appDatabase6.mo10072c();
        AppDatabase appDatabase7 = f47457G;
        if (appDatabase7 == null) {
            AbstractC6405j.m14283k("appDatabase");
            throw null;
        }
        f47454D = new C0080h(fPTDaoMo10072c, appDatabase7);
        try {
            Context context = f47467e;
            if (context == null) {
                AbstractC6405j.m14283k("applicationContext");
                throw null;
            }
            context.getSharedPreferences("com.sec.spac.fpt.preferences", 0).edit().clear().apply();
            for (String str : AbstractC7333p.m15780j("com.sec.spac.fpt.secure_prefs.pb", "com.sec.spac.fpt.secure_prefs.pb.tmp")) {
                Context context2 = f47467e;
                if (context2 == null) {
                    AbstractC6405j.m14283k("applicationContext");
                    throw null;
                }
                File file = new File(context2.getNoBackupFilesDir(), str);
                if (file.exists()) {
                    file.delete();
                }
            }
            AppDatabase appDatabase8 = f47457G;
            if (appDatabase8 == null) {
                AbstractC6405j.m14283k("appDatabase");
                throw null;
            }
            f47455E = new C3397t0(appDatabase8.mo10079j());
            Context context3 = f47467e;
            if (context3 == null) {
                AbstractC6405j.m14283k("applicationContext");
                throw null;
            }
            f47473k = new C3298b(context3);
            AppDatabase appDatabase9 = f47457G;
            if (appDatabase9 == null) {
                AbstractC6405j.m14283k("appDatabase");
                throw null;
            }
            f47456F = new C8642l(appDatabase9.mo10077h());
            AbstractC9875z0.f40499c = new C3951i(3, continuation, 6);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m22311d() {
        LinkedHashMap linkedHashMap = AbstractC5454b.f25159a;
        try {
            AbstractC4012c.m11453e("KeysReader", "Loading JWKS keys from constant string");
            Iterator it = AbstractC12634sf.m22162b(new StringReader("\n        {\n          \"keys\": [\n            {\n              \"kty\": \"RSA\",\n              \"use\": \"sig\",\n              \"kid\": \"fake001\",\n              \"alg\": \"RS256\",\n              \"n\": \"_rrvEWh4mdjf6dc47fMVUbZcLSozXRHgitPF9mPzEWyskHSUeQG2PRB0rCaq7JZU2afzqA1EdvXxAA1mtyZ2iEfCoird9DNd0E2m7V06uGCuzqhHYUpXLHKevDTQdFFsp2TJgxcTKtP1_K1SQEKKN5e6f2zY1LQE1St9wYfEYXHrCpGMPq4fzOBS1fGmHL2TKBcaQ7OxyvWkpTPDDWM5X1GOLrOpp8MRMwVtocSqOr7tCUbW9sPKuCVPwHFMQApHuLCyAWIImrUwbQus6IP-jZlRYLQhSdfRqX2c4wy0r8oXo9gJN7iQMQ8lW0uGDVUL9ZImF_NuCIgPabgsx_dEHQ\",\n              \"e\": \"AQAB\"\n            },\n            {\n              \"kty\": \"RSA\",\n              \"alg\": \"RS256\",\n              \"use\": \"sig\",\n              \"kid\": \"3DzXhI2L1xcgiEuAVOJwbBcpALB47f3qgaNJhlbIij0\",\n              \"n\": \"rzoo8doIS8SO4Hbrv3bS_sz7hNbbmDoDXsGmp22ljiZcUBgkytp2zg-TAxchhOxA48ZYOL0r0CB97y4ETKB99GrT9oPJw_s5hZuxNEHpM3PNwWBF_MGYVD-OJmFavU2fEJFsu5WeW8-3PhOtbwLnb7YZ6Bb1rdl49Q8bXNadSNb-YUBtvKtGaoT5uZlxAjIP4eSe9AtMmeMfWVG4eNUXLCRxvTI2O4fXPfKnpMwONkDnqAVdvuFL4dLlqY3th67K0cIbt3LPjrTUV1PtXchwfMeYJ93beaMkfZOzS_o4S7PKuuWNOfpWg96v3oSGTq3SGe15YLVeckqvzX-7imzilXnvghtIg0tuRjiCkKpS5_wntIN4kirTc-Nda9wfIA7AkIDuaKzsZwRwE_DaaSPnel1sIYIRKF9txQP02kocH61PbBynOuyTE_x1oe-d8ygAc_pmZP92ZOtEuiIW37B9bNsa1vNLAB04M7_YoZANImMamu7QEoNm6wCMkeRAlxQz\",\n              \"e\": \"AQAB\",\n              \"x5c\": [\n                \"MIIEpzCCAw+gAwIBAgIBAzANBgkqhkiG9w0BAQsFADAZMRcwFQYDVQQDEw5BVFMgU2lnbmluZyBDQTAeFw0yNjA2MTMwNjA1NTVaFw0yNzA2MTMwNjA1NTVaMFcxCzAJBgNVBAYTAktSMQ4wDAYDVQQIEwVTZW91bDEOMAwGA1UEBxMFU2VvdWwxEzARBgNVBAoTClNhbXN1bmdTUEMxEzARBgNVBAsTCkNsb3VkIFRlYW0wggGiMA0GCSqGSIb3DQEBAQUAA4IBjwAwggGKAoIBgQCvOijx2ghLxI7gduu/dtL+zPuE1tuYOgNewaanbaWOJlxQGCTK2nbOD5MDFyGE7EDjxlg4vSvQIH3vLgRMoH30atP2g8nD+zmFm7E0Qekzc83BYEX8wZhUP44mYVq9TZ8QkWy7lZ5bz7c+E61vAudvthnoFvWt2Xj1Dxtc1p1I1v5hQG28q0ZqhPm5mXECMg/h5J70C0yZ4x9ZUbh41RcsJHG9MjY7h9c98qekzA42QOeoBV2+4Uvh0uWpje2HrsrRwhu3cs+OtNRXU+1dyHB8x5gn3dt5oyR9k7NL+jhLs8q65Y05+laD3q/ehIZOrdIZ7XlgtV5ySq/Nf7uKbOKVee+CG0iDS25GOIKQqlLn/Ce0g3iSKtNz411r3B8gDsCQgO5orOxnBHAT8NppI+d6XWwhghEoX23FA/TaShwfrU9sHKc67JMT/HWh753zKABz+mZk/3Zk60S6IhbfsH1s2xrW80sAHTgzv9ihkA0iYxqa7tASg2brAIyR5ECXFDMCAwEAAaOBuzCBuDAOBgNVHQ8BAf8EBAMCB4AwDAYDVR0TAQH/BAIwADAfBgNVHSMEGDAWgBSyPcoJyiga/qskeuMzJllUqLk4KzB3BgNVHR8EcDBuMGygaqBohmZodHRwczovL2FyY2FuZS1kZXYtYXBuZTEtYXRzLXByb3ZpZGVyLTMxMTdiNzg2LmF0dGVzdGF0aW9uLmFwLW5vcnRoZWFzdC0xLnNhbXN1bmdzcGMuY2xvdWQvc2lnbmluZy5jcmwwDQYJKoZIhvcNAQELBQADggGBAJ2A7j+vFQI7ReTMwzm/TDxLXkqbcO4n3QliuxD62ozzyNAuClBl3wIOO0XKFcD2v4tZyEvMpIqb1mIg+S/vCDldM8wgwgl9OfH6UkgFaD3E3evL0iNxnVWIlXd/ey9TPQ81YjsFu52Q/gtIwb7jmr0ZBQcL7kvcpQc/woGqS4CnR+sKlFOBJmI8iKJH6sTA2oBOe/a9c6cRuyz3+zki41Mz8spTWx2reSuH7tmW610u37xU2NNQ25ZnAKe5c1yRHPaDKA+TkdVIPb4id0zYqWDNxZBNvD1VjH4Df0xzjp/kOzDbeoC6i8OFh3UyTCXsCK2XzwF50UHwDg05mFik7HTASRSCNCEFDKfvoxbZ7tRu+VJXS8HUVgQNhKVx3xZweBnSljgZL0ErKtUm3SAHLyJBGvZHDcv5xqwqfFimuDnhpyyY8Y1LVHFgBKwl3bdrKMeGrW/H85UEm21blDfdkhd+fW5uGcgY9CDzKFcKIohrVAP3JjGTJk/aKd/zi4laIw==\",\n                \"MIIEhTCCAu2gAwIBAgIBAjANBgkqhkiG9w0BAQsFADAWMRQwEgYDVQQDEwtBVFMgUm9vdCBDQTAeFw0yNjA2MTMwNjA1NTVaFw0yNzA2MTMwNjA1NTVaMBkxFzAVBgNVBAMTDkFUUyBTaWduaW5nIENBMIIBojANBgkqhkiG9w0BAQEFAAOCAY8AMIIBigKCAYEArzoo8doIS8SO4Hbrv3bS/sz7hNbbmDoDXsGmp22ljiZcUBgkytp2zg+TAxchhOxA48ZYOL0r0CB97y4ETKB99GrT9oPJw/s5hZuxNEHpM3PNwWBF/MGYVD+OJmFavU2fEJFsu5WeW8+3PhOtbwLnb7YZ6Bb1rdl49Q8bXNadSNb+YUBtvKtGaoT5uZlxAjIP4eSe9AtMmeMfWVG4eNUXLCRxvTI2O4fXPfKnpMwONkDnqAVdvuFL4dLlqY3th67K0cIbt3LPjrTUV1PtXchwfMeYJ93beaMkfZOzS/o4S7PKuuWNOfpWg96v3oSGTq3SGe15YLVeckqvzX+7imzilXnvghtIg0tuRjiCkKpS5/wntIN4kirTc+Nda9wfIA7AkIDuaKzsZwRwE/DaaSPnel1sIYIRKF9txQP02kocH61PbBynOuyTE/x1oe+d8ygAc/pmZP92ZOtEuiIW37B9bNsa1vNLAB04M7/YoZANImMamu7QEoNm6wCMkeRAlxQzAgMBAAGjgdowgdcwDgYDVR0PAQH/BAQDAgEGMA8GA1UdEwEB/wQFMAMBAf8wHQYDVR0OBBYEFLI9ygnKKBr+qyR64zMmWVSouTgrMB8GA1UdIwQYMBaAFLI9ygnKKBr+qyR64zMmWVSouTgrMHQGA1UdHwRtMGswaaBnoGWGY2h0dHBzOi8vYXJjYW5lLWRldi1hcG5lMS1hdHMtcHJvdmlkZXItMzExN2I3ODYuYXR0ZXN0YXRpb24uYXAtbm9ydGhlYXN0LTEuc2Ftc3VuZ3NwYy5jbG91ZC9yb290LmNybDANBgkqhkiG9w0BAQsFAAOCAYEALYDGLypA4kLTY5jbwPTzYhrBmNBV5i3ZGVbs1APVKs3cVZZU9GAwRMPpalA5JJaa6JxvS5Dzqwkwtzk5ssuflGgWiGuS6fTt9+APRXstnrvmqxndL9VUju9/3nLIiUM/FAmDQcArlPzfh1mwXt2j7wpg//RUZJDvL+gxBb+BfB3eciZpVKXC3KXQNnHPqh0VwqoAcggc8pMEp7NleBjDUDc10zjZUQMUUq6G2nqIdXgmimmMVQ6awMpYdAgXOBuTv+ut93HkSW/g9KFmOhIPSLk8CLtv6MJA1IkBtBcshUbnvbdLUlnYryuY7xluQagaZrEKZ9aWhKoBEI3c+WN4wHmzfbt+C54i8CR208oWD1uKYIoaglzge3+sp3uboj7glNuLL8wTGqzTvDC4dSmX5mkXCBNuKTbaZx6lK0SdB1LMGFRmK6SB7MkwYgU5YDbFzBsMfBqtHRozyPwKA49xifJQReYghKxHiza7SZSIbOkOulofVFhow6eQJjrDj4Pg\",\n                \"MIID6TCCAlGgAwIBAgIBATANBgkqhkiG9w0BAQsFADAWMRQwEgYDVQQDEwtBVFMgUm9vdCBDQTAeFw0yNjA2MTMwNjA1NTVaFw0yNzA2MTMwNjA1NTVaMBYxFDASBgNVBAMTC0FUUyBSb290IENBMIIBojANBgkqhkiG9w0BAQEFAAOCAY8AMIIBigKCAYEArzoo8doIS8SO4Hbrv3bS/sz7hNbbmDoDXsGmp22ljiZcUBgkytp2zg+TAxchhOxA48ZYOL0r0CB97y4ETKB99GrT9oPJw/s5hZuxNEHpM3PNwWBF/MGYVD+OJmFavU2fEJFsu5WeW8+3PhOtbwLnb7YZ6Bb1rdl49Q8bXNadSNb+YUBtvKtGaoT5uZlxAjIP4eSe9AtMmeMfWVG4eNUXLCRxvTI2O4fXPfKnpMwONkDnqAVdvuFL4dLlqY3th67K0cIbt3LPjrTUV1PtXchwfMeYJ93beaMkfZOzS/o4S7PKuuWNOfpWg96v3oSGTq3SGe15YLVeckqvzX+7imzilXnvghtIg0tuRjiCkKpS5/wntIN4kirTc+Nda9wfIA7AkIDuaKzsZwRwE/DaaSPnel1sIYIRKF9txQP02kocH61PbBynOuyTE/x1oe+d8ygAc/pmZP92ZOtEuiIW37B9bNsa1vNLAB04M7/YoZANImMamu7QEoNm6wCMkeRAlxQzAgMBAAGjQjBAMA4GA1UdDwEB/wQEAwIBBjAPBgNVHRMBAf8EBTADAQH/MB0GA1UdDgQWBBSyPcoJyiga/qskeuMzJllUqLk4KzANBgkqhkiG9w0BAQsFAAOCAYEAS1ZKjqMlYEiA8Pb08WASaWUdENbbmynZ5ixJbJMgsP4LiAQhAivicGdnzv53lv9GN02ye+fxyyPfUgsHunvTVD5wGTj1UKD5Rnkwz61fTJuMRMj4/HR0ISvATeOXoOKD83H/dh3SE4ROyrD+lgY8bASi/hD59PtPgM1P3ZBYoxh2GyVlfr6Ch/O7eikZVwgBJ6SYbaZAvhRx/sI2El0jMlU4hoSfYYltiK2qtxvCsPrUwa9XnTjHCGNTfBB4UeF76fSNcW2xwSbCuQFM3UxB0MClhCNt7nOCHGJ31FIYMTiybJmZj6n5Ttjrk6c/uTdmXbpNBYWKZuVL2foSLuUT9NE67sj3GbEqWmXoS8WiZ5Oh1X/+NurnSDt7GXHVvy5xeac86Zz4NgXn2bC1eR1JatWzKADNfl4XzwyKTUVdJ1sqsaazwny5ZT3IDmwSt0dpcLfa1ouCD2bM0fOJ+0T9L/qTFD1xyiFxj633tshPBynyJsMqz7UbnqXBaQcefHcy\"\n              ]\n            },\n            {\n              \"kty\": \"RSA\",\n              \"alg\": \"RS256\",\n              \"use\": \"sig\",\n              \"kid\": \"mtwhUzucLGm_ZXrIwT50RkkzGUZ8JwQmg1NRfxTV6K4\",\n              \"n\": \"tmTfFVa6FOzlf0z_Co1PXoY3NswX4iCDUwdDjdBDMxwnBs2OWiTEcsXRQKvjDc6rYJ2-WaByz5SVED8c4glgQK-Z53_CIuv8zP2SKXJ5P7FWBVQw-6SSazJNC92p5lRia7eN4pAIFA89KU-XEHEq8prkbeMtI_fXVo4IJ2njr4M9T_aqY0hMxISEKXbIqxH5Z2l6kk5uau3w8F-2LKP8H_qt1eURmw7_yEx7lLjzqoQCz3FJz7AX7fti_oe1t3t2JLCOLHkEvdzOPhVljSO3Oqak-k4f4ub1uoL4gXEaB1sPoFAQGKyaJGMqHS7JyI8udtB7YwTibkJrIJvhMQawOmF6EMyl-naRYHnvm0mfZ8VuFKRMFNnZCKX4GfSZGytEB5UYqvcmsNR1cBaEOULOQlu1q6j6arOdvamGH7xnz9aJAxOCEfigA5HsBSa21i_2u5DvHVlg99leZaE1p5cRQFI63qDKD8kjvY6DG5MAVzLCn6o4CVkQsCZIJh1m5eb7\",\n              \"e\": \"AQAB\",\n              \"x5c\": [\n                \"MIIEpzCCAw+gAwIBAgIBAzANBgkqhkiG9w0BAQsFADAZMRcwFQYDVQQDEw5BVFMgU2lnbmluZyBDQTAeFw0yNjA2MTMwNjE1NTRaFw0yNzA2MTMwNjE1NTRaMFcxCzAJBgNVBAYTAktSMQ4wDAYDVQQIEwVTZW91bDEOMAwGA1UEBxMFU2VvdWwxEzARBgNVBAoTClNhbXN1bmdTUEMxEzARBgNVBAsTCkNsb3VkIFRlYW0wggGiMA0GCSqGSIb3DQEBAQUAA4IBjwAwggGKAoIBgQC2ZN8VVroU7OV/TP8KjU9ehjc2zBfiIINTB0ON0EMzHCcGzY5aJMRyxdFAq+MNzqtgnb5ZoHLPlJUQPxziCWBAr5nnf8Ii6/zM/ZIpcnk/sVYFVDD7pJJrMk0L3anmVGJrt43ikAgUDz0pT5cQcSrymuRt4y0j99dWjggnaeOvgz1P9qpjSEzEhIQpdsirEflnaXqSTm5q7fDwX7Yso/wf+q3V5RGbDv/ITHuUuPOqhALPcUnPsBft+2L+h7W3e3YksI4seQS93M4+FWWNI7c6pqT6Th/i5vW6gviBcRoHWw+gUBAYrJokYyodLsnIjy520HtjBOJuQmsgm+ExBrA6YXoQzKX6dpFgee+bSZ9nxW4UpEwU2dkIpfgZ9JkbK0QHlRiq9yaw1HVwFoQ5Qs5CW7WrqPpqs529qYYfvGfP1okDE4IR+KADkewFJrbWL/a7kO8dWWD32V5loTWnlxFAUjreoMoPySO9joMbkwBXMsKfqjgJWRCwJkgmHWbl5vsCAwEAAaOBuzCBuDAOBgNVHQ8BAf8EBAMCB4AwDAYDVR0TAQH/BAIwADAfBgNVHSMEGDAWgBS8C51zU1/mfXewaQ3mRmk7OIGQXDB3BgNVHR8EcDBuMGygaqBohmZodHRwczovL2FyY2FuZS1zdGctYXBuZTEtYXRzLXByb3ZpZGVyLTJlNTA1N2JlLmF0dGVzdGF0aW9uLmFwLW5vcnRoZWFzdC0xLnNhbXN1bmdzcGMuY2xvdWQvc2lnbmluZy5jcmwwDQYJKoZIhvcNAQELBQADggGBAFBhQfPT5JiLsq/2gJ1bw1njMTAcbOajuBuwDP1iteuELHfwDxCrAiQUyLgzE2uaSFxBBzbBr63eV4rHWkOnspwgVoo0/o+onz7Ea5XFZR5CjSQ/JVA9ujzNxrTWIG7zecOxzyEfEQDi8fsHBx0rh1oFgM9mh6Kt0joamsts40+o1yA7F3BGWpP3hqfU54UeTDrK+knIXzFhyxCCx2v+QCxBkrfrWvlqWn21FJqbAsXLHp7kB5CIV+W466BzU6iwkcMPMns924RosP8ShX3cHhv21fCVkPa0SQKW9ALpqEm6x1vFW/659qU3fC27rIy4xtFeyV3HH4h6wrL+xtH7MOpA9/Mas28+DP4Wxrc33cmfbVT9yDFXTq6riHq1AGd3dmjNQ1XOBXA1dkYKgRz92257kGv6IiNXiLNf3ORAplmIB83dNehsmA9RiwzozWdxEsv4ZwLVwNs6vujL9ayfPBa/To/7IPhxOvLjAU1kdJB4L2FhmNO+Fzukg4D1oSAWOA==\",\n                \"MIIEhTCCAu2gAwIBAgIBAjANBgkqhkiG9w0BAQsFADAWMRQwEgYDVQQDEwtBVFMgUm9vdCBDQTAeFw0yNjA2MTMwNjE1NTRaFw0yNzA2MTMwNjE1NTRaMBkxFzAVBgNVBAMTDkFUUyBTaWduaW5nIENBMIIBojANBgkqhkiG9w0BAQEFAAOCAY8AMIIBigKCAYEAtmTfFVa6FOzlf0z/Co1PXoY3NswX4iCDUwdDjdBDMxwnBs2OWiTEcsXRQKvjDc6rYJ2+WaByz5SVED8c4glgQK+Z53/CIuv8zP2SKXJ5P7FWBVQw+6SSazJNC92p5lRia7eN4pAIFA89KU+XEHEq8prkbeMtI/fXVo4IJ2njr4M9T/aqY0hMxISEKXbIqxH5Z2l6kk5uau3w8F+2LKP8H/qt1eURmw7/yEx7lLjzqoQCz3FJz7AX7fti/oe1t3t2JLCOLHkEvdzOPhVljSO3Oqak+k4f4ub1uoL4gXEaB1sPoFAQGKyaJGMqHS7JyI8udtB7YwTibkJrIJvhMQawOmF6EMyl+naRYHnvm0mfZ8VuFKRMFNnZCKX4GfSZGytEB5UYqvcmsNR1cBaEOULOQlu1q6j6arOdvamGH7xnz9aJAxOCEfigA5HsBSa21i/2u5DvHVlg99leZaE1p5cRQFI63qDKD8kjvY6DG5MAVzLCn6o4CVkQsCZIJh1m5eb7AgMBAAGjgdowgdcwDgYDVR0PAQH/BAQDAgEGMA8GA1UdEwEB/wQFMAMBAf8wHQYDVR0OBBYEFLwLnXNTX+Z9d7BpDeZGaTs4gZBcMB8GA1UdIwQYMBaAFLwLnXNTX+Z9d7BpDeZGaTs4gZBcMHQGA1UdHwRtMGswaaBnoGWGY2h0dHBzOi8vYXJjYW5lLXN0Zy1hcG5lMS1hdHMtcHJvdmlkZXItMmU1MDU3YmUuYXR0ZXN0YXRpb24uYXAtbm9ydGhlYXN0LTEuc2Ftc3VuZ3NwYy5jbG91ZC9yb290LmNybDANBgkqhkiG9w0BAQsFAAOCAYEAoEJpXVfpE+4CxQW9Usjp3/XvxuEJNRDrGLa835yETsDGRgRDqWXKdMY0aoXORNGGp5rR/A89PwiwKTGnJQZo6hH74f+GazdB7/PdjmHw1MupWm6MdEbwDJbXuBVGwNnb0ojAtdsYjZB9tGRYLReBly2vrIywZXNYYCR5v8oJcMC9cTEJtH+ljr5zwjRcsS0O0McijRBEQ7InDfvHnrgKsY2l3ZDBnbDdPIl13rY0oClmxO+XgaA1CYVezYsMjTYGCJZLOJj48n1Rh1Q03rlTLCPr/uaaS4lmrbAR8XrlPjFS8TJlwHRdsMjv9ipnBS+cANFuw2/AOXuPuJg4P9fNwRcAza6iYxVLOV19j6sbuBsDfYyoJAnu0ViutO5X8nnioqwvpBbyu00UqhLni2rkFyGl28Iz2ShsjygyjL8Xl4wF86RU5UqEljAzoHJxO11bjmEUF7ZaJFzzRBqysR82+cGGAva9Vu3QsP1FwsNwiX/0Z3bMZourTJEcE9Ghkv4H\",\n                \"MIID6TCCAlGgAwIBAgIBATANBgkqhkiG9w0BAQsFADAWMRQwEgYDVQQDEwtBVFMgUm9vdCBDQTAeFw0yNjA2MTMwNjE1NTRaFw0yNzA2MTMwNjE1NTRaMBYxFDASBgNVBAMTC0FUUyBSb290IENBMIIBojANBgkqhkiG9w0BAQEFAAOCAY8AMIIBigKCAYEAtmTfFVa6FOzlf0z/Co1PXoY3NswX4iCDUwdDjdBDMxwnBs2OWiTEcsXRQKvjDc6rYJ2+WaByz5SVED8c4glgQK+Z53/CIuv8zP2SKXJ5P7FWBVQw+6SSazJNC92p5lRia7eN4pAIFA89KU+XEHEq8prkbeMtI/fXVo4IJ2njr4M9T/aqY0hMxISEKXbIqxH5Z2l6kk5uau3w8F+2LKP8H/qt1eURmw7/yEx7lLjzqoQCz3FJz7AX7fti/oe1t3t2JLCOLHkEvdzOPhVljSO3Oqak+k4f4ub1uoL4gXEaB1sPoFAQGKyaJGMqHS7JyI8udtB7YwTibkJrIJvhMQawOmF6EMyl+naRYHnvm0mfZ8VuFKRMFNnZCKX4GfSZGytEB5UYqvcmsNR1cBaEOULOQlu1q6j6arOdvamGH7xnz9aJAxOCEfigA5HsBSa21i/2u5DvHVlg99leZaE1p5cRQFI63qDKD8kjvY6DG5MAVzLCn6o4CVkQsCZIJh1m5eb7AgMBAAGjQjBAMA4GA1UdDwEB/wQEAwIBBjAPBgNVHRMBAf8EBTADAQH/MB0GA1UdDgQWBBS8C51zU1/mfXewaQ3mRmk7OIGQXDANBgkqhkiG9w0BAQsFAAOCAYEAT5y9H02qO05sriw2uhIqsKFecWayrUGdNnyC0Z63d4HrUHsQtPGZGnRTf4M+6PIUYaErbdtWMZ0F/2qmmDB8bpMKOgB/k49/aMC7rDAwzaOI4cPSIpKBV2R7Xy2W2pMGy04k63lemc+0U8WzOzNgLmP3ov+S2T4366k2mFrwkfSXROt98JICyI+vNi4Jlhl6pD0V2h63+sRbaKRezH9SzeNXSMs4CUiIKyKFMALRAxYV8ofN2hwySTp/4HqRN9yZmpnMBFivOuApcby9XPKHaiFCO7wkaoPqt9moGJq0v/WbgEzJx/WXl7jEKBMuu1FQYD5KBK3bFqhnFYp8B/5ebg2uTunK17cZb0XzUhhCbRCacNRrAipjvf8lFNzHCv6i6YaUeMdmdWqR9qcBlQySf5L5/sqXmH6l1YT+XmBKH0YyADcfV11DDPzjSS2l8G4qwK2uo3/2f5voF6EvPQXBsRfLY9lYcx/cFVz/nIuDoNxpEexr2pFqH8zus4BJo9rw\"\n              ]\n            },\n            {\n              \"kty\": \"RSA\",\n              \"alg\": \"RS256\",\n              \"use\": \"sig\",\n              \"kid\": \"n-NeKFtC6R3HLYLpjMRIW9Voq5Hka7GOMvotWEiEYxo\",\n              \"n\": \"1JI47p5ag535-3EgVhnFrDrEBmabtBTqkj6N2JBpOGJI2E4EKSA9w7cl1SNMYsRcpcRVDxK7sbaEq-Ia-mP1J1ypNC82nqlrK6K_VqIlAVzecRnfjYL1pNJazRxfQ9LiIaFu9ABqtx9cfjXDbI9aBYb-5_WUmizitw9TLyxxpYh8PGBhd87gSgzfreG5vuzFIEAvFs_o-hhEEukCDpMmz3Xwysvoan8The6SX3BbMvPJnp27X3tNyrKQyd7ORnJAw_B5NYWByB3rTLx6ZnQSyiXnFN5Tf-h3XyAX7djHxBd3zTWuXPWhJ38b54xujjZSQsG2DaxvPMjYly1tsGYuH-Itx0_BNV334hSK-XPk_XDzo6eFcHeZ2KxNKrzgaIqRlV6cxMimYxLtq1Iba6710tder0ZPJd2n88J5A0bJZL1rITNj25pUMyXKtocqEEdzAFyx5FsG09WRvP5bcRc7B_4IPNy9Hx0TPDCW0T9OO7PVU2fnPRToKSEiQcgUNTKl\",\n              \"e\": \"AQAB\",\n              \"x5c\": [\n                \"MIIEpzCCAw+gAwIBAgIBAzANBgkqhkiG9w0BAQsFADAZMRcwFQYDVQQDEw5BVFMgU2lnbmluZyBDQTAeFw0yNjA2MjIwNzE5MzBaFw0yNzA2MjIwNzE5MzBaMFcxCzAJBgNVBAYTAktSMQ4wDAYDVQQIEwVTZW91bDEOMAwGA1UEBxMFU2VvdWwxEzARBgNVBAoTClNhbXN1bmdTUEMxEzARBgNVBAsTCkNsb3VkIFRlYW0wggGiMA0GCSqGSIb3DQEBAQUAA4IBjwAwggGKAoIBgQDUkjjunlqDnfn7cSBWGcWsOsQGZpu0FOqSPo3YkGk4YkjYTgQpID3DtyXVI0xixFylxFUPEruxtoSr4hr6Y/UnXKk0LzaeqWsror9WoiUBXN5xGd+NgvWk0lrNHF9D0uIhoW70AGq3H1x+NcNsj1oFhv7n9ZSaLOK3D1MvLHGliHw8YGF3zuBKDN+t4bm+7MUgQC8Wz+j6GEQS6QIOkybPdfDKy+hqfxOF7pJfcFsy88menbtfe03KspDJ3s5GckDD8Hk1hYHIHetMvHpmdBLKJecU3lN/6HdfIBft2MfEF3fNNa5c9aEnfxvnjG6ONlJCwbYNrG88yNiXLW2wZi4f4i3HT8E1XffiFIr5c+T9cPOjp4Vwd5nYrE0qvOBoipGVXpzEyKZjEu2rUhtrrvXS116vRk8l3afzwnkDRslkvWshM2PbmlQzJcq2hyoQR3MAXLHkWwbT1ZG8/ltxFzsH/gg83L0fHRM8MJbRP047s9VTZ+c9FOgpISJByBQ1MqUCAwEAAaOBuzCBuDAOBgNVHQ8BAf8EBAMCB4AwDAYDVR0TAQH/BAIwADAfBgNVHSMEGDAWgBTKqJJGgnrKNVXrG2849tYlNI50jDB3BgNVHR8EcDBuMGygaqBohmZodHRwczovL2FyY2FuZS1wcGQtYXBuZTEtYXRzLXByb3ZpZGVyLThiZjZmYjcwLmF0dGVzdGF0aW9uLmFwLW5vcnRoZWFzdC0xLnNhbXN1bmdzcGMuY2xvdWQvc2lnbmluZy5jcmwwDQYJKoZIhvcNAQELBQADggGBADDALNfxacEP8Vq4PvImGXrAAKKaOBEUq7tFTalHnv3m6Ew2KxqJraA5ooIQfzme1UOlMfGB6PLeUfUGewox6CiDODeDtZaDIxbVjfRbQWK00DCMv8rl/tibzllB1MWoDrxKScFF6BvlmUeT5+wpSrWxhXgAlWAP+S2e9Jm4JtjPi8LnEOnKEXpEAX7rqe3l9QEh8ZE3FLCtfBnfe0/6RV18I1fdTghuFExjtJ4oystU3gb7mnlpluCBRHTB+swsjDlMBBBl/Vi5T7FK8O3a+yOvz3Tj80ygoow4FeQd8hJVKLsMwQSU7UQni6KF8/gIXm47HZ4S9yLj4c2+YsHad2rC3RWRZx19tHAJEO3jKk/1nQjFLtr0ozEch5QbI6DW5YAYAA5bRhtJK8Rp8mavIXbmDd+E3Iqu78wge87zhBNXb8otYRzMTL/hGO0K+IhMqfuRJJc9WuMEWydoz3IQEd7b2cfmBzbHuGsI1dccvCB6fAGTvGJZbF5gphJJdCP80g==\",\n                \"MIIEhTCCAu2gAwIBAgIBAjANBgkqhkiG9w0BAQsFADAWMRQwEgYDVQQDEwtBVFMgUm9vdCBDQTAeFw0yNjA2MjIwNzE5MzBaFw0yNzA2MjIwNzE5MzBaMBkxFzAVBgNVBAMTDkFUUyBTaWduaW5nIENBMIIBojANBgkqhkiG9w0BAQEFAAOCAY8AMIIBigKCAYEA1JI47p5ag535+3EgVhnFrDrEBmabtBTqkj6N2JBpOGJI2E4EKSA9w7cl1SNMYsRcpcRVDxK7sbaEq+Ia+mP1J1ypNC82nqlrK6K/VqIlAVzecRnfjYL1pNJazRxfQ9LiIaFu9ABqtx9cfjXDbI9aBYb+5/WUmizitw9TLyxxpYh8PGBhd87gSgzfreG5vuzFIEAvFs/o+hhEEukCDpMmz3Xwysvoan8The6SX3BbMvPJnp27X3tNyrKQyd7ORnJAw/B5NYWByB3rTLx6ZnQSyiXnFN5Tf+h3XyAX7djHxBd3zTWuXPWhJ38b54xujjZSQsG2DaxvPMjYly1tsGYuH+Itx0/BNV334hSK+XPk/XDzo6eFcHeZ2KxNKrzgaIqRlV6cxMimYxLtq1Iba6710tder0ZPJd2n88J5A0bJZL1rITNj25pUMyXKtocqEEdzAFyx5FsG09WRvP5bcRc7B/4IPNy9Hx0TPDCW0T9OO7PVU2fnPRToKSEiQcgUNTKlAgMBAAGjgdowgdcwDgYDVR0PAQH/BAQDAgEGMA8GA1UdEwEB/wQFMAMBAf8wHQYDVR0OBBYEFMqokkaCeso1Vesbbzj21iU0jnSMMB8GA1UdIwQYMBaAFMqokkaCeso1Vesbbzj21iU0jnSMMHQGA1UdHwRtMGswaaBnoGWGY2h0dHBzOi8vYXJjYW5lLXBwZC1hcG5lMS1hdHMtcHJvdmlkZXItOGJmNmZiNzAuYXR0ZXN0YXRpb24uYXAtbm9ydGhlYXN0LTEuc2Ftc3VuZ3NwYy5jbG91ZC9yb290LmNybDANBgkqhkiG9w0BAQsFAAOCAYEA09mgwBkNH/M+do/Sx5Hvv6SGh9YSC1qVPb93LesaVgKdJe68TfimdoFKHlkhzQ8Gas5wUkmSI4WHzo73sYKrJuCc6I4wst7lJUyaya4s3qy5p9zOpbWXXNC2nYUk/5muR38p+g+1kZ9F7Gsi9rNzJYZNJ0EXQLz3bnNjHY6ruyzIpjAcdwRm8+8EPIVp+GRZi1z/tambvJhFxRmiXfKyl8ogrOx8GJS0zAFsAItD6UTKl+OHWjMJYjTAi6Jc9kd4ANdwvyd2qnaPpOhs74ULkvcEmJotswX0kBeJQ4m4yR2XcnAeN5jbagykC+wHpaPQfxR+O8q/WIEN1TlxyluCJT4wfbddEPMp0b6/LQ/s7X9IEF0oODGlaDyv1JwEjKGpts6s4vA8IPdefE8J7L8TBIjUi0i9PhqY6y7UsX7KS00MwfHlwLeDtClCKuyABrg1c+masrqpGKH2ulETU4PK/vxhAdWCs4Dqynvq40ar2IQVTzMdmWBevAUnwJbCY+kR\",\n                \"MIID6TCCAlGgAwIBAgIBATANBgkqhkiG9w0BAQsFADAWMRQwEgYDVQQDEwtBVFMgUm9vdCBDQTAeFw0yNjA2MjIwNzE5MzBaFw0yNzA2MjIwNzE5MzBaMBYxFDASBgNVBAMTC0FUUyBSb290IENBMIIBojANBgkqhkiG9w0BAQEFAAOCAY8AMIIBigKCAYEA1JI47p5ag535+3EgVhnFrDrEBmabtBTqkj6N2JBpOGJI2E4EKSA9w7cl1SNMYsRcpcRVDxK7sbaEq+Ia+mP1J1ypNC82nqlrK6K/VqIlAVzecRnfjYL1pNJazRxfQ9LiIaFu9ABqtx9cfjXDbI9aBYb+5/WUmizitw9TLyxxpYh8PGBhd87gSgzfreG5vuzFIEAvFs/o+hhEEukCDpMmz3Xwysvoan8The6SX3BbMvPJnp27X3tNyrKQyd7ORnJAw/B5NYWByB3rTLx6ZnQSyiXnFN5Tf+h3XyAX7djHxBd3zTWuXPWhJ38b54xujjZSQsG2DaxvPMjYly1tsGYuH+Itx0/BNV334hSK+XPk/XDzo6eFcHeZ2KxNKrzgaIqRlV6cxMimYxLtq1Iba6710tder0ZPJd2n88J5A0bJZL1rITNj25pUMyXKtocqEEdzAFyx5FsG09WRvP5bcRc7B/4IPNy9Hx0TPDCW0T9OO7PVU2fnPRToKSEiQcgUNTKlAgMBAAGjQjBAMA4GA1UdDwEB/wQEAwIBBjAPBgNVHRMBAf8EBTADAQH/MB0GA1UdDgQWBBTKqJJGgnrKNVXrG2849tYlNI50jDANBgkqhkiG9w0BAQsFAAOCAYEAWOLpHWpxMp71CL5tVILQQp20OL9qD3/yFw5nPV1EZl2wges/IUNCcHxKoJYr8XA3I0Tagf9qHBvRgeHj2C+eSA+fjVBbf8FGz0GQPvUD7s4VBfwARBLd0VZnPk8dsElv1TYUFJ+wI9QwOzsNwBgo7WUZc+GaomQ0XC1Bg1zjEFeVUxOvVaUWjRT03SDxomX7nYySc5GjfqwKP9YKKR6tMOg19QgsnHZfuCUxLwM18W9uI51RzKEu4v+BX9Mdb9toolmckAyzya5YtrAqXGYNeifL5eQjAjU9XhznLQM6CspQ8IaVjerc6ZhhRjsKWhP3M6rVFxlYJ4v7bn9Z8CCpe/tPINyFxj2MaqJXzjPJ4ok1h0Emh7tKL1G3CkSq4XiiFxdLH1BqRLOpSPIiPnnXvFAxI7+wC1NRXEjNyrEL6wrlGoLoGMvpAg/KfVXLmq5g9LwFpNmALIyl4hkgIjtkhlA5b16yufDgNtNWEwk6W549ikY1tqjHlijv1JyO5UbF\"\n              ]\n            }\n          ]\n        }\n    ")).m3825q().m22588B("keys").f48316a.iterator();
            AbstractC6405j.m14277e(it, "iterator(...)");
            while (it.hasNext()) {
                C13113q c13113qM3825q = ((JsonElement) it.next()).m3825q();
                JsonElement jsonElementM22587A = c13113qM3825q.m22587A("kid");
                String strMo3828t = jsonElementM22587A != null ? jsonElementM22587A.mo3828t() : null;
                JsonElement jsonElementM22587A2 = c13113qM3825q.m22587A("kty");
                String strMo3828t2 = jsonElementM22587A2 != null ? jsonElementM22587A2.mo3828t() : null;
                JsonElement jsonElementM22587A3 = c13113qM3825q.m22587A("n");
                String strMo3828t3 = jsonElementM22587A3 != null ? jsonElementM22587A3.mo3828t() : null;
                JsonElement jsonElementM22587A4 = c13113qM3825q.m22587A("e");
                String strMo3828t4 = jsonElementM22587A4 != null ? jsonElementM22587A4.mo3828t() : null;
                if (strMo3828t == null || strMo3828t.length() == 0 || !AbstractC6405j.m14274b(strMo3828t2, "RSA") || strMo3828t3 == null || strMo3828t3.length() == 0 || strMo3828t4 == null || strMo3828t4.length() == 0) {
                    AbstractC4012c.m11454f("KeysReader", "Invalid JWK format. Skipping key.", null);
                } else {
                    try {
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(new BigInteger(1, Base64.getUrlDecoder().decode(strMo3828t3)), new BigInteger(1, Base64.getUrlDecoder().decode(strMo3828t4))));
                        AbstractC6405j.m14276d(publicKeyGeneratePublic, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
                        linkedHashMap.put(strMo3828t, (RSAPublicKey) publicKeyGeneratePublic);
                        AbstractC4012c.m11453e("KeysReader", "Loaded key with kid: " + strMo3828t);
                    } catch (NoSuchAlgorithmException e2) {
                        AbstractC4012c.m11452d("KeysReader", "RSA algorithm not available.", e2);
                    } catch (InvalidKeySpecException e11) {
                        AbstractC4012c.m11452d("KeysReader", "Invalid key specification for RSA key with kid: " + strMo3828t, e11);
                    }
                }
            }
            AbstractC4012c.m11453e("KeysReader", "Finished loading JWKS keys. Total keys loaded: " + linkedHashMap.size());
        } catch (Exception e12) {
            AbstractC4012c.m11452d("KeysReader", "Failed to load JWKS keys", e12);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m22312e() {
        NetworkCapabilities networkCapabilities;
        Context context = f47467e;
        if (context == null) {
            AbstractC6405j.m14283k("applicationContext");
            throw null;
        }
        Object systemService = context.getSystemService("connectivity");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        C12827g c12827g = f47461K;
        if (c12827g != null) {
            try {
                connectivityManager.unregisterNetworkCallback(c12827g);
            } catch (Exception e2) {
                AbstractC6317a.m14177u("Failed to unregister previous NetworkCallback: ", e2.getMessage(), "SpacRuntime", null);
            }
        }
        f47461K = new C12827g();
        Context context2 = f47467e;
        if (context2 == null) {
            AbstractC6405j.m14283k("applicationContext");
            throw null;
        }
        Object systemService2 = context2.getSystemService("connectivity");
        AbstractC6405j.m14276d(systemService2, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager2 = (ConnectivityManager) systemService2;
        Network activeNetwork = connectivityManager2.getActiveNetwork();
        boolean zHasCapability = false;
        if (activeNetwork != null && (networkCapabilities = connectivityManager2.getNetworkCapabilities(activeNetwork)) != null) {
            zHasCapability = networkCapabilities.hasCapability(12);
        }
        f47460J = zHasCapability;
        C12827g c12827g2 = f47461K;
        AbstractC6405j.m14275c(c12827g2);
        connectivityManager.registerDefaultNetworkCallback(c12827g2);
    }

    /* JADX INFO: renamed from: f */
    public static void m22313f() {
        C7586e0 c7586e0 = f47479q;
        if (c7586e0 == null) {
            AbstractC6405j.m14283k("policyServiceRepository");
            throw null;
        }
        f47485w = new C8056e(c7586e0);
        C7608l1 tufUpdateRepository = f47480r;
        if (tufUpdateRepository == null) {
            AbstractC6405j.m14283k("tufUpdateRepository");
            throw null;
        }
        AbstractC6405j.m14278f(tufUpdateRepository, "tufUpdateRepository");
        C7783n c7783n = new C7783n();
        c7783n.f32546a = tufUpdateRepository;
        f47486x = c7783n;
        C7629w authRepository = f47477o;
        if (authRepository == null) {
            AbstractC6405j.m14283k("authRepository");
            throw null;
        }
        AbstractC6405j.m14278f(authRepository, "authRepository");
        C8055d c8055d = new C8055d();
        c8055d.f34114a = authRepository;
        f47483u = c8055d;
        C7582d c7582d = f47478p;
        if (c7582d != null) {
            f47484v = new C9480a(c7582d);
        } else {
            AbstractC6405j.m14283k("attestationRepository");
            throw null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m22314g() {
        C13035f0 c13035f0M383a;
        C13035f0 c13035f0M383a2;
        Context context = f47467e;
        if (context == null) {
            AbstractC6405j.m14283k("applicationContext");
            throw null;
        }
        C0120a0 c0120a0M22000a = AbstractC12490kf.m22000a(context);
        c0120a0M22000a.m343b("LttRefresh");
        c0120a0M22000a.m343b("FptRefresh");
        c0120a0M22000a.m343b("FetchPolicy");
        c0120a0M22000a.m343b("TufMetadataRefresh");
        c0120a0M22000a.m343b("SpacTransparencyReportCleanup");
        C12073m c12073m = AbstractC12074n.f45963e;
        TimeUnit timeUnit = TimeUnit.HOURS;
        long millis = timeUnit.toMillis(c12073m.f45952a);
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        C13041i0 c13041i0 = (C13041i0) new C13041i0(PrefetchAttestationWorker.class, millis).m22541e(PrefetchAttestationWorker.f19154h);
        EnumC13024a enumC13024a = c12073m.f45956e;
        long j11 = c12073m.f45955d;
        TimeUnit timeUnit3 = TimeUnit.MINUTES;
        C13043j0 c13043j0 = (C13043j0) ((C13041i0) c13041i0.m22540d(enumC13024a, j11)).m22539a();
        EnumC13046l enumC13046l = c12073m.f45957f;
        EnumC13046l enumC13046l2 = EnumC13046l.UPDATE;
        if (enumC13046l == enumC13046l2) {
            AbstractC1160i.m2828a(c0120a0M22000a, "PrefetchAttestation", c13043j0);
        } else {
            new C0155s(c0120a0M22000a, "PrefetchAttestation", enumC13046l == EnumC13046l.KEEP ? EnumC13048m.KEEP : EnumC13048m.REPLACE, Collections.singletonList(c13043j0), null).m383a();
        }
        C12073m c12073m2 = AbstractC12074n.f45964f;
        long millis2 = timeUnit.toMillis(c12073m2.f45952a);
        long millis3 = timeUnit.toMillis(c12073m2.f45953b);
        long jMo12353e = 0;
        if (millis3 < 0) {
            millis3 = 0;
        }
        long j12 = millis2 / ((long) 2);
        if (millis3 > j12) {
            millis3 = j12;
        }
        if (millis3 != 0) {
            jMo12353e = AbstractC4894d.f23327a.mo12353e(millis3 + 1);
        }
        C13043j0 c13043j1 = (C13043j0) ((C13041i0) ((C13041i0) new C13041i0(TiledLogConsistencyWorker.class, millis2).m22541e(TiledLogConsistencyWorker.f19155h)).m22542f(jMo12353e, timeUnit2)).m22539a();
        C12077q c12077q = f47468f;
        if (c12077q == null) {
            AbstractC6405j.m14283k("userManager");
            throw null;
        }
        if (c12077q.f45976b.m10398g("tiled_log_consistency_migration_applied")) {
            EnumC13046l enumC13046l3 = c12073m2.f45957f;
            if (enumC13046l3 == enumC13046l2) {
                c13035f0M383a = AbstractC1160i.m2828a(c0120a0M22000a, "TiledLogConsistencyCheck", c13043j1);
            } else {
                c13035f0M383a = new C0155s(c0120a0M22000a, "TiledLogConsistencyCheck", enumC13046l3 == EnumC13046l.KEEP ? EnumC13048m.KEEP : EnumC13048m.REPLACE, Collections.singletonList(c13043j1), null).m383a();
            }
            AbstractC6405j.m14275c(c13035f0M383a);
            return;
        }
        EnumC13046l enumC13046l4 = EnumC13046l.REPLACE;
        if (enumC13046l4 == enumC13046l2) {
            c13035f0M383a2 = AbstractC1160i.m2828a(c0120a0M22000a, "TiledLogConsistencyCheck", c13043j1);
        } else {
            c13035f0M383a2 = new C0155s(c0120a0M22000a, "TiledLogConsistencyCheck", enumC13046l4 == EnumC13046l.KEEP ? EnumC13048m.KEEP : EnumC13048m.REPLACE, Collections.singletonList(c13043j1), null).m383a();
        }
        AbstractC6405j.m14277e(c13035f0M383a2, "enqueueUniquePeriodicWork(...)");
        C12975k c12975k = (C12975k) c13035f0M383a2.f48176a;
        c12975k.f47979b.addListener(new RunnableC10523f1(13, c12975k), new ExecutorC7483d(2));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m22315h() {
        NetworkCapabilities networkCapabilities;
        Context context = f47467e;
        if (context == null) {
            AbstractC6405j.m14283k("applicationContext");
            throw null;
        }
        Object systemService = context.getSystemService("connectivity");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return networkCapabilities.hasCapability(12);
    }

    /* JADX INFO: renamed from: i */
    public static void m22316i() throws Throwable {
        int i11 = 1;
        Continuation continuation = null;
        C6054f c6054f = new C6054f(i11, continuation, 6);
        if (AbstractC6405j.m14274b(Looper.myLooper(), Looper.getMainLooper())) {
            new Thread(new RunnableC10523f1(14, c6054f)).start();
        } else {
            C6237f c6237f = AbstractC0899k0.f3948a;
            AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C12831k(c6054f, continuation, i11));
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m22317j() throws Throwable {
        if (f47479q == null) {
            return;
        }
        Continuation continuation = null;
        try {
            C6237f c6237f = AbstractC0899k0.f3948a;
            AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C6840g(2, continuation, 1));
        } catch (Exception e2) {
            AbstractC2834b.m8480A("Failed to restore local policy: ", e2.getMessage(), "SpacRuntime", null);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m22318k() {
        C9847l0 c9847l0 = AbstractC12584q1.f46888a;
        if (c9847l0 != null) {
            if (c9847l0 == null) {
                throw new IllegalStateException("TiledLogClient not initialized — load transparency config from TUF first");
            }
            f47459I = c9847l0;
        }
    }

    /* JADX INFO: renamed from: l */
    public static CertificateContents m22319l(C1187d c1187d) {
        c1187d.f5054f.getClass();
        CertificateContents certificateContents = new CertificateContents();
        if (!certificateContents.m10225d()) {
            return certificateContents;
        }
        AbstractC4012c.m11454f("SpacRuntime", "Ignoring dummy SAK configuration: disabled in release builds", null);
        CertificateContents.INSTANCE.getClass();
        return new CertificateContents();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: m */
    public static final Object m22320m(C1187d c1187d, AbstractC9529c abstractC9529c) {
        C12826f c12826f;
        C12832l c12832l = f47463a;
        if (abstractC9529c instanceof C12826f) {
            c12826f = (C12826f) abstractC9529c;
            int i11 = c12826f.f47429H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12826f.f47429H = i11 - Integer.MIN_VALUE;
            } else {
                c12826f = new C12826f(abstractC9529c);
            }
        } else {
            c12826f = new C12826f(abstractC9529c);
        }
        Object obj = c12826f.f47432s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12826f.f47429H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            Context context = f47467e;
            if (context == null) {
                AbstractC6405j.m14283k("applicationContext");
                throw null;
            }
            C12077q c12077q = new C12077q(context, AbstractC3407d.m10387e(context, C3417n.f19118l));
            f47468f = c12077q;
            String str = c1187d.f5050b;
            c12826f.f47430e = c12832l;
            c12826f.f47431f = c1187d;
            c12826f.f47429H = 1;
            if (c12077q.m21510b(str, c12826f) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1187d = c12826f.f47431f;
            c12832l = c12826f.f47430e;
            AbstractC11267qe.m20542b(obj);
        }
        c12832l.getClass();
        f47475m = m22319l(c1187d);
        List policyEndpoints = c1187d.f5051c;
        C12077q c12077q2 = f47468f;
        if (c12077q2 == null) {
            AbstractC6405j.m14283k("userManager");
            throw null;
        }
        String selectedPolicyEndpoint = c12077q2.f45976b.m10396e("last_successful_policy_endpoint", null);
        if (selectedPolicyEndpoint == null || selectedPolicyEndpoint.length() == 0 || !policyEndpoints.contains(selectedPolicyEndpoint)) {
            AbstractC4891a abstractC4891a = AbstractC4894d.f23327a;
            selectedPolicyEndpoint = (String) AbstractC7332o.m15746h0(policyEndpoints);
        }
        C12077q c12077q3 = f47468f;
        if (c12077q3 == null) {
            AbstractC6405j.m14283k("userManager");
            throw null;
        }
        f47458H = new Trace(c12077q3);
        C12067g c12067g = C12067g.f45921a;
        Trace trace = f47458H;
        if (trace == null) {
            AbstractC6405j.m14283k("trace");
            throw null;
        }
        AbstractC6405j.m14278f(policyEndpoints, "policyEndpoints");
        AbstractC6405j.m14278f(selectedPolicyEndpoint, "selectedPolicyEndpoint");
        C12067g.f45945y = trace;
        List listM11759a = AbstractC4289a.m11759a("policy", policyEndpoints);
        C12067g.f45924d = listM11759a;
        String strM21485d = C12067g.m21485d(selectedPolicyEndpoint, listM11759a);
        C12067g.f45925e = strM21485d;
        C12067g.f45926f = C12067g.m21493o(strM21485d);
        AbstractC4012c.m11453e("ServiceManager", "initialize create channel policyTarget: " + C12067g.f45925e);
        AbstractC12737ya.f47171a = selectedPolicyEndpoint;
        AbstractC4012c.m11453e("TufTrustedRootReader", "Client endpoint set to: ".concat(selectedPolicyEndpoint));
        C1188e timeoutConfig = c1187d.f5053e;
        AbstractC6405j.m14278f(timeoutConfig, "timeoutConfig");
        C12067g.f45922b = timeoutConfig;
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01c0 A[Catch: Exception -> 0x024a, TRY_LEAVE, TryCatch #1 {Exception -> 0x024a, blocks: (B:102:0x01bc, B:104:0x01c0, B:130:0x024d, B:131:0x0252), top: B:143:0x01bc }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:110:0x01dd A[Catch: Exception -> 0x0049, TRY_LEAVE, TryCatch #2 {Exception -> 0x0049, blocks: (B:16:0x0044, B:120:0x0214, B:23:0x005c, B:26:0x006b, B:108:0x01d3, B:110:0x01dd, B:126:0x0244, B:127:0x0249), top: B:144:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:116:0x01fd A[Catch: Exception -> 0x023b, TRY_LEAVE, TryCatch #0 {Exception -> 0x023b, blocks: (B:114:0x01f3, B:116:0x01fd, B:124:0x023e, B:125:0x0243), top: B:142:0x01f3 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0210  */
    /* JADX WARN: Code duplicated, block: B:124:0x023e A[Catch: Exception -> 0x023b, TRY_ENTER, TryCatch #0 {Exception -> 0x023b, blocks: (B:114:0x01f3, B:116:0x01fd, B:124:0x023e, B:125:0x0243), top: B:142:0x01f3 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0244 A[Catch: Exception -> 0x0049, TRY_ENTER, TryCatch #2 {Exception -> 0x0049, blocks: (B:16:0x0044, B:120:0x0214, B:23:0x005c, B:26:0x006b, B:108:0x01d3, B:110:0x01dd, B:126:0x0244, B:127:0x0249), top: B:144:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:130:0x024d A[Catch: Exception -> 0x024a, TRY_ENTER, TryCatch #1 {Exception -> 0x024a, blocks: (B:102:0x01bc, B:104:0x01c0, B:130:0x024d, B:131:0x0252), top: B:143:0x01bc }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0268  */
    /* JADX WARN: Code duplicated, block: B:138:0x0277 A[LOOP:0: B:136:0x0271->B:138:0x0277, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:140:0x0282  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c4 A[LOOP:1: B:46:0x00be->B:48:0x00c4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:90:0x016e  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ac  */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ba, code lost:
    
        if (r15.contains("REVOCATION") != false) goto L143;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [int] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m22321n(String str, Set set, AbstractC9529c abstractC9529c) throws Exception {
        C12830j c12830j;
        Set set2;
        String strM15727O;
        ?? r11;
        ?? r5;
        String str2;
        C0009b c0009b;
        ?? r12;
        int iIntValue;
        C3397t0 c3397t0;
        Object objM10193c;
        int i11;
        ?? r13;
        int iIntValue2;
        C3298b c3298b;
        String str3;
        int i12;
        int i13;
        ?? r14;
        ?? r15;
        Exception exc;
        Iterator it;
        ?? r16;
        ArrayList arrayList;
        Iterator it2;
        Set setM15711A0;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ?? r17;
        int iIntValue3;
        ?? r18;
        String str4 = str;
        if (abstractC9529c instanceof C12830j) {
            c12830j = (C12830j) abstractC9529c;
            int i14 = c12830j.f47444X;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c12830j.f47444X = i14 - Integer.MIN_VALUE;
            } else {
                c12830j = new C12830j(abstractC9529c);
            }
        } else {
            c12830j = new C12830j(abstractC9529c);
        }
        Object objM37f = c12830j.f47443Q;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        ?? r19 = c12830j.f47444X;
        ?? r20 = 2;
        try {
            try {
                if (r19 == 0) {
                    AbstractC11267qe.m20542b(objM37f);
                    if (set == null) {
                        EnumEntries enumEntriesM19077a = EnumC9856q.m19077a();
                        arrayList = new ArrayList(AbstractC7333p.m15774d(enumEntriesM19077a, 10));
                        it2 = enumEntriesM19077a.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(((EnumC9856q) it2.next()).name());
                        }
                        setM15711A0 = AbstractC7332o.m15711A0(arrayList);
                    } else {
                        setM15711A0 = !set.isEmpty() ? set : null;
                        if (setM15711A0 == null) {
                            EnumEntries enumEntriesM19077a2 = EnumC9856q.m19077a();
                            arrayList = new ArrayList(AbstractC7333p.m15774d(enumEntriesM19077a2, 10));
                            it2 = enumEntriesM19077a2.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(((EnumC9856q) it2.next()).name());
                            }
                            setM15711A0 = AbstractC7332o.m15711A0(arrayList);
                        }
                    }
                    set2 = setM15711A0;
                    r19 = (set2.contains("STORE_INTEGRITY_LOSS") || set2.contains("CONSISTENCY_PROOF_DISPROVED")) ? 1 : 0;
                    strM15727O = AbstractC7332o.m15727O(AbstractC7332o.m15753o0(set2), ",", null, null, null, 62);
                    ArrayList arrayList4 = new ArrayList();
                    if (r19 != 0 || set2.contains("ATTESTATION")) {
                        if (r19 == 0 && str4 != null) {
                            try {
                                if (str4.length() != 0) {
                                    C8642l c8642l = f47487y;
                                    if (c8642l == null) {
                                        AbstractC6405j.m14283k("attestationLocalDataSource");
                                        throw null;
                                    }
                                    c12830j.f47445e = str4;
                                    c12830j.f47446f = set2;
                                    c12830j.f47447s = strM15727O;
                                    c12830j.f47440H = arrayList4;
                                    c12830j.f47441L = r19;
                                    c12830j.f47444X = 1;
                                    Object objM17786F = c8642l.m17786F(str4, c12830j);
                                    if (objM17786F == enumC9174a) {
                                        return enumC9174a;
                                    }
                                    arrayList3 = arrayList4;
                                    objM37f = objM17786F;
                                    r17 = r19;
                                    iIntValue3 = ((Number) objM37f).intValue();
                                    r19 = r17;
                                    r20 = arrayList3;
                                    if (str4 == null) {
                                        str4 = "all";
                                    }
                                    AbstractC4012c.m11454f("SpacRuntime", "Purged " + iIntValue3 + " cached attestation(s) after a disproved deferred checkpoint binding (digest=" + str4 + ", sourceTypes=" + strM15727O + ")", null);
                                    r5 = r19;
                                    r11 = r20;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                r20 = arrayList4;
                                AbstractC6317a.m14177u("Failed to purge cached attestations after disproved binding: ", e.getMessage(), "SpacRuntime", null);
                                r20.add(e);
                                r5 = r19;
                                r11 = r20;
                            }
                        }
                        C8642l c8642l2 = f47487y;
                        if (c8642l2 == null) {
                            AbstractC6405j.m14283k("attestationLocalDataSource");
                            throw null;
                        }
                        c12830j.f47445e = str4;
                        c12830j.f47446f = set2;
                        c12830j.f47447s = strM15727O;
                        c12830j.f47440H = arrayList4;
                        c12830j.f47441L = r19;
                        c12830j.f47444X = 2;
                        Object objM17788H = c8642l2.m17788H(c12830j);
                        if (objM17788H == enumC9174a) {
                            return enumC9174a;
                        }
                        arrayList2 = arrayList4;
                        objM37f = objM17788H;
                        r18 = r19;
                        iIntValue3 = ((Number) objM37f).intValue();
                        r19 = r18;
                        r20 = arrayList2;
                        if (str4 == null) {
                            str4 = "all";
                        }
                        AbstractC4012c.m11454f("SpacRuntime", "Purged " + iIntValue3 + " cached attestation(s) after a disproved deferred checkpoint binding (digest=" + str4 + ", sourceTypes=" + strM15727O + ")", null);
                        r5 = r19;
                        r11 = r20;
                    } else {
                        r11 = arrayList4;
                        r5 = r19;
                    }
                    str2 = strM15727O;
                    if (r5 == 0) {
                        r15 = r11;
                    }
                    c0009b = f47488z;
                    if (c0009b == null) {
                        AbstractC6405j.m14283k("policyLocalDataSource");
                        throw null;
                    }
                    c12830j.f47445e = str2;
                    c12830j.f47446f = r11;
                    c12830j.f47447s = null;
                    c12830j.f47440H = null;
                    c12830j.f47444X = 3;
                    objM37f = c0009b.m37f(c12830j);
                    if (objM37f == enumC9174a) {
                        return enumC9174a;
                    }
                    r12 = r11;
                    iIntValue = ((Number) objM37f).intValue();
                    c3397t0 = f47455E;
                    if (c3397t0 != null) {
                        AbstractC6405j.m14283k("tokenValidationPolicyLocalDataSource");
                        throw null;
                    }
                    c12830j.f47445e = str2;
                    c12830j.f47446f = r12;
                    c12830j.f47441L = iIntValue;
                    c12830j.f47444X = 4;
                    objM10193c = c3397t0.m10193c(c12830j);
                    if (objM10193c == enumC9174a) {
                        return enumC9174a;
                    }
                    ?? r22 = r12;
                    i11 = iIntValue;
                    objM37f = objM10193c;
                    r13 = r22;
                    iIntValue2 = ((Number) objM37f).intValue();
                    c3298b = f47473k;
                    if (c3298b == null) {
                        AbstractC6405j.m14283k("tufLocalDataSource");
                        throw null;
                    }
                    c12830j.f47445e = str2;
                    c12830j.f47446f = r13;
                    c12830j.f47441L = i11;
                    c12830j.f47442M = iIntValue2;
                    c12830j.f47444X = 5;
                    if (c3298b.m10068v(c12830j) == enumC9174a) {
                        return enumC9174a;
                    }
                    str3 = str2;
                    i12 = iIntValue2;
                    i13 = i11;
                    r14 = r13;
                } else if (r19 == 1) {
                    int i15 = c12830j.f47441L;
                    ArrayList arrayList5 = c12830j.f47440H;
                    strM15727O = c12830j.f47447s;
                    set2 = (Set) c12830j.f47446f;
                    str4 = c12830j.f47445e;
                    AbstractC11267qe.m20542b(objM37f);
                    r17 = i15;
                    arrayList3 = arrayList5;
                    iIntValue3 = ((Number) objM37f).intValue();
                    r19 = r17;
                    r20 = arrayList3;
                    if (str4 == null) {
                        str4 = "all";
                    }
                    AbstractC4012c.m11454f("SpacRuntime", "Purged " + iIntValue3 + " cached attestation(s) after a disproved deferred checkpoint binding (digest=" + str4 + ", sourceTypes=" + strM15727O + ")", null);
                    r5 = r19;
                    r11 = r20;
                    str2 = strM15727O;
                    if (r5 == 0) {
                        r15 = r11;
                    }
                    c0009b = f47488z;
                    if (c0009b == null) {
                        AbstractC6405j.m14283k("policyLocalDataSource");
                        throw null;
                    }
                    c12830j.f47445e = str2;
                    c12830j.f47446f = r11;
                    c12830j.f47447s = null;
                    c12830j.f47440H = null;
                    c12830j.f47444X = 3;
                    objM37f = c0009b.m37f(c12830j);
                    if (objM37f == enumC9174a) {
                        return enumC9174a;
                    }
                    r12 = r11;
                    iIntValue = ((Number) objM37f).intValue();
                    c3397t0 = f47455E;
                    if (c3397t0 != null) {
                        AbstractC6405j.m14283k("tokenValidationPolicyLocalDataSource");
                        throw null;
                    }
                    c12830j.f47445e = str2;
                    c12830j.f47446f = r12;
                    c12830j.f47441L = iIntValue;
                    c12830j.f47444X = 4;
                    objM10193c = c3397t0.m10193c(c12830j);
                    if (objM10193c == enumC9174a) {
                        return enumC9174a;
                    }
                    ?? r23 = r12;
                    i11 = iIntValue;
                    objM37f = objM10193c;
                    r13 = r23;
                    iIntValue2 = ((Number) objM37f).intValue();
                    c3298b = f47473k;
                    if (c3298b == null) {
                        AbstractC6405j.m14283k("tufLocalDataSource");
                        throw null;
                    }
                    c12830j.f47445e = str2;
                    c12830j.f47446f = r13;
                    c12830j.f47441L = i11;
                    c12830j.f47442M = iIntValue2;
                    c12830j.f47444X = 5;
                    if (c3298b.m10068v(c12830j) == enumC9174a) {
                        return enumC9174a;
                    }
                    str3 = str2;
                    i12 = iIntValue2;
                    i13 = i11;
                    r14 = r13;
                } else if (r19 == 2) {
                    int i16 = c12830j.f47441L;
                    ArrayList arrayList6 = c12830j.f47440H;
                    strM15727O = c12830j.f47447s;
                    set2 = (Set) c12830j.f47446f;
                    str4 = c12830j.f47445e;
                    AbstractC11267qe.m20542b(objM37f);
                    r18 = i16;
                    arrayList2 = arrayList6;
                    iIntValue3 = ((Number) objM37f).intValue();
                    r19 = r18;
                    r20 = arrayList2;
                    if (str4 == null) {
                        str4 = "all";
                    }
                    AbstractC4012c.m11454f("SpacRuntime", "Purged " + iIntValue3 + " cached attestation(s) after a disproved deferred checkpoint binding (digest=" + str4 + ", sourceTypes=" + strM15727O + ")", null);
                    r5 = r19;
                    r11 = r20;
                    str2 = strM15727O;
                    if (r5 == 0 && !set2.contains("POLICY")) {
                        r15 = r11;
                    }
                    try {
                        c0009b = f47488z;
                        if (c0009b == null) {
                            AbstractC6405j.m14283k("policyLocalDataSource");
                            throw null;
                        }
                        c12830j.f47445e = str2;
                        c12830j.f47446f = r11;
                        c12830j.f47447s = null;
                        c12830j.f47440H = null;
                        c12830j.f47444X = 3;
                        objM37f = c0009b.m37f(c12830j);
                        if (objM37f == enumC9174a) {
                            return enumC9174a;
                        }
                        r12 = r11;
                        iIntValue = ((Number) objM37f).intValue();
                        c3397t0 = f47455E;
                        if (c3397t0 != null) {
                            AbstractC6405j.m14283k("tokenValidationPolicyLocalDataSource");
                            throw null;
                        }
                        c12830j.f47445e = str2;
                        c12830j.f47446f = r12;
                        c12830j.f47441L = iIntValue;
                        c12830j.f47444X = 4;
                        objM10193c = c3397t0.m10193c(c12830j);
                        if (objM10193c == enumC9174a) {
                            return enumC9174a;
                        }
                        ?? r24 = r12;
                        i11 = iIntValue;
                        objM37f = objM10193c;
                        r13 = r24;
                        iIntValue2 = ((Number) objM37f).intValue();
                        c3298b = f47473k;
                        if (c3298b == null) {
                            AbstractC6405j.m14283k("tufLocalDataSource");
                            throw null;
                        }
                        c12830j.f47445e = str2;
                        c12830j.f47446f = r13;
                        c12830j.f47441L = i11;
                        c12830j.f47442M = iIntValue2;
                        c12830j.f47444X = 5;
                        if (c3298b.m10068v(c12830j) == enumC9174a) {
                            return enumC9174a;
                        }
                        str3 = str2;
                        i12 = iIntValue2;
                        i13 = i11;
                        r14 = r13;
                    } catch (Exception e11) {
                        e = e11;
                        r19 = r11;
                        AbstractC6317a.m14177u("Failed to purge cached policy state after disproved binding: ", e.getMessage(), "SpacRuntime", null);
                        r19.add(e);
                        r16 = r19;
                        r15 = r16;
                        exc = (Exception) AbstractC7332o.m15722J(r15);
                        if (exc == null) {
                            return Unit.f28134a;
                        }
                        it = AbstractC7332o.m15714C(r15, 1).iterator();
                        while (it.hasNext()) {
                            AbstractC11229oe.m20518a(exc, (Exception) it.next());
                        }
                        throw exc;
                    }
                } else if (r19 == 3) {
                    List list = (List) c12830j.f47446f;
                    str2 = c12830j.f47445e;
                    AbstractC11267qe.m20542b(objM37f);
                    r12 = list;
                    iIntValue = ((Number) objM37f).intValue();
                    c3397t0 = f47455E;
                    if (c3397t0 != null) {
                        AbstractC6405j.m14283k("tokenValidationPolicyLocalDataSource");
                        throw null;
                    }
                    c12830j.f47445e = str2;
                    c12830j.f47446f = r12;
                    c12830j.f47441L = iIntValue;
                    c12830j.f47444X = 4;
                    objM10193c = c3397t0.m10193c(c12830j);
                    if (objM10193c == enumC9174a) {
                        return enumC9174a;
                    }
                    ?? r25 = r12;
                    i11 = iIntValue;
                    objM37f = objM10193c;
                    r13 = r25;
                    iIntValue2 = ((Number) objM37f).intValue();
                    c3298b = f47473k;
                    if (c3298b == null) {
                        AbstractC6405j.m14283k("tufLocalDataSource");
                        throw null;
                    }
                    c12830j.f47445e = str2;
                    c12830j.f47446f = r13;
                    c12830j.f47441L = i11;
                    c12830j.f47442M = iIntValue2;
                    c12830j.f47444X = 5;
                    if (c3298b.m10068v(c12830j) == enumC9174a) {
                        return enumC9174a;
                    }
                    str3 = str2;
                    i12 = iIntValue2;
                    i13 = i11;
                    r14 = r13;
                } else if (r19 == 4) {
                    int i17 = c12830j.f47441L;
                    List list2 = (List) c12830j.f47446f;
                    String str5 = c12830j.f47445e;
                    AbstractC11267qe.m20542b(objM37f);
                    r13 = list2;
                    i11 = i17;
                    str2 = str5;
                    try {
                        iIntValue2 = ((Number) objM37f).intValue();
                        c3298b = f47473k;
                        if (c3298b == null) {
                            AbstractC6405j.m14283k("tufLocalDataSource");
                            throw null;
                        }
                        c12830j.f47445e = str2;
                        c12830j.f47446f = r13;
                        c12830j.f47441L = i11;
                        c12830j.f47442M = iIntValue2;
                        c12830j.f47444X = 5;
                        if (c3298b.m10068v(c12830j) == enumC9174a) {
                            return enumC9174a;
                        }
                        str3 = str2;
                        i12 = iIntValue2;
                        i13 = i11;
                        r14 = r13;
                    } catch (Exception e12) {
                        e = e12;
                        r19 = r13;
                        AbstractC6317a.m14177u("Failed to purge cached policy state after disproved binding: ", e.getMessage(), "SpacRuntime", null);
                        r19.add(e);
                        r16 = r19;
                    }
                } else {
                    if (r19 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i12 = c12830j.f47442M;
                    i13 = c12830j.f47441L;
                    List list3 = (List) c12830j.f47446f;
                    str3 = c12830j.f47445e;
                    AbstractC11267qe.m20542b(objM37f);
                    r14 = list3;
                }
            } catch (Exception e13) {
                e = e13;
                AbstractC6317a.m14177u("Failed to purge cached policy state after disproved binding: ", e.getMessage(), "SpacRuntime", null);
                r19.add(e);
                r16 = r19;
                r15 = r16;
                exc = (Exception) AbstractC7332o.m15722J(r15);
                if (exc == null) {
                    return Unit.f28134a;
                }
                it = AbstractC7332o.m15714C(r15, 1).iterator();
                while (it.hasNext()) {
                    AbstractC11229oe.m20518a(exc, (Exception) it.next());
                }
                throw exc;
            }
        } catch (Exception e14) {
            e = e14;
        }
        AbstractC4012c.m11454f("SpacRuntime", "Purged " + i13 + " policy and " + i12 + " token-validation policy row(s) plus the persisted TUF configuration after a disproved deferred checkpoint binding (sourceTypes=" + str3 + ")", null);
        r16 = r14;
        r15 = r16;
        exc = (Exception) AbstractC7332o.m15722J(r15);
        if (exc == null) {
            return Unit.f28134a;
        }
        it = AbstractC7332o.m15714C(r15, 1).iterator();
        while (it.hasNext()) {
            AbstractC11229oe.m20518a(exc, (Exception) it.next());
        }
        throw exc;
    }

    /* JADX INFO: renamed from: o */
    public static void m22322o(Context context) {
        AbstractC6405j.m14278f(context, "context");
        AtomicBoolean atomicBoolean = f47465c;
        if (atomicBoolean.get()) {
            AbstractC4012c.m11453e("SpacRuntime", "ensureInitialized called but SpacRuntime is already initialized. Skipping.");
            return;
        }
        synchronized (f47464b) {
            if (atomicBoolean.get()) {
                AbstractC4012c.m11453e("SpacRuntime", "ensureInitialized called but SpacRuntime is already initialized. Skipping.");
                return;
            }
            AbstractC4012c.m11453e("SpacRuntime", "SpacRuntime is not initialized. Attempting self-initialization.");
            C6237f c6237f = AbstractC0899k0.f3948a;
            C1187d c1187d = (C1187d) AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C0637e1(context, null, 10));
            if (c1187d != null) {
                try {
                    m22324q(context, c1187d, true);
                    m22317j();
                    AbstractC4012c.m11453e("SpacRuntime", "Self-initialization succeeded.");
                } catch (Exception e2) {
                    AbstractC4012c.m11452d("SpacRuntime", "Self-initialization failed: " + e2.getMessage(), null);
                }
            } else {
                AbstractC4012c.m11452d("SpacRuntime", "Self-initialization failed: No persisted SpacConfig found.", null);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m22323p(Context context, C1187d c1187d) throws Throwable {
        AbstractC4012c.m11453e("SpacRuntime", "init called but SpacRuntime is already initialized; refreshing mutable config and reusing runtime state.");
        f47467e = context.getApplicationContext();
        C6237f c6237f = AbstractC0899k0.f3948a;
        ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
        Continuation continuation = null;
        AbstractC0878d0.m2349G(executorC6236e, new C12825e(c1187d, continuation, 2));
        f47475m = m22319l(c1187d);
        CertificateContents certificateContents = C7889b.f32807a;
        CertificateContents certificateContents2 = f47475m;
        if (certificateContents2 == null) {
            AbstractC6405j.m14283k("certificateContents");
            throw null;
        }
        C7889b.m16626e(certificateContents2);
        List list = c1187d.f5051c;
        if (!list.isEmpty()) {
            AbstractC4891a abstractC4891a = AbstractC4894d.f23327a;
            String endpoint = (String) AbstractC7332o.m15746h0(list);
            AbstractC6405j.m14278f(endpoint, "endpoint");
            AbstractC12737ya.f47171a = endpoint;
            AbstractC4012c.m11453e("TufTrustedRootReader", "Client endpoint set to: ".concat(endpoint));
            C12067g c12067g = C12067g.f45921a;
            synchronized (c12067g) {
                List listM11759a = AbstractC4289a.m11759a("policy", list);
                C12067g.f45924d = listM11759a;
                c12067g.m21506x(C12067g.m21485d(endpoint, listM11759a));
            }
        }
        AbstractC0878d0.m2349G(executorC6236e, new C12825e(c1187d, continuation, 3));
        C12067g c12067g2 = C12067g.f45921a;
        C1188e timeoutConfig = c1187d.f5053e;
        AbstractC6405j.m14278f(timeoutConfig, "timeoutConfig");
        C12067g.f45922b = timeoutConfig;
    }

    /* JADX INFO: renamed from: q */
    public static void m22324q(Context context, C1187d c1187d, boolean z9) {
        AtomicBoolean atomicBoolean;
        AbstractC6405j.m14278f(context, "context");
        synchronized (f47464b) {
            while (true) {
                atomicBoolean = f47466d;
                if (!atomicBoolean.get()) {
                    break;
                }
                try {
                    f47464b.wait();
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    throw new C8243b(800101, "Invalid initialization: ".concat("Initialization interrupted"), e2);
                }
                throw th;
            }
            AtomicBoolean atomicBoolean2 = f47465c;
            if (atomicBoolean2.get()) {
                m22323p(context, c1187d);
                return;
            }
            int i11 = 1;
            atomicBoolean.set(true);
            int i12 = 0;
            Continuation continuation = null;
            try {
                try {
                    AbstractC4012c.m11453e("SpacRuntime", "init " + c1187d.f5049a + " using SPAC SDK Version 0.0.60");
                    f47467e = context.getApplicationContext();
                    C6237f c6237f = AbstractC0899k0.f3948a;
                    ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
                    AbstractC0878d0.m2349G(executorC6236e, new C12825e(c1187d, continuation, i12));
                    m22309b();
                    m22310c();
                    m22308a();
                    m22325r(c1187d, z9);
                    m22316i();
                    m22313f();
                    m22311d();
                    m22312e();
                    m22314g();
                    AbstractC0878d0.m2349G(executorC6236e, new C12825e(c1187d, continuation, i11));
                    atomicBoolean2.set(true);
                    AbstractC4012c.m11453e("SpacRuntime", "init succeeded");
                    atomicBoolean.set(false);
                    f47464b.notifyAll();
                } catch (C3404a e11) {
                    AbstractC4012c.m11452d("SpacRuntime", "init failed: database storage failure " + e11.getMessage(), null);
                    String message = e11.getMessage();
                    if (message == null) {
                        message = "Database storage failure";
                    }
                    throw new C8243b(800102, "Invalid initialization: ".concat(message), e11);
                } catch (Exception e12) {
                    AbstractC4012c.m11452d("SpacRuntime", "init failed " + e12.getMessage(), null);
                    String message2 = e12.getMessage();
                    if (message2 == null) {
                        message2 = "Init failed";
                    }
                    throw new C8243b(800101, "Invalid initialization: ".concat(message2), e12);
                }
            } catch (Throwable th2) {
                f47466d.set(false);
                f47464b.notifyAll();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m22325r(C1187d c1187d, boolean z9) throws Throwable {
        C8642l c8642l = f47487y;
        Continuation continuation = null;
        if (c8642l == null) {
            AbstractC6405j.m14283k("attestationLocalDataSource");
            throw null;
        }
        C12069i c12069i = AbstractC12075o.f45965a;
        f47482t = new C4679l(c8642l, new C8604a());
        C6819o0 c6819o0 = f47471i;
        if (c6819o0 == null) {
            AbstractC6405j.m14283k("tufPolicyDataSource");
            throw null;
        }
        C4208e c4208e = f47472j;
        if (c4208e == null) {
            AbstractC6405j.m14283k("tufRemoteDataSource");
            throw null;
        }
        C3298b c3298b = f47473k;
        if (c3298b == null) {
            AbstractC6405j.m14283k("tufLocalDataSource");
            throw null;
        }
        C12077q c12077q = f47468f;
        if (c12077q == null) {
            AbstractC6405j.m14283k("userManager");
            throw null;
        }
        Context context = f47467e;
        if (context == null) {
            AbstractC6405j.m14283k("applicationContext");
            throw null;
        }
        AppDatabase appDatabase = f47457G;
        if (appDatabase == null) {
            AbstractC6405j.m14283k("appDatabase");
            throw null;
        }
        f47480r = new C7608l1(c6819o0, c4208e, c3298b, c12077q, context, new C9848m(appDatabase.mo10078i()));
        C6237f c6237f = AbstractC0899k0.f3948a;
        ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
        C1189f c1189f = (C1189f) AbstractC0878d0.m2349G(executorC6236e, new C12828h(z9, c1187d, null));
        C13107k c13107k = new C13107k();
        C8642l c8642l2 = f47456F;
        if (c8642l2 == null) {
            AbstractC6405j.m14283k("spacTransparencyReportLocalDataSource");
            throw null;
        }
        Context context2 = f47467e;
        if (context2 == null) {
            AbstractC6405j.m14283k("applicationContext");
            throw null;
        }
        int i11 = 1;
        int i12 = 3;
        f47481s = new C7612n0(c13107k, c8642l2, c1189f, context2, new C6054f(i11, continuation, i12), new C6054f(i11, continuation, 4), new C6054f(i11, continuation, 5));
        C6814m c6814m = f47470h;
        if (c6814m == null) {
            AbstractC6405j.m14283k("policyDataSource");
            throw null;
        }
        C0009b c0009b = f47488z;
        if (c0009b == null) {
            AbstractC6405j.m14283k("policyLocalDataSource");
            throw null;
        }
        C9809a c9809a = f47451A;
        if (c9809a == null) {
            AbstractC6405j.m14283k("keyLocalDataSource");
            throw null;
        }
        C3397t0 c3397t0 = f47455E;
        if (c3397t0 == null) {
            AbstractC6405j.m14283k("tokenValidationPolicyLocalDataSource");
            throw null;
        }
        AppDatabase appDatabase2 = f47457G;
        if (appDatabase2 == null) {
            AbstractC6405j.m14283k("appDatabase");
            throw null;
        }
        C7608l1 c7608l1 = f47480r;
        if (c7608l1 == null) {
            AbstractC6405j.m14283k("tufUpdateRepository");
            throw null;
        }
        C12077q c12077q2 = f47468f;
        if (c12077q2 == null) {
            AbstractC6405j.m14283k("userManager");
            throw null;
        }
        f47479q = new C7586e0(c6814m, c0009b, c9809a, c3397t0, appDatabase2, c7608l1, c12077q2);
        C6800f c6800f = f47474l;
        if (c6800f == null) {
            AbstractC6405j.m14283k("authDataSource");
            throw null;
        }
        C6815m0 c6815m0 = f47476n;
        if (c6815m0 == null) {
            AbstractC6405j.m14283k("tgsDataSource");
            throw null;
        }
        C4206c c4206c = f47452B;
        if (c4206c == null) {
            AbstractC6405j.m14283k("lttLocalDataSource");
            throw null;
        }
        C4208e c4208e2 = f47453C;
        if (c4208e2 == null) {
            AbstractC6405j.m14283k("ottLocalDataSource");
            throw null;
        }
        C0080h c0080h = f47454D;
        if (c0080h == null) {
            AbstractC6405j.m14283k("fptLocalDataSource");
            throw null;
        }
        C3397t0 c3397t1 = f47455E;
        if (c3397t1 == null) {
            AbstractC6405j.m14283k("tokenValidationPolicyLocalDataSource");
            throw null;
        }
        C12077q c12077q3 = f47468f;
        if (c12077q3 == null) {
            AbstractC6405j.m14283k("userManager");
            throw null;
        }
        AppDatabase appDatabase3 = f47457G;
        if (appDatabase3 == null) {
            AbstractC6405j.m14283k("appDatabase");
            throw null;
        }
        f47477o = new C7629w(c6800f, c6815m0, c4206c, c4208e2, c0080h, c3397t1, c12077q3, appDatabase3);
        C4679l c4679l = f47482t;
        if (c4679l == null) {
            AbstractC6405j.m14283k("attestationKeyPolicyHandler");
            throw null;
        }
        C8642l c8642l3 = f47487y;
        if (c8642l3 == null) {
            AbstractC6405j.m14283k("attestationLocalDataSource");
            throw null;
        }
        C7612n0 c7612n0 = f47481s;
        if (c7612n0 == null) {
            AbstractC6405j.m14283k("spacTransparencyReportRepository");
            throw null;
        }
        f47469g = new C0726b0(c4679l, c8642l3, c7612n0);
        if (!z9) {
            AbstractC0878d0.m2349G(executorC6236e, new C0637e1(c1189f, continuation, 11));
        }
        C7612n0 c7612n1 = f47481s;
        if (c7612n1 == null) {
            AbstractC6405j.m14283k("spacTransparencyReportRepository");
            throw null;
        }
        if (c7612n1.m16142g()) {
            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(executorC6236e), null, null, new C3550k(2, continuation, i12), 3);
        }
        if (f47469g == null) {
            AbstractC6405j.m14283k("secureInvocationClient");
            throw null;
        }
        C7539a c7539a = new C7539a(10);
        C8642l c8642l4 = f47487y;
        if (c8642l4 != null) {
            f47478p = new C7582d(c7539a, c8642l4);
        } else {
            AbstractC6405j.m14283k("attestationLocalDataSource");
            throw null;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m22326s(String fingerprint) throws Throwable {
        AbstractC6405j.m14278f(fingerprint, "fingerprint");
        if (!f47465c.get()) {
            throw new IllegalStateException("SpacRuntime must be initialized before persisting the policy/auth config fingerprint");
        }
        C12077q c12077q = f47468f;
        Continuation continuation = null;
        if (c12077q == null) {
            AbstractC6405j.m14283k("userManager");
            throw null;
        }
        C3417n c3417n = c12077q.f45976b;
        c3417n.m10403l();
        C3409f c3409f = new C3409f();
        c3409f.m10390c("policy_auth_config_fingerprint", fingerprint);
        c3417n.m10397f(c3409f);
        c3417n.m10400i("edit(commit=true)");
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C0154r0(c3417n, continuation, 5));
    }

    /* JADX INFO: renamed from: w */
    public static String m22327w() throws NoSuchAlgorithmException {
        List listM21512d;
        if (!f47465c.get()) {
            throw new IllegalStateException("SpacRuntime must be initialized before reading the policy/auth config fingerprint");
        }
        C12077q c12077q = f47468f;
        if (c12077q == null) {
            AbstractC6405j.m14283k("userManager");
            throw null;
        }
        String strM21509a = c12077q.m21509a();
        C12077q c12077q2 = f47468f;
        if (c12077q2 == null) {
            AbstractC6405j.m14283k("userManager");
            throw null;
        }
        String strM10396e = c12077q2.f45976b.m10396e("policy_endpoint", null);
        if (strM10396e == null || (listM21512d = c12077q2.m21512d(strM10396e)) == null) {
            listM21512d = C7339v.f30921a;
        }
        CertificateContents certificateContents = f47475m;
        if (certificateContents == null) {
            AbstractC6405j.m14283k("certificateContents");
            throw null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
        C11557e c11557e = new C11557e(AbstractC11564l.m20813f(AbstractC7329l.m15687d(new InterfaceC11562j[]{AbstractC11564l.m20813f(AbstractC7329l.m15687d(new InterfaceC11562j[]{AbstractC7329l.m15687d(new String[]{strM21509a, certificateContents.m10225d() ? "dummy" : "hardware"}), AbstractC7332o.m15765x(AbstractC7332o.m15753o0(listM21512d))})), !certificateContents.m10225d() ? C11556d.f44658a : AbstractC7329l.m15687d(new String[]{certificateContents.getRootCertificateBase64(), certificateContents.getIntermediateCertificateBase64(), certificateContents.getIntermediatePrivateKeyBase64()})})));
        while (c11557e.hasNext()) {
            String str = (String) c11557e.next();
            AbstractC6405j.m14275c(messageDigest);
            byte[] bytes = str.getBytes(AbstractC12151a.f46090a);
            AbstractC6405j.m14277e(bytes, "getBytes(...)");
            try {
                messageDigest.update(ByteBuffer.allocate(4).putInt(bytes.length).array());
                messageDigest.update(bytes);
                AbstractC7329l.m15701r(bytes);
            } catch (Throwable th2) {
                AbstractC7329l.m15701r(bytes);
                throw th2;
            }
        }
        byte[] bArrDigest = messageDigest.digest();
        AbstractC6405j.m14277e(bArrDigest, "digest(...)");
        return AbstractC7329l.m15670D(bArrDigest, "", new C12033a(10), 30);
    }

    /* JADX INFO: renamed from: x */
    public static C8055d m22328x() {
        C8055d c8055d = f47483u;
        if (c8055d != null) {
            return c8055d;
        }
        AbstractC6405j.m14283k("authApi");
        throw null;
    }

    /* JADX INFO: renamed from: y */
    public static C8056e m22329y() {
        C8056e c8056e = f47485w;
        if (c8056e != null) {
            return c8056e;
        }
        AbstractC6405j.m14283k("policyServiceApi");
        throw null;
    }

    /* JADX INFO: renamed from: z */
    public static C12077q m22330z() {
        C12077q c12077q = f47468f;
        if (c12077q != null) {
            return c12077q;
        }
        AbstractC6405j.m14283k("userManager");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t */
    public final Object m22331t(AbstractC9529c abstractC9529c) {
        C12823c c12823c;
        if (abstractC9529c instanceof C12823c) {
            c12823c = (C12823c) abstractC9529c;
            int i11 = c12823c.f47422s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12823c.f47422s = i11 - Integer.MIN_VALUE;
            } else {
                c12823c = new C12823c(this, abstractC9529c);
            }
        } else {
            c12823c = new C12823c(this, abstractC9529c);
        }
        Object objM11601G = c12823c.f47420e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12823c.f47422s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM11601G);
            C4206c c4206c = f47452B;
            if (c4206c == null) {
                AbstractC6405j.m14283k("lttLocalDataSource");
                throw null;
            }
            c12823c.f47422s = 1;
            objM11601G = c4206c.m11601G(c12823c);
            if (objM11601G == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM11601G);
        }
        LTTModel lTTModel = (LTTModel) objM11601G;
        if (lTTModel != null) {
            return lTTModel.getTtlInSeconds();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: u */
    public final Object m22332u(AbstractC9529c abstractC9529c) {
        C12824d c12824d;
        long millis;
        if (abstractC9529c instanceof C12824d) {
            c12824d = (C12824d) abstractC9529c;
            int i11 = c12824d.f47425s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12824d.f47425s = i11 - Integer.MIN_VALUE;
            } else {
                c12824d = new C12824d(this, abstractC9529c);
            }
        } else {
            c12824d = new C12824d(this, abstractC9529c);
        }
        Object objM41k = c12824d.f47423e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12824d.f47425s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM41k);
            C0009b c0009b = f47488z;
            if (c0009b == null) {
                AbstractC6405j.m14283k("policyLocalDataSource");
                throw null;
            }
            c12824d.f47425s = 1;
            objM41k = c0009b.m41k(c12824d);
            if (objM41k == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM41k);
        }
        Long l11 = (Long) objM41k;
        if (l11 == null || l11.longValue() <= 0) {
            long j11 = AbstractC12074n.f45961c.f45952a;
            AbstractC4012c.m11451c("SpacRuntime", "Using SDK default refresh interval: " + j11 + "h");
            millis = TimeUnit.HOURS.toMillis(j11);
        } else {
            AbstractC4012c.m11451c("SpacRuntime", "Using server-provided polling interval: " + l11 + "s");
            millis = TimeUnit.SECONDS.toMillis(l11.longValue());
        }
        return new Long(millis);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public final Object m22333v(AbstractC9529c abstractC9529c) {
        C12829i c12829i;
        long j11;
        if (abstractC9529c instanceof C12829i) {
            c12829i = (C12829i) abstractC9529c;
            int i11 = c12829i.f47436H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12829i.f47436H = i11 - Integer.MIN_VALUE;
            } else {
                c12829i = new C12829i(this, abstractC9529c);
            }
        } else {
            c12829i = new C12829i(this, abstractC9529c);
        }
        Object objM22332u = c12829i.f47438f;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12829i.f47436H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM22332u);
            if (!f47465c.get()) {
                throw new IllegalStateException("SpacRuntime must be initialized before checking local policy freshness");
            }
            C12077q c12077q = f47468f;
            if (c12077q == null) {
                AbstractC6405j.m14283k("userManager");
                throw null;
            }
            Long lM21513e = c12077q.m21513e();
            if (lM21513e == null) {
                return Boolean.FALSE;
            }
            long jLongValue = lM21513e.longValue();
            c12829i.f47437e = jLongValue;
            c12829i.f47436H = 1;
            objM22332u = m22332u(c12829i);
            if (objM22332u == obj) {
                return obj;
            }
            j11 = jLongValue;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c12829i.f47437e;
            AbstractC11267qe.m20542b(objM22332u);
        }
        return Boolean.valueOf(System.currentTimeMillis() - j11 < ((Number) objM22332u).longValue());
    }
}
