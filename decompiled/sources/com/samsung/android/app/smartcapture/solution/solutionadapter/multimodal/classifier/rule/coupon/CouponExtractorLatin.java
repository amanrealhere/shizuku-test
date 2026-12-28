package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.CouponRule;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.ENTITY_TYPE;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.model.Block;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.text.entity.BasicEntity;
import com.samsung.android.sdk.scs.p071ai.text.entity.BasicEntityExtractor;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p566xx.C12163m;
import p566xx.EnumC12164n;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractorLatin;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractor;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class CouponExtractorLatin extends CouponExtractor {

    /* JADX INFO: renamed from: e */
    public final C12163m f17347e = new C12163m("(monthly|yearly|daily|quarterly|weekly)", EnumC12164n.IGNORE_CASE);

    /* JADX INFO: renamed from: f */
    public final String f17348f;

    /* JADX INFO: renamed from: g */
    public final String f17349g;

    /* JADX INFO: renamed from: h */
    public final String f17350h;

    /* JADX INFO: renamed from: i */
    public final int f17351i;

    /* JADX INFO: renamed from: j */
    public final int f17352j;

    /* JADX INFO: renamed from: k */
    public final String f17353k;

    public CouponExtractorLatin(CouponRule couponRule) {
        this.f17348f = couponRule != null ? couponRule.getExtractorKeywords() : null;
        this.f17349g = couponRule != null ? couponRule.getExtractorExpiryDateKeywords() : null;
        this.f17350h = couponRule != null ? couponRule.getNegativeExpiryRegexPattern() : null;
        this.f17351i = 3;
        this.f17352j = 5;
        this.f17353k = "[Coupon]";
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractor
    /* JADX INFO: renamed from: c */
    public final String mo8152c(CouponExtractor.Coupon coupon) {
        String str = coupon.f17303b;
        return (str == null || str.length() == 0) ? this.f17353k : str;
    }

    /* JADX INFO: renamed from: i */
    public List mo8168i(Context context, String str, String str2) {
        String strM8148g;
        ArrayList arrayList;
        AbstractC6405j.m14278f(context, "context");
        String strM8149h = str != null ? CouponExtractor.m8149h(str) : null;
        EnumSet enumSetOf = EnumSet.of(mo8154j(), ENTITY_TYPE.BRAND_NAMES, ENTITY_TYPE.LOCATION_STATE_AND_POPULAR_CITY);
        AbstractC6405j.m14277e(enumSetOf, "of(...)");
        List list = (List) CouponExtractor.m8147e(context, strM8149h, enumSetOf).get(mo8154j());
        ArrayList arrayListM15766x0 = list != null ? AbstractC7332o.m15766x0(list) : null;
        if ((arrayListM15766x0 == null || arrayListM15766x0.isEmpty()) && (strM8148g = CouponExtractor.m8148g(context, str2)) != null) {
            arrayListM15766x0 = AbstractC7333p.m15782l(strM8148g);
        }
        if (arrayListM15766x0 != null) {
            arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM15766x0, 10));
            int i11 = 0;
            for (Object obj : arrayListM15766x0) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                String str3 = (String) obj;
                Matcher matcher = str3 != null ? Pattern.compile("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$").matcher(str3) : null;
                arrayList.add(matcher != null ? matcher.replaceAll("") : null);
                i11 = i12;
            }
        } else {
            arrayList = null;
        }
        List listM14297b = AbstractC6419x.m14297b(arrayList);
        if (listM14297b == null || listM14297b.isEmpty()) {
            return null;
        }
        return listM14297b;
    }

    /* JADX INFO: renamed from: j */
    public abstract ENTITY_TYPE mo8154j();

    /* JADX WARN: Code duplicated, block: B:106:0x0371  */
    /* JADX WARN: Code duplicated, block: B:140:0x045a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0460  */
    /* JADX WARN: Code duplicated, block: B:143:0x0482  */
    /* JADX WARN: Code duplicated, block: B:57:0x01a9 A[DONT_INVERT, EDGE_INSN: B:57:0x01a9->B:60:0x01b0 BREAK  A[LOOP:3: B:40:0x0175->B:59:0x01ad]] */
    /* JADX WARN: Code duplicated, block: B:58:0x01ab A[EDGE_INSN: B:58:0x01ab->B:60:0x01b0 BREAK  A[LOOP:3: B:40:0x0175->B:59:0x01ad]] */
    /* JADX WARN: Instruction removed from duplicated block: B:142:0x0460, please report this as an issue */
    /* JADX INFO: renamed from: k */
    public final String m8169k(String inputText, ArrayList arrayList, List list) {
        boolean z9;
        BasicEntity basicEntity;
        BasicEntity basicEntity2;
        ArrayList arrayList2;
        Iterator it;
        String str;
        BasicEntity basicEntity3;
        boolean z11;
        String str2;
        int size;
        AbstractC6405j.m14278f(inputText, "inputText");
        Log.m6504d(mo8157o(), "inside expiry date function");
        String str3 = " ";
        String strM19443i = AbstractC10177l0.m19443i(" {2,}", "compile(...)", AbstractC12172v.m21691l(inputText, "\n", " ", false), " ", "replaceAll(...)");
        Pattern patternMo8155l = mo8155l();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Log.m6501a(mo8157o(), "getExpiryDate beeResults.size-->" + list.size());
        String str4 = "";
        if (list.isEmpty()) {
            return "";
        }
        Matcher matcher = patternMo8155l != null ? patternMo8155l.matcher(strM19443i) : null;
        while (true) {
            z9 = true;
            if (matcher == null || !matcher.find()) {
                break;
            }
            String strGroup = matcher.group();
            AbstractC6405j.m14277e(strGroup, "group(...)");
            Pattern patternCompile = Pattern.compile("(through|thru)");
            AbstractC6405j.m14277e(patternCompile, "compile(...)");
            if (patternCompile.matcher(strGroup).find()) {
                arrayList3.add(new Pair(Integer.valueOf(matcher.start()), Integer.valueOf(matcher.end())));
            }
            arrayList4.add(new Pair(Integer.valueOf(matcher.start()), Integer.valueOf(matcher.end())));
        }
        BasicEntity basicEntity4 = new BasicEntity();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (Object obj : list) {
            BasicEntity basicEntity5 = (BasicEntity) obj;
            boolean z12 = z9;
            if ((basicEntity5.getType() == BasicEntityExtractor.EntityType.DATE_TIME || basicEntity5.getType() == BasicEntityExtractor.EntityType.DATE_TIME_NUMERAL) && !basicEntity5.isRelative()) {
                String string = basicEntity5.getString();
                AbstractC6405j.m14277e(string, "getString(...)");
                if (!this.f17347e.m21642d(string) && basicEntity5.getEndDateTime() != null && (basicEntity5.getUnresolvedEndDateTimeUnit() == null || !basicEntity5.getUnresolvedEndDateTimeUnit().contains(BasicEntityExtractor.DateTimeUnit.DATE))) {
                    arrayList6.add(obj);
                }
            }
            z9 = z12;
        }
        boolean z13 = z9;
        Iterator it2 = arrayList6.iterator();
        int iMin = 10;
        BasicEntity basicEntity6 = null;
        while (it2.hasNext()) {
            BasicEntity basicEntity7 = (BasicEntity) it2.next();
            BasicEntity basicEntity8 = basicEntity4;
            String str5 = str3;
            Log.m6501a(mo8157o(), "checking for " + basicEntity7.getString());
            Log.m6504d(mo8157o(), "date entity in question :: " + basicEntity7.getEndDateTime());
            if (basicEntity7.hasMonth()) {
                String string2 = basicEntity7.getString();
                AbstractC6405j.m14277e(string2, "getString(...)");
                for (int i11 = 0; i11 < string2.length(); i11++) {
                    if (Character.isDigit(string2.charAt(i11))) {
                        if (!m8171p(basicEntity7, arrayList)) {
                            if ((basicEntity6 != null ? basicEntity6.getType() : null) != BasicEntityExtractor.EntityType.DATE_TIME) {
                                if (basicEntity6 == null) {
                                    break;
                                }
                                basicEntity6 = basicEntity7;
                                break;
                            }
                            if (!basicEntity7.getEndDateTime().after(basicEntity6 != null ? basicEntity6.getEndDateTime() : null)) {
                                if (basicEntity6 == null) {
                                    break;
                                }
                                basicEntity6 = basicEntity7;
                                break;
                            }
                            basicEntity6 = basicEntity7;
                            break;
                        }
                        break;
                    }
                }
            }
            Iterator it3 = arrayList4.iterator();
            AbstractC6405j.m14277e(it3, "iterator(...)");
            BasicEntity basicEntity9 = basicEntity8;
            while (true) {
                if (!it3.hasNext()) {
                    basicEntity2 = basicEntity9;
                    arrayList2 = arrayList4;
                    it = it2;
                    str = str4;
                    basicEntity3 = basicEntity6;
                    break;
                }
                Object next = it3.next();
                AbstractC6405j.m14277e(next, "next(...)");
                Pair pair = (Pair) next;
                Object obj2 = pair.f28132b;
                Iterator it4 = it3;
                Object obj3 = pair.f28131a;
                basicEntity2 = basicEntity9;
                String strMo8157o = mo8157o();
                Number number = (Number) obj3;
                arrayList2 = arrayList4;
                Number number2 = (Number) obj2;
                it = it2;
                String strSubstring = strM19443i.substring(number.intValue(), number2.intValue());
                AbstractC6405j.m14277e(strSubstring, "substring(...)");
                basicEntity3 = basicEntity6;
                Log.m6501a(strMo8157o, " checking for keyword ".concat(strSubstring));
                Log.m6501a(mo8157o(), " keyword start index are ( " + obj3 + " , " + obj2 + " )");
                str = str4;
                Log.m6501a(mo8157o(), AbstractC6317a.m14167k(" date string  start index are ( ", " , ", " )", basicEntity7.getStartIndex(), basicEntity7.getEndIndex()));
                if (number.intValue() == basicEntity7.getStartIndex() || (number2.intValue() >= basicEntity7.getStartIndex() && number2.intValue() < basicEntity7.getEndIndex())) {
                    size = 0;
                } else if (number2.intValue() >= basicEntity7.getStartIndex() || basicEntity7.getStartIndex() >= strM19443i.length()) {
                    number.intValue();
                    basicEntity7.getEndIndex();
                    size = -1;
                } else {
                    String strSubstring2 = strM19443i.substring(number2.intValue(), basicEntity7.getStartIndex());
                    AbstractC6405j.m14277e(strSubstring2, "substring(...)");
                    size = AbstractC12165o.m21661P(AbstractC12165o.m21669X(strSubstring2).toString(), new String[]{str5}, 6).size();
                }
                Log.m6501a(mo8157o(), "curr distance is " + size);
                if (size == -1) {
                    break;
                }
                if (size < iMin) {
                    String strMo8157o2 = mo8157o();
                    String string3 = basicEntity7.getString();
                    StringBuilder sbM8502s = AbstractC2834b.m8502s(" curr distance i.e ", " is less the minDistance i.e ", " for ", size, iMin);
                    sbM8502s.append(string3);
                    Log.m6501a(strMo8157o2, sbM8502s.toString());
                    Log.m6501a(mo8157o(), " found date entity  " + basicEntity7.getString());
                } else {
                    if (size != iMin || (!arrayList3.contains(pair) && (basicEntity2.hasYear() || !basicEntity7.hasYear()))) {
                        basicEntity9 = basicEntity2;
                    } else {
                        Log.m6501a(mo8157o(), "Through keyword came (or) new entity has year and distances match for keyword");
                    }
                    iMin = Math.min(iMin, size);
                    it3 = it4;
                    arrayList4 = arrayList2;
                    it2 = it;
                    basicEntity6 = basicEntity3;
                    str4 = str;
                }
                basicEntity9 = basicEntity7;
                iMin = Math.min(iMin, size);
                it3 = it4;
                arrayList4 = arrayList2;
                it2 = it;
                basicEntity6 = basicEntity3;
                str4 = str;
            }
            if (basicEntity2.getEndDateTime() == null) {
                basicEntity4 = basicEntity2;
            } else {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(basicEntity7.getEndDateTime());
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTime(basicEntity2.getEndDateTime());
                if (calendar2.get(2) == calendar.get(2) && calendar2.get(5) == calendar.get(5) && !basicEntity2.hasYear() && basicEntity7.hasYear()) {
                    Log.m6501a(mo8157o(), "new entity has year and other date parameter matches matches");
                    basicEntity4 = basicEntity7;
                } else {
                    basicEntity4 = basicEntity2;
                }
            }
            if (!basicEntity7.hasMonth()) {
                z11 = false;
                break;
            }
            String string4 = basicEntity7.getString();
            AbstractC6405j.m14277e(string4, "getString(...)");
            int i12 = 0;
            while (true) {
                if (i12 < string4.length()) {
                    if (Character.isDigit(string4.charAt(i12))) {
                        Block blockM8170n = m8170n(basicEntity7, arrayList);
                        String f17349g = getF17349g();
                        if ((f17349g != null ? AbstractC6405j.m14274b((blockM8170n == null || (str2 = blockM8170n.f17466b) == null) ? null : Boolean.valueOf(Pattern.compile(f17349g, 2).matcher(str2).find()), Boolean.TRUE) : false) && !m8171p(basicEntity7, arrayList)) {
                            z11 = z13;
                            break;
                        }
                        break;
                    }
                    i12++;
                }
                z11 = false;
                break;
            }
            if (z11) {
                arrayList5.add(basicEntity7);
            }
            str3 = str5;
            arrayList4 = arrayList2;
            it2 = it;
            basicEntity6 = basicEntity3;
            str4 = str;
        }
        BasicEntity basicEntity10 = basicEntity4;
        String str6 = str4;
        Log.m6501a(mo8157o(), "found date entity  " + basicEntity10.getString());
        Log.m6501a(mo8157o(), " min distance  " + iMin);
        if (iMin < this.f17352j) {
            String string5 = basicEntity10.getString();
            AbstractC6405j.m14277e(string5, "getString(...)");
            if (string5.length() > 0 ? z13 : false) {
                Log.m6501a(mo8157o(), "date string is not empty and distance is less than threshold for " + basicEntity10.getString());
                Log.m6501a(mo8157o(), "getExpiryDate keyword date found ==>" + basicEntity10.getEndDateTime());
                basicEntity = basicEntity10;
            } else if (arrayList5.isEmpty()) {
                basicEntity = basicEntity6;
            } else {
                Log.m6504d(mo8157o(), "Valid Dates :: " + arrayList5.size());
                basicEntity = (BasicEntity) arrayList5.get(0);
            }
        } else if (arrayList5.isEmpty()) {
            Log.m6504d(mo8157o(), "Valid Dates :: " + arrayList5.size());
            basicEntity = (BasicEntity) arrayList5.get(0);
        } else {
            basicEntity = basicEntity6;
        }
        if (basicEntity == null) {
            return str6;
        }
        String str7 = (AbstractC8471a.m17546g(basicEntity.getEndDateTime().getYear() + 1900, str6, "/") + (basicEntity.getEndDateTime().getMonth() + 1) + "/") + basicEntity.getEndDateTime().getDate();
        AbstractC0073a.m148D("returning form getExpiry Date following :: ", str7, mo8157o());
        return str7;
    }

    /* JADX INFO: renamed from: l */
    public abstract Pattern mo8155l();

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getF17349g() {
        return this.f17349g;
    }

    /* JADX INFO: renamed from: n */
    public final Block m8170n(BasicEntity basicEntity, ArrayList arrayList) {
        Object obj;
        Log.m6504d(mo8157o(), "entry log getOCRBlock");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            Block block = (Block) obj2;
            block.getClass();
            if (basicEntity.getStartIndex() < 0 || basicEntity.getEndIndex() > 0) {
                String str = block.f17466b;
                if (str != null) {
                    String string = basicEntity.getString();
                    AbstractC6405j.m14277e(string, "getString(...)");
                    if (AbstractC12165o.m21672s(str, string, false)) {
                    }
                }
            }
            arrayList2.add(obj2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList) {
            ((Block) obj3).getClass();
            if (basicEntity.getStartIndex() >= 0) {
                arrayList3.add(obj3);
            }
        }
        List listM15754p0 = AbstractC7332o.m15754p0(arrayList3, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorLatin$getOCRBlock$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj4, Object obj5) {
                ((Block) obj4).getClass();
                ((Block) obj5).getClass();
                return AbstractC11726g0.m21021b(0, 0);
            }
        });
        if (!arrayList2.isEmpty()) {
            obj = arrayList2.get(0);
        } else {
            if (listM15754p0.isEmpty()) {
                return null;
            }
            obj = listM15754p0.get(listM15754p0.size() - 1);
        }
        return (Block) obj;
    }

    /* JADX INFO: renamed from: o */
    public abstract String mo8157o();

    /* JADX INFO: renamed from: p */
    public final boolean m8171p(BasicEntity basicEntity, ArrayList arrayList) {
        String str;
        Block blockM8170n = m8170n(basicEntity, arrayList);
        String str2 = this.f17350h;
        if (str2 != null) {
            return AbstractC6405j.m14274b((blockM8170n == null || (str = blockM8170n.f17466b) == null) ? null : Boolean.valueOf(Pattern.compile(str2, 2).matcher(str).find()), Boolean.TRUE);
        }
        return false;
    }
}
