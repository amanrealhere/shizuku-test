package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.ENTITY_TYPE;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.model.Block;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.model.TextInfo;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import dj.C3999c;
import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p096dl.C4003a;
import p200hv.C5479h;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11346v1;
import p534wx.AbstractC11564l;
import p534wx.C11560h;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p566xx.C12161k;
import p566xx.C12163m;
import p566xx.EnumC12164n;
import p566xx.InterfaceC12160j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorKO;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractor;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CouponExtractorKO extends CouponExtractor {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f17345f = 0;

    /* JADX INFO: renamed from: e */
    public final CouponRule f17346e;

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorKO$Companion;", "", "<init>", "()V", "TAG", "", "DEFAULT_COUPON_NAME", "COUPON_NAME_MINIMUM_BYTE_LENGTH", "", "MAXIMUM_DISTANCE_RANGE_EXPIRY_DATE", "SAME_OCR_TEXT_BLOCK_HEIGHT_THRESHOLD_RATIO", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public CouponExtractorKO(CouponRule couponRule) {
        this.f17346e = couponRule;
    }

    /* JADX INFO: renamed from: i */
    public static String m8163i(ArrayList arrayList) {
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    return null;
                }
                return m8165k((String) arrayList.get(0), (String) arrayList.get(1), (String) arrayList.get(2));
            }
            String strM8165k = m8165k(String.valueOf(Year.now().getValue()), (String) arrayList.get(0), (String) arrayList.get(1));
            if (strM8165k != null) {
                return AbstractC12165o.m21657L(0, 4, strM8165k, "0000").toString();
            }
            return null;
        }
        String str = (String) AbstractC7332o.m15720H(arrayList);
        if (((String) AbstractC7332o.m15720H(arrayList)).length() != 8) {
            return null;
        }
        String strSubstring = str.substring(0, 4);
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(4, 6);
        AbstractC6405j.m14277e(strSubstring2, "substring(...)");
        String strSubstring3 = str.substring(6, 8);
        AbstractC6405j.m14277e(strSubstring3, "substring(...)");
        return m8165k(strSubstring, strSubstring2, strSubstring3);
    }

    /* JADX INFO: renamed from: j */
    public static String m8164j(String input, boolean z9) {
        Pattern patternCompile = Pattern.compile(z9 ? "(^[^a-zA-Z가-힣0-9\\(\\)\\[\\]]+|[^a-zA-Z가-힣0-9\\(\\)\\[\\]\\%\"]+$)" : "[^a-zA-Z0-9가-힣]");
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        AbstractC6405j.m14278f(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll(" ");
        AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
        String input2 = AbstractC12165o.m21669X(strReplaceAll).toString();
        Pattern patternCompile2 = Pattern.compile("\\r\\n|\\r|\\n|\\n\\r");
        AbstractC6405j.m14277e(patternCompile2, "compile(...)");
        AbstractC6405j.m14278f(input2, "input");
        String strReplaceAll2 = patternCompile2.matcher(input2).replaceAll("");
        AbstractC6405j.m14277e(strReplaceAll2, "replaceAll(...)");
        return AbstractC12172v.m21691l(strReplaceAll2, "  ", " ", false);
    }

    /* JADX INFO: renamed from: k */
    public static String m8165k(String str, String str2, String str3) {
        try {
            if (str2.length() != 2) {
                str2 = "0".concat(str2);
            }
            if (str3.length() != 2) {
                str3 = "0".concat(str3);
            }
            return LocalDate.parse(str + str2 + str3, DateTimeFormatter.ofPattern((str.length() == 4 ? "yyyy" : "yy").concat("MMdd"))).format(DateTimeFormatter.ISO_LOCAL_DATE);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static ArrayList m8166l(String str) {
        List listM21661P = AbstractC12165o.m21661P(AbstractC10177l0.m19443i("[^0-9]", "compile(...)", AbstractC12172v.m21691l(str, " ", "", false), " ", "replaceAll(...)"), new String[]{" "}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM21661P.iterator();
        while (it.hasNext()) {
            String string = AbstractC12165o.m21669X((String) it.next()).toString();
            if (string.length() == 0) {
                string = null;
            }
            if (string != null) {
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public static String m8167m(String input) {
        Pattern patternCompile = Pattern.compile("((\\([\\s0-9a-zA-Z가-힣]+\\))|(\\[[\\s0-9a-zA-Z가-힣]+\\]))");
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        AbstractC6405j.m14278f(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("");
        AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
        return AbstractC12165o.m21669X(strReplaceAll).toString();
    }

    /* JADX WARN: Code duplicated, block: B:120:0x030b  */
    /* JADX WARN: Code duplicated, block: B:123:0x032e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0344  */
    /* JADX WARN: Code duplicated, block: B:127:0x034f  */
    /* JADX WARN: Code duplicated, block: B:136:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:138:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:140:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:142:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:145:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:164:0x0449  */
    /* JADX WARN: Code duplicated, block: B:306:0x07e9 A[PHI: r51
      0x07e9: PHI (r51v8 java.util.ArrayList) = (r51v5 java.util.ArrayList), (r51v13 java.util.ArrayList) binds: [B:284:0x078b, B:299:0x07d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:354:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:363:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:440:0x0a8b  */
    /* JADX WARN: Code duplicated, block: B:446:0x0a9f  */
    /* JADX WARN: Code duplicated, block: B:448:0x0aa3  */
    /* JADX WARN: Code duplicated, block: B:452:0x0aac  */
    /* JADX WARN: Code duplicated, block: B:458:0x0afd  */
    /* JADX WARN: Code duplicated, block: B:460:0x0b03  */
    /* JADX WARN: Code duplicated, block: B:461:0x0b05  */
    /* JADX WARN: Code duplicated, block: B:463:0x0b0c  */
    /* JADX WARN: Code duplicated, block: B:464:0x0b15  */
    /* JADX WARN: Code duplicated, block: B:468:0x0b1e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:469:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:470:0x0b2e  */
    /* JADX WARN: Code duplicated, block: B:473:0x0b35  */
    /* JADX WARN: Code duplicated, block: B:474:0x0b3c  */
    /* JADX WARN: Code duplicated, block: B:478:0x0b47  */
    /* JADX WARN: Code duplicated, block: B:480:0x0b4b  */
    /* JADX WARN: Code duplicated, block: B:481:0x0b53  */
    /* JADX WARN: Code duplicated, block: B:483:0x0b57  */
    /* JADX WARN: Code duplicated, block: B:484:0x0b60  */
    /* JADX WARN: Code duplicated, block: B:486:0x0b6b  */
    /* JADX WARN: Code duplicated, block: B:498:0x0bae  */
    /* JADX WARN: Code duplicated, block: B:505:0x0bbd  */
    /* JADX WARN: Code duplicated, block: B:508:0x0bf9  */
    /* JADX WARN: Code duplicated, block: B:509:0x0bfc  */
    /* JADX WARN: Code duplicated, block: B:548:0x08ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01f4 A[LOOP:2: B:86:0x01ee->B:88:0x01f4, LOOP_END] */
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractor
    /* JADX INFO: renamed from: a */
    public final Pair mo8150a(Context context, BarcodeEntity barcodeEntity, TextInfo textInfo, String str, List list) {
        String str2;
        String str3;
        String str4;
        List list2;
        String strM19443i;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Object next;
        String str11;
        Object next2;
        Object next3;
        Pair pair;
        Object next4;
        Pair pair2;
        C12163m c12163m;
        String strM8167m;
        String str12;
        int i11;
        C5479h c5479hM21636b;
        Object next5;
        ArrayList arrayList;
        Object next6;
        ArrayList arrayList2;
        C12163m c12163m2;
        String str13;
        ArrayList arrayList3;
        C12163m c12163m3;
        Object next7;
        String numericGiftCardCouponKeyword;
        String string;
        String str14;
        String str15;
        String strM8164j;
        String str16;
        boolean z9;
        String str17;
        String str18;
        String str19;
        float f11;
        boolean z11;
        boolean z12;
        boolean z13;
        List listM21661P;
        String str20;
        String str21;
        String str22;
        float fFloatValue;
        String filterCouponNameKeyword;
        String str23;
        String strSubstring;
        C12161k c12161kM21641b;
        C5479h c5479hM21636b2;
        String offerPattern;
        String negativeCouponNamePattern;
        String filterCouponNameKeyword2;
        Object next8;
        String excludeRegexPattern;
        C12163m c12163m4;
        String str24;
        boolean z14;
        ArrayList arrayList4;
        boolean z15;
        Iterator it;
        ArrayList arrayListM8166l;
        String strM8163i;
        C12163m c12163m5;
        Unit unit;
        C12161k c12161kM21641b2;
        String rangeExpiryRegexPattern;
        String negativeExpiryRegexPattern;
        String expiryRegexPattern;
        float f12;
        String strM15727O;
        ArrayList arrayList5;
        Iterator it2;
        String parserPatternCode;
        String parserPatternOnlyCode;
        String negativeCouponRegexPattern;
        String extractorKeywords;
        AbstractC6405j.m14278f(context, "context");
        ArrayList arrayList6 = textInfo.f17468a;
        String str25 = textInfo.f17469b;
        float f13 = 5.0f;
        float f14 = barcodeEntity == null ? 5.0f : 7.0f;
        if (barcodeEntity != null) {
            Log.m6504d("CouponExtractorKO", "$$$:: barcode found");
        } else {
            f13 = 0.0f;
        }
        CouponRule couponRule = this.f17346e;
        C12163m c12163m6 = (couponRule == null || (extractorKeywords = couponRule.getExtractorKeywords()) == null) ? null : new C12163m(extractorKeywords, AbstractC7325h0.m15659g(EnumC12164n.IGNORE_CASE));
        C12163m c12163m7 = (couponRule == null || (negativeCouponRegexPattern = couponRule.getNegativeCouponRegexPattern()) == null) ? null : new C12163m(negativeCouponRegexPattern, AbstractC7325h0.m15659g(EnumC12164n.IGNORE_CASE));
        List listM20819l = c12163m6 != null ? AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m6, str25), new C3341b0(21))) : null;
        List listM20819l2 = c12163m7 != null ? AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m7, str25), new C3341b0(22))) : null;
        Pattern patternCompile = (couponRule == null || (parserPatternOnlyCode = couponRule.getParserPatternOnlyCode()) == null) ? null : Pattern.compile(parserPatternOnlyCode, 10);
        Matcher matcher = patternCompile != null ? patternCompile.matcher(str25) : null;
        Pattern patternCompile2 = (couponRule == null || (parserPatternCode = couponRule.getParserPatternCode()) == null) ? null : Pattern.compile(parserPatternCode, 10);
        Matcher matcher2 = patternCompile2 != null ? patternCompile2.matcher(str25) : null;
        int i12 = 1;
        if ((matcher != null && matcher.find()) || (matcher2 != null && matcher2.find())) {
            Log.m6504d("CouponExtractorKO", "$$$:: coupon code found");
            f13 += 2.0f;
        }
        String str26 = " times";
        float f15 = 1.0f;
        if (listM20819l != null && !listM20819l.isEmpty()) {
            Log.m6504d("CouponExtractorKO", "$$$:: coupon keyword found " + listM20819l.size() + " times");
            f13 += 1.0f;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList6) {
            Block block = (Block) obj;
            float f16 = f15;
            Pair pair3 = new Pair(Integer.valueOf(block.f17465a.top), Integer.valueOf(block.f17465a.bottom));
            Object arrayList7 = linkedHashMap.get(pair3);
            if (arrayList7 == null) {
                arrayList7 = new ArrayList();
                linkedHashMap.put(pair3, arrayList7);
            }
            ((List) arrayList7).add(obj);
            f15 = f16;
        }
        float f17 = f15;
        ArrayList arrayList8 = new ArrayList(linkedHashMap.size());
        Iterator it3 = linkedHashMap.entrySet().iterator();
        while (true) {
            str2 = "getText(...)";
            str3 = "\n";
            if (!it3.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it3.next();
            Rect rect = ((Block) AbstractC7332o.m15720H((List) entry.getValue())).f17465a;
            ArrayList arrayList9 = arrayList6;
            if (((List) entry.getValue()).size() == i12) {
                strM15727O = ((Block) AbstractC7332o.m15720H((List) entry.getValue())).f17466b;
                f12 = f13;
                f14 = f14;
                it3 = it3;
            } else {
                int size = ((Block) AbstractC7332o.m15720H((List) entry.getValue())).f17467c.size();
                Iterable iterable = (Iterable) entry.getValue();
                f12 = f13;
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    Iterable iterable2 = (Iterable) entry.getValue();
                    arrayList5 = new ArrayList(AbstractC7333p.m15774d(iterable2, 10));
                    for (it2 = iterable2.iterator(); it2.hasNext(); it2 = it2) {
                        String str27 = ((Block) it2.next()).f17466b;
                        AbstractC6405j.m14277e(str27, "getText(...)");
                        arrayList5.add(AbstractC12165o.m21661P(str27, new String[]{"\n"}, 6));
                    }
                    strM15727O = AbstractC7332o.m15727O(AbstractC11346v1.m20600g(0, size), "\n", null, null, new C3999c(2, arrayList5), 30);
                } else {
                    Iterator it4 = iterable.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            Iterable iterable3 = (Iterable) entry.getValue();
                            arrayList5 = new ArrayList(AbstractC7333p.m15774d(iterable3, 10));
                            while (it2.hasNext()) {
                                String str28 = ((Block) it2.next()).f17466b;
                                AbstractC6405j.m14277e(str28, "getText(...)");
                                arrayList5.add(AbstractC12165o.m21661P(str28, new String[]{"\n"}, 6));
                            }
                            strM15727O = AbstractC7332o.m15727O(AbstractC11346v1.m20600g(0, size), "\n", null, null, new C3999c(2, arrayList5), 30);
                        } else if (((Block) it4.next()).f17467c.size() != size) {
                            strM15727O = null;
                        }
                    }
                }
                if (strM15727O == null) {
                    strM15727O = AbstractC7332o.m15727O((Iterable) entry.getValue(), "\n", null, null, new C3341b0(24), 30);
                }
            }
            arrayList8.add(new Block(rect, strM15727O, ((Block) AbstractC7332o.m15720H((List) entry.getValue())).f17467c));
            it3 = it3;
            arrayList6 = arrayList9;
            f13 = f12;
            f14 = f14;
            i12 = 1;
        }
        ArrayList arrayList10 = arrayList6;
        float f18 = f13;
        float f19 = f14;
        String inputText = AbstractC7332o.m15727O(arrayList8, "\n", null, null, new C3341b0(23), 30);
        AbstractC6405j.m14278f(inputText, "inputText");
        C12163m c12163m8 = (couponRule == null || (expiryRegexPattern = couponRule.getExpiryRegexPattern()) == null) ? null : new C12163m(expiryRegexPattern);
        C12163m c12163m9 = (couponRule == null || (negativeExpiryRegexPattern = couponRule.getNegativeExpiryRegexPattern()) == null) ? null : new C12163m(negativeExpiryRegexPattern);
        C12163m c12163m10 = (couponRule == null || (rangeExpiryRegexPattern = couponRule.getRangeExpiryRegexPattern()) == null) ? null : new C12163m(rangeExpiryRegexPattern);
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        Iterator it5 = AbstractC12165o.m21661P(inputText, new String[]{"\n"}, 6).iterator();
        while (true) {
            str4 = "substring(...)";
            Iterator it6 = it5;
            list2 = listM20819l2;
            if (!it5.hasNext()) {
                break;
            }
            String str29 = (String) it6.next();
            if (c12163m9 != null) {
                str24 = str26;
                c12163m4 = c12163m9;
                z14 = c12163m9.m21640a(str29);
                if (c12163m8 != null) {
                    List listM20819l3 = AbstractC11564l.m20819l(C12163m.m21639c(c12163m8, str29));
                    z15 = z14;
                    arrayList4 = new ArrayList(AbstractC7333p.m15774d(listM20819l3, 10));
                    it = listM20819l3.iterator();
                    while (it.hasNext()) {
                        C12161k c12161k = (C12161k) ((InterfaceC12160j) it.next());
                        arrayListM8166l = m8166l(c12161k.m21637c());
                        strM8163i = m8163i(arrayListM8166l);
                        if (strM8163i != null) {
                            if (arrayListM8166l.size() != 2) {
                                if (c12163m10 != null || (c12161kM21641b2 = c12163m10.m21641b(str29)) == null) {
                                    c12163m5 = c12163m10;
                                } else {
                                    c12163m5 = c12163m10;
                                    int i13 = c12161kM21641b2.m21636b().f25222a - c12161k.m21636b().f25223b;
                                    if (1 <= i13 && i13 < 7) {
                                        String strM21637c = c12161kM21641b2.m21637c();
                                        Pattern patternCompile3 = Pattern.compile("[~-]");
                                        AbstractC6405j.m14277e(patternCompile3, "compile(...)");
                                        String strSubstring2 = strM8163i.substring(0, 4);
                                        AbstractC6405j.m14277e(strSubstring2, "substring(...)");
                                        String replacement = strSubstring2.concat("년");
                                        AbstractC6405j.m14278f(replacement, "replacement");
                                        String strReplaceAll = patternCompile3.matcher(strM21637c).replaceAll(replacement);
                                        AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
                                        arrayList11.add(m8163i(m8166l(strReplaceAll)));
                                    }
                                    arrayList11.add(strM8163i);
                                }
                                arrayList11.add(strM8163i);
                            } else {
                                c12163m5 = c12163m10;
                                str29 = str29;
                                str3 = str3;
                                arrayList12.add(strM8163i);
                            }
                            if (z15) {
                                arrayList13.add(strM8163i);
                            }
                            unit = Unit.f28134a;
                        } else {
                            c12163m5 = c12163m10;
                            str29 = str29;
                            str3 = str3;
                            unit = null;
                        }
                        arrayList4.add(unit);
                        str29 = str29;
                        it = it;
                        c12163m10 = c12163m5;
                        str3 = str3;
                    }
                }
                str2 = str2;
                it5 = it6;
                str26 = str24;
                listM20819l2 = list2;
                c12163m9 = c12163m4;
                c12163m8 = c12163m8;
                c12163m10 = c12163m10;
                str3 = str3;
            } else {
                c12163m4 = c12163m9;
                str24 = str26;
            }
            if (c12163m8 != null) {
                List listM20819l4 = AbstractC11564l.m20819l(C12163m.m21639c(c12163m8, str29));
                z15 = z14;
                arrayList4 = new ArrayList(AbstractC7333p.m15774d(listM20819l4, 10));
                it = listM20819l4.iterator();
                while (it.hasNext()) {
                    C12161k c12161k2 = (C12161k) ((InterfaceC12160j) it.next());
                    arrayListM8166l = m8166l(c12161k2.m21637c());
                    strM8163i = m8163i(arrayListM8166l);
                    if (strM8163i != null) {
                        if (arrayListM8166l.size() != 2) {
                            if (c12163m10 != null) {
                                c12163m5 = c12163m10;
                            } else {
                                c12163m5 = c12163m10;
                            }
                            arrayList11.add(strM8163i);
                        } else {
                            c12163m5 = c12163m10;
                            str29 = str29;
                            str3 = str3;
                            arrayList12.add(strM8163i);
                        }
                        if (z15) {
                            arrayList13.add(strM8163i);
                        }
                        unit = Unit.f28134a;
                    } else {
                        c12163m5 = c12163m10;
                        str29 = str29;
                        str3 = str3;
                        unit = null;
                    }
                    arrayList4.add(unit);
                    str29 = str29;
                    it = it;
                    c12163m10 = c12163m5;
                    str3 = str3;
                }
            }
            str2 = str2;
            it5 = it6;
            str26 = str24;
            listM20819l2 = list2;
            c12163m9 = c12163m4;
            c12163m8 = c12163m8;
            c12163m10 = c12163m10;
            str3 = str3;
        }
        String str30 = str26;
        String str31 = str2;
        String str32 = str3;
        ArrayList arrayListM15718F = AbstractC7332o.m15718F(arrayList11);
        if (arrayListM15718F.isEmpty()) {
            arrayListM15718F = AbstractC7332o.m15718F(arrayList12);
        }
        ArrayList arrayList14 = new ArrayList();
        for (Object obj2 : arrayListM15718F) {
            if (!arrayList13.contains((String) obj2)) {
                arrayList14.add(obj2);
            }
        }
        String str33 = (String) AbstractC7332o.m15731S(arrayList14);
        String str34 = "";
        if (couponRule == null || (excludeRegexPattern = couponRule.getExcludeRegexPattern()) == null) {
            strM19443i = str25;
        } else {
            strM19443i = str25 != null ? AbstractC10177l0.m19443i(excludeRegexPattern, "compile(...)", str25, "", "replaceAll(...)") : null;
            if (strM19443i == null) {
                strM19443i = str25;
            }
        }
        ENTITY_TYPE entity_type = ENTITY_TYPE.BRAND_NAMES_KO;
        EnumSet enumSetOf = EnumSet.of(entity_type);
        AbstractC6405j.m14277e(enumSetOf, "of(...)");
        List list3 = (List) CouponExtractor.m8147e(context, strM19443i, enumSetOf).get(entity_type);
        Log.m6504d("CouponExtractorKO", "brandNames: " + (list3 != null ? Integer.valueOf(list3.size()) : null));
        if (list3 != null) {
            Iterator it7 = list3.iterator();
            if (it7.hasNext()) {
                next8 = it7.next();
                if (it7.hasNext()) {
                    int length = ((String) next8).length();
                    do {
                        Object next9 = it7.next();
                        int length2 = ((String) next9).length();
                        if (length < length2) {
                            next8 = next9;
                            length = length2;
                        }
                    } while (it7.hasNext());
                }
            } else {
                next8 = null;
            }
            str5 = (String) next8;
        } else {
            str5 = null;
        }
        Float fValueOf = Float.valueOf(f17);
        C12163m c12163m11 = (couponRule == null || (filterCouponNameKeyword2 = couponRule.getFilterCouponNameKeyword()) == null) ? null : new C12163m(filterCouponNameKeyword2);
        C12163m c12163m12 = (couponRule == null || (negativeCouponNamePattern = couponRule.getNegativeCouponNamePattern()) == null) ? null : new C12163m(negativeCouponNamePattern);
        C12163m c12163m13 = (couponRule == null || (offerPattern = couponRule.getOfferPattern()) == null) ? null : new C12163m(offerPattern);
        Integer numValueOf = (c12163m11 == null || (c12161kM21641b = c12163m11.m21641b(str25)) == null || (c5479hM21636b2 = c12161kM21641b.m21636b()) == null) ? null : Integer.valueOf(c5479hM21636b2.f25223b);
        if (numValueOf != null) {
            Integer num = numValueOf;
            str6 = str33;
            str7 = "CouponExtractorKO";
            str8 = str5;
            str9 = str32;
            int iM21646A = AbstractC12165o.m21646A(str25, str9, numValueOf.intValue() + 1, false, 4);
            if (iM21646A != -1) {
                strSubstring = str25.substring(num.intValue(), iM21646A);
                AbstractC6405j.m14277e(strSubstring, "substring(...)");
            } else {
                strSubstring = str25.substring(num.intValue());
                AbstractC6405j.m14277e(strSubstring, "substring(...)");
            }
            byte[] bytes = strSubstring.getBytes(AbstractC12151a.f46090a);
            AbstractC6405j.m14277e(bytes, "getBytes(...)");
            if (bytes.length > 2 && (c12163m12 == null || !c12163m12.m21640a(strSubstring))) {
                pair = new Pair(strSubstring, fValueOf);
                str10 = "";
                str11 = str7;
            }
            if (pair == null) {
                string = "[쿠폰]";
            } else {
                if (couponRule != null || (filterCouponNameKeyword = couponRule.getFilterCouponNameKeyword()) == null || (str23 = (String) pair.f28131a) == null) {
                    string = null;
                } else {
                    string = AbstractC12172v.m21691l(str23, filterCouponNameKeyword, str10, false);
                }
                if (string == null) {
                    string = "[쿠폰]";
                }
            }
            if (str8 != null || str8.length() == 0) {
                str14 = str8;
                str15 = null;
            } else {
                str14 = str8;
                String strM8164j2 = m8164j(str14, false);
                String pattern = "((" + strM8164j2 + "(\\s*)?){2,})";
                AbstractC6405j.m14278f(pattern, "pattern");
                Pattern patternCompile4 = Pattern.compile(pattern);
                AbstractC6405j.m14277e(patternCompile4, "compile(...)");
                String strReplaceAll2 = patternCompile4.matcher(string).replaceAll(strM8164j2);
                AbstractC6405j.m14277e(strReplaceAll2, "replaceAll(...)");
                string = AbstractC12165o.m21669X(strReplaceAll2).toString();
                f18 += f17;
                str15 = strM8164j2;
            }
            strM8164j = m8164j(string, true);
            if (!strM8164j.equals("[쿠폰]")) {
                if (strM8164j.length() == 0) {
                    strM8164j = "[쿠폰]";
                } else {
                    Log.m6504d(str11, "couponName found");
                    if (pair != null) {
                        fFloatValue = ((Number) pair.f28132b).floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    f18 += fFloatValue;
                }
            }
            if (TextUtils.isEmpty(str6)) {
                str16 = str6;
                z9 = false;
                str17 = null;
                str18 = null;
                str19 = null;
            } else {
                if (str6 != null) {
                    str16 = str6;
                    listM21661P = AbstractC12165o.m21661P(str16, new String[]{"-"}, 6);
                } else {
                    str16 = str6;
                    listM21661P = null;
                }
                z9 = false;
                if (listM21661P != null) {
                    str20 = (String) listM21661P.get(0);
                } else {
                    str20 = null;
                }
                if (AbstractC6405j.m14274b(str20, "0000")) {
                    str20 = null;
                }
                if (listM21661P != null) {
                    str21 = (String) listM21661P.get(1);
                } else {
                    str21 = null;
                }
                if (listM21661P != null) {
                    str22 = (String) listM21661P.get(2);
                } else {
                    str22 = null;
                }
                f18 += f17;
                str17 = str20;
                str18 = str21;
                str19 = str22;
            }
            if (list2 != null && !list2.isEmpty()) {
                Log.m6504d(str11, "$$$:: negative coupon keyword found " + list2.size() + str30);
                f18 *= 0.5f;
            }
            f11 = f18;
            boolean z16 = !strM8164j.equals("[쿠폰]");
            if (str16 != null || str16.length() == 0) {
                z11 = true;
            } else {
                z11 = z9;
            }
            boolean z17 = !z11;
            if (str14 != null || str14.length() == 0) {
                z12 = true;
            } else {
                z12 = z9;
            }
            StringBuilder sb2 = new StringBuilder("extractCouponKO result: couponName -->");
            sb2.append(z16);
            sb2.append(":: expiry Date -->");
            sb2.append(z17);
            sb2.append(":: brandName -->");
            sb2.append(!z12);
            Log.m6504d(str11, sb2.toString());
            Log.m6504d(str11, "Total score : " + f11);
            if (f11 >= f19) {
                z13 = true;
            } else {
                z13 = z9;
            }
            return new Pair(Boolean.valueOf(z13), new CouponExtractor.Coupon(strM8164j, null, str17, str18, str19, str15, null, barcodeEntity));
        }
        str6 = str33;
        str7 = "CouponExtractorKO";
        str8 = str5;
        str9 = str32;
        Pattern patternCompile5 = Pattern.compile("[^a-zA-Z가-힣]");
        AbstractC6405j.m14277e(patternCompile5, "compile(...)");
        C12163m c12163m14 = (couponRule == null || (numericGiftCardCouponKeyword = couponRule.getNumericGiftCardCouponKeyword()) == null) ? null : new C12163m(numericGiftCardCouponKeyword);
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        Iterator it8 = arrayList10.iterator();
        while (true) {
            Float f21 = fValueOf;
            if (!it8.hasNext()) {
                String str35 = str34;
                C12163m c12163m15 = c12163m14;
                ArrayList arrayList18 = arrayList15;
                String str36 = str4;
                ArrayList arrayList19 = new ArrayList();
                Iterator it9 = arrayList17.iterator();
                while (it9.hasNext()) {
                    String str37 = (String) it9.next();
                    String strM21691l = AbstractC12172v.m21691l(str37, str9, " ", false);
                    String strReplaceAll3 = patternCompile5.matcher(strM21691l).replaceAll(" ");
                    AbstractC6405j.m14277e(strReplaceAll3, "replaceAll(...)");
                    Pattern patternCompile6 = Pattern.compile("\\s+");
                    AbstractC6405j.m14277e(patternCompile6, "compile(...)");
                    String strReplaceAll4 = patternCompile6.matcher(strReplaceAll3).replaceAll(" ");
                    AbstractC6405j.m14277e(strReplaceAll4, "replaceAll(...)");
                    String string2 = AbstractC12165o.m21669X(strReplaceAll4).toString();
                    Pattern pattern2 = patternCompile5;
                    Iterator it10 = AbstractC12165o.m21661P(str37, new String[]{str9}, 6).iterator();
                    while (it10.hasNext()) {
                        String str38 = (String) it10.next();
                        Iterator it11 = it10;
                        ENTITY_TYPE entity_type2 = ENTITY_TYPE.COUPON_PRODUCT_NAMES_KO;
                        Iterator it12 = it9;
                        EnumSet enumSetOf2 = EnumSet.of(entity_type2);
                        AbstractC6405j.m14277e(enumSetOf2, "of(...)");
                        List list4 = (List) CouponExtractor.m8147e(context, str38, enumSetOf2).get(entity_type2);
                        if (list4 != null) {
                            Iterator it13 = list4.iterator();
                            if (it13.hasNext()) {
                                next6 = it13.next();
                                if (it13.hasNext()) {
                                    int length3 = ((String) next6).length();
                                    while (true) {
                                        Object next10 = it13.next();
                                        Object obj3 = next6;
                                        int length4 = ((String) next10).length();
                                        if (length3 < length4) {
                                            length3 = length4;
                                            next6 = next10;
                                        } else {
                                            next6 = obj3;
                                        }
                                        if (!it13.hasNext()) {
                                            break;
                                        }
                                        length3 = length3;
                                        arrayList18 = arrayList18;
                                    }
                                }
                            } else {
                                next6 = null;
                            }
                            if (((String) next6) != null) {
                                if (c12163m12 == null || c12163m12.m21640a(str38)) {
                                    arrayList2 = arrayList18;
                                } else {
                                    arrayList2 = arrayList18;
                                    arrayList2.add(m8167m(str38));
                                }
                                arrayList = arrayList2;
                            } else {
                                arrayList = arrayList18;
                            }
                        } else {
                            arrayList = arrayList18;
                        }
                        arrayList18 = arrayList;
                        it10 = it11;
                        it9 = it12;
                    }
                    ArrayList arrayList20 = arrayList18;
                    Iterator it14 = it9;
                    if (string2.length() <= 0 || c12163m12 == null || c12163m12.m21640a(strM21691l)) {
                        c12163m = c12163m15;
                    } else {
                        try {
                            ENTITY_TYPE entity_type3 = ENTITY_TYPE.COUPON_PRODUCT_NAMES_KO;
                            EnumSet enumSetOf3 = EnumSet.of(entity_type3);
                            AbstractC6405j.m14277e(enumSetOf3, "of(...)");
                            List list5 = (List) CouponExtractor.m8147e(context, string2, enumSetOf3).get(entity_type3);
                            if (list5 != null) {
                                Iterator it15 = list5.iterator();
                                if (it15.hasNext()) {
                                    next5 = it15.next();
                                    if (it15.hasNext()) {
                                        int length5 = ((String) next5).length();
                                        while (true) {
                                            Object next11 = it15.next();
                                            Iterator it16 = it15;
                                            int length6 = ((String) next11).length();
                                            if (length5 < length6) {
                                                length5 = length6;
                                                next5 = next11;
                                            }
                                            if (!it16.hasNext()) {
                                                break;
                                            }
                                            it15 = it16;
                                        }
                                    }
                                } else {
                                    next5 = null;
                                }
                                str12 = (String) next5;
                            } else {
                                str12 = null;
                            }
                        } catch (Throwable th2) {
                            AbstractC11267qe.m20541a(th2);
                        }
                        c12163m = c12163m15;
                        if (c12163m15 != null && c12163m.m21640a(strM21691l)) {
                            arrayList20.add(str37);
                        }
                        if (str12 != null) {
                            byte[] bytes2 = str12.getBytes(AbstractC12151a.f46090a);
                            AbstractC6405j.m14277e(bytes2, "getBytes(...)");
                            if (bytes2.length > 2) {
                                str35 = str35;
                                String strM19443i2 = AbstractC10177l0.m19443i("\\s?\\n", "compile(...)", str37, str35, "replaceAll(...)");
                                String expiryRegexPattern2 = couponRule.getExpiryRegexPattern();
                                if (expiryRegexPattern2 != null) {
                                    Pattern patternCompile7 = Pattern.compile(expiryRegexPattern2);
                                    AbstractC6405j.m14277e(patternCompile7, "compile(...)");
                                    Matcher matcher3 = patternCompile7.matcher(strM19443i2);
                                    AbstractC6405j.m14277e(matcher3, "matcher(...)");
                                    C12161k c12161k3 = !matcher3.find(0) ? null : new C12161k(matcher3, strM19443i2);
                                    if (c12161k3 == null || (c5479hM21636b = c12161k3.m21636b()) == null) {
                                        i11 = -1;
                                    } else {
                                        i11 = c5479hM21636b.f25222a;
                                    }
                                } else {
                                    i11 = -1;
                                }
                                if (i11 != -1) {
                                    strM19443i2 = strM19443i2.substring(0, i11);
                                    str36 = str36;
                                    AbstractC6405j.m14277e(strM19443i2, str36);
                                } else {
                                    str36 = str36;
                                }
                                strM8167m = m8167m(strM19443i2);
                            }
                            if (strM8167m != null) {
                                arrayList19.add(strM8167m);
                            }
                            arrayList18 = arrayList20;
                            str35 = str35;
                            str36 = str36;
                            c12163m15 = c12163m;
                            patternCompile5 = pattern2;
                            it9 = it14;
                        }
                    }
                    strM8167m = null;
                    if (strM8167m != null) {
                        arrayList19.add(strM8167m);
                    }
                    arrayList18 = arrayList20;
                    str35 = str35;
                    str36 = str36;
                    c12163m15 = c12163m;
                    patternCompile5 = pattern2;
                    it9 = it14;
                }
                ArrayList arrayList21 = arrayList18;
                str10 = str35;
                C12163m c12163m16 = c12163m15;
                ArrayList arrayList22 = new ArrayList();
                for (Object obj4 : arrayList19) {
                    String str39 = (String) obj4;
                    if (c12163m16 != null && c12163m16.m21640a(str39)) {
                        arrayList22.add(obj4);
                    }
                }
                Iterator it17 = arrayList22.iterator();
                if (it17.hasNext()) {
                    next = it17.next();
                    if (it17.hasNext()) {
                        byte[] bytes3 = ((String) next).getBytes(AbstractC12151a.f46090a);
                        AbstractC6405j.m14277e(bytes3, "getBytes(...)");
                        int length7 = bytes3.length;
                        do {
                            Object next12 = it17.next();
                            byte[] bytes4 = ((String) next12).getBytes(AbstractC12151a.f46090a);
                            AbstractC6405j.m14277e(bytes4, "getBytes(...)");
                            int length8 = bytes4.length;
                            if (length7 < length8) {
                                next = next12;
                                length7 = length8;
                            }
                        } while (it17.hasNext());
                    }
                } else {
                    next = null;
                }
                String str40 = (String) next;
                int size2 = arrayList16.size();
                int size3 = arrayList19.size();
                int size4 = arrayList21.size();
                StringBuilder sbM8502s = AbstractC2834b.m8502s("Coupon name candidates [offerCouponNameCandidate, ", "][couponNameCandidate,", "][fallBackCandidate,", size2, size3);
                sbM8502s.append(size4);
                sbM8502s.append("]");
                str11 = str7;
                Log.m6504d(str11, sbM8502s.toString());
                Iterator it18 = arrayList16.iterator();
                if (it18.hasNext()) {
                    next2 = it18.next();
                    if (it18.hasNext()) {
                        byte[] bytes5 = ((String) next2).getBytes(AbstractC12151a.f46090a);
                        AbstractC6405j.m14277e(bytes5, "getBytes(...)");
                        int length9 = bytes5.length;
                        do {
                            Object next13 = it18.next();
                            byte[] bytes6 = ((String) next13).getBytes(AbstractC12151a.f46090a);
                            AbstractC6405j.m14277e(bytes6, "getBytes(...)");
                            int length10 = bytes6.length;
                            if (length9 > length10) {
                                next2 = next13;
                                length9 = length10;
                            }
                        } while (it18.hasNext());
                    }
                } else {
                    next2 = null;
                }
                String str41 = (String) next2;
                if (str41 == null) {
                    if (str40 == null) {
                        Iterator it19 = arrayList19.iterator();
                        if (it19.hasNext()) {
                            next3 = it19.next();
                            if (it19.hasNext()) {
                                byte[] bytes7 = ((String) next3).getBytes(AbstractC12151a.f46090a);
                                AbstractC6405j.m14277e(bytes7, "getBytes(...)");
                                int length11 = bytes7.length;
                                do {
                                    Object next14 = it19.next();
                                    byte[] bytes8 = ((String) next14).getBytes(AbstractC12151a.f46090a);
                                    AbstractC6405j.m14277e(bytes8, "getBytes(...)");
                                    int length12 = bytes8.length;
                                    if (length11 > length12) {
                                        next3 = next14;
                                        length11 = length12;
                                    }
                                } while (it19.hasNext());
                            }
                        } else {
                            next3 = null;
                        }
                        String str42 = (String) next3;
                        Pair pair4 = str42 != null ? new Pair(str42, Float.valueOf(0.5f)) : null;
                        if (pair4 != null) {
                            pair = pair4;
                            break;
                        }
                        Iterator it20 = arrayList21.iterator();
                        if (it20.hasNext()) {
                            next4 = it20.next();
                            if (it20.hasNext()) {
                                byte[] bytes9 = ((String) next4).getBytes(AbstractC12151a.f46090a);
                                AbstractC6405j.m14277e(bytes9, "getBytes(...)");
                                int length13 = bytes9.length;
                                do {
                                    Object next15 = it20.next();
                                    byte[] bytes10 = ((String) next15).getBytes(AbstractC12151a.f46090a);
                                    AbstractC6405j.m14277e(bytes10, "getBytes(...)");
                                    int length14 = bytes10.length;
                                    if (length13 > length14) {
                                        next4 = next15;
                                        length13 = length14;
                                    }
                                } while (it20.hasNext());
                            }
                        } else {
                            next4 = null;
                        }
                        String str43 = (String) next4;
                        if (str43 == null) {
                            pair = null;
                            break;
                        }
                        pair2 = new Pair(str43, f21);
                    } else {
                        pair2 = new Pair(str40, f21);
                    }
                    pair = pair2;
                    break;
                }
                pair = new Pair(str41, f21);
                break;
            }
            String str44 = str4;
            Block block2 = (Block) it8.next();
            String str45 = str34;
            if (c12163m13 != null) {
                String str46 = block2.f17466b;
                c12163m2 = c12163m14;
                str13 = str31;
                AbstractC6405j.m14277e(str46, str13);
                arrayList3 = arrayList15;
                C11560h c11560h = new C11560h(C12163m.m21639c(c12163m13, AbstractC12172v.m21691l(str46, str9, " ", false)));
                if (c11560h.hasNext()) {
                    next7 = c11560h.next();
                    if (c11560h.hasNext()) {
                        Object obj5 = next7;
                        byte[] bytes11 = ((C12161k) ((InterfaceC12160j) next7)).m21637c().getBytes(AbstractC12151a.f46090a);
                        AbstractC6405j.m14277e(bytes11, "getBytes(...)");
                        int length15 = bytes11.length;
                        while (true) {
                            Object next16 = c11560h.next();
                            C11560h c11560h2 = c11560h;
                            byte[] bytes12 = ((C12161k) ((InterfaceC12160j) next16)).m21637c().getBytes(AbstractC12151a.f46090a);
                            AbstractC6405j.m14277e(bytes12, "getBytes(...)");
                            int length16 = bytes12.length;
                            if (length15 < length16) {
                                length15 = length16;
                                obj5 = next16;
                            }
                            if (!c11560h2.hasNext()) {
                                break;
                            }
                            c11560h = c11560h2;
                        }
                        next7 = obj5;
                    }
                } else {
                    next7 = null;
                }
                InterfaceC12160j interfaceC12160j = (InterfaceC12160j) next7;
                if (interfaceC12160j != null && c12163m12 != null) {
                    C12161k c12161k4 = (C12161k) interfaceC12160j;
                    if (!c12163m12.m21640a(c12161k4.m21637c())) {
                        arrayList16.add(c12161k4.m21637c());
                    }
                }
            } else {
                c12163m2 = c12163m14;
                str13 = str31;
                arrayList3 = arrayList15;
            }
            String str47 = block2.f17466b;
            ArrayList arrayList23 = block2.f17467c;
            AbstractC6405j.m14277e(str47, str13);
            List listM21661P2 = AbstractC12165o.m21661P(str47, new String[]{str9}, 6);
            if (listM21661P2.size() - 1 == arrayList23.size()) {
                ArrayList arrayList24 = new ArrayList();
                int iIntValue = -10000;
                int i14 = 0;
                for (Object obj6 : arrayList23) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        AbstractC7333p.m15785o();
                        throw null;
                    }
                    Integer num2 = (Integer) obj6;
                    C12163m c12163m17 = c12163m13;
                    int i16 = i14;
                    if (Math.abs(num2.intValue() - iIntValue) > ((double) num2.intValue()) * 0.1d) {
                        if (!arrayList24.isEmpty()) {
                            arrayList17.add(AbstractC7332o.m15727O(arrayList24, "\n", null, null, new C4003a(0, listM21661P2), 30));
                        }
                        arrayList24.clear();
                    } else {
                        arrayList24 = arrayList24;
                    }
                    arrayList24.add(Integer.valueOf(i16));
                    iIntValue = num2.intValue();
                    arrayList24 = arrayList24;
                    i14 = i15;
                    c12163m13 = c12163m17;
                }
                c12163m3 = c12163m13;
                ArrayList arrayList25 = arrayList24;
                if (!arrayList25.isEmpty()) {
                    arrayList17.add(AbstractC7332o.m15727O(arrayList25, "\n", null, null, new C4003a(1, listM21661P2), 30));
                }
            } else {
                c12163m3 = c12163m13;
                String str48 = block2.f17466b;
                AbstractC6405j.m14277e(str48, str13);
                arrayList17.add(str48);
            }
            arrayList15 = arrayList3;
            str31 = str13;
            str34 = str45;
            fValueOf = f21;
            str4 = str44;
            c12163m14 = c12163m2;
            c12163m13 = c12163m3;
        }
        if (pair == null) {
            string = "[쿠폰]";
        } else {
            if (couponRule != null) {
                string = null;
            } else {
                string = null;
            }
            if (string == null) {
                string = "[쿠폰]";
            }
        }
        if (str8 != null) {
            str14 = str8;
            str15 = null;
        } else {
            str14 = str8;
            str15 = null;
        }
        strM8164j = m8164j(string, true);
        if (!strM8164j.equals("[쿠폰]")) {
            if (strM8164j.length() == 0) {
                strM8164j = "[쿠폰]";
            } else {
                Log.m6504d(str11, "couponName found");
                if (pair != null) {
                    fFloatValue = ((Number) pair.f28132b).floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                f18 += fFloatValue;
            }
        }
        if (TextUtils.isEmpty(str6)) {
            if (str6 != null) {
                str16 = str6;
                listM21661P = AbstractC12165o.m21661P(str16, new String[]{"-"}, 6);
            } else {
                str16 = str6;
                listM21661P = null;
            }
            z9 = false;
            if (listM21661P != null) {
                str20 = (String) listM21661P.get(0);
            } else {
                str20 = null;
            }
            if (AbstractC6405j.m14274b(str20, "0000")) {
                str20 = null;
            }
            if (listM21661P != null) {
                str21 = (String) listM21661P.get(1);
            } else {
                str21 = null;
            }
            if (listM21661P != null) {
                str22 = (String) listM21661P.get(2);
            } else {
                str22 = null;
            }
            f18 += f17;
            str17 = str20;
            str18 = str21;
            str19 = str22;
        } else {
            str16 = str6;
            z9 = false;
            str17 = null;
            str18 = null;
            str19 = null;
        }
        if (list2 != null) {
            Log.m6504d(str11, "$$$:: negative coupon keyword found " + list2.size() + str30);
            f18 *= 0.5f;
        }
        f11 = f18;
        boolean z18 = !strM8164j.equals("[쿠폰]");
        if (str16 != null) {
            z11 = true;
        } else {
            z11 = true;
        }
        boolean z19 = !z11;
        if (str14 != null) {
            z12 = true;
        } else {
            z12 = true;
        }
        StringBuilder sb3 = new StringBuilder("extractCouponKO result: couponName -->");
        sb3.append(z18);
        sb3.append(":: expiry Date -->");
        sb3.append(z19);
        sb3.append(":: brandName -->");
        sb3.append(!z12);
        Log.m6504d(str11, sb3.toString());
        Log.m6504d(str11, "Total score : " + f11);
        if (f11 >= f19) {
            z13 = true;
        } else {
            z13 = z9;
        }
        return new Pair(Boolean.valueOf(z13), new CouponExtractor.Coupon(strM8164j, null, str17, str18, str19, str15, null, barcodeEntity));
    }
}
