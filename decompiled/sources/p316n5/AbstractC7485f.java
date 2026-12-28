package p316n5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.util.Log;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import p004a3.AbstractC0073a;
import p263kd.C6359a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: n5.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7485f {

    /* JADX INFO: renamed from: a */
    public static final C6359a f31312a = new C6359a(12);

    /* JADX INFO: renamed from: b */
    public static final byte[] f31313b = {112, 114, 111, 0};

    /* JADX INFO: renamed from: c */
    public static final byte[] f31314c = {112, 114, 109, 0};

    /* JADX INFO: renamed from: d */
    public static final byte[] f31315d = {48, 49, 53, 0};

    /* JADX INFO: renamed from: e */
    public static final byte[] f31316e = {48, 49, 48, 0};

    /* JADX INFO: renamed from: f */
    public static final byte[] f31317f = {48, 48, 57, 0};

    /* JADX INFO: renamed from: g */
    public static final byte[] f31318g = {48, 48, 53, 0};

    /* JADX INFO: renamed from: h */
    public static final byte[] f31319h = {48, 48, 49, 0};

    /* JADX INFO: renamed from: i */
    public static final byte[] f31320i = {48, 48, 49, 0};

    /* JADX INFO: renamed from: j */
    public static final byte[] f31321j = {48, 48, 50, 0};

    /* JADX INFO: renamed from: a */
    public static byte[] m16009a(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th2) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            deflater.end();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m16010b(C7481b[] c7481bArr, byte[] bArr) throws IOException {
        int i11 = 0;
        int length = 0;
        for (C7481b c7481b : c7481bArr) {
            length += ((((c7481b.f31308g * 2) + 7) & (-8)) / 8) + (c7481b.f31306e * 2) + m16012d(c7481b.f31302a, bArr, c7481b.f31303b).getBytes(StandardCharsets.UTF_8).length + 16 + c7481b.f31307f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, f31317f)) {
            int length2 = c7481bArr.length;
            while (i11 < length2) {
                C7481b c7481b2 = c7481bArr[i11];
                m16025q(byteArrayOutputStream, c7481b2, m16012d(c7481b2.f31302a, bArr, c7481b2.f31303b));
                m16024p(byteArrayOutputStream, c7481b2);
                i11++;
            }
        } else {
            for (C7481b c7481b3 : c7481bArr) {
                m16025q(byteArrayOutputStream, c7481b3, m16012d(c7481b3.f31302a, bArr, c7481b3.f31303b));
            }
            int length3 = c7481bArr.length;
            while (i11 < length3) {
                m16024p(byteArrayOutputStream, c7481bArr[i11]);
                i11++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m16011c(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z9 = true;
        for (File file2 : fileArrListFiles) {
            z9 = m16011c(file2) && z9;
        }
        return z9;
    }

    /* JADX INFO: renamed from: d */
    public static String m16012d(String str, byte[] bArr, String str2) {
        byte[] bArr2 = f31319h;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f31318g;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return AbstractC0073a.m167s(AbstractC0073a.m170v(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: e */
    public static void m16013e(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m16014f(InputStream inputStream, int i11) throws IOException {
        byte[] bArr = new byte[i11];
        int i12 = 0;
        while (i12 < i11) {
            int i13 = inputStream.read(bArr, i12, i11 - i12);
            if (i13 < 0) {
                throw new IllegalStateException(AbstractC8471a.m17545f(i11, "Not enough bytes to read: "));
            }
            i12 += i13;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: g */
    public static int[] m16015g(ByteArrayInputStream byteArrayInputStream, int i11) {
        int[] iArr = new int[i11];
        int iM16021m = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            iM16021m += (int) m16021m(byteArrayInputStream, 2);
            iArr[i12] = iM16021m;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m16016h(FileInputStream fileInputStream, int i11, int i12) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i12];
            byte[] bArr2 = new byte[SpenSettingSelectionInfo.FIND_TYPE_TABLE];
            int i13 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i13 < i11) {
                int i14 = fileInputStream.read(bArr2);
                if (i14 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i11 + " bytes");
                }
                inflater.setInput(bArr2, 0, i14);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i12 - iInflate);
                    i13 += i14;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            if (i13 == i11) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i11 + " actual=" + i13);
        } catch (Throwable th2) {
            inflater.end();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public static C7481b[] m16017i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, C7481b[] c7481bArr) throws IOException {
        byte[] bArr3 = f31320i;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, f31321j)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iM16021m = (int) m16021m(fileInputStream, 2);
            byte[] bArrM16016h = m16016h(fileInputStream, (int) m16021m(fileInputStream, 4), (int) m16021m(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM16016h);
            try {
                C7481b[] c7481bArrM16019k = m16019k(byteArrayInputStream, bArr2, iM16021m, c7481bArr);
                byteArrayInputStream.close();
                return c7481bArrM16019k;
            } catch (Throwable th2) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        if (Arrays.equals(f31315d, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iM16021m2 = (int) m16021m(fileInputStream, 1);
        byte[] bArrM16016h2 = m16016h(fileInputStream, (int) m16021m(fileInputStream, 4), (int) m16021m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrM16016h2);
        try {
            C7481b[] c7481bArrM16018j = m16018j(byteArrayInputStream2, iM16021m2, c7481bArr);
            byteArrayInputStream2.close();
            return c7481bArrM16018j;
        } catch (Throwable th4) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    /* JADX INFO: renamed from: j */
    public static C7481b[] m16018j(ByteArrayInputStream byteArrayInputStream, int i11, C7481b[] c7481bArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C7481b[0];
        }
        if (i11 != c7481bArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i11];
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int iM16021m = (int) m16021m(byteArrayInputStream, 2);
            iArr[i12] = (int) m16021m(byteArrayInputStream, 2);
            strArr[i12] = new String(m16014f(byteArrayInputStream, iM16021m), StandardCharsets.UTF_8);
        }
        for (int i13 = 0; i13 < i11; i13++) {
            C7481b c7481b = c7481bArr[i13];
            if (!c7481b.f31303b.equals(strArr[i13])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i14 = iArr[i13];
            c7481b.f31306e = i14;
            c7481b.f31309h = m16015g(byteArrayInputStream, i14);
        }
        return c7481bArr;
    }

    /* JADX INFO: renamed from: k */
    public static C7481b[] m16019k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i11, C7481b[] c7481bArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new C7481b[0];
        }
        if (i11 != c7481bArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            m16021m(byteArrayInputStream, 2);
            String str = new String(m16014f(byteArrayInputStream, (int) m16021m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jM16021m = m16021m(byteArrayInputStream, 4);
            int iM16021m = (int) m16021m(byteArrayInputStream, 2);
            C7481b c7481b = null;
            if (c7481bArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i13 = 0; i13 < c7481bArr.length; i13++) {
                    if (c7481bArr[i13].f31303b.equals(strSubstring)) {
                        c7481b = c7481bArr[i13];
                        break;
                    }
                }
            }
            if (c7481b == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            c7481b.f31305d = jM16021m;
            int[] iArrM16015g = m16015g(byteArrayInputStream, iM16021m);
            if (Arrays.equals(bArr, f31319h)) {
                c7481b.f31306e = iM16021m;
                c7481b.f31309h = iArrM16015g;
            }
        }
        return c7481bArr;
    }

    /* JADX INFO: renamed from: l */
    public static C7481b[] m16020l(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, f31316e)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iM16021m = (int) m16021m(fileInputStream, 1);
        byte[] bArrM16016h = m16016h(fileInputStream, (int) m16021m(fileInputStream, 4), (int) m16021m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM16016h);
        try {
            C7481b[] c7481bArrM16022n = m16022n(byteArrayInputStream, str, iM16021m);
            byteArrayInputStream.close();
            return c7481bArrM16022n;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: m */
    public static long m16021m(InputStream inputStream, int i11) throws IOException {
        byte[] bArrM16014f = m16014f(inputStream, i11);
        long j11 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            j11 += ((long) (bArrM16014f[i12] & 255)) << (i12 * 8);
        }
        return j11;
    }

    /* JADX INFO: renamed from: n */
    public static C7481b[] m16022n(ByteArrayInputStream byteArrayInputStream, String str, int i11) throws IOException {
        int i12 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new C7481b[0];
        }
        C7481b[] c7481bArr = new C7481b[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            int iM16021m = (int) m16021m(byteArrayInputStream, 2);
            int iM16021m2 = (int) m16021m(byteArrayInputStream, 2);
            c7481bArr[i13] = new C7481b(str, new String(m16014f(byteArrayInputStream, iM16021m), StandardCharsets.UTF_8), m16021m(byteArrayInputStream, 4), iM16021m2, (int) m16021m(byteArrayInputStream, 4), (int) m16021m(byteArrayInputStream, 4), new int[iM16021m2], new TreeMap());
        }
        int i14 = 0;
        while (i14 < i11) {
            C7481b c7481b = c7481bArr[i14];
            int iAvailable = byteArrayInputStream.available();
            int i15 = c7481b.f31307f;
            int i16 = c7481b.f31308g;
            TreeMap treeMap = c7481b.f31310i;
            int i17 = iAvailable - i15;
            int iM16021m3 = i12;
            while (byteArrayInputStream.available() > i17) {
                iM16021m3 += (int) m16021m(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iM16021m3), 1);
                int iM16021m4 = (int) m16021m(byteArrayInputStream, 2);
                while (iM16021m4 > 0) {
                    m16021m(byteArrayInputStream, 2);
                    int iM16021m5 = (int) m16021m(byteArrayInputStream, 1);
                    if (iM16021m5 != 6 && iM16021m5 != 7) {
                        while (iM16021m5 > 0) {
                            m16021m(byteArrayInputStream, 1);
                            int i18 = i12;
                            int i19 = i14;
                            for (int iM16021m6 = (int) m16021m(byteArrayInputStream, 1); iM16021m6 > 0; iM16021m6--) {
                                m16021m(byteArrayInputStream, 2);
                            }
                            iM16021m5--;
                            i12 = i18;
                            i14 = i19;
                        }
                    }
                    iM16021m4--;
                    i12 = i12;
                    i14 = i14;
                }
            }
            int i21 = i12;
            int i22 = i14;
            if (byteArrayInputStream.available() != i17) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            c7481b.f31309h = m16015g(byteArrayInputStream, c7481b.f31306e);
            BitSet bitSetValueOf = BitSet.valueOf(m16014f(byteArrayInputStream, (((i16 * 2) + 7) & (-8)) / 8));
            for (int i23 = i21; i23 < i16; i23++) {
                int i24 = bitSetValueOf.get(i23) ? 2 : i21;
                if (bitSetValueOf.get(i23 + i16)) {
                    i24 |= 4;
                }
                if (i24 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i23));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i21);
                    }
                    treeMap.put(Integer.valueOf(i23), Integer.valueOf(i24 | numValueOf.intValue()));
                }
            }
            i14 = i22 + 1;
            i12 = i21;
        }
        return c7481bArr;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m16023o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, C7481b[] c7481bArr) throws IOException {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f31315d;
        int i11 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = f31316e;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrM16010b = m16010b(c7481bArr, bArr3);
                m16029u(byteArrayOutputStream, c7481bArr.length, 1);
                m16029u(byteArrayOutputStream, bArrM16010b.length, 4);
                byte[] bArrM16009a = m16009a(bArrM16010b);
                m16029u(byteArrayOutputStream, bArrM16009a.length, 4);
                byteArrayOutputStream.write(bArrM16009a);
                return true;
            }
            byte[] bArr4 = f31318g;
            if (Arrays.equals(bArr, bArr4)) {
                m16029u(byteArrayOutputStream, c7481bArr.length, 1);
                for (C7481b c7481b : c7481bArr) {
                    int size = c7481b.f31310i.size() * 4;
                    String strM16012d = m16012d(c7481b.f31302a, bArr4, c7481b.f31303b);
                    Charset charset = StandardCharsets.UTF_8;
                    m16030v(byteArrayOutputStream, strM16012d.getBytes(charset).length);
                    m16030v(byteArrayOutputStream, c7481b.f31309h.length);
                    m16029u(byteArrayOutputStream, size, 4);
                    m16029u(byteArrayOutputStream, c7481b.f31304c, 4);
                    byteArrayOutputStream.write(strM16012d.getBytes(charset));
                    Iterator it = c7481b.f31310i.keySet().iterator();
                    while (it.hasNext()) {
                        m16030v(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        m16030v(byteArrayOutputStream, 0);
                    }
                    for (int i12 : c7481b.f31309h) {
                        m16030v(byteArrayOutputStream, i12);
                    }
                }
                return true;
            }
            byte[] bArr5 = f31317f;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrM16010b2 = m16010b(c7481bArr, bArr5);
                m16029u(byteArrayOutputStream, c7481bArr.length, 1);
                m16029u(byteArrayOutputStream, bArrM16010b2.length, 4);
                byte[] bArrM16009a2 = m16009a(bArrM16010b2);
                m16029u(byteArrayOutputStream, bArrM16009a2.length, 4);
                byteArrayOutputStream.write(bArrM16009a2);
                return true;
            }
            byte[] bArr6 = f31319h;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            m16030v(byteArrayOutputStream, c7481bArr.length);
            for (C7481b c7481b2 : c7481bArr) {
                String str = c7481b2.f31302a;
                TreeMap treeMap = c7481b2.f31310i;
                String strM16012d2 = m16012d(str, bArr6, c7481b2.f31303b);
                Charset charset2 = StandardCharsets.UTF_8;
                m16030v(byteArrayOutputStream, strM16012d2.getBytes(charset2).length);
                m16030v(byteArrayOutputStream, treeMap.size());
                m16030v(byteArrayOutputStream, c7481b2.f31309h.length);
                m16029u(byteArrayOutputStream, c7481b2.f31304c, 4);
                byteArrayOutputStream.write(strM16012d2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    m16030v(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i13 : c7481b2.f31309h) {
                    m16030v(byteArrayOutputStream, i13);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            m16030v(byteArrayOutputStream2, c7481bArr.length);
            int i14 = 2;
            int i15 = 2;
            for (C7481b c7481b3 : c7481bArr) {
                m16029u(byteArrayOutputStream2, c7481b3.f31304c, 4);
                m16029u(byteArrayOutputStream2, c7481b3.f31305d, 4);
                m16029u(byteArrayOutputStream2, c7481b3.f31308g, 4);
                String strM16012d3 = m16012d(c7481b3.f31302a, bArr2, c7481b3.f31303b);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strM16012d3.getBytes(charset3).length;
                m16030v(byteArrayOutputStream2, length2);
                i15 = i15 + 14 + length2;
                byteArrayOutputStream2.write(strM16012d3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i15 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i15 + ", does not match actual size " + byteArray.length);
            }
            C7488i c7488i = new C7488i(EnumC7482c.DEX_FILES, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(c7488i);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i16 = 0;
            for (int i17 = 0; i17 < c7481bArr.length; i17++) {
                try {
                    C7481b c7481b4 = c7481bArr[i17];
                    m16030v(byteArrayOutputStream3, i17);
                    m16030v(byteArrayOutputStream3, c7481b4.f31306e);
                    i16 = i16 + 4 + (c7481b4.f31306e * i14);
                    int[] iArr = c7481b4.f31309h;
                    int length3 = iArr.length;
                    int i18 = 0;
                    int i19 = 0;
                    while (i18 < length3) {
                        int i21 = iArr[i18];
                        m16030v(byteArrayOutputStream3, i21 - i19);
                        i18++;
                        i14 = i14;
                        i19 = i21;
                    }
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i16 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i16 + ", does not match actual size " + byteArray2.length);
            }
            C7488i c7488i2 = new C7488i(EnumC7482c.CLASSES, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(c7488i2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i22 = 0;
            int i23 = 0;
            while (i22 < c7481bArr.length) {
                try {
                    C7481b c7481b5 = c7481bArr[i22];
                    Iterator it3 = c7481b5.f31310i.entrySet().iterator();
                    int iIntValue = i11;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        m16026r(byteArrayOutputStream5, iIntValue, c7481b5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            m16027s(byteArrayOutputStream6, c7481b5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            m16030v(byteArrayOutputStream4, i22);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i24 = i23 + 6;
                            ArrayList arrayList4 = arrayList3;
                            m16029u(byteArrayOutputStream4, length4, 4);
                            m16030v(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i23 = i24 + length4;
                            i22++;
                            arrayList3 = arrayList4;
                            i11 = 0;
                        } catch (Throwable th4) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th4;
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                                throw th4;
                            }
                        }
                    } catch (Throwable th6) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th6;
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                            throw th6;
                        }
                    }
                } catch (Throwable th8) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th8;
                    } catch (Throwable th9) {
                        th8.addSuppressed(th9);
                        throw th8;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i23 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i23 + ", does not match actual size " + byteArray5.length);
            }
            C7488i c7488i3 = new C7488i(EnumC7482c.METHODS, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList2.add(c7488i3);
            long j11 = 4;
            long size2 = j11 + j11 + 4 + ((long) (arrayList2.size() * 16));
            m16029u(byteArrayOutputStream, arrayList2.size(), 4);
            int i25 = 0;
            while (i25 < arrayList2.size()) {
                C7488i c7488i4 = (C7488i) arrayList2.get(i25);
                EnumC7482c enumC7482c = c7488i4.f31329a;
                byte[] bArr7 = c7488i4.f31330b;
                m16029u(byteArrayOutputStream, enumC7482c.m16008a(), 4);
                m16029u(byteArrayOutputStream, size2, 4);
                if (c7488i4.f31331c) {
                    long length5 = bArr7.length;
                    byte[] bArrM16009a3 = m16009a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrM16009a3);
                    m16029u(byteArrayOutputStream, bArrM16009a3.length, 4);
                    m16029u(byteArrayOutputStream, length5, 4);
                    length = bArrM16009a3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    m16029u(byteArrayOutputStream, bArr7.length, 4);
                    m16029u(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i25++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i26 = 0; i26 < arrayList6.size(); i26++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i26));
            }
            return true;
        } catch (Throwable th10) {
            try {
                byteArrayOutputStream2.close();
                throw th10;
            } catch (Throwable th11) {
                th10.addSuppressed(th11);
                throw th10;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m16024p(ByteArrayOutputStream byteArrayOutputStream, C7481b c7481b) throws IOException {
        m16027s(byteArrayOutputStream, c7481b);
        int i11 = c7481b.f31308g;
        int[] iArr = c7481b.f31309h;
        int length = iArr.length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            int i14 = iArr[i12];
            m16030v(byteArrayOutputStream, i14 - i13);
            i12++;
            i13 = i14;
        }
        byte[] bArr = new byte[(((i11 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : c7481b.f31310i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i15 = iIntValue / 8;
                bArr[i15] = (byte) (bArr[i15] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i16 = iIntValue + i11;
                int i17 = i16 / 8;
                bArr[i17] = (byte) ((1 << (i16 % 8)) | bArr[i17]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: q */
    public static void m16025q(ByteArrayOutputStream byteArrayOutputStream, C7481b c7481b, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        m16030v(byteArrayOutputStream, str.getBytes(charset).length);
        m16030v(byteArrayOutputStream, c7481b.f31306e);
        m16029u(byteArrayOutputStream, c7481b.f31307f, 4);
        m16029u(byteArrayOutputStream, c7481b.f31304c, 4);
        m16029u(byteArrayOutputStream, c7481b.f31308g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    /* JADX INFO: renamed from: r */
    public static void m16026r(ByteArrayOutputStream byteArrayOutputStream, int i11, C7481b c7481b) throws IOException {
        int i12 = c7481b.f31308g;
        byte[] bArr = new byte[(((Integer.bitCount(i11 & (-2)) * i12) + 7) & (-8)) / 8];
        for (Map.Entry entry : c7481b.f31310i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i13 = 0;
            for (int i14 = 1; i14 <= 4; i14 <<= 1) {
                if (i14 != 1 && (i14 & i11) != 0) {
                    if ((i14 & iIntValue2) == i14) {
                        int i15 = (i13 * i12) + iIntValue;
                        int i16 = i15 / 8;
                        bArr[i16] = (byte) ((1 << (i15 % 8)) | bArr[i16]);
                    }
                    i13++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: s */
    public static void m16027s(ByteArrayOutputStream byteArrayOutputStream, C7481b c7481b) throws IOException {
        int i11 = 0;
        for (Map.Entry entry : c7481b.f31310i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                m16030v(byteArrayOutputStream, iIntValue - i11);
                m16030v(byteArrayOutputStream, 0);
                i11 = iIntValue;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0180 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0182 A[Catch: IllegalStateException -> 0x0168, IOException -> 0x016a, FileNotFoundException -> 0x016c, TRY_LEAVE, TryCatch #33 {FileNotFoundException -> 0x016c, IOException -> 0x016a, IllegalStateException -> 0x0168, blocks: (B:81:0x0145, B:86:0x0163, B:104:0x0182, B:102:0x017f, B:101:0x017c), top: B:286:0x0145 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0198  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:119:0x01bb A[Catch: all -> 0x01c9, TRY_LEAVE, TryCatch #23 {all -> 0x01c9, blocks: (B:117:0x01af, B:119:0x01bb, B:128:0x01cc), top: B:267:0x01af }] */
    /* JADX WARN: Code duplicated, block: B:128:0x01cc A[Catch: all -> 0x01c9, TRY_ENTER, TRY_LEAVE, TryCatch #23 {all -> 0x01c9, blocks: (B:117:0x01af, B:119:0x01bb, B:128:0x01cc), top: B:267:0x01af }] */
    /* JADX WARN: Code duplicated, block: B:139:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:143:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:153:0x021b A[Catch: all -> 0x0259, TryCatch #35 {all -> 0x0259, blocks: (B:151:0x0215, B:153:0x021b, B:154:0x021f, B:156:0x0225), top: B:276:0x0215 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0225 A[Catch: all -> 0x0259, TRY_LEAVE, TryCatch #35 {all -> 0x0259, blocks: (B:151:0x0215, B:153:0x021b, B:154:0x021f, B:156:0x0225), top: B:276:0x0215 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:226:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:248:0x014d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0215 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x01fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x01aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x0145 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x022a A[EDGE_INSN: B:287:0x022a->B:158:0x022a BREAK  A[LOOP:0: B:154:0x021f->B:288:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100 A[Catch: all -> 0x0113, IllegalStateException -> 0x0116, IOException -> 0x0118, TRY_LEAVE, TryCatch #35 {IOException -> 0x0118, IllegalStateException -> 0x0116, blocks: (B:50:0x00f6, B:52:0x0100, B:63:0x011a, B:64:0x011f), top: B:283:0x00f6, outer: #31 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x011a A[Catch: all -> 0x0113, IllegalStateException -> 0x0116, IOException -> 0x0118, TRY_ENTER, TryCatch #35 {IOException -> 0x0118, IllegalStateException -> 0x0116, blocks: (B:50:0x00f6, B:52:0x0100, B:63:0x011a, B:64:0x011f), top: B:283:0x00f6, outer: #31 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0159 A[Catch: all -> 0x016e, TRY_LEAVE, TryCatch #5 {all -> 0x016e, blocks: (B:83:0x014d, B:85:0x0159, B:96:0x0171, B:97:0x0176), top: B:248:0x014d }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0171 A[Catch: all -> 0x016e, TRY_ENTER, TryCatch #5 {all -> 0x016e, blocks: (B:83:0x014d, B:85:0x0159, B:96:0x0171, B:97:0x0176), top: B:248:0x014d }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [boolean] */
    /* JADX INFO: renamed from: t */
    public static void m16028t(Context context, Executor executor, InterfaceC7484e interfaceC7484e, boolean z9) {
        boolean z11;
        ?? M16006c;
        byte[] bArr;
        C7481b[] c7481bArrM16020l;
        C7481b[] c7481bArr;
        byte[] bArr2;
        C7480a c7480a;
        ?? r11;
        String str;
        FileInputStream fileInputStreamM16006c;
        boolean zEquals;
        InterfaceC7484e interfaceC7484e2;
        C7481b[] c7481bArr2;
        byte[] bArr3;
        ?? r12;
        boolean z12;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th2;
        FileOutputStream fileOutputStream;
        Throwable th3;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr4;
        int i11;
        ?? r13;
        boolean z13;
        ByteArrayOutputStream byteArrayOutputStream;
        ?? r14;
        boolean z14;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z9) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j11 = dataInputStream.readLong();
                            dataInputStream.close();
                            z14 = j11 == packageInfo.lastUpdateTime;
                            if (z14) {
                                interfaceC7484e.mo14227k(2, null);
                            }
                        } catch (Throwable th4) {
                            try {
                                dataInputStream.close();
                                throw th4;
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                                throw th4;
                            }
                        }
                    } catch (IOException unused) {
                        z14 = false;
                    }
                } else {
                    z14 = false;
                }
                if (z14) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    AbstractC7487h.m16033a(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            C7480a c7480a2 = new C7480a(assets, executor, interfaceC7484e, name, file2);
            if (!file2.exists()) {
                try {
                    if (file2.createNewFile()) {
                        c7480a2.f31296c = true;
                        M16006c = c7480a2.m16006c(assets, "dexopt/baseline.prof");
                        bArr = f31313b;
                        if (M16006c != 0) {
                            if (Arrays.equals(bArr, m16014f(M16006c, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            c7481bArrM16020l = m16020l(M16006c, m16014f(M16006c, 4), c7480a2.f31295b);
                            M16006c.close();
                            c7480a2.f31300g = c7481bArrM16020l;
                        }
                        c7481bArr = (C7481b[]) c7480a2.f31300g;
                        bArr2 = f31315d;
                        if (c7481bArr != null) {
                            str = "dexopt/baseline.profm";
                            fileInputStreamM16006c = c7480a2.m16006c(assets, "dexopt/baseline.profm");
                            r11 = str;
                            if (fileInputStreamM16006c != null) {
                                zEquals = Arrays.equals(f31314c, m16014f(fileInputStreamM16006c, 4));
                                if (zEquals) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                c7480a2.f31300g = m16017i(fileInputStreamM16006c, m16014f(fileInputStreamM16006c, 4), bArr2, c7481bArr);
                                fileInputStreamM16006c.close();
                                c7480a = c7480a2;
                                M16006c = zEquals;
                            } else {
                                if (fileInputStreamM16006c != null) {
                                    fileInputStreamM16006c.close();
                                    r11 = str;
                                }
                                c7480a = null;
                                M16006c = r11;
                            }
                            if (c7480a != null) {
                                c7480a2 = c7480a;
                            }
                        }
                        interfaceC7484e2 = (InterfaceC7484e) c7480a2.f31298e;
                        c7481bArr2 = (C7481b[]) c7480a2.f31300g;
                        if (c7481bArr2 != null) {
                            if (c7480a2.f31296c) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            byteArrayOutputStream.write(bArr);
                            byteArrayOutputStream.write(bArr2);
                            if (m16023o(byteArrayOutputStream, bArr2, c7481bArr2)) {
                                c7480a2.f31301h = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                c7480a2.f31300g = null;
                            } else {
                                interfaceC7484e2.mo14227k(5, null);
                                c7480a2.f31300g = null;
                                byteArrayOutputStream.close();
                            }
                        }
                        bArr3 = (byte[]) c7480a2.f31301h;
                        if (bArr3 != null) {
                            if (c7480a2.f31296c) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            byteArrayInputStream = new ByteArrayInputStream(bArr3);
                            fileOutputStream = new FileOutputStream((File) c7480a2.f31299f);
                            channel = fileOutputStream.getChannel();
                            fileLockTryLock = channel.tryLock();
                            if (fileLockTryLock != null) {
                                if (fileLockTryLock.isValid()) {
                                    bArr4 = new byte[512];
                                    while (true) {
                                        i11 = byteArrayInputStream.read(bArr4);
                                        if (i11 > 0) {
                                            break;
                                            break;
                                        }
                                        fileOutputStream.write(bArr4, 0, i11);
                                    }
                                    r13 = 1;
                                    c7480a2.m16007d(1, null);
                                    fileLockTryLock.close();
                                    channel.close();
                                    fileOutputStream.close();
                                    byteArrayInputStream.close();
                                    c7480a2.f31301h = null;
                                    c7480a2.f31300g = null;
                                    z12 = true;
                                }
                            }
                            throw new IOException("Unable to acquire a lock on the underlying file channel.");
                        }
                        z12 = false;
                        r13 = 1;
                        if (z12) {
                            m16013e(packageInfo, filesDir);
                        }
                        z13 = z12;
                        r14 = r13;
                    } else {
                        c7480a2.m16007d(4, null);
                        z11 = true;
                        z13 = false;
                        r14 = z11;
                    }
                } catch (IOException unused2) {
                    z11 = true;
                    c7480a2.m16007d(4, null);
                }
            } else if (file2.canWrite()) {
                c7480a2.f31296c = true;
                try {
                    M16006c = c7480a2.m16006c(assets, "dexopt/baseline.prof");
                } catch (FileNotFoundException e2) {
                    interfaceC7484e.mo14227k(6, e2);
                    M16006c = 0;
                } catch (IOException e11) {
                    interfaceC7484e.mo14227k(7, e11);
                    M16006c = 0;
                }
                bArr = f31313b;
                try {
                    if (M16006c != 0) {
                        try {
                            if (Arrays.equals(bArr, m16014f(M16006c, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            c7481bArrM16020l = m16020l(M16006c, m16014f(M16006c, 4), c7480a2.f31295b);
                            try {
                                M16006c.close();
                            } catch (IOException e12) {
                                interfaceC7484e.mo14227k(7, e12);
                            }
                            c7480a2.f31300g = c7481bArrM16020l;
                        } catch (IOException e13) {
                            interfaceC7484e.mo14227k(7, e13);
                            try {
                                M16006c.close();
                            } catch (IOException e14) {
                                interfaceC7484e.mo14227k(7, e14);
                            }
                            c7481bArrM16020l = null;
                        } catch (IllegalStateException e15) {
                            interfaceC7484e.mo14227k(8, e15);
                            M16006c.close();
                            c7481bArrM16020l = null;
                        }
                    }
                    c7481bArr = (C7481b[]) c7480a2.f31300g;
                    bArr2 = f31315d;
                    if (c7481bArr != null) {
                        try {
                            str = "dexopt/baseline.profm";
                            fileInputStreamM16006c = c7480a2.m16006c(assets, "dexopt/baseline.profm");
                            r11 = str;
                            if (fileInputStreamM16006c != null) {
                                try {
                                    zEquals = Arrays.equals(f31314c, m16014f(fileInputStreamM16006c, 4));
                                    if (zEquals) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    c7480a2.f31300g = m16017i(fileInputStreamM16006c, m16014f(fileInputStreamM16006c, 4), bArr2, c7481bArr);
                                    fileInputStreamM16006c.close();
                                    c7480a = c7480a2;
                                    M16006c = zEquals;
                                } catch (Throwable th6) {
                                    try {
                                        fileInputStreamM16006c.close();
                                        throw th6;
                                    } catch (Throwable th7) {
                                        th6.addSuppressed(th7);
                                        throw th6;
                                    }
                                }
                            } else {
                                if (fileInputStreamM16006c != null) {
                                    fileInputStreamM16006c.close();
                                    r11 = str;
                                }
                                c7480a = null;
                                M16006c = r11;
                            }
                        } catch (FileNotFoundException e16) {
                            interfaceC7484e.mo14227k(9, e16);
                            r11 = M16006c;
                        } catch (IOException e17) {
                            interfaceC7484e.mo14227k(7, e17);
                            r11 = M16006c;
                        } catch (IllegalStateException e18) {
                            c7480a2.f31300g = null;
                            interfaceC7484e.mo14227k(8, e18);
                            r11 = M16006c;
                        }
                        if (c7480a != null) {
                            c7480a2 = c7480a;
                        }
                    }
                    interfaceC7484e2 = (InterfaceC7484e) c7480a2.f31298e;
                    c7481bArr2 = (C7481b[]) c7480a2.f31300g;
                    if (c7481bArr2 != null) {
                        if (c7480a2.f31296c) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byteArrayOutputStream.write(bArr);
                                byteArrayOutputStream.write(bArr2);
                                if (m16023o(byteArrayOutputStream, bArr2, c7481bArr2)) {
                                    interfaceC7484e2.mo14227k(5, null);
                                    c7480a2.f31300g = null;
                                    byteArrayOutputStream.close();
                                } else {
                                    c7480a2.f31301h = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    c7480a2.f31300g = null;
                                }
                            } catch (Throwable th8) {
                                try {
                                    byteArrayOutputStream.close();
                                    throw th8;
                                } catch (Throwable th9) {
                                    th8.addSuppressed(th9);
                                    throw th8;
                                }
                            }
                        } catch (IOException e19) {
                            interfaceC7484e2.mo14227k(7, e19);
                        } catch (IllegalStateException e21) {
                            interfaceC7484e2.mo14227k(8, e21);
                        }
                    }
                    bArr3 = (byte[]) c7480a2.f31301h;
                    if (bArr3 != null) {
                        z12 = false;
                        r13 = 1;
                    } else {
                        try {
                            if (c7480a2.f31296c) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            try {
                                try {
                                    byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                    try {
                                        try {
                                            fileOutputStream = new FileOutputStream((File) c7480a2.f31299f);
                                            try {
                                                try {
                                                    channel = fileOutputStream.getChannel();
                                                    try {
                                                        fileLockTryLock = channel.tryLock();
                                                        try {
                                                            try {
                                                                if (fileLockTryLock != null) {
                                                                    try {
                                                                        if (fileLockTryLock.isValid()) {
                                                                            bArr4 = new byte[512];
                                                                            while (true) {
                                                                                i11 = byteArrayInputStream.read(bArr4);
                                                                                if (i11 > 0) {
                                                                                    break;
                                                                                } else {
                                                                                    fileOutputStream.write(bArr4, 0, i11);
                                                                                }
                                                                            }
                                                                            r13 = 1;
                                                                            c7480a2.m16007d(1, null);
                                                                            fileLockTryLock.close();
                                                                            channel.close();
                                                                            fileOutputStream.close();
                                                                            byteArrayInputStream.close();
                                                                            c7480a2.f31301h = null;
                                                                            c7480a2.f31300g = null;
                                                                            z12 = true;
                                                                        }
                                                                    } catch (Throwable th10) {
                                                                        th = th10;
                                                                        Throwable th11 = th;
                                                                        if (fileLockTryLock == null) {
                                                                            throw th11;
                                                                        }
                                                                        try {
                                                                            fileLockTryLock.close();
                                                                            throw th11;
                                                                        } catch (Throwable th12) {
                                                                            th11.addSuppressed(th12);
                                                                            throw th11;
                                                                        }
                                                                    }
                                                                }
                                                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                            } catch (Throwable th13) {
                                                                th = th13;
                                                                Throwable th14 = th;
                                                                if (channel == null) {
                                                                    throw th14;
                                                                }
                                                                try {
                                                                    channel.close();
                                                                    throw th14;
                                                                } catch (Throwable th15) {
                                                                    th14.addSuppressed(th15);
                                                                    throw th14;
                                                                }
                                                            }
                                                        } catch (Throwable th16) {
                                                            th = th16;
                                                        }
                                                    } catch (Throwable th17) {
                                                        th = th17;
                                                    }
                                                } catch (Throwable th18) {
                                                    th = th18;
                                                    th3 = th;
                                                    try {
                                                        fileOutputStream.close();
                                                        throw th3;
                                                    } catch (Throwable th19) {
                                                        th3.addSuppressed(th19);
                                                        throw th3;
                                                    }
                                                }
                                            } catch (Throwable th20) {
                                                th = th20;
                                                th3 = th;
                                                fileOutputStream.close();
                                                throw th3;
                                            }
                                        } catch (Throwable th21) {
                                            th = th21;
                                            th2 = th;
                                            try {
                                                byteArrayInputStream.close();
                                                throw th2;
                                            } catch (Throwable th22) {
                                                th2.addSuppressed(th22);
                                                throw th2;
                                            }
                                        }
                                    } catch (Throwable th23) {
                                        th = th23;
                                        th2 = th;
                                        byteArrayInputStream.close();
                                        throw th2;
                                    }
                                } catch (FileNotFoundException e22) {
                                    e = e22;
                                    M16006c = 1;
                                    c7480a2.m16007d(6, e);
                                    r12 = M16006c;
                                    c7480a2.f31301h = null;
                                    c7480a2.f31300g = null;
                                    z12 = false;
                                    r13 = r12;
                                } catch (IOException e23) {
                                    e = e23;
                                    M16006c = 1;
                                    c7480a2.m16007d(7, e);
                                    r12 = M16006c;
                                    c7480a2.f31301h = null;
                                    c7480a2.f31300g = null;
                                    z12 = false;
                                    r13 = r12;
                                }
                            } catch (FileNotFoundException e24) {
                                e = e24;
                                c7480a2.m16007d(6, e);
                                r12 = M16006c;
                                c7480a2.f31301h = null;
                                c7480a2.f31300g = null;
                                z12 = false;
                                r13 = r12;
                            } catch (IOException e25) {
                                e = e25;
                                c7480a2.m16007d(7, e);
                                r12 = M16006c;
                                c7480a2.f31301h = null;
                                c7480a2.f31300g = null;
                                z12 = false;
                                r13 = r12;
                            }
                        } catch (Throwable th24) {
                            c7480a2.f31301h = null;
                            c7480a2.f31300g = null;
                            throw th24;
                        }
                    }
                    if (z12) {
                        m16013e(packageInfo, filesDir);
                    }
                    z13 = z12;
                    r14 = r13;
                } catch (Throwable th25) {
                    try {
                        M16006c.close();
                        throw th25;
                    } catch (IOException e26) {
                        interfaceC7484e.mo14227k(7, e26);
                        throw th25;
                    }
                }
            } else {
                c7480a2.m16007d(4, null);
                z11 = true;
                z13 = false;
                r14 = z11;
            }
            AbstractC7487h.m16033a(context, (z13 && z9) ? r14 : 0);
        } catch (PackageManager.NameNotFoundException e27) {
            interfaceC7484e.mo14227k(7, e27);
            AbstractC7487h.m16033a(context, false);
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m16029u(ByteArrayOutputStream byteArrayOutputStream, long j11, int i11) throws IOException {
        byte[] bArr = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = (byte) ((j11 >> (i12 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: v */
    public static void m16030v(ByteArrayOutputStream byteArrayOutputStream, int i11) throws IOException {
        m16029u(byteArrayOutputStream, i11, 2);
    }
}
