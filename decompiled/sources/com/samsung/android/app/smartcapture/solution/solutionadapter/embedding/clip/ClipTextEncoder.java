package com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.provisioning.resource.data.ResourceItem;
import com.samsung.android.app.smartcapture.solution.provisioning.resource.resourceInfo;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.encoder.TextEncoder;
import com.samsung.android.app.smartcapture.solution.util.TFLiteModelInfo;
import com.samsung.android.app.smartcapture.solution.util.TFLiteModelLoader;
import com.samsung.android.app.smartcapture.solution.util.TokenizerLoader;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import ne.C7540a;
import org.tensorflow.lite.Interpreter;
import p474u9.AbstractC10177l0;
import p534wx.C11560h;
import p566xx.AbstractC12165o;
import p566xx.C12161k;
import p566xx.C12163m;
import p566xx.InterfaceC12160j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/embedding/clip/ClipTextEncoder;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/embedding/encoder/TextEncoder;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ClipTextEncoder implements TextEncoder {

    /* JADX INFO: renamed from: a */
    public final Context f17050a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17051b;

    /* JADX INFO: renamed from: c */
    public Interpreter f17052c;

    /* JADX INFO: renamed from: d */
    public final int f17053d;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/embedding/clip/ClipTextEncoder$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ClipTextEncoder(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f17050a = context;
        Logger.f13199a.getClass();
        this.f17051b = Logger.Companion.m6513b("ClipTextEncoder");
        this.f17053d = 77;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.encoder.TextEncoder
    /* JADX INFO: renamed from: a */
    public final List mo8093a(ArrayList arrayList) {
        try {
            Interpreter interpreter = this.f17052c;
            if (interpreter == null) {
                AbstractC6405j.m14283k("interpreter");
                throw null;
            }
            int i11 = interpreter.m17010d().mo17023a()[1];
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ByteBuffer byteBufferM8096d = m8096d((String) it.next());
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i11 * 4);
                byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
                Interpreter interpreter2 = this.f17052c;
                if (interpreter2 == null) {
                    AbstractC6405j.m14283k("interpreter");
                    throw null;
                }
                interpreter2.m17011e(byteBufferM8096d, byteBufferAllocateDirect);
                float[] fArr = new float[i11];
                byteBufferAllocateDirect.rewind();
                byteBufferAllocateDirect.asFloatBuffer().get(fArr);
                arrayList2.add(fArr);
            }
            return arrayList2;
        } catch (Exception e2) {
            this.f17051b.mo6510b(AbstractC2834b.m8492i("Error running text inference: ", e2.getMessage()), new Object[0]);
            return C7339v.f30921a;
        }
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.encoder.TextEncoder
    /* JADX INFO: renamed from: b */
    public final float[] mo8094b(String text) {
        AbstractC6405j.m14278f(text, "text");
        try {
            Interpreter interpreter = this.f17052c;
            if (interpreter == null) {
                AbstractC6405j.m14283k("interpreter");
                throw null;
            }
            int i11 = interpreter.m17010d().mo17023a()[1];
            ByteBuffer byteBufferM8096d = m8096d(text);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i11 * 4);
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
            Interpreter interpreter2 = this.f17052c;
            if (interpreter2 == null) {
                AbstractC6405j.m14283k("interpreter");
                throw null;
            }
            interpreter2.m17011e(byteBufferM8096d, byteBufferAllocateDirect);
            float[] fArr = new float[i11];
            byteBufferAllocateDirect.rewind();
            byteBufferAllocateDirect.asFloatBuffer().get(fArr);
            return fArr;
        } catch (Exception e2) {
            this.f17051b.mo6510b(AbstractC2834b.m8492i("Error running text inference: ", e2.getMessage()), new Object[0]);
            return new float[0];
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: c */
    public final void m8095c() {
        Context context = this.f17050a;
        try {
            String absolutePath = context.getFilesDir().getAbsolutePath();
            resourceInfo.f16931a.getClass();
            ResourceItem resourceItem = (ResourceItem) resourceInfo.f16933c.get("text");
            String path = new File(absolutePath, String.valueOf(resourceItem != null ? resourceItem.f16928c : null)).getPath();
            TFLiteModelInfo tFLiteModelInfo = TFLiteModelInfo.TinyCLipTextEncoder;
            if (!tFLiteModelInfo.getIsResource() || !FileUtils.m6414p(path)) {
                throw new IllegalArgumentException("Model & vocab file not found");
            }
            TFLiteModelLoader tFLiteModelLoader = TFLiteModelLoader.f17651a;
            String path2 = new File(path, tFLiteModelInfo.getModelName()).getPath();
            AbstractC6405j.m14277e(path2, "getPath(...)");
            boolean isResource = tFLiteModelInfo.getIsResource();
            tFLiteModelLoader.getClass();
            this.f17052c = TFLiteModelLoader.m8306a(context, path2, true, isResource);
            TokenizerLoader tokenizerLoader = TokenizerLoader.f17666a;
            String path3 = new File(path, "tokenizer.json").getPath();
            AbstractC6405j.m14277e(path3, "getPath(...)");
            String path4 = new File(path, "vocab.json").getPath();
            AbstractC6405j.m14277e(path4, "getPath(...)");
            String path5 = new File(path, "tokenizer_config.json").getPath();
            AbstractC6405j.m14277e(path5, "getPath(...)");
            tokenizerLoader.getClass();
            TokenizerLoader.m8312e(context, path3, path4, path5);
        } catch (Exception e2) {
            this.f17051b.mo6510b(AbstractC2834b.m8492i("Error loading CLIPTextEncoder model: ", e2.getMessage()), new Object[0]);
        }
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.encoder.TextEncoder
    public final void close() throws IOException {
        Interpreter interpreter = this.f17052c;
        if (interpreter != null) {
            interpreter.m17013j();
            Interpreter interpreter2 = this.f17052c;
            if (interpreter2 == null) {
                AbstractC6405j.m14283k("interpreter");
                throw null;
            }
            interpreter2.close();
            this.f17051b.mo6511c("ClipTextEncoder closed.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: d */
    public final ByteBuffer m8096d(String text) {
        Object next;
        Iterable iterableM15779i;
        TokenizerLoader.f17666a.getClass();
        AbstractC6405j.m14278f(text, "text");
        String lowerCase = text.toLowerCase(Locale.ROOT);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        List listM21660O = AbstractC12165o.m21660O(lowerCase, new char[]{' '});
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listM21660O) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList<String> arrayList2 = new ArrayList();
        for (String str : arrayList) {
            Charset charset = StandardCharsets.UTF_8;
            arrayList2.add(AbstractC7329l.m15670D(AbstractC8471a.m17564y(charset, "UTF_8", str, charset, "getBytes(...)"), "", new C7540a(18), 30));
        }
        ArrayList<String> arrayList3 = new ArrayList();
        int i11 = 0;
        for (String str2 : arrayList2) {
            C12163m c12163m = TokenizerLoader.f17682q;
            if (c12163m == null) {
                AbstractC6405j.m14283k("currentPreTokenizerPattern");
                throw null;
            }
            C11560h c11560h = new C11560h(C12163m.m21639c(c12163m, str2));
            while (c11560h.hasNext()) {
                C12161k c12161k = (C12161k) ((InterfaceC12160j) c11560h.next());
                if (c12161k.m21636b().f25222a > i11) {
                    String strSubstring = str2.substring(i11, c12161k.m21636b().f25222a);
                    AbstractC6405j.m14277e(strSubstring, "substring(...)");
                    arrayList3.add(strSubstring);
                }
                arrayList3.add(c12161k.m21637c());
                i11 = c12161k.m21636b().f25223b + 1;
            }
            if (i11 < str2.length()) {
                String strSubstring2 = str2.substring(i11);
                AbstractC6405j.m14277e(strSubstring2, "substring(...)");
                arrayList3.add(strSubstring2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (String str3 : arrayList3) {
            String strM19441g = AbstractC10177l0.m19441g(str3, "</w>");
            LinkedHashMap linkedHashMap = TokenizerLoader.f17685t;
            if (linkedHashMap.containsKey(strM19441g)) {
                Object obj2 = linkedHashMap.get(strM19441g);
                AbstractC6405j.m14275c(obj2);
                iterableM15779i = (List) obj2;
            } else if (TokenizerLoader.m8311d().containsKey(strM19441g)) {
                linkedHashMap.put(strM19441g, AbstractC7333p.m15779i(strM19441g));
                iterableM15779i = AbstractC7333p.m15779i(strM19441g);
            } else {
                ArrayList arrayList5 = new ArrayList(str3.length());
                for (int i12 = 0; i12 < str3.length(); i12++) {
                    arrayList5.add(String.valueOf(str3.charAt(i12)));
                }
                ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(arrayList5);
                if (arrayListM15766x0.isEmpty()) {
                    iterableM15779i = C7339v.f30921a;
                } else {
                    arrayListM15766x0.set(arrayListM15766x0.size() - 1, AbstractC7332o.m15729Q(arrayListM15766x0) + "</w>");
                    Set setM8309b = TokenizerLoader.m8309b(arrayListM15766x0);
                    while (true) {
                        Iterator it = setM8309b.iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                Pair pair = (Pair) next;
                                Map map = TokenizerLoader.f17670e;
                                if (map == null) {
                                    AbstractC6405j.m14283k("merges");
                                    throw null;
                                }
                                Integer num = (Integer) map.get(pair);
                                int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
                                do {
                                    Object next2 = it.next();
                                    Pair pair2 = (Pair) next2;
                                    Map map2 = TokenizerLoader.f17670e;
                                    if (map2 == null) {
                                        AbstractC6405j.m14283k("merges");
                                        throw null;
                                    }
                                    Integer num2 = (Integer) map2.get(pair2);
                                    int iIntValue2 = num2 != null ? num2.intValue() : Integer.MAX_VALUE;
                                    if (iIntValue > iIntValue2) {
                                        next = next2;
                                        iIntValue = iIntValue2;
                                    }
                                } while (it.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        Pair pair3 = (Pair) next;
                        if (pair3 == null) {
                            break;
                        }
                        Map map3 = TokenizerLoader.f17670e;
                        if (map3 == null) {
                            AbstractC6405j.m14283k("merges");
                            throw null;
                        }
                        if (!map3.containsKey(pair3)) {
                            break;
                        }
                        String str4 = (String) pair3.f28131a;
                        String str5 = (String) pair3.f28132b;
                        ArrayList arrayList6 = new ArrayList();
                        int i13 = 0;
                        while (i13 < arrayListM15766x0.size()) {
                            int size = arrayListM15766x0.size();
                            int i14 = i13;
                            while (true) {
                                if (i14 >= size) {
                                    i14 = -1;
                                    break;
                                }
                                if (AbstractC6405j.m14274b(arrayListM15766x0.get(i14), str4)) {
                                    break;
                                }
                                i14++;
                            }
                            if (i14 != -1 && i14 < arrayListM15766x0.size() - 1 && AbstractC6405j.m14274b(arrayListM15766x0.get(i14 + 1), str5)) {
                                arrayList6.addAll(arrayListM15766x0.subList(i13, i14));
                                arrayList6.add(str4 + str5);
                                i13 = i14 + 2;
                            } else {
                                if (i14 == -1) {
                                    arrayList6.addAll(arrayListM15766x0.subList(i13, arrayListM15766x0.size()));
                                    break;
                                }
                                int i15 = i14 + 1;
                                arrayList6.addAll(arrayListM15766x0.subList(i13, i15));
                                i13 = i15;
                            }
                        }
                        if (arrayList6.size() == 1) {
                            arrayListM15766x0 = arrayList6;
                            break;
                        }
                        setM8309b = TokenizerLoader.m8309b(arrayList6);
                        arrayListM15766x0 = arrayList6;
                    }
                    linkedHashMap.put(str3, arrayListM15766x0);
                    iterableM15779i = arrayListM15766x0;
                }
            }
            AbstractC7337t.m15788r(arrayList4, iterableM15779i);
        }
        ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(arrayList4, 10));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            Integer num3 = (Integer) TokenizerLoader.m8311d().get((String) it2.next());
            arrayList7.add(Integer.valueOf(num3 != null ? num3.intValue() : TokenizerLoader.f17680o));
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj3 : arrayList7) {
            int iIntValue3 = ((Number) obj3).intValue();
            if (iIntValue3 > 0 && iIntValue3 < TokenizerLoader.m8311d().size()) {
                arrayList8.add(obj3);
            }
        }
        int i16 = TokenizerLoader.m8310c().f17659d - 2;
        int size2 = arrayList8.size();
        List listM15755q0 = arrayList8;
        if (size2 > i16) {
            listM15755q0 = AbstractC7332o.m15755q0(arrayList8, i16);
        }
        ArrayList arrayListM15782l = AbstractC7333p.m15782l(Integer.valueOf(TokenizerLoader.f17678m));
        arrayListM15782l.addAll(listM15755q0);
        arrayListM15782l.add(Integer.valueOf(TokenizerLoader.f17679n));
        int size3 = arrayListM15782l.size();
        List list = arrayListM15782l;
        if (size3 > TokenizerLoader.m8310c().f17659d) {
            List listM15755q1 = AbstractC7332o.m15755q0(arrayListM15782l, TokenizerLoader.m8310c().f17659d);
            int iIntValue4 = ((Number) AbstractC7332o.m15729Q(listM15755q1)).intValue();
            list = listM15755q1;
            if (iIntValue4 != TokenizerLoader.f17679n) {
                AbstractC6419x.m14297b(listM15755q1).set(TokenizerLoader.m8310c().f17659d - 1, Integer.valueOf(TokenizerLoader.f17679n));
                list = listM15755q1;
            }
        }
        int[] iArrM15760u0 = AbstractC7332o.m15760u0(list);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f17053d * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        IntBuffer intBufferAsIntBuffer = byteBufferAllocateDirect.asIntBuffer();
        AbstractC6405j.m14277e(intBufferAsIntBuffer, "asIntBuffer(...)");
        intBufferAsIntBuffer.put(iArrM15760u0);
        byteBufferAllocateDirect.rewind();
        return byteBufferAllocateDirect;
    }
}
