package com.samsung.android.app.smartcapture.baseutil.textextraction;

import android.graphics.Rect;
import android.util.Patterns;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.baseutil.image.RectUtils;
import com.samsung.android.p064ia.support.C2740a;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import dj.C3997a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7328k;
import mu.C7339v;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/textextraction/OcrDataUtils;", "", "<init>", "()V", "Sentence", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OcrDataUtils {

    /* JADX INFO: renamed from: a */
    public static final OcrDataUtils f13439a = new OcrDataUtils();

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/textextraction/OcrDataUtils$Sentence;", "", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Sentence {

        /* JADX INFO: renamed from: a */
        public String f13440a;

        /* JADX INFO: renamed from: b */
        public ArrayList f13441b;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Sentence)) {
                return false;
            }
            Sentence sentence = (Sentence) obj;
            return AbstractC6405j.m14274b(this.f13440a, sentence.f13440a) && AbstractC6405j.m14274b(this.f13441b, sentence.f13441b);
        }

        public final int hashCode() {
            return this.f13441b.hashCode() + (this.f13440a.hashCode() * 31);
        }

        public final String toString() {
            return "Sentence(string=" + this.f13440a + ", rectList=" + this.f13441b + ")";
        }
    }

    private OcrDataUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static List m6707a(OcrData ocrData) {
        AbstractC6405j.m14278f(ocrData, "ocrData");
        if (ocrData.getBlockList().isEmpty()) {
            return C7339v.f30921a;
        }
        ArrayList<OcrData.BlockInfo> arrayListM15766x0 = AbstractC7332o.m15766x0(ocrData.getBlockList());
        if (!arrayListM15766x0.isEmpty()) {
            for (OcrData.BlockInfo blockInfo : arrayListM15766x0) {
                String lowerCase = blockInfo.toString().toLowerCase(Locale.ROOT);
                AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
                Pattern patternCompile = Pattern.compile("\\d{1,2}:\\d{2}(?:\\s?[ap]m)?");
                AbstractC6405j.m14277e(patternCompile, "compile(...)");
                boolean zFind = patternCompile.matcher(lowerCase).find();
                Pattern patternCompile2 = Pattern.compile("\\d+%");
                AbstractC6405j.m14277e(patternCompile2, "compile(...)");
                boolean zFind2 = patternCompile2.matcher(lowerCase).find();
                Pattern patternCompile3 = Pattern.compile("\\b(5g|lte|4g|3g|e|hspa)\\b");
                AbstractC6405j.m14277e(patternCompile3, "compile(...)");
                boolean zFind3 = patternCompile3.matcher(lowerCase).find();
                f13439a.getClass();
                if (blockInfo.getRect().bottom < 120 && (zFind || zFind2 || zFind3)) {
                    arrayListM15766x0.removeIf(new C2740a(5, new C3341b0(8)));
                    break;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListM15766x0.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, ((OcrData.BlockInfo) it.next()).getLineList());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbstractC7337t.m15788r(arrayList2, ((OcrData.LineInfo) it2.next()).getWordList());
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            AbstractC7337t.m15788r(arrayList3, ((OcrData.WordInfo) it3.next()).getCharList());
        }
        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList3, 10));
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            arrayList4.add(Integer.valueOf(((OcrData.CharInfo) it4.next()).getRect().height()));
        }
        float fM15769z = (float) AbstractC7332o.m15769z(arrayList4);
        ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(arrayList4, 10));
        Iterator it5 = arrayList4.iterator();
        while (it5.hasNext()) {
            arrayList5.add(Double.valueOf(Math.pow(((Number) it5.next()).intValue() - fM15769z, 2.0d)));
        }
        Iterator it6 = arrayList5.iterator();
        double dDoubleValue = 0.0d;
        int i11 = 0;
        while (it6.hasNext()) {
            dDoubleValue += ((Number) it6.next()).doubleValue();
            i11++;
            if (i11 < 0) {
                AbstractC7333p.m15784n();
                throw null;
            }
        }
        arrayListM15766x0.removeIf(new C2740a(6, new C3997a(((double) fM15769z) - (1.0d * ((double) ((float) Math.sqrt((float) (i11 == 0 ? Double.NaN : dDoubleValue / ((double) i11)))))))));
        return arrayListM15766x0;
    }

    /* JADX INFO: renamed from: b */
    public static String m6708b(OcrData ocrData) {
        AbstractC6405j.m14278f(ocrData, "ocrData");
        return AbstractC7332o.m15727O(AbstractC7332o.m15754p0(m6707a(ocrData), new Comparator() { // from class: com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils$findEssentialText$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC11726g0.m21021b(Integer.valueOf(((OcrData.BlockInfo) obj).getRect().top), Integer.valueOf(((OcrData.BlockInfo) obj2).getRect().top));
            }
        }), "\n", null, null, new C3341b0(7), 30);
    }

    /* JADX INFO: renamed from: c */
    public static ArrayList m6709c(OcrData.BlockInfo block) {
        Iterable<List> iterable;
        AbstractC6405j.m14278f(block, "block");
        C7328k c7328k = new C7328k();
        Iterator<T> it = block.getLineList().iterator();
        while (it.hasNext()) {
            c7328k.addAll(((OcrData.LineInfo) it.next()).getWordList());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Pattern patternCompile = Pattern.compile(".*([!?.]|\\.{3})$");
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        while (!c7328k.isEmpty()) {
            OcrData.WordInfo wordInfo = (OcrData.WordInfo) c7328k.removeFirst();
            arrayList.add(wordInfo);
            String input = wordInfo.toString();
            AbstractC6405j.m14278f(input, "input");
            boolean zMatches = patternCompile.matcher(input).matches();
            boolean zIsEmpty = c7328k.isEmpty();
            if (zMatches || zIsEmpty) {
                String string = AbstractC7332o.m15727O(arrayList, " ", null, null, new C3341b0(6), 30);
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((OcrData.WordInfo) it2.next()).getRect());
                }
                if (!arrayList3.isEmpty()) {
                    float fHeight = ((Rect) AbstractC7332o.m15720H(arrayList3)).height() / 10.0f;
                    if (arrayList3.isEmpty()) {
                        iterable = C7339v.f30921a;
                    } else {
                        List listM15754p0 = AbstractC7332o.m15754p0(arrayList3, new Comparator() { // from class: com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils$sortByCenterY$$inlined$sortedBy$1
                            @Override // java.util.Comparator
                            public final int compare(Object obj, Object obj2) {
                                return AbstractC11726g0.m21021b(Integer.valueOf(((Rect) obj).centerY()), Integer.valueOf(((Rect) obj2).centerY()));
                            }
                        });
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(listM15754p0.get(0));
                        int size = listM15754p0.size();
                        for (int i11 = 1; i11 < size; i11++) {
                            Rect rect = (Rect) listM15754p0.get(i11);
                            if (Math.abs(rect.centerY() - ((Rect) arrayList5.get(0)).centerY()) <= fHeight) {
                                arrayList5.add(rect);
                            } else {
                                arrayList4.add(arrayList5);
                                arrayList5 = new ArrayList();
                                arrayList5.add(rect);
                            }
                        }
                        arrayList4.add(arrayList5);
                        iterable = arrayList4;
                    }
                    ArrayList arrayList6 = new ArrayList();
                    for (List list : iterable) {
                        RectUtils.f13146a.getClass();
                        arrayList6.add(RectUtils.m6482b(list));
                    }
                    AbstractC6405j.m14278f(string, "string");
                    Sentence sentence = new Sentence();
                    sentence.f13440a = string;
                    sentence.f13441b = arrayList6;
                    arrayList2.add(sentence);
                }
                arrayList.clear();
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02d9 A[EDGE_INSN: B:102:0x02d9->B:94:0x02d9 BREAK  A[LOOP:0: B:3:0x0040->B:92:0x02cb, LOOP_LABEL: LOOP:0: B:3:0x0040->B:92:0x02cb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x021e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0225  */
    /* JADX WARN: Code duplicated, block: B:65:0x022b  */
    /* JADX WARN: Code duplicated, block: B:66:0x022f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0243  */
    /* JADX WARN: Code duplicated, block: B:87:0x02a8  */
    /* JADX INFO: renamed from: d */
    public static String m6710d(TextData textData, String selectedText) {
        boolean z9;
        String string;
        int i11;
        String string2;
        OcrData.LineInfo lineInfo;
        String string3;
        OcrData.LineInfo lineInfo2;
        String str;
        int i12;
        String strM19441g;
        String string4;
        TextData textData2 = textData;
        AbstractC6405j.m14278f(textData2, "textData");
        AbstractC6405j.m14278f(selectedText, "selectedText");
        List listM21661P = AbstractC12165o.m21661P(selectedText, new String[]{"\n"}, 6);
        int size = listM21661P.size();
        String str2 = (String) listM21661P.get(0);
        String str3 = (String) listM21661P.get(AbstractC7333p.m15778h(listM21661P));
        int size2 = textData2.getOcrData().getBlockList().size();
        int i13 = 0;
        int i14 = 0;
        String strM19441g2 = "";
        boolean z11 = true;
        loop0: while (true) {
            if (i13 >= size2) {
                strM19441g2 = "";
                break;
            }
            OcrData.BlockInfo blockInfo = textData2.getOcrData().getBlockList().get(i13);
            Rect rect = blockInfo.getRect();
            int size3 = blockInfo.getLineList().size();
            int i15 = 0;
            while (i15 < size3) {
                while (true) {
                    z9 = true;
                    if (!z11) {
                        break;
                    }
                    if (i15 >= size3 || m6711e(blockInfo.getLineList().get(i15).toString(), listM21661P)) {
                        z9 = true;
                        break;
                    }
                    i15++;
                }
                if (z11 == z9 && i15 < size3 && m6711e(blockInfo.getLineList().get(i15).toString(), listM21661P)) {
                    z11 = false;
                }
                if (i15 >= size3) {
                    break;
                }
                int i16 = size3 - 1;
                if (i15 != i16) {
                    listM21661P = listM21661P;
                    str2 = str2;
                    if (Patterns.WEB_URL.matcher(blockInfo.getLineList().get(i15).getWordList().get(AbstractC7333p.m15778h(blockInfo.getLineList().get(i15).getWordList())).toString()).matches()) {
                        if (i14 == 0) {
                            string4 = str2;
                        } else {
                            string4 = i14 == size + (-1) ? str3 : blockInfo.getLineList().get(i15).toString();
                        }
                        strM19441g2 = AbstractC10177l0.m19441g(strM19441g2, string4);
                        i14++;
                        if (i14 == size) {
                            break loop0;
                        }
                        if (i15 >= i16 || blockInfo.getLineList().get(i15 + 1).getWordList().size() != 1) {
                            i15++;
                        } else {
                            while (i15 < i16) {
                                int i17 = i15 + 1;
                                if (blockInfo.getLineList().get(i17).getWordList().size() != 1) {
                                    break;
                                }
                                strM19441g2 = AbstractC10177l0.m19441g(strM19441g2, i14 == size + (-1) ? str3 : blockInfo.getLineList().get(i17).toString());
                                i14++;
                                if (i14 == size) {
                                    break loop0;
                                }
                                i15 = i17;
                            }
                            i15++;
                        }
                        if (i15 < i16) {
                            OcrData.LineInfo lineInfo3 = blockInfo.getLineList().get(i15);
                            OcrData.WordInfo wordInfo = lineInfo3.getWordList().get(AbstractC7333p.m15778h(lineInfo3.getWordList()));
                            double dAbs = ((double) Math.abs(wordInfo.getRect().right - rect.right)) - (((double) wordInfo.getRect().width()) / ((double) wordInfo.toString().length()));
                            i11 = i15 + 1;
                            OcrData.WordInfo wordInfo2 = blockInfo.getLineList().get(i11).getWordList().get(0);
                            int iAbs = Math.abs(wordInfo2.getRect().left - wordInfo2.getRect().right);
                            string2 = wordInfo.getCharList().get(wordInfo.getCharList().size() - 1).toString();
                            lineInfo = blockInfo.getLineList().get(i11);
                            string3 = lineInfo3.toString();
                            if (i14 == 0) {
                                lineInfo2 = lineInfo;
                                str = str2;
                            } else {
                                lineInfo2 = lineInfo;
                                if (i14 == size - 1) {
                                    str = str3;
                                } else {
                                    str = string3;
                                }
                            }
                            if (AbstractC6405j.m14274b(string2, "-")) {
                                i12 = i11;
                                strM19441g = AbstractC10177l0.m19441g(strM19441g2, str);
                            } else {
                                i12 = i11;
                                strM19441g = AbstractC10177l0.m19441g(strM19441g2, str);
                            }
                            strM19441g2 = strM19441g;
                            i14++;
                            if (i14 == size) {
                                break loop0;
                                break loop0;
                            }
                            rect = rect;
                            i15 = i12;
                        }
                    } else if (i15 < i16) {
                        OcrData.LineInfo lineInfo4 = blockInfo.getLineList().get(i15);
                        OcrData.WordInfo wordInfo3 = lineInfo4.getWordList().get(AbstractC7333p.m15778h(lineInfo4.getWordList()));
                        double dAbs2 = ((double) Math.abs(wordInfo3.getRect().right - rect.right)) - (((double) wordInfo3.getRect().width()) / ((double) wordInfo3.toString().length()));
                        i11 = i15 + 1;
                        OcrData.WordInfo wordInfo4 = blockInfo.getLineList().get(i11).getWordList().get(0);
                        int iAbs2 = Math.abs(wordInfo4.getRect().left - wordInfo4.getRect().right);
                        string2 = wordInfo3.getCharList().get(wordInfo3.getCharList().size() - 1).toString();
                        lineInfo = blockInfo.getLineList().get(i11);
                        string3 = lineInfo4.toString();
                        if (i14 == 0) {
                            lineInfo2 = lineInfo;
                            str = str2;
                        } else {
                            lineInfo2 = lineInfo;
                            if (i14 == size - 1) {
                                str = str3;
                            } else {
                                str = string3;
                            }
                        }
                        if (AbstractC6405j.m14274b(string2, "-") || AbstractC6405j.m14274b(string2, "/")) {
                            i12 = i11;
                            strM19441g = AbstractC10177l0.m19441g(strM19441g2, str);
                        } else {
                            if (dAbs2 <= iAbs2) {
                                String input = lineInfo4.toString();
                                Pattern patternCompile = Pattern.compile("^\\s*([^\\s:=][^:=]*?)\\s*[:=]\\s*(.+)$");
                                i12 = i11;
                                AbstractC6405j.m14277e(patternCompile, "compile(...)");
                                AbstractC6405j.m14278f(input, "input");
                                if (patternCompile.matcher(input).matches()) {
                                    String input2 = lineInfo2.toString();
                                    Pattern patternCompile2 = Pattern.compile("^\\s*([^\\s:=][^:=]*?)\\s*[:=]\\s*(.+)$");
                                    AbstractC6405j.m14277e(patternCompile2, "compile(...)");
                                    AbstractC6405j.m14278f(input2, "input");
                                    if (patternCompile2.matcher(input2).matches()) {
                                    }
                                }
                                strM19441g = AbstractC10177l0.m19441g(AbstractC10177l0.m19441g(strM19441g2, str), " ");
                            } else {
                                i12 = i11;
                            }
                            strM19441g = AbstractC10177l0.m19441g(AbstractC10177l0.m19441g(strM19441g2, str), "\n");
                        }
                        strM19441g2 = strM19441g;
                        i14++;
                        if (i14 == size) {
                            break loop0;
                        }
                        rect = rect;
                        i15 = i12;
                    }
                } else {
                    if (i14 == 0) {
                        string = str2;
                    } else {
                        string = i14 == size + (-1) ? str3 : blockInfo.getLineList().get(i15).toString();
                    }
                    strM19441g2 = AbstractC10177l0.m19441g(strM19441g2, string);
                    i14++;
                    if (i14 != size) {
                        break;
                    }
                    break;
                }
            }
            List list = listM21661P;
            String str4 = str2;
            if (!AbstractC6405j.m14274b(strM19441g2, "")) {
                strM19441g2 = AbstractC10177l0.m19441g(strM19441g2, "\n");
            }
            i13++;
            textData2 = textData;
            listM21661P = list;
            str2 = str4;
        }
        return AbstractC6405j.m14274b(strM19441g2, "") ? selectedText : strM19441g2;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m6711e(String str, List list) {
        String str2 = (String) list.get(0);
        if (str.length() >= str2.length()) {
            String strSubstring = str.substring(str.length() - str2.length());
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            if (strSubstring.equals(str2)) {
                return true;
            }
        }
        return false;
    }
}
