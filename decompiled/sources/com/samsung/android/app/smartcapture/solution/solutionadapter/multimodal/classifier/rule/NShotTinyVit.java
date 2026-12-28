package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule;

import android.content.Context;
import androidx.room.C0624a0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.util.SimilarityUtil;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7336s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12417gd;
import p578y9.AbstractC12453id;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/NShotTinyVit;", "", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class NShotTinyVit {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f17290h = 0;

    /* JADX INFO: renamed from: a */
    public final Context f17291a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17292b;

    /* JADX INFO: renamed from: c */
    public int f17293c;

    /* JADX INFO: renamed from: d */
    public int f17294d;

    /* JADX INFO: renamed from: e */
    public int f17295e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f17296f;

    /* JADX INFO: renamed from: g */
    public final LinkedHashMap f17297g;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/NShotTinyVit$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public NShotTinyVit(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f17291a = context;
        Logger.f13199a.getClass();
        this.f17292b = Logger.Companion.m6513b("NShotTinyVit");
        this.f17296f = new LinkedHashMap();
        this.f17297g = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap m8141a(List targetClasses, List list) {
        int i11;
        Pair pair;
        boolean z9;
        float f11;
        AbstractC6405j.m14278f(targetClasses, "targetClasses");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list.isEmpty()) {
            Iterator it = targetClasses.iterator();
            while (it.hasNext()) {
                linkedHashMap.put((String) it.next(), Float.valueOf(0.0f));
            }
        } else {
            this.f17292b.mo6511c(AbstractC2834b.m8492i("Calculate Top Nshot: ", AbstractC7332o.m15727O(list, ArcCommonLog.TAG_COMMA, null, null, new C0624a0(8, this), 30)), new Object[0]);
            Pair pair2 = (Pair) AbstractC7332o.m15720H(list);
            Iterator it2 = targetClasses.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (((Number) pair2.f28132b).floatValue() <= 0.85d || !AbstractC6405j.m14274b(m8143c(((Number) pair2.f28131a).intValue()), str)) {
                    if (list.isEmpty()) {
                        i11 = 0;
                    } else {
                        Iterator it3 = list.iterator();
                        i11 = 0;
                        while (it3.hasNext()) {
                            if (AbstractC6405j.m14274b(m8143c(((Number) ((Pair) it3.next()).f28131a).intValue()), str) && (i11 = i11 + 1) < 0) {
                                AbstractC7333p.m15784n();
                                throw null;
                            }
                        }
                    }
                    if (i11 >= 3) {
                        f11 = 0.3f;
                    } else {
                        if (!list.isEmpty()) {
                            Iterator it4 = list.iterator();
                            do {
                                if (!it4.hasNext()) {
                                    z9 = false;
                                    break;
                                }
                                pair = (Pair) it4.next();
                                z9 = true;
                            } while (!(((Number) pair.f28132b).floatValue() >= 0.8f && AbstractC6405j.m14274b(m8143c(((Number) pair.f28131a).intValue()), str)));
                        } else {
                            z9 = false;
                            break;
                        }
                        f11 = z9 ? 0.1f : 0.0f;
                    }
                } else {
                    f11 = 0.5f;
                }
                linkedHashMap.put(str, Float.valueOf(f11));
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: b */
    public final List m8142b(float[] queryEmbedding) {
        AbstractC6405j.m14278f(queryEmbedding, "queryEmbedding");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f17297g.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            float[] fArr = (float[]) entry.getValue();
            SimilarityUtil.f17650a.getClass();
            arrayList.add(new Pair(Integer.valueOf(iIntValue), Float.valueOf(SimilarityUtil.m8303a(queryEmbedding, fArr))));
        }
        if (arrayList.size() > 1) {
            AbstractC7336s.m15787q(arrayList, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.NShotTinyVit$findMostSimilar$$inlined$sortByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return AbstractC11726g0.m21021b((Float) ((Pair) obj2).f28132b, (Float) ((Pair) obj).f28132b);
                }
            });
        }
        return AbstractC7332o.m15755q0(arrayList, 5);
    }

    /* JADX INFO: renamed from: c */
    public final String m8143c(int i11) {
        return (String) this.f17296f.get(Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: d */
    public final void m8144d() throws IOException {
        int i11;
        float fPow;
        InputStream inputStreamOpen = this.f17291a.getAssets().open("knn_tflite_class_embeddings_251224.bin");
        AbstractC6405j.m14277e(inputStreamOpen, "open(...)");
        try {
            byte[] bArr = new byte[this.f17295e];
            int i12 = this.f17293c;
            int i13 = 0;
            while (i13 < i12) {
                int i14 = inputStreamOpen.read(bArr);
                if (i14 != this.f17295e) {
                    throw new RuntimeException("Failed to read record " + i13 + ": expected " + this.f17295e + " bytes, got " + i14);
                }
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                byteBufferOrder.getInt();
                int i15 = this.f17294d;
                float[] fArr = new float[i15];
                int i16 = 0;
                while (i16 < i15) {
                    short s5 = byteBufferOrder.getShort();
                    int i17 = 65535 & s5;
                    int i18 = (i17 >> 15) & 1;
                    int i19 = (i17 >> 10) & 31;
                    int i21 = s5 & 1023;
                    if (i19 == 0) {
                        if (i21 == 0) {
                            fPow = i18 == 1 ? -0.0f : 0.0f;
                        } else {
                            i11 = i13;
                            fPow = (i21 / 1024.0f) * ((float) Math.pow(2.0d, -14.0d));
                            if (i18 == 1) {
                                fPow = -fPow;
                            }
                        }
                        fArr[i16] = fPow;
                        i16++;
                        i13 = i11;
                    } else if (i19 != 31) {
                        fPow = Float.intBitsToFloat((i21 << 13) | ((i19 + 112) << 23) | (i18 << 31));
                    } else if (i21 == 0) {
                        fPow = i18 == 1 ? Float.NEGATIVE_INFINITY : Float.POSITIVE_INFINITY;
                    } else {
                        fPow = Float.NaN;
                    }
                    i11 = i13;
                    fArr[i16] = fPow;
                    i16++;
                    i13 = i11;
                }
                int i22 = i13;
                this.f17297g.put(Integer.valueOf(i22), fArr);
                i13 = i22 + 1;
            }
            inputStreamOpen.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(inputStreamOpen, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m8145e() throws JSONException, IOException {
        InputStream inputStreamOpen = this.f17291a.getAssets().open("knn_tflite_class_embeddings_metadata_251224.json");
        AbstractC6405j.m14277e(inputStreamOpen, "open(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, AbstractC12151a.f46090a), SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
        try {
            String strM21966a = AbstractC12453id.m21966a(bufferedReader);
            bufferedReader.close();
            JSONObject jSONObject = new JSONObject(strM21966a);
            this.f17293c = jSONObject.getInt("num_classes");
            this.f17294d = jSONObject.getInt("embedding_dim");
            this.f17295e = jSONObject.getInt("record_size");
            JSONArray jSONArray = jSONObject.getJSONArray("class_names");
            int length = jSONArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                this.f17296f.put(Integer.valueOf(i11), jSONArray.getString(i11));
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(bufferedReader, th2);
                throw th3;
            }
        }
    }
}
