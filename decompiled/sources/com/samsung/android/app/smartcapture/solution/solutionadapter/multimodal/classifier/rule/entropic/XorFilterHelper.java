package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.p064ia.support.C2740a;
import com.samsung.android.vexfwk.sdk.docscan.C3231b;
import gl.C5141b;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kz.AbstractC6466a;
import p032bc.C1096a;
import p257k3.AbstractC6317a;
import p578y9.AbstractC12580pf;

/* JADX INFO: loaded from: classes.dex */
public class XorFilterHelper {

    /* JADX INFO: renamed from: b */
    public static XorFilterHelper f17456b;

    /* JADX INFO: renamed from: c */
    public static final Set f17457c = Set.of((Object[]) new String[]{"france_city", "germany_city", "italy_city", "portugal_city", "poland_city", "spain_city", "poi_pt", "poi_es", "poi_fr", "poi_de", "poi_it", "poi_latin", "location_city", "poi_au", "poi_in", "poi_nz", "poi_ca", "poi_sg", "poi_us", "location_positives", "location_county", "location_positives_ko", "location_city_provinces_ko", "place_types_de", "place_types_en", "place_types_es", "place_types_pl", "place_types_it", "place_types_fr", "place_types_pt"});

    /* JADX INFO: renamed from: a */
    public final ArrayList f17458a = new ArrayList(Collections.nCopies(Category.f17443b.length, null));

    private XorFilterHelper() {
    }

    /* JADX INFO: renamed from: b */
    public static synchronized XorFilterHelper m8211b(Context context, EnumSet enumSet) {
        try {
            if (f17456b == null) {
                f17456b = new XorFilterHelper();
            }
            f17456b.m8214c(context, enumSet);
        } catch (Throwable th2) {
            throw th2;
        }
        return f17456b;
    }

    /* JADX INFO: renamed from: d */
    public static void m8212d(Supplier supplier, int i11, ArrayList arrayList) throws IOException {
        try {
            InputStream inputStream = (InputStream) supplier.get();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(AbstractC6466a.m14373a(inputStream));
                Charset charset = StandardCharsets.UTF_8;
                C1096a c1096a = new C1096a();
                charset.getClass();
                XorFilter xorFilterM8205b = XorFilter.m8205b(byteArrayInputStream, c1096a);
                if (xorFilterM8205b != null) {
                    arrayList.set(i11, xorFilterM8205b);
                }
                inputStream.close();
            } catch (Throwable th2) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (Exception e2) {
            arrayList.set(i11, null);
            Log.m6502b("XorFilterHelper", e2.getMessage());
            throw new IOException("Failed to process XOR filter", e2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m8213a(String str, ArrayList arrayList) {
        ArrayList arrayList2 = this.f17458a;
        AbstractC12580pf.m22117n("XorFilter not initialized properly", arrayList2 != null && arrayList2.size() == Category.f17443b.length);
        ArrayList arrayList3 = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                Integer num = (Integer) Category.f17442a.get(str2);
                if (num == null) {
                    throw new UnsupportedOperationException(AbstractC2834b.m8493j("Category ", str2, " is not valid"));
                }
                String strReplaceAll = !f17457c.contains(str2) ? str.trim().replaceAll("\\s+", "") : str.trim().replaceAll("\\s+", " ");
                if (arrayList2.get(num.intValue()) != null && ((XorFilter) arrayList2.get(num.intValue())).m8206a(strReplaceAll)) {
                    arrayList3.add(str2);
                }
            }
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b0 A[PHI: r1
      0x00b0: PHI (r1v24 long) = (r1v3 long), (r1v3 long), (r1v3 long), (r1v9 long) binds: [B:25:0x00ae, B:29:0x00be, B:31:0x00c4, B:65:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:48:0x014a  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b1  */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x014a, please report this as an issue */
    /* JADX INFO: renamed from: c */
    public final void m8214c(Context context, EnumSet enumSet) throws IOException {
        float f11;
        String strM14170n;
        File file;
        long j11;
        Float fValueOf;
        XorFilterHelper xorFilterHelper = this;
        if (enumSet.stream().allMatch(new C2740a(7, xorFilterHelper))) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AssetManager assets = context.getAssets();
        if (assets == null) {
            return;
        }
        Iterator it = enumSet.iterator();
        while (it.hasNext()) {
            ENTITY_TYPE entity_type = (ENTITY_TYPE) it.next();
            Integer num = (Integer) Category.f17442a.get(entity_type.mo8202a());
            if (num != null) {
                int iIntValue = num.intValue();
                ArrayList arrayList = xorFilterHelper.f17458a;
                if (arrayList.get(iIntValue) == null) {
                    float f12 = context.getSharedPreferences(context.getPackageName() + ".preference", 0).getFloat(BLOOM_VERSION.m8201a(entity_type.mo8202a()), 0.0f);
                    String strMo8202a = entity_type.mo8202a();
                    String strM8204a = RESOURCE_DIRNAME.m8204a(strMo8202a);
                    if (strM8204a == null) {
                        f11 = 0.0f;
                    } else {
                        f11 = 0.0f;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(context.getFilesDir().getAbsolutePath());
                        strM14170n = AbstractC6317a.m14170n(sb2, File.separator, strM8204a, "/");
                        File file2 = new File(strM14170n, strMo8202a);
                        if (!file2.exists() || !file2.isFile()) {
                        }
                        if (strM14170n == null) {
                            j11 = jCurrentTimeMillis;
                            fValueOf = null;
                        } else {
                            file = new File(strM14170n);
                            if (file.isDirectory() || file.listFiles() == null) {
                                j11 = jCurrentTimeMillis;
                                fValueOf = null;
                            } else {
                                File[] fileArrListFiles = file.listFiles();
                                int length = fileArrListFiles.length;
                                int i11 = 0;
                                while (true) {
                                    if (i11 < length) {
                                        File file3 = fileArrListFiles[i11];
                                        if (file3.isFile()) {
                                            j11 = jCurrentTimeMillis;
                                            if (file3.getName().endsWith(".zip")) {
                                                String strM14162f = AbstractC6317a.m14162f(4, 0, file3.getName());
                                                Matcher matcher = Pattern.compile("([0-9]*\\.?[0-9]+)$").matcher(strM14162f);
                                                Log.m6504d("XorFilterHelper", "baseName " + strM14162f);
                                                if (matcher.find()) {
                                                    Log.m6504d("XorFilterHelper", "matcher " + matcher.group(1));
                                                    fValueOf = Float.valueOf(Float.parseFloat(matcher.group(1)));
                                                } else {
                                                    Log.m6504d("XorFilterHelper", "no match");
                                                    fValueOf = null;
                                                }
                                            }
                                        } else {
                                            j11 = jCurrentTimeMillis;
                                        }
                                        i11++;
                                        jCurrentTimeMillis = j11;
                                    } else {
                                        j11 = jCurrentTimeMillis;
                                        fValueOf = null;
                                    }
                                }
                            }
                        }
                        if (f12 != f11) {
                            Log.m6504d("XorFilterHelper", "Entity is ".concat(entity_type.mo8202a()));
                            Log.m6504d("XorFilterHelper", "StoredBloomVersion is " + f12);
                            Log.m6504d("XorFilterHelper", "Resource BloomPath is " + strM14170n);
                            Log.m6504d("XorFilterHelper", "Resource BloomVer is " + fValueOf);
                        }
                        if (strM14170n != null || fValueOf == null || f12 > fValueOf.floatValue()) {
                            Log.m6504d("XorFilterHelper", "Use Asset BloomFilter");
                            m8212d(new C3231b(1, assets, "entropicEngine/".concat(entity_type.mo8202a())), num.intValue(), arrayList);
                        } else {
                            Log.m6504d("XorFilterHelper", "Use Resource BloomFilter");
                            m8212d(new C5141b(strM14170n.concat(entity_type.mo8202a()), 0), num.intValue(), arrayList);
                        }
                        xorFilterHelper = this;
                        jCurrentTimeMillis = j11;
                    }
                    strM14170n = null;
                    if (strM14170n == null) {
                        j11 = jCurrentTimeMillis;
                        fValueOf = null;
                    } else {
                        file = new File(strM14170n);
                        if (file.isDirectory()) {
                            j11 = jCurrentTimeMillis;
                            fValueOf = null;
                        } else {
                            j11 = jCurrentTimeMillis;
                            fValueOf = null;
                        }
                    }
                    if (f12 != f11) {
                        Log.m6504d("XorFilterHelper", "Entity is ".concat(entity_type.mo8202a()));
                        Log.m6504d("XorFilterHelper", "StoredBloomVersion is " + f12);
                        Log.m6504d("XorFilterHelper", "Resource BloomPath is " + strM14170n);
                        Log.m6504d("XorFilterHelper", "Resource BloomVer is " + fValueOf);
                    }
                    if (strM14170n != null) {
                        Log.m6504d("XorFilterHelper", "Use Asset BloomFilter");
                        m8212d(new C3231b(1, assets, "entropicEngine/".concat(entity_type.mo8202a())), num.intValue(), arrayList);
                    } else {
                        Log.m6504d("XorFilterHelper", "Use Asset BloomFilter");
                        m8212d(new C3231b(1, assets, "entropicEngine/".concat(entity_type.mo8202a())), num.intValue(), arrayList);
                    }
                    xorFilterHelper = this;
                    jCurrentTimeMillis = j11;
                }
            }
        }
        Log.m6504d("XorFilterHelper", "Filter Loaded, time taken " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
    }
}
