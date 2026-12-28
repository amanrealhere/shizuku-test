package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p044c4.C1531b;
import p099dq.C4010a;
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p566xx.C12163m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/parser/CouponParserLatin;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class CouponParserLatin {

    /* JADX INFO: renamed from: a */
    public final List f17426a;

    /* JADX INFO: renamed from: b */
    public final String f17427b;

    /* JADX INFO: renamed from: c */
    public final String f17428c;

    /* JADX INFO: renamed from: d */
    public final String f17429d;

    /* JADX INFO: renamed from: e */
    public final String f17430e;

    /* JADX INFO: renamed from: f */
    public final String f17431f;

    /* JADX INFO: renamed from: g */
    public final String f17432g;

    /* JADX INFO: renamed from: h */
    public final String f17433h;

    /* JADX INFO: renamed from: i */
    public final String f17434i;

    /* JADX INFO: renamed from: j */
    public final String f17435j;

    /* JADX INFO: renamed from: k */
    public final C12163m f17436k;

    public CouponParserLatin(CouponRule couponRule) {
        String parserFpInCoupon;
        this.f17426a = (couponRule == null || (parserFpInCoupon = couponRule.getParserFpInCoupon()) == null) ? C7339v.f30921a : AbstractC12165o.m21661P(parserFpInCoupon, new String[]{"|"}, 6);
        this.f17427b = couponRule != null ? couponRule.getParserPatternHyphen() : null;
        this.f17428c = couponRule != null ? couponRule.getParserPatternColorbar() : null;
        this.f17429d = couponRule != null ? couponRule.getParserPatternOnlyCode() : null;
        this.f17430e = couponRule != null ? couponRule.getParserPatternCode() : null;
        this.f17431f = couponRule != null ? couponRule.getParserPatternUsing() : null;
        this.f17432g = couponRule != null ? couponRule.getParserPatternCopy() : null;
        this.f17433h = couponRule != null ? couponRule.getParserPatternCopyReverse() : null;
        this.f17434i = couponRule != null ? couponRule.getParserPatternKeywords() : null;
        this.f17435j = couponRule != null ? couponRule.getParserPatternAlphaNumeric() : null;
        this.f17436k = new C12163m("[⁰¹²³⁴⁵⁶⁷⁸⁹₀₁₂₃₄₅₆₇₈₉]");
    }

    /* JADX INFO: renamed from: i */
    public static String m8198i(String str) {
        String strM19443i = AbstractC10177l0.m19443i("[\\s\\n]+", "compile(...)", str, " ", "replaceAll(...)");
        int length = strM19443i.length() - 1;
        int i11 = 0;
        boolean z9 = false;
        while (i11 <= length) {
            boolean z11 = AbstractC6405j.m14279g(strM19443i.charAt(!z9 ? i11 : length), 32) <= 0;
            if (z9) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i11++;
            } else {
                z9 = true;
            }
        }
        return strM19443i.subSequence(i11, length + 1).toString();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public List getF17426a() {
        return this.f17426a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public String getF17430e() {
        return this.f17430e;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getF17432g() {
        return this.f17432g;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public String getF17433h() {
        return this.f17433h;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public String getF17427b() {
        return this.f17427b;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getF17434i() {
        return this.f17434i;
    }

    /* JADX INFO: renamed from: g */
    public abstract String mo8193g();

    /* JADX WARN: Code duplicated, block: B:239:0x06c3  */
    /* JADX INFO: renamed from: h */
    public final ArrayList m8199h(String screenShot) {
        int i11;
        int i12;
        String strSubstring;
        int i13;
        String strSubstring2;
        AbstractC6405j.m14278f(screenShot, "screenShot");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        int i14 = 1;
        if (arrayList.isEmpty()) {
            String f17427b = getF17427b();
            Pattern patternCompile = f17427b != null ? Pattern.compile(f17427b) : null;
            Matcher matcher = patternCompile != null ? patternCompile.matcher(screenShot) : null;
            while (matcher != null && matcher.find()) {
                String strGroup = matcher.group();
                Log.m6501a(mo8193g(), " Printing coupon, length " + strGroup.length());
                int length = strGroup.length() - 1;
                while (true) {
                    if ((length < 0 || AbstractC6405j.m14279g(strGroup.charAt(length), 65) < 0 || AbstractC6405j.m14279g(strGroup.charAt(length), 90) > 0) && ((AbstractC6405j.m14279g(strGroup.charAt(length), 48) < 0 || AbstractC6405j.m14279g(strGroup.charAt(length), 57) > 0) && strGroup.charAt(length) != '-')) {
                        break;
                    }
                    length--;
                }
                String strSubstring3 = strGroup.substring(length + 1);
                AbstractC6405j.m14277e(strSubstring3, "substring(...)");
                String strM8198i = m8198i(strSubstring3);
                if (m8200j(strM8198i)) {
                    Log.m6501a(mo8193g(), " Printing coupon, length " + strM8198i.length());
                    Log.m6501a(mo8193g(), "Pattern Hyphen : matcher group length " + matcher.group().length());
                    arrayList.add(strM8198i);
                }
            }
        }
        if (arrayList.isEmpty()) {
            String str = this.f17428c;
            Pattern patternCompile2 = str != null ? Pattern.compile(str) : null;
            Matcher matcher2 = patternCompile2 != null ? patternCompile2.matcher(screenShot) : null;
            while (matcher2 != null && matcher2.find()) {
                String strGroup2 = matcher2.group();
                Log.m6501a(mo8193g(), "Pattern Colorbar : coupon length " + strGroup2.length());
                int i15 = 0;
                while (strGroup2.charAt(i15) != ':' && strGroup2.charAt(i15) != ' ') {
                    i15++;
                }
                String strSubstring4 = strGroup2.substring(i15 + 1);
                AbstractC6405j.m14277e(strSubstring4, "substring(...)");
                String strM8198i2 = m8198i(strSubstring4);
                if (m8200j(strM8198i2)) {
                    arrayList.add(strM8198i2);
                }
            }
        }
        String str2 = "replaceAll(...)";
        if (arrayList.isEmpty()) {
            String f17432g = getF17432g();
            Pattern patternCompile3 = f17432g != null ? Pattern.compile(f17432g, 8) : null;
            Matcher matcher3 = patternCompile3 != null ? patternCompile3.matcher(AbstractC10177l0.m19443i("'", "compile(...)", screenShot, "", "replaceAll(...)")) : null;
            while (matcher3 != null && matcher3.find() == i14) {
                String strGroup3 = matcher3.group(i14);
                AbstractC6405j.m14277e(strGroup3, "group(...)");
                int i16 = i14;
                long j11 = jCurrentTimeMillis;
                Matcher matcher4 = matcher3;
                Log.m6501a(mo8193g(), "matcher found pattern copy, length " + strGroup3.length());
                int length2 = strGroup3.length() + (-1);
                while (length2 >= 0 && strGroup3.charAt(length2) != ':' && strGroup3.charAt(length2) != ' ') {
                    length2--;
                }
                String strSubstring5 = strGroup3.substring(length2 + 1);
                AbstractC6405j.m14277e(strSubstring5, "substring(...)");
                String strM8198i3 = m8198i(strSubstring5);
                Log.m6501a(mo8193g(), "Length of actualCode " + strM8198i3.length());
                if (m8200j(strM8198i3)) {
                    Log.m6501a(mo8193g(), "Actual Extracted Coupon, length " + strM8198i3.length());
                    Log.m6501a(mo8193g(), "Pattern Copy : matcher group length " + matcher4.group().length());
                    arrayList.add(strM8198i3);
                }
                i14 = i16;
                jCurrentTimeMillis = j11;
                matcher3 = matcher4;
            }
        }
        long j12 = jCurrentTimeMillis;
        int i17 = i14;
        if (arrayList.isEmpty()) {
            String f17433h = getF17433h();
            Pattern patternCompile4 = f17433h != null ? Pattern.compile(f17433h, 8) : null;
            Matcher matcher5 = patternCompile4 != null ? patternCompile4.matcher(AbstractC10177l0.m19443i("[^\\w\\s:#\\-]", "compile(...)", screenShot, "", "replaceAll(...)")) : null;
            while (matcher5 != null) {
                int i18 = i17;
                if (matcher5.find() != i18) {
                    break;
                }
                String strGroup4 = matcher5.group(i18);
                AbstractC6405j.m14277e(strGroup4, "group(...)");
                Matcher matcher6 = matcher5;
                Log.m6501a(mo8193g(), "matcher found reverse copy, length " + strGroup4.length());
                int length3 = strGroup4.length() + (-1);
                while (length3 >= 0 && strGroup4.charAt(length3) != ':' && strGroup4.charAt(length3) != ' ') {
                    length3--;
                }
                String strSubstring6 = strGroup4.substring(length3 + 1);
                AbstractC6405j.m14277e(strSubstring6, "substring(...)");
                Log.m6501a(mo8193g(), "Length of actualCode " + strSubstring6.length());
                String strM8198i4 = m8198i(strSubstring6);
                if (m8200j(strM8198i4)) {
                    Log.m6501a(mo8193g(), "Actual Extracted Coupon, length " + strM8198i4.length());
                    Log.m6501a(mo8193g(), "Pattern Reverse Copy : matcher group length " + matcher6.group().length());
                    arrayList.add(strM8198i4);
                }
                matcher5 = matcher6;
                i17 = 1;
            }
        }
        String str3 = "\n";
        if (arrayList.isEmpty()) {
            String str4 = this.f17429d;
            Pattern patternCompile5 = str4 != null ? Pattern.compile(str4, 10) : null;
            Matcher matcher7 = patternCompile5 != null ? patternCompile5.matcher(AbstractC12172v.m21691l(screenShot, "\"", "", false)) : null;
            while (matcher7 != null && matcher7.find()) {
                String strGroup5 = matcher7.group();
                AbstractC6405j.m14275c(strGroup5);
                if (AbstractC12165o.m21672s(strGroup5, str3, false)) {
                    Log.m6501a(mo8193g(), " new line char found, skip");
                } else {
                    String str5 = str3;
                    String str6 = str2;
                    Matcher matcher8 = matcher7;
                    Log.m6501a(mo8193g(), " Printing coupon, length " + strGroup5.length() + ", 0th group length " + matcher7.group(0).length());
                    int length4 = strGroup5.length();
                    int i19 = length4 + (-1);
                    if (strGroup5.charAt(i19) == '\'' || strGroup5.charAt(i19) == 8217) {
                        i19 = length4 - 2;
                        i13 = i19;
                    } else {
                        i13 = -1;
                    }
                    while (i19 >= 0 && strGroup5.charAt(i19) != ':' && strGroup5.charAt(i19) != ' ' && strGroup5.charAt(i19) != '-') {
                        i19--;
                    }
                    if (i13 != -1) {
                        strSubstring2 = strGroup5.substring(i19 + 2, i13 + 1);
                        AbstractC6405j.m14277e(strSubstring2, "substring(...)");
                        Log.m6501a(mo8193g(), "Extracted Coupon, length " + strSubstring2.length());
                    } else {
                        strSubstring2 = strGroup5.substring(i19 + 1);
                        AbstractC6405j.m14277e(strSubstring2, "substring(...)");
                    }
                    String strM8198i5 = m8198i(strSubstring2);
                    if (m8200j(strM8198i5)) {
                        Log.m6501a(mo8193g(), " Printing coupon, length " + strM8198i5.length());
                        Log.m6501a(mo8193g(), "Pattern OnlyCode : matcher group length " + matcher8.group().length());
                        arrayList.add(strM8198i5);
                    }
                    str3 = str5;
                    str2 = str6;
                    matcher7 = matcher8;
                }
            }
        }
        String str7 = str3;
        String str8 = str2;
        if (arrayList.isEmpty()) {
            String f17430e = getF17430e();
            Pattern patternCompile6 = f17430e != null ? Pattern.compile(f17430e, 10) : null;
            i11 = 0;
            Matcher matcher9 = patternCompile6 != null ? patternCompile6.matcher(AbstractC12172v.m21691l(screenShot, "\"", "", false)) : null;
            while (matcher9 != null && matcher9.find()) {
                String strGroup6 = matcher9.group();
                AbstractC6405j.m14277e(strGroup6, "group(...)");
                int length5 = strGroup6.length() - 1;
                while (length5 >= 0 && strGroup6.charAt(length5) != ':' && strGroup6.charAt(length5) != ' ' && strGroup6.charAt(length5) != '-') {
                    length5--;
                }
                String strSubstring7 = strGroup6.substring(length5 + 1);
                AbstractC6405j.m14277e(strSubstring7, "substring(...)");
                Log.m6501a(mo8193g(), "Length of actualCode " + strSubstring7.length());
                String strM8198i6 = m8198i(strSubstring7);
                if (m8200j(strM8198i6)) {
                    Log.m6501a(mo8193g(), "Actual Extracted Coupon, length " + strM8198i6.length());
                    Log.m6501a(mo8193g(), "Pattern Code : matcher group length " + matcher9.group().length());
                    arrayList.add(strM8198i6);
                }
            }
        } else {
            i11 = 0;
        }
        if (arrayList.isEmpty()) {
            String str9 = this.f17431f;
            Pattern patternCompile7 = str9 != null ? Pattern.compile(str9) : null;
            Matcher matcher10 = patternCompile7 != null ? patternCompile7.matcher(screenShot) : null;
            while (matcher10 != null && matcher10.find()) {
                String strGroup7 = matcher10.group();
                AbstractC6405j.m14277e(strGroup7, "group(...)");
                int length6 = strGroup7.length() - 1;
                while (true) {
                    if (length6 < 0 || strGroup7.charAt(length6) == ':') {
                        break;
                    }
                    if (strGroup7.charAt(length6) == ' ' || strGroup7.charAt(length6) == '-') {
                        break;
                        break;
                    }
                    length6--;
                }
                String strSubstring8 = strGroup7.substring(length6 + 1, strGroup7.length() - 1);
                AbstractC6405j.m14277e(strSubstring8, "substring(...)");
                Log.m6501a(mo8193g(), "Length of actualCode " + strSubstring8.length());
                String strM8198i7 = m8198i(strSubstring8);
                if (m8200j(strM8198i7)) {
                    Log.m6501a(mo8193g(), "Actual Extracted Coupon, length " + strM8198i7.length());
                    Log.m6501a(mo8193g(), "Pattern Using : matcher group length " + matcher10.group().length());
                    arrayList.add(strM8198i7);
                }
            }
        }
        if (arrayList.isEmpty()) {
            String strM21644f = this.f17436k.m21644f(AbstractC10177l0.m19443i("\\n{2,}", "compile(...)", screenShot, str7, str8), new C4010a(9));
            ArrayList<C1531b> arrayList2 = new ArrayList();
            Log.m6501a(mo8193g(), " :: inside alpha numeric function");
            String f17434i = getF17434i();
            Pattern patternCompile8 = f17434i != null ? Pattern.compile(f17434i, 2) : null;
            Matcher matcher11 = patternCompile8 != null ? patternCompile8.matcher(strM21644f) : null;
            while (matcher11 != null && matcher11.find()) {
                arrayList2.add(new C1531b(Integer.valueOf(matcher11.start(1)), Integer.valueOf(matcher11.end(1))));
            }
            String str10 = this.f17435j;
            Pattern patternCompile9 = str10 != null ? Pattern.compile(str10) : null;
            Matcher matcher12 = patternCompile9 != null ? patternCompile9.matcher(strM21644f) : null;
            int i21 = i11;
            String str11 = "";
            while (true) {
                if (matcher12 == null) {
                    i12 = 1;
                    break;
                }
                if (!matcher12.find()) {
                    i12 = 1;
                    break;
                }
                String strGroup8 = matcher12.group(1);
                Log.m6501a(mo8193g(), " alpha numeric, length " + (strGroup8 != null ? Integer.valueOf(strGroup8.length()) : null));
                for (C1531b c1531b : arrayList2) {
                    Integer num = (Integer) c1531b.f6231a;
                    Integer num2 = (Integer) c1531b.f6232b;
                    ArrayList arrayList3 = arrayList2;
                    String str12 = str11;
                    Log.m6501a(mo8193g(), " keyword matched, start index : " + (num == null ? "null" : num) + " end index : " + (num2 != null ? num2 : "null"));
                    if (num2 == null || num == null) {
                        strSubstring = "";
                    } else if (num2.intValue() < matcher12.start(1)) {
                        strSubstring = strM21644f.substring(num2.intValue(), matcher12.start(1));
                        AbstractC6405j.m14277e(strSubstring, "substring(...)");
                    } else if (matcher12.end(1) < num.intValue()) {
                        strSubstring = strM21644f.substring(matcher12.end(1), num.intValue());
                        AbstractC6405j.m14277e(strSubstring, "substring(...)");
                    } else {
                        strSubstring = "";
                    }
                    Log.m6501a(mo8193g(), " potential string, length " + strSubstring.length());
                    Matcher matcher13 = Pattern.compile("\\n").matcher(strSubstring);
                    int i22 = 0;
                    while (matcher13.find()) {
                        i22++;
                        if (i22 > 1) {
                            Log.m6501a(mo8193g(), " more than one line ");
                            break;
                        }
                    }
                    Log.m6501a(mo8193g(), "  number of new lines: " + i22);
                    if (i22 <= 1 && strGroup8 != null && m8200j(strGroup8)) {
                        Log.m6501a(mo8193g(), " can be potential code, length " + strGroup8.length());
                        i21++;
                        arrayList2 = arrayList3;
                        str11 = strGroup8;
                        break;
                    }
                    arrayList2 = arrayList3;
                    str11 = str12;
                }
            }
            String str13 = i21 <= i12 ? str11 : "";
            if (str13.length() > 0 && m8200j(str13)) {
                Log.m6501a(mo8193g(), "found potential code, length " + str13.length());
                arrayList.add(str13);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j12;
        Log.m6501a(mo8193g(), "::Time:: " + jCurrentTimeMillis2);
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m8200j(String str) {
        List f17426a = getF17426a();
        Locale locale = Locale.getDefault();
        AbstractC6405j.m14277e(locale, "getDefault(...)");
        String upperCase = str.toUpperCase(locale);
        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
        if (f17426a.contains(upperCase) || str.length() <= 2) {
            return false;
        }
        Pattern patternCompile = Pattern.compile(".*\\d+.*");
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        if (patternCompile.matcher(str).matches()) {
            return true;
        }
        Locale locale2 = Locale.getDefault();
        AbstractC6405j.m14277e(locale2, "getDefault(...)");
        String upperCase2 = str.toUpperCase(locale2);
        AbstractC6405j.m14277e(upperCase2, "toUpperCase(...)");
        return str.equals(upperCase2);
    }
}
