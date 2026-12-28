package com.samsung.android.aidrawing.common.utils.chnwatermark;

import aq.C0726b0;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.zip.CRC32;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p200hv.C5479h;
import p417r7.AbstractC8915c;
import p442s7.AbstractC9420g;
import p442s7.C9419f;
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12417gd;
import p578y9.AbstractC12453id;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/chnwatermark/PngXmpUtil;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PngXmpUtil {

    /* JADX INFO: renamed from: a */
    public static final PngXmpUtil f8754a = new PngXmpUtil();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f8755b;

    static {
        Logger.f8663a.getClass();
        f8755b = Logger.Companion.m4849a("PngXmpUtil");
    }

    private PngXmpUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m4913a(byte[] bArr) throws IOException {
        if (bArr.length <= 65535) {
            return m4915c(bArr);
        }
        byte[] bytes = "XML:com.adobe.xmp".getBytes(AbstractC12151a.f46090a);
        AbstractC6405j.m14277e(bytes, "getBytes(...)");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream);
        try {
            deflaterOutputStream.write(bArr);
            deflaterOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            AbstractC6405j.m14277e(byteArray, "toByteArray(...)");
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            byteArrayOutputStream2.write(bytes);
            byteArrayOutputStream2.write(0);
            byteArrayOutputStream2.write(1);
            byteArrayOutputStream2.write(0);
            byteArrayOutputStream2.write(0);
            byteArrayOutputStream2.write(0);
            byteArrayOutputStream2.write(byteArray);
            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
            AbstractC6405j.m14275c(byteArray2);
            return m4914b(byteArray2);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(deflaterOutputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m4914b(byte[] bArr) {
        byte[] bArr2 = {(byte) ((bArr.length >> 24) & ScoverState.TYPE_NFC_SMART_COVER), (byte) ((bArr.length >> 16) & ScoverState.TYPE_NFC_SMART_COVER), (byte) ((bArr.length >> 8) & ScoverState.TYPE_NFC_SMART_COVER), (byte) (bArr.length & ScoverState.TYPE_NFC_SMART_COVER)};
        byte[] bytes = "iTXt".getBytes(AbstractC12151a.f46090a);
        AbstractC6405j.m14277e(bytes, "getBytes(...)");
        byte[] bArrM15673G = AbstractC7329l.m15673G(bytes, bArr);
        CRC32 crc32 = new CRC32();
        crc32.update(bArrM15673G);
        int value = (int) crc32.getValue();
        return AbstractC7329l.m15673G(AbstractC7329l.m15673G(AbstractC7329l.m15673G(bArr2, bytes), bArr), new byte[]{(byte) ((value >> 24) & ScoverState.TYPE_NFC_SMART_COVER), (byte) ((value >> 16) & ScoverState.TYPE_NFC_SMART_COVER), (byte) ((value >> 8) & ScoverState.TYPE_NFC_SMART_COVER), (byte) (value & ScoverState.TYPE_NFC_SMART_COVER)});
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m4915c(byte[] bArr) throws IOException {
        byte[] bytes = "XML:com.adobe.xmp".getBytes(AbstractC12151a.f46090a);
        AbstractC6405j.m14277e(bytes, "getBytes(...)");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(bytes);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(bArr);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        AbstractC6405j.m14275c(byteArray);
        return m4914b(byteArray);
    }

    /* JADX INFO: renamed from: d */
    public static String m4916d(byte[] bArr) throws IOException {
        InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(bArr));
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inflaterInputStream, AbstractC12151a.f46090a);
            try {
                String strM21966a = AbstractC12453id.m21966a(inputStreamReader);
                inputStreamReader.close();
                inflaterInputStream.close();
                return strM21966a;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(inputStreamReader, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC12417gd.m21935a(inflaterInputStream, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m4917e(byte[] bArr) throws IOException {
        LoggerBase loggerBase = f8755b;
        try {
            int iM15668B = AbstractC7329l.m15668B(bArr, (byte) 0);
            if (iM15668B != -1) {
                byte[] bArrM15675I = AbstractC7329l.m15675I(bArr, new C5479h(0, iM15668B - 1, 1));
                Charset charset = AbstractC12151a.f46090a;
                String str = new String(bArrM15675I, charset);
                int i11 = iM15668B + 1;
                if (str.equals("XML:com.adobe.xmp")) {
                    int i12 = iM15668B + 3;
                    int length = bArr.length;
                    while (true) {
                        if (i12 >= length) {
                            i12 = -1;
                            break;
                        }
                        if (bArr[i12] == 0) {
                            break;
                        }
                        i12++;
                    }
                    if (i12 != -1) {
                        int i13 = i12 + 1;
                        int length2 = bArr.length;
                        while (true) {
                            if (i13 >= length2) {
                                i13 = -1;
                                break;
                            }
                            if (bArr[i13] == 0) {
                                break;
                            }
                            i13++;
                        }
                        if (i13 != -1) {
                            byte[] bArrM15675I2 = AbstractC7329l.m15675I(bArr, new C5479h(i13 + 1, bArr.length - 1, 1));
                            String strM4916d = bArr[i11] == 1 ? m4916d(bArrM15675I2) : new String(bArrM15675I2, charset);
                            loggerBase.m4850a("Extracted XMP data length: " + strM4916d.length(), new Object[0]);
                            return strM4916d;
                        }
                    }
                }
            }
            return null;
        } catch (Exception e2) {
            loggerBase.m4852c(AbstractC10177l0.m19440f(e2, "Failed to extract XMP data from iTXt chunk: "), new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static C9419f m4918f(byte[] bArr) throws IOException {
        String strM4917e;
        int i11 = 8;
        while (true) {
            int i12 = i11 + 8;
            try {
                if (i12 > bArr.length) {
                    break;
                }
                int i13 = ((bArr[i11] & 255) << 24) | ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11 + 2] & 255) << 8) | (bArr[i11 + 3] & 255);
                String str = new String(AbstractC7329l.m15675I(bArr, new C5479h(i11 + 4, i11 + 7, 1)), AbstractC12151a.f46090a);
                int i14 = i13 + i12;
                i11 = i14 + 4;
                if (i11 > bArr.length) {
                    break;
                }
                if (str.equals("iTXt") && (strM4917e = m4917e(AbstractC7329l.m15675I(bArr, new C5479h(i12, i14 - 1, 1)))) != null) {
                    C0726b0 c0726b0 = AbstractC8915c.f37108a;
                    return AbstractC9420g.m18547b(strM4917e);
                }
            } catch (Exception e2) {
                f8755b.m4852c(AbstractC10177l0.m19440f(e2, "Failed to extract XMP from PNG bytes: "), new Object[0]);
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m4919g(byte[] bArr, byte[] bArr2) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bArr.length >= 8) {
            byteArrayOutputStream.write(bArr, 0, 8);
        }
        boolean z9 = false;
        int i11 = 8;
        while (true) {
            int i12 = i11 + 8;
            if (i12 > bArr.length) {
                break;
            }
            int i13 = ((bArr[i11] & 255) << 24) | ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11 + 2] & 255) << 8) | (bArr[i11 + 3] & 255);
            String str = new String(AbstractC7329l.m15675I(bArr, new C5479h(i11 + 4, i11 + 7, 1)), AbstractC12151a.f46090a);
            int i14 = i12 + i13 + 4;
            if (i14 > bArr.length) {
                break;
            }
            byteArrayOutputStream.write(bArr, i11, i14 - i11);
            if ((str.equals("IHDR") || str.equals("IDAT")) && !z9) {
                byteArrayOutputStream.write(bArr2);
                z9 = true;
            }
            i11 = i14;
        }
        if (!z9) {
            byteArrayOutputStream.write(bArr2);
            f8755b.m4850a("XMP chunk inserted at end of file using Adobe XMP Core", new Object[0]);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        AbstractC6405j.m14277e(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m4920h(byte[] bArr, byte[] bArr2) throws IOException {
        LoggerBase loggerBase = f8755b;
        boolean z9 = false;
        try {
            byte[] bArrM4913a = m4913a(bArr2);
            loggerBase.m4850a("insertXmpIntoPngUsingXmpCore xmpChunk=" + bArrM4913a.length, new Object[0]);
            return m4919g(bArr, bArrM4913a);
        } catch (Exception e2) {
            loggerBase.m4852c(AbstractC10177l0.m19440f(e2, "Failed to insert XMP using Adobe XMP Core: "), new Object[0]);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (bArr.length >= 8) {
                byteArrayOutputStream.write(bArr, 0, 8);
            }
            int i11 = 8;
            while (true) {
                int i12 = i11 + 8;
                if (i12 > bArr.length) {
                    break;
                }
                int i13 = ((bArr[i11] & 255) << 24) | ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11 + 2] & 255) << 8) | (bArr[i11 + 3] & 255);
                String str = new String(AbstractC7329l.m15675I(bArr, new C5479h(i11 + 4, i11 + 7, 1)), AbstractC12151a.f46090a);
                int i14 = i12 + i13 + 4;
                if (i14 > bArr.length) {
                    break;
                }
                byteArrayOutputStream.write(bArr, i11, i14 - i11);
                if ((str.equals("IHDR") || str.equals("IDAT")) && !z9) {
                    byteArrayOutputStream.write(m4915c(bArr2));
                    z9 = true;
                }
                i11 = i14;
            }
            if (!z9) {
                byteArrayOutputStream.write(m4915c(bArr2));
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            AbstractC6405j.m14277e(byteArray, "toByteArray(...)");
            return byteArray;
        }
    }

    /* JADX INFO: renamed from: i */
    public static byte[] m4921i(byte[] bArr) {
        LoggerBase loggerBase = f8755b;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (bArr.length >= 8) {
                byteArrayOutputStream.write(bArr, 0, 8);
            }
            boolean z9 = false;
            int i11 = 8;
            while (true) {
                int i12 = i11 + 8;
                if (i12 > bArr.length) {
                    break;
                }
                int i13 = ((bArr[i11] & 255) << 24) | ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11 + 2] & 255) << 8) | (bArr[i11 + 3] & 255);
                String str = new String(AbstractC7329l.m15675I(bArr, new C5479h(i11 + 4, i11 + 7, 1)), AbstractC12151a.f46090a);
                int i14 = i13 + i12;
                i11 = i14 + 4;
                if (i11 > bArr.length) {
                    break;
                }
                if (str.equals("iTXt")) {
                    byte[] bArrM15675I = AbstractC7329l.m15675I(bArr, new C5479h(i12, i14 - 1, 1));
                    boolean zEquals = false;
                    try {
                        int iM15668B = AbstractC7329l.m15668B(bArrM15675I, (byte) 0);
                        if (iM15668B != -1) {
                            zEquals = new String(AbstractC7329l.m15675I(bArrM15675I, new C5479h(0, iM15668B - 1, 1)), AbstractC12151a.f46090a).equals("XML:com.adobe.xmp");
                        }
                    } catch (Exception e2) {
                        f8755b.m4852c(AbstractC10177l0.m19440f(e2, "Failed to check if iTXt chunk is XMP chunk: "), new Object[0]);
                    }
                    if (zEquals) {
                        z9 = true;
                    }
                }
                byteArrayOutputStream.write(bArr, i11, i11 - i11);
                loggerBase.m4852c(AbstractC10177l0.m19440f(e, "Failed to remove existing XMP chunks: "), new Object[0]);
                return bArr;
            }
            if (z9) {
                loggerBase.m4850a("Existing XMP chunks removed successfully", new Object[0]);
            } else {
                loggerBase.m4850a("No existing XMP chunks found to remove", new Object[0]);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            AbstractC6405j.m14275c(byteArray);
            return byteArray;
        } catch (Exception e11) {
            loggerBase.m4852c(AbstractC10177l0.m19440f(e11, "Failed to remove existing XMP chunks: "), new Object[0]);
            return bArr;
        }
    }
}
