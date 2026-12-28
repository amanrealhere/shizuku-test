package com.samsung.android.aidrawing.common.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import aq.C0726b0;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.utils.chnwatermark.ImageContentExtractorUtil;
import com.samsung.android.aidrawing.common.utils.chnwatermark.JpegXmpUtil;
import com.samsung.android.aidrawing.common.utils.chnwatermark.PngXmpUtil;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import ne.C7540a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p417r7.AbstractC8915c;
import p442s7.C9419f;
import p472u7.C10051e;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11890t8;
import p563xu.AbstractC12102j;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12399fd;
import p578y9.AbstractC12417gd;
import p578y9.AbstractC12524md;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/ChnWatermarkUtil;", "", "<init>", "()V", "", "getPublicKey", "()Ljava/lang/String;", "getPrivateKey", "getAIGCSchema", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ChnWatermarkUtil {

    /* JADX INFO: renamed from: a */
    public static final ChnWatermarkUtil f8704a = new ChnWatermarkUtil();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f8705b;

    /* JADX INFO: renamed from: c */
    public static final PrivateKey f8706c;

    static {
        byte[] bArrM15756r0;
        Logger.f8663a.getClass();
        f8705b = Logger.Companion.m4849a("ChnWatermarkUtil");
        try {
            System.loadLibrary("WatermarkKey");
        } catch (UnsatisfiedLinkError e2) {
            f8705b.m4852c("Could not load libWatermarkKey.so " + e2 + " ", new Object[0]);
        }
        KeyFactory keyFactory = KeyFactory.getInstance("EC");
        String privateKey = f8704a.getPrivateKey();
        if (privateKey.length() % 2 != 0) {
            bArrM15756r0 = new byte[0];
        } else {
            ArrayList<String> arrayListM21671r = AbstractC12165o.m21671r(2, privateKey);
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM21671r, 10));
            for (String str : arrayListM21671r) {
                AbstractC12524md.m22040a(16);
                arrayList.add(Byte.valueOf((byte) Integer.parseInt(str, 16)));
            }
            bArrM15756r0 = AbstractC7332o.m15756r0(arrayList);
        }
        PrivateKey privateKeyGeneratePrivate = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArrM15756r0));
        AbstractC6405j.m14277e(privateKeyGeneratePrivate, "generatePrivate(...)");
        f8706c = privateKeyGeneratePrivate;
    }

    private ChnWatermarkUtil() {
    }

    /* JADX WARN: Code duplicated, block: B:139:0x004c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:19:0x0055 A[LOOP:4: B:15:0x0044->B:19:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX INFO: renamed from: a */
    public static void m4879a(File file) throws Exception {
        Pair pair;
        int i11;
        int iM4905a;
        int iM4905a2;
        byte[] bArrM15697n;
        Pair pair2;
        C9419f c9419f;
        C9419f c9419fM4918f;
        String string;
        byte[] bArr;
        int i12;
        ImageContentExtractorUtil imageContentExtractorUtil = ImageContentExtractorUtil.f8748a;
        String path = file.getPath();
        AbstractC6405j.m14277e(path, "getPath(...)");
        imageContentExtractorUtil.getClass();
        FileInputStream fileInputStream = new FileInputStream(new File(path));
        try {
            byte[] bArrM21915b = AbstractC12399fd.m21915b(fileInputStream);
            fileInputStream.close();
            byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
            byte[] bArr3 = {-1, -40, -1};
            if (8 > bArrM21915b.length) {
                if (3 <= bArrM21915b.length) {
                    i11 = 0;
                    while (true) {
                        if (i11 >= 3) {
                            iM4905a = ImageContentExtractorUtil.m4905a(218, 0, bArrM21915b);
                            if (iM4905a == -1 && (iM4905a2 = ImageContentExtractorUtil.m4905a(217, iM4905a, bArrM21915b)) != -1) {
                                bArrM15697n = AbstractC7329l.m15697n(iM4905a, iM4905a2, bArrM21915b);
                            } else {
                                bArrM15697n = null;
                            }
                            pair2 = new Pair("JPEG", bArrM15697n);
                            pair = pair2;
                        } else if (bArrM21915b[i11] != bArr3[i11]) {
                            i11++;
                        }
                    }
                }
                pair = new Pair("DFT", null);
            } else {
                int i13 = 0;
                while (true) {
                    if (i13 >= 8) {
                        ArrayList<byte[]> arrayList = new ArrayList();
                        int i14 = 8;
                        while (true) {
                            int i15 = i14 + 8;
                            try {
                                if (i15 > bArrM21915b.length) {
                                    break;
                                }
                                int i16 = ((bArrM21915b[i14] & 255) << 24) | ((bArrM21915b[i14 + 1] & 255) << 16) | ((bArrM21915b[i14 + 2] & 255) << 8) | (bArrM21915b[i14 + 3] & 255);
                                if (new String(AbstractC7329l.m15697n(i14 + 4, i15, bArrM21915b), AbstractC12151a.f46090a).equals("IDAT") && (i12 = i15 + i16) <= bArrM21915b.length) {
                                    arrayList.add(AbstractC7329l.m15697n(i15, i12, bArrM21915b));
                                }
                                i14 += i16 + 12;
                            } catch (Exception unused) {
                            }
                        }
                        if (arrayList.isEmpty()) {
                            bArr = null;
                        } else {
                            Iterator it = arrayList.iterator();
                            int length = 0;
                            while (it.hasNext()) {
                                length += ((byte[]) it.next()).length;
                            }
                            bArr = new byte[length];
                            int length2 = 0;
                            for (byte[] bArr4 : arrayList) {
                                byte[] bArr5 = bArr;
                                AbstractC7329l.m15694k(length2, 0, 0, 12, bArr4, bArr5);
                                length2 += bArr4.length;
                                bArr = bArr5;
                            }
                        }
                        pair2 = new Pair("PNG", bArr);
                    } else if (bArrM21915b[i13] != bArr2[i13]) {
                        if (3 <= bArrM21915b.length) {
                            i11 = 0;
                            while (true) {
                                if (i11 >= 3) {
                                    iM4905a = ImageContentExtractorUtil.m4905a(218, 0, bArrM21915b);
                                    if (iM4905a == -1) {
                                        bArrM15697n = null;
                                    } else {
                                        bArrM15697n = AbstractC7329l.m15697n(iM4905a, iM4905a2, bArrM21915b);
                                    }
                                    pair2 = new Pair("JPEG", bArrM15697n);
                                } else if (bArrM21915b[i11] != bArr3[i11]) {
                                    i11++;
                                }
                            }
                        }
                        pair = new Pair("DFT", null);
                    } else {
                        i13++;
                    }
                    pair = pair2;
                }
            }
            String str = (String) pair.f28131a;
            byte[] byteArray = (byte[]) pair.f28132b;
            if (byteArray == null) {
                String path2 = file.getPath();
                AbstractC6405j.m14277e(path2, "getPath(...)");
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(path2);
                if (bitmapDecodeFile == null) {
                    byteArray = new byte[0];
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        AbstractC6405j.m14277e(byteArray, "use(...)");
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            AbstractC12417gd.m21935a(byteArrayOutputStream, th2);
                            throw th3;
                        }
                    }
                }
            }
            String strM19438d = AbstractC10177l0.m19438d(System.currentTimeMillis(), "03", "04020g01");
            Charset charset = AbstractC12151a.f46090a;
            byte[] bytes = "1".getBytes(charset);
            AbstractC6405j.m14277e(bytes, "getBytes(...)");
            byte[] bytes2 = "001191110000625911349W00000".getBytes(charset);
            AbstractC6405j.m14277e(bytes2, "getBytes(...)");
            byte[] bytes3 = strM19438d.getBytes(charset);
            AbstractC6405j.m14277e(bytes3, "getBytes(...)");
            String strM4881c = m4881c(AbstractC7333p.m15780j(bytes, bytes2, bytes3));
            String strM4881c2 = m4881c(AbstractC7333p.m15779i(byteArray));
            JSONArray jSONArray = new JSONArray();
            ChnWatermarkUtil chnWatermarkUtil = f8704a;
            m4880b(chnWatermarkUtil, jSONArray, "Md", strM4881c, null, 12);
            m4880b(chnWatermarkUtil, jSONArray, "Cnt", strM4881c2, str, 8);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Type", "PubKey");
            jSONObject.put("AlgID", "1.2.840.10045.4.3.2");
            jSONObject.put("KeyValue", chnWatermarkUtil.getPublicKey());
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("Type", "TC260PG");
            jSONObject2.put("Version", "1");
            jSONObject2.put("PubSD", jSONArray);
            JSONObject jSONObjectPut = new JSONObject().put("SecurityData", jSONObject2);
            AbstractC6405j.m14277e(jSONObjectPut, "put(...)");
            String string2 = jSONObjectPut.toString();
            AbstractC6405j.m14277e(string2, "toString(...)");
            byte[] bytes4 = "1".getBytes(charset);
            AbstractC6405j.m14277e(bytes4, "getBytes(...)");
            byte[] bytes5 = "001191110000625911349W00000".getBytes(charset);
            AbstractC6405j.m14277e(bytes5, "getBytes(...)");
            byte[] bytes6 = strM19438d.getBytes(charset);
            AbstractC6405j.m14277e(bytes6, "getBytes(...)");
            byte[] bytes7 = string2.getBytes(charset);
            AbstractC6405j.m14277e(bytes7, "getBytes(...)");
            byte[] bytes8 = "001191110000625911349W00000".getBytes(charset);
            AbstractC6405j.m14277e(bytes8, "getBytes(...)");
            byte[] bytes9 = strM19438d.getBytes(charset);
            AbstractC6405j.m14277e(bytes9, "getBytes(...)");
            String strM4881c3 = m4881c(AbstractC7333p.m15780j(bytes4, bytes5, bytes6, bytes7, bytes8, bytes9));
            JSONArray jSONArray2 = new JSONArray();
            m4880b(chnWatermarkUtil, jSONArray2, "Md", strM4881c3, null, 12);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("Type", "PubKey");
            jSONObject3.put("AlgID", "1.2.840.10045.4.3.2");
            jSONObject3.put("KeyValue", chnWatermarkUtil.getPublicKey());
            jSONArray2.put(jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("Type", "TC260PG");
            jSONObject4.put("Version", "1");
            jSONObject4.put("PubSD", jSONArray2);
            JSONObject jSONObjectPut2 = new JSONObject().put("SecurityData", jSONObject4);
            AbstractC6405j.m14277e(jSONObjectPut2, "put(...)");
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("Label", "1");
            jSONObject5.put("ContentProducer", "001191110000625911349W00000");
            jSONObject5.put("ProduceID", strM19438d);
            jSONObject5.put("ReservedCode1", jSONObjectPut);
            jSONObject5.put("ContentPropagator", "001191110000625911349W00000");
            jSONObject5.put("PropagateID", strM19438d);
            jSONObject5.put("ReservedCode2", jSONObjectPut2);
            boolean zM14274b = AbstractC6405j.m14274b(str, "PNG");
            ChnWatermarkUtil chnWatermarkUtil2 = f8704a;
            if (!zM14274b) {
                if (!AbstractC6405j.m14274b(str, "JPEG")) {
                    f8705b.m4852c("Unsupported Image Format", new Object[0]);
                    return;
                }
                JpegXmpUtil jpegXmpUtil = JpegXmpUtil.f8749a;
                String path3 = file.getPath();
                AbstractC6405j.m14277e(path3, "getPath(...)");
                String string3 = jSONObject5.toString();
                AbstractC6405j.m14277e(string3, "toString(...)");
                jpegXmpUtil.getClass();
                try {
                    AbstractC8915c.f37108a.m2252f0(chnWatermarkUtil.getAIGCSchema(), "TC260");
                    try {
                        c9419f = JpegXmpUtil.m4906a(new FileInputStream(path3));
                    } catch (FileNotFoundException e2) {
                        e2.printStackTrace();
                        c9419f = null;
                    }
                    if (c9419f == null) {
                        c9419f = new C9419f();
                    }
                    c9419f.m18544d(chnWatermarkUtil2.getAIGCSchema(), "AIGC", string3);
                    JpegXmpUtil.m4911f(path3, c9419f);
                    return;
                } catch (Exception e11) {
                    JpegXmpUtil.f8750b.m4852c(AbstractC10177l0.m19440f(e11, "Failed to write XMP data to JPEG file: "), new Object[0]);
                    return;
                }
            }
            PngXmpUtil pngXmpUtil = PngXmpUtil.f8754a;
            String path4 = file.getPath();
            AbstractC6405j.m14277e(path4, "getPath(...)");
            String string4 = jSONObject5.toString();
            AbstractC6405j.m14277e(string4, "toString(...)");
            pngXmpUtil.getClass();
            LoggerBase loggerBase = PngXmpUtil.f8755b;
            try {
                try {
                    File file2 = new File(path4);
                    c9419fM4918f = !file2.exists() ? null : PngXmpUtil.m4918f(AbstractC12102j.m21534d(file2));
                } catch (Exception e12) {
                    loggerBase.m4852c(AbstractC10177l0.m19440f(e12, "Failed to write XMP data to PNG using Adobe XMP Core: "), new Object[0]);
                    throw e12;
                }
            } catch (Exception e13) {
                loggerBase.m4852c("Failed to extract XMP from PNG file: " + e13, new Object[0]);
            }
            if (c9419fM4918f == null) {
                C0726b0 c0726b0 = AbstractC8915c.f37108a;
                c9419fM4918f = new C9419f();
            }
            AbstractC8915c.f37108a.m2252f0(chnWatermarkUtil2.getAIGCSchema(), "TC260");
            c9419fM4918f.m18544d(chnWatermarkUtil2.getAIGCSchema(), "AIGC", string4);
            C10051e c10051e = new C10051e();
            c10051e.m19314e(64, true);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(SpenSettingSelectionInfo.FIND_TYPE_TABLE);
            AbstractC11890t8.m21288a(c9419fM4918f, byteArrayOutputStream2, c10051e);
            try {
                string = byteArrayOutputStream2.toString(c10051e.m19317f());
            } catch (UnsupportedEncodingException unused2) {
                string = byteArrayOutputStream2.toString();
            }
            File file3 = new File(path4);
            byte[] bArrM4921i = PngXmpUtil.m4921i(AbstractC12102j.m21534d(file3));
            AbstractC6405j.m14275c(string);
            byte[] bytes10 = string.getBytes(AbstractC12151a.f46090a);
            AbstractC6405j.m14277e(bytes10, "getBytes(...)");
            AbstractC12102j.m21536f(file3, PngXmpUtil.m4920h(bArrM4921i, bytes10));
            loggerBase.m4850a("XMP data successfully written to PNG file using Adobe XMP Core", new Object[0]);
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC12417gd.m21935a(fileInputStream, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m4880b(ChnWatermarkUtil chnWatermarkUtil, JSONArray jSONArray, String str, String str2, String str3, int i11) throws JSONException {
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        chnWatermarkUtil.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Type", "DS");
        jSONObject.put("AlgID", "1.2.840.10045.4.3.2");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("Type", str);
        if (str3 != null) {
            jSONObject2.put("Start", str3);
        }
        if (str3 != null) {
            jSONObject2.put("Length", (Object) null);
        }
        jSONObject.put("TBSData", jSONObject2);
        jSONObject.put("Signature", str2);
        jSONArray.put(jSONObject);
    }

    /* JADX INFO: renamed from: c */
    public static String m4881c(List list) {
        try {
            Signature signature = Signature.getInstance("SHA256withECDSA");
            signature.initSign(f8706c);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                signature.update((byte[]) it.next());
            }
            byte[] bArrSign = signature.sign();
            AbstractC6405j.m14275c(bArrSign);
            return AbstractC7329l.m15670D(bArrSign, "", new C7540a(0), 30);
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    private final native String getPrivateKey();

    private final native String getPublicKey();

    public final native String getAIGCSchema();
}
