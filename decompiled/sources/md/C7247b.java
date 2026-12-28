package md;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Typeface;
import android.util.Log;
import b10.InterfaceC0978a;
import com.google.protobuf.InterfaceC2000u6;
import com.samsung.android.security.keystore.AttestationUtils;
import h00.C5265x;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p040c0.AbstractC1301s;
import p040c0.InterfaceC1310w0;
import p115e8.C4204a;
import p227iz.C5909j;
import p233j4.C6042b;
import p233j4.InterfaceC6045c;
import p253jz.AbstractC6247b;
import p271kx.C6455o;
import p306m8.C7238b;
import p316n5.InterfaceC7484e;
import p334o2.C7780k;
import p390q9.C8553d;
import p390q9.InterfaceC8551b;
import p430rr.AbstractC9023h1;
import p430rr.InterfaceC9041j5;
import p511vw.InterfaceC10841r;
import p525wd.C11442b;
import p546xa.C12004u;
import p566xx.AbstractC12151a;
import p578y9.C12671ug;
import p578y9.InterfaceC12455ig;
import p611zd.C13128f;
import q00.AbstractC8471a;
import sc.C9450q;
import sc.InterfaceC9435b;
import za.InterfaceC13073d;

/* JADX INFO: renamed from: md.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7247b implements InterfaceC0978a, InterfaceC1310w0, InterfaceC9435b, InterfaceC6045c, InterfaceC2000u6, InterfaceC7484e, InterfaceC10841r, InterfaceC8551b, InterfaceC9041j5, InterfaceC12455ig, InterfaceC13073d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30709a;

    public /* synthetic */ C7247b(int i11) {
        this.f30709a = i11;
    }

    /* JADX INFO: renamed from: A */
    public static C5909j m15585A(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            bArr[i11] = (byte) (AbstractC6247b.m14076a(str.charAt(i12 + 1)) + (AbstractC6247b.m14076a(str.charAt(i12)) << 4));
        }
        return new C5909j(bArr);
    }

    /* JADX INFO: renamed from: B */
    public static C5909j m15586B(String str) {
        AbstractC6405j.m14278f(str, "<this>");
        byte[] bytes = str.getBytes(AbstractC12151a.f46090a);
        AbstractC6405j.m14277e(bytes, "getBytes(...)");
        C5909j c5909j = new C5909j(bytes);
        c5909j.f26516c = str;
        return c5909j;
    }

    /* JADX INFO: renamed from: C */
    public static C4204a m15587C(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new C4204a(httpURLConnection);
    }

    /* JADX INFO: renamed from: D */
    public static C6455o m15588D(Context context, String str, String[] strArr) {
        String[] strArrM15590F = m15590F(context);
        int length = strArrM15590F.length;
        int i11 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i11 >= length) {
                return null;
            }
            String str2 = strArrM15590F[i11];
            int i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                if (i12 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i12 = i13;
                }
            }
            if (zipFile != null) {
                int i14 = 0;
                while (true) {
                    int i15 = i14 + 1;
                    if (i14 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb2 = new StringBuilder("lib");
                            char c11 = File.separatorChar;
                            sb2.append(c11);
                            sb2.append(str3);
                            sb2.append(c11);
                            sb2.append(str);
                            String string = sb2.toString();
                            C7238b.m15539B("Looking for %s in APK %s...", string, str2);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                C6455o c6455o = new C6455o(7, false);
                                c6455o.f28242b = zipFile;
                                c6455o.f28243c = entry;
                                return c6455o;
                            }
                        }
                        i14 = i15;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: E */
    public static String[] m15589E(Context context, String str) {
        StringBuilder sb2 = new StringBuilder("lib");
        char c11 = File.separatorChar;
        sb2.append(c11);
        sb2.append("([^\\");
        sb2.append(c11);
        sb2.append("]*)");
        sb2.append(c11);
        sb2.append(str);
        Pattern patternCompile = Pattern.compile(sb2.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : m15590F(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    /* JADX INFO: renamed from: F */
    public static String[] m15590F(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    /* JADX INFO: renamed from: x */
    public static byte[] m15591x(byte[] bArr, String name, int i11) throws NoSuchAlgorithmException {
        AbstractC6405j.m14278f(name, "name");
        MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
        if (i11 != 1) {
            if (i11 == 2) {
                byte[] bArrDigest = messageDigest.digest(bArr);
                AbstractC6405j.m14277e(bArrDigest, "digest(...)");
                return AbstractC7329l.m15697n(0, 4, bArrDigest);
            }
            if (i11 != 4) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "unknown type "));
            }
        }
        Charset charset = StandardCharsets.UTF_8;
        messageDigest.update(AbstractC8471a.m17564y(charset, "UTF_8", name, charset, "getBytes(...)"));
        messageDigest.update((byte) 10);
        messageDigest.update((byte) i11);
        messageDigest.update(bArr);
        byte[] bArrDigest2 = messageDigest.digest();
        AbstractC6405j.m14277e(bArrDigest2, "digest(...)");
        return AbstractC7329l.m15697n(0, 4, bArrDigest2);
    }

    /* JADX INFO: renamed from: y */
    public static void m15592y(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public static Typeface m15593z(String str, C7780k c7780k, int i11) {
        if (i11 == 0 && AbstractC6405j.m14274b(c7780k, C7780k.f32541c) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), c7780k.f32544a, i11 == 1);
    }

    @Override // za.InterfaceC13073d
    /* JADX INFO: renamed from: c */
    public void mo15594c(C12004u listener) {
        AbstractC6405j.m14278f(listener, "listener");
    }

    @Override // p430rr.InterfaceC9041j5
    public Object create() {
        return Executors.newCachedThreadPool(AbstractC9023h1.m18317d("grpc-okhttp-%d"));
    }

    @Override // za.InterfaceC13073d
    /* JADX INFO: renamed from: d */
    public void mo15595d(C12004u listener) {
        AbstractC6405j.m14278f(listener, "listener");
    }

    @Override // za.InterfaceC13073d
    public void dispose() {
    }

    @Override // p430rr.InterfaceC9041j5
    /* JADX INFO: renamed from: e */
    public void mo15596e(Object obj) {
        ((ExecutorService) ((Executor) obj)).shutdown();
    }

    @Override // p316n5.InterfaceC7484e
    /* JADX INFO: renamed from: h */
    public void mo14225h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p390q9.InterfaceC8551b
    /* JADX INFO: renamed from: i */
    public int mo12098i(Context context, String str, boolean z9) {
        return C8553d.m17643d(context, str, z9);
    }

    @Override // p316n5.InterfaceC7484e
    /* JADX INFO: renamed from: k */
    public void mo14227k(int i11, Object obj) {
        String str;
        switch (i11) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i11 == 6 || i11 == 7 || i11 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: l */
    public int mo2522l(int i11, byte[] bArr) {
        int length = bArr.length - i11;
        bArr[i11] = -128;
        while (true) {
            i11++;
            if (i11 >= bArr.length) {
                return length;
            }
            bArr[i11] = 0;
        }
    }

    @Override // p578y9.InterfaceC12455ig
    /* JADX INFO: renamed from: m */
    public Object mo11426m(Object obj) {
        C12671ug c12671ug = (C12671ug) obj;
        return new C11442b(c12671ug, c12671ug.f47093f);
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: n */
    public int mo2523n(byte[] bArr) throws C5265x {
        int length = bArr.length;
        int i11 = -1;
        int i12 = -1;
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            int i13 = bArr[length] & 255;
            i11 ^= ((((i13 ^ 128) - 1) >> 31) & i12) & (length ^ i11);
            i12 &= (i13 - 1) >> 31;
        }
        if (i11 >= 0) {
            return bArr.length - i11;
        }
        throw new C5265x("pad block corrupted");
    }

    @Override // p040c0.InterfaceC1312x0
    /* JADX INFO: renamed from: o */
    public AbstractC1301s mo318o(long j11, AbstractC1301s abstractC1301s, AbstractC1301s abstractC1301s2, AbstractC1301s abstractC1301s3) {
        return j11 < ((long) 0) * 1000000 ? abstractC1301s : abstractC1301s2;
    }

    @Override // p040c0.InterfaceC1310w0
    /* JADX INFO: renamed from: p */
    public int mo319p() {
        return 0;
    }

    @Override // p233j4.InterfaceC6045c
    /* JADX INFO: renamed from: q */
    public Object mo13856q(C6042b c6042b) throws C6042b {
        throw c6042b;
    }

    @Override // p390q9.InterfaceC8551b
    /* JADX INFO: renamed from: r */
    public int mo12099r(Context context, String str) {
        return C8553d.m17641a(context, str);
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: s */
    public void mo2524s(SecureRandom secureRandom) {
    }

    @Override // p040c0.InterfaceC1310w0
    /* JADX INFO: renamed from: u */
    public int mo324u() {
        return 0;
    }

    @Override // p040c0.InterfaceC1312x0
    /* JADX INFO: renamed from: v */
    public AbstractC1301s mo325v(long j11, AbstractC1301s abstractC1301s, AbstractC1301s abstractC1301s2, AbstractC1301s abstractC1301s3) {
        return abstractC1301s3;
    }

    @Override // sc.InterfaceC9435b
    /* JADX INFO: renamed from: w */
    public Object mo11427w(C9450q c9450q) {
        switch (this.f30709a) {
            case 8:
                return new C7254i();
            default:
                return new C13128f((C7253h) c9450q.mo18602a(C7253h.class));
        }
    }
}
