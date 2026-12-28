package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.ENTITY_TYPE;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.model.TextInfo;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.StatusCodes;
import com.samsung.android.sdk.scs.p071ai.text.entity.BasicEntity;
import com.samsung.android.sdk.scs.p071ai.text.entity.BasicEntityExtractor;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p534wx.AbstractC11564l;
import p534wx.C11560h;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p566xx.C12161k;
import p566xx.C12163m;
import p566xx.EnumC12164n;
import p566xx.InterfaceC12160j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorJA;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractor;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CouponExtractorJA extends CouponExtractor {

    /* JADX INFO: renamed from: g */
    public static final Companion f17342g = new Companion(0);

    /* JADX INFO: renamed from: e */
    public final CouponRule f17343e;

    /* JADX INFO: renamed from: f */
    public final String f17344f;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorJA$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "DEFAULT_COUPON_NAME", "NO_YEAR", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static int m8160a(Integer num, Integer num2) {
            if (num == null) {
                num = num2;
            }
            AbstractC6405j.m14275c(num);
            return num.intValue();
        }

        /* JADX INFO: renamed from: b */
        public static String m8161b(String str, String str2, String str3) {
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

        /* JADX INFO: renamed from: c */
        public static String m8162c(String str, int... iArr) {
            for (int i11 : iArr) {
                if (AbstractC12165o.m21672s(str, String.valueOf(i11), false)) {
                    return String.valueOf(i11);
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    public CouponExtractorJA(CouponRule couponRule) {
        String allUsedLetterRegexPattern;
        this.f17343e = couponRule;
        this.f17344f = (couponRule == null || (allUsedLetterRegexPattern = couponRule.getAllUsedLetterRegexPattern()) == null) ? "" : allUsedLetterRegexPattern;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x02c0  */
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractor
    /* JADX INFO: renamed from: a */
    public final Pair mo8150a(Context context, BarcodeEntity barcodeEntity, TextInfo textInfo, String str, List list) {
        Object objPrevious;
        String str2;
        boolean z9;
        Companion companion;
        Integer numValueOf;
        String string;
        Object next;
        String strM8159i;
        float f11;
        String str3;
        boolean z11;
        boolean z12;
        String strValueOf;
        String str4;
        String str5;
        Object next2;
        String str6;
        Object next3;
        Object next4;
        String offerPattern;
        Object next5;
        String string2;
        String negativeCouponRegexPattern;
        Context context2 = context;
        AbstractC6405j.m14278f(context2, "context");
        String str7 = textInfo.f17469b;
        float f12 = 0.0f;
        if (barcodeEntity != null) {
            Log.m6504d("CouponExtractorJA", "$$$:: barcode found");
            f12 = 0.0f + 5;
        }
        CouponRule couponRule = this.f17343e;
        String extractorKeywords = couponRule != null ? couponRule.getExtractorKeywords() : null;
        C12163m c12163m = extractorKeywords != null ? new C12163m(extractorKeywords, AbstractC7325h0.m15659g(EnumC12164n.IGNORE_CASE)) : null;
        List listM20819l = c12163m != null ? AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m, str7), new C3341b0(19))) : null;
        C12163m c12163m2 = (couponRule == null || (negativeCouponRegexPattern = couponRule.getNegativeCouponRegexPattern()) == null) ? null : new C12163m(negativeCouponRegexPattern, AbstractC7329l.m15683Q(new EnumC12164n[]{EnumC12164n.IGNORE_CASE, EnumC12164n.MULTILINE}));
        List listM20819l2 = c12163m2 != null ? AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m2, str7), new C3341b0(20))) : null;
        boolean z13 = true;
        if ((listM20819l2 == null || listM20819l2.isEmpty()) && listM20819l != null && !listM20819l.isEmpty()) {
            Log.m6504d("CouponExtractorJA", "$$$:: coupon keyword found");
            f12++;
        }
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((BasicEntity) objPrevious).getType() != BasicEntityExtractor.EntityType.MAP_ADDRESS_POI);
        BasicEntity basicEntity = (BasicEntity) objPrevious;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            BasicEntity basicEntity2 = (BasicEntity) obj;
            if (basicEntity2.getType() == BasicEntityExtractor.EntityType.DATE_TIME || basicEntity2.getType() == BasicEntityExtractor.EntityType.DATE_TIME_NUMERAL) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            str2 = "0000";
            z9 = z13;
            companion = f17342g;
            if (!zHasNext) {
                break;
            }
            BasicEntity basicEntity3 = (BasicEntity) it.next();
            String string3 = basicEntity3.getString();
            AbstractC6405j.m14277e(string3, "getString(...)");
            Pattern patternCompile = Pattern.compile("(\\d{1,2}\\s?[:：]\\s?\\d{1,2})");
            AbstractC6405j.m14277e(patternCompile, "compile(...)");
            String strReplaceAll = patternCompile.matcher(string3).replaceAll("");
            AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
            Date endDateTime = basicEntity3.getEndDateTime();
            Integer numValueOf2 = endDateTime != null ? Integer.valueOf(endDateTime.getYear()) : null;
            Date startDateTime = basicEntity3.getStartDateTime();
            Integer numValueOf3 = startDateTime != null ? Integer.valueOf(startDateTime.getYear()) : null;
            companion.getClass();
            int iM8160a = Companion.m8160a(numValueOf2, numValueOf3) + 1900;
            Date startDateTime2 = basicEntity3.getStartDateTime();
            Integer numValueOf4 = startDateTime2 != null ? Integer.valueOf(startDateTime2.getYear()) : null;
            Date endDateTime2 = basicEntity3.getEndDateTime();
            String strM8162c = Companion.m8162c(strReplaceAll, iM8160a, Companion.m8160a(numValueOf4, endDateTime2 != null ? Integer.valueOf(endDateTime2.getYear()) : null) + 1900);
            if (strM8162c == null) {
                Date endDateTime3 = basicEntity3.getEndDateTime();
                Integer numValueOf5 = endDateTime3 != null ? Integer.valueOf(endDateTime3.getYear()) : null;
                Date startDateTime3 = basicEntity3.getStartDateTime();
                int iM8160a2 = Companion.m8160a(numValueOf5, startDateTime3 != null ? Integer.valueOf(startDateTime3.getYear()) : null) - 100;
                Date startDateTime4 = basicEntity3.getStartDateTime();
                Integer numValueOf6 = startDateTime4 != null ? Integer.valueOf(startDateTime4.getYear()) : null;
                Date endDateTime4 = basicEntity3.getEndDateTime();
                String strM8162c2 = Companion.m8162c(strReplaceAll, iM8160a2, Companion.m8160a(numValueOf6, endDateTime4 != null ? Integer.valueOf(endDateTime4.getYear()) : null) - 100);
                strM8162c = (strM8162c2 == null || Integer.parseInt(strM8162c2) >= 100) ? null : String.valueOf(Integer.parseInt(strM8162c2) + StatusCodes.ERROR);
            }
            Date endDateTime5 = basicEntity3.getEndDateTime();
            Integer numValueOf7 = endDateTime5 != null ? Integer.valueOf(endDateTime5.getMonth()) : null;
            Date startDateTime5 = basicEntity3.getStartDateTime();
            int iM8160a3 = Companion.m8160a(numValueOf7, startDateTime5 != null ? Integer.valueOf(startDateTime5.getMonth()) : null) + 1;
            Date startDateTime6 = basicEntity3.getStartDateTime();
            Integer numValueOf8 = startDateTime6 != null ? Integer.valueOf(startDateTime6.getMonth()) : null;
            Date endDateTime6 = basicEntity3.getEndDateTime();
            String strM8162c3 = Companion.m8162c(strReplaceAll, iM8160a3, Companion.m8160a(numValueOf8, endDateTime6 != null ? Integer.valueOf(endDateTime6.getMonth()) : null) + 1);
            Date endDateTime7 = basicEntity3.getEndDateTime();
            Integer numValueOf9 = endDateTime7 != null ? Integer.valueOf(endDateTime7.getDate()) : null;
            Date startDateTime7 = basicEntity3.getStartDateTime();
            int iM8160a4 = Companion.m8160a(numValueOf9, startDateTime7 != null ? Integer.valueOf(startDateTime7.getDate()) : null);
            Date startDateTime8 = basicEntity3.getStartDateTime();
            Integer numValueOf10 = startDateTime8 != null ? Integer.valueOf(startDateTime8.getDate()) : null;
            Date endDateTime8 = basicEntity3.getEndDateTime();
            String strM8162c4 = Companion.m8162c(strReplaceAll, iM8160a4, Companion.m8160a(numValueOf10, endDateTime8 != null ? Integer.valueOf(endDateTime8.getDate()) : null));
            if (strM8162c3 == null || strM8162c4 == null) {
                string2 = null;
            } else if (strM8162c != null) {
                string2 = Companion.m8161b(strM8162c, strM8162c3, strM8162c4);
            } else {
                String strM8161b = Companion.m8161b(String.valueOf(Year.now().getValue()), strM8162c3, strM8162c4);
                if (strM8161b != null) {
                    string2 = AbstractC12165o.m21657L(0, 4, strM8161b, "0000").toString();
                } else {
                    string2 = null;
                }
            }
            if (string2 != null) {
                arrayList2.add(string2);
            }
            z13 = z9;
        }
        companion.getClass();
        ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(arrayList2);
        Iterator it2 = arrayListM15766x0.iterator();
        if (it2.hasNext()) {
            int i11 = 4;
            int i12 = 0;
            String strSubstring = ((String) it2.next()).substring(0, 4);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            numValueOf = Integer.valueOf(Integer.parseInt(strSubstring));
            while (it2.hasNext()) {
                CouponRule couponRule2 = couponRule;
                String strSubstring2 = ((String) it2.next()).substring(i12, i11);
                AbstractC6405j.m14277e(strSubstring2, "substring(...)");
                Integer numValueOf11 = Integer.valueOf(Integer.parseInt(strSubstring2));
                if (numValueOf.compareTo(numValueOf11) < 0) {
                    numValueOf = numValueOf11;
                }
                couponRule = couponRule2;
                i11 = 4;
                i12 = 0;
            }
        } else {
            numValueOf = null;
        }
        CouponRule couponRule3 = couponRule;
        int iIntValue = numValueOf != null ? numValueOf.intValue() : Integer.parseInt("0000");
        if (iIntValue != Integer.parseInt("0000") && !arrayListM15766x0.isEmpty()) {
            Iterator it3 = arrayListM15766x0.iterator();
            while (it3.hasNext()) {
                String strSubstring3 = ((String) it3.next()).substring(0, 4);
                AbstractC6405j.m14277e(strSubstring3, "substring(...)");
                if (strSubstring3.equals("0000")) {
                    Iterator it4 = arrayListM15766x0.iterator();
                    int i13 = 0;
                    while (it4.hasNext()) {
                        Object next6 = it4.next();
                        int i14 = i13 + 1;
                        if (i13 < 0) {
                            AbstractC7333p.m15785o();
                            throw null;
                        }
                        String str8 = (String) next6;
                        int i15 = iIntValue;
                        Iterator it5 = it4;
                        BasicEntity basicEntity4 = basicEntity;
                        String strSubstring4 = str8.substring(0, 4);
                        AbstractC6405j.m14277e(strSubstring4, "substring(...)");
                        if (strSubstring4.equals("0000")) {
                            arrayListM15766x0.set(i13, AbstractC12165o.m21657L(0, 4, str8, String.valueOf(i15)).toString());
                        }
                        i13 = i14;
                        it4 = it5;
                        iIntValue = i15;
                        basicEntity = basicEntity4;
                    }
                    break;
                }
            }
        }
        BasicEntity basicEntity5 = basicEntity;
        String str9 = (String) AbstractC7332o.m15731S(AbstractC7332o.m15762v0(arrayListM15766x0));
        ENTITY_TYPE entity_type = ENTITY_TYPE.BRAND_NAMES_JA;
        EnumSet enumSetOf = EnumSet.of(entity_type);
        AbstractC6405j.m14277e(enumSetOf, "of(...)");
        List list2 = (List) CouponExtractor.m8147e(context2, str7, enumSetOf).get(entity_type);
        if (list2 != null && !list2.isEmpty()) {
            Log.m6504d("CouponExtractorJA", "found brandNames : " + list2.size());
        }
        if (list2 != null) {
            Iterator it6 = list2.iterator();
            if (it6.hasNext()) {
                next5 = it6.next();
                if (it6.hasNext()) {
                    int length = ((String) next5).length();
                    do {
                        Object next7 = it6.next();
                        int length2 = ((String) next7).length();
                        if (length < length2) {
                            next5 = next7;
                            length = length2;
                        }
                    } while (it6.hasNext());
                }
            } else {
                next5 = null;
            }
            string = (String) next5;
        } else {
            string = null;
        }
        if (string == null) {
            string = basicEntity5 != null ? basicEntity5.getString() : null;
        }
        List listM21661P = AbstractC12165o.m21661P(str7, new String[]{"\n"}, 6);
        String pattern = "[^" + this.f17344f + "]";
        AbstractC6405j.m14278f(pattern, "pattern");
        Pattern patternCompile2 = Pattern.compile(pattern);
        AbstractC6405j.m14277e(patternCompile2, "compile(...)");
        C12163m c12163m3 = (couponRule3 == null || (offerPattern = couponRule3.getOfferPattern()) == null) ? null : new C12163m(offerPattern);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it7 = listM21661P.iterator();
        while (it7.hasNext()) {
            Iterator it8 = it7;
            String input = (String) it7.next();
            String str10 = str2;
            Pattern patternCompile3 = Pattern.compile(",");
            AbstractC6405j.m14277e(patternCompile3, "compile(...)");
            String str11 = str9;
            AbstractC6405j.m14278f(input, "input");
            String strReplaceAll2 = patternCompile3.matcher(input).replaceAll("");
            AbstractC6405j.m14277e(strReplaceAll2, "replaceAll(...)");
            String strReplaceAll3 = patternCompile2.matcher(strReplaceAll2).replaceAll(" ");
            AbstractC6405j.m14277e(strReplaceAll3, "replaceAll(...)");
            Pattern pattern2 = patternCompile2;
            Pattern patternCompile4 = Pattern.compile("\\s+");
            AbstractC6405j.m14277e(patternCompile4, "compile(...)");
            String strReplaceAll4 = patternCompile4.matcher(strReplaceAll3).replaceAll(" ");
            AbstractC6405j.m14277e(strReplaceAll4, "replaceAll(...)");
            String string4 = AbstractC12165o.m21669X(strReplaceAll4).toString();
            if (string4.length() > 0) {
                ENTITY_TYPE entity_type2 = ENTITY_TYPE.COUPON_PRODUCT_NAMES_JA;
                EnumSet enumSetOf2 = EnumSet.of(entity_type2);
                AbstractC6405j.m14277e(enumSetOf2, "of(...)");
                List list3 = (List) CouponExtractor.m8147e(context2, string4, enumSetOf2).get(entity_type2);
                if (list3 != null && !list3.isEmpty()) {
                    Log.m6504d("CouponExtractorJA", "found productNames : " + list3.size());
                }
                if (list3 != 0) {
                    Iterator it9 = list3.iterator();
                    if (it9.hasNext()) {
                        next4 = it9.next();
                        if (it9.hasNext()) {
                            int length3 = ((String) next4).length();
                            while (true) {
                                Object next8 = it9.next();
                                Iterator it10 = it9;
                                int length4 = ((String) next8).length();
                                if (length3 < length4) {
                                    length3 = length4;
                                    next4 = next8;
                                }
                                if (!it10.hasNext()) {
                                    break;
                                }
                                it9 = it10;
                            }
                        }
                    } else {
                        next4 = null;
                    }
                    str6 = (String) next4;
                } else {
                    str6 = null;
                }
                if (str6 != null) {
                    arrayList4.add(input);
                }
                if (c12163m3 != null) {
                    C11560h c11560h = new C11560h(C12163m.m21639c(c12163m3, string4));
                    if (c11560h.hasNext()) {
                        next3 = c11560h.next();
                        if (c11560h.hasNext()) {
                            byte[] bytes = ((C12161k) ((InterfaceC12160j) next3)).m21637c().getBytes(AbstractC12151a.f46090a);
                            AbstractC6405j.m14277e(bytes, "getBytes(...)");
                            int length5 = bytes.length;
                            while (true) {
                                Object next9 = c11560h.next();
                                Object obj2 = next3;
                                C11560h c11560h2 = c11560h;
                                byte[] bytes2 = ((C12161k) ((InterfaceC12160j) next9)).m21637c().getBytes(AbstractC12151a.f46090a);
                                AbstractC6405j.m14277e(bytes2, "getBytes(...)");
                                int length6 = bytes2.length;
                                if (length5 < length6) {
                                    length5 = length6;
                                    next3 = next9;
                                } else {
                                    next3 = obj2;
                                }
                                if (!c11560h2.hasNext()) {
                                    break;
                                }
                                c11560h = c11560h2;
                            }
                        }
                    } else {
                        next3 = null;
                    }
                    if (((InterfaceC12160j) next3) != null) {
                        arrayList3.add(input);
                    }
                }
            }
            context2 = context;
            str9 = str11;
            it7 = it8;
            str2 = str10;
            patternCompile2 = pattern2;
        }
        String str12 = str9;
        String str13 = str2;
        Iterator it11 = arrayList3.iterator();
        if (it11.hasNext()) {
            next = it11.next();
            if (it11.hasNext()) {
                byte[] bytes3 = ((String) next).getBytes(AbstractC12151a.f46090a);
                AbstractC6405j.m14277e(bytes3, "getBytes(...)");
                int length7 = bytes3.length;
                do {
                    Object next10 = it11.next();
                    byte[] bytes4 = ((String) next10).getBytes(AbstractC12151a.f46090a);
                    AbstractC6405j.m14277e(bytes4, "getBytes(...)");
                    int length8 = bytes4.length;
                    if (length7 < length8) {
                        next = next10;
                        length7 = length8;
                    }
                } while (it11.hasNext());
            }
        } else {
            next = null;
        }
        String str14 = (String) next;
        if (str14 == null) {
            Iterator it12 = arrayList4.iterator();
            if (it12.hasNext()) {
                next2 = it12.next();
                if (it12.hasNext()) {
                    byte[] bytes5 = ((String) next2).getBytes(AbstractC12151a.f46090a);
                    AbstractC6405j.m14277e(bytes5, "getBytes(...)");
                    int length9 = bytes5.length;
                    do {
                        Object next11 = it12.next();
                        byte[] bytes6 = ((String) next11).getBytes(AbstractC12151a.f46090a);
                        AbstractC6405j.m14277e(bytes6, "getBytes(...)");
                        int length10 = bytes6.length;
                        if (length9 < length10) {
                            next2 = next11;
                            length9 = length10;
                        }
                    } while (it12.hasNext());
                }
            } else {
                next2 = null;
            }
            str14 = (String) next2;
        }
        if (str14 == null) {
            str14 = "[クーポン]";
        }
        String strM8159i2 = m8159i(str14, z9);
        if (string == null || string.length() == 0) {
            strM8159i = null;
            f11 = f12;
        } else {
            f11 = f12 + 0.5f;
            strM8159i = m8159i(string, false);
        }
        if (str12 == null || str12.length() == 0) {
            str3 = str12;
            z11 = true;
            z12 = false;
            strValueOf = null;
            str4 = null;
            str5 = null;
        } else {
            str3 = str12;
            List listM21661P2 = AbstractC12165o.m21661P(str3, new String[]{"-"}, 6);
            z11 = true;
            String str15 = (String) listM21661P2.get(1);
            String str16 = (String) listM21661P2.get(2);
            z12 = false;
            if (AbstractC6405j.m14274b(listM21661P2.get(0), str13)) {
                Date date = new Date();
                strValueOf = String.valueOf(date.compareTo(new Date(date.getYear(), Integer.parseInt(str15), Integer.parseInt(str16))) <= 0 ? date.getYear() + 1900 : date.getYear() + 1901);
            } else {
                strValueOf = (String) listM21661P2.get(0);
            }
            f11 += 0.5f;
            str4 = str15;
            str5 = str16;
        }
        String string5 = basicEntity5 != null ? basicEntity5.getString() : null;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("extractCouponJA couponName -->", strM8159i2, ":: expiry Date -->", str3, ":: brandName -->");
        sbM17555p.append(strM8159i);
        sbM17555p.append(" :: POI -->");
        sbM17555p.append(string5);
        Log.m6504d("CouponExtractorJA", sbM17555p.toString());
        Log.m6504d("CouponExtractorJA", "Total score : " + f11);
        if (f11 < 6.0f) {
            z11 = z12;
        }
        return new Pair(Boolean.valueOf(z11), new CouponExtractor.Coupon(strM8159i2, null, strValueOf, str4, str5, strM8159i, null, barcodeEntity));
    }

    /* JADX INFO: renamed from: i */
    public final String m8159i(String input, boolean z9) {
        String str = this.f17344f;
        String pattern = z9 ? AbstractC2834b.m8493j("([^", str, "]+\\$)") : AbstractC2834b.m8493j("[^", str, "]");
        AbstractC6405j.m14278f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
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
        return strReplaceAll2;
    }
}
