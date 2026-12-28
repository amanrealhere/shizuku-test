package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.offerdetails.OfferDetailsParser;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.parser.CouponParserLatin;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.ENTITY_TYPE;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.EntropicEntityExtractor;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.model.TextInfo;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import java.io.IOException;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12166p;
import p566xx.AbstractC12172v;
import p566xx.C12163m;
import p566xx.EnumC12164n;
import p578y9.AbstractC12417gd;
import p610zc.C13113q;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractor;", "", "<init>", "()V", "Coupon", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class CouponExtractor {

    /* JADX INFO: renamed from: d */
    public static final Uri f17298d;

    /* JADX INFO: renamed from: a */
    public CouponParserLatin f17299a;

    /* JADX INFO: renamed from: b */
    public OfferDetailsParser f17300b;

    /* JADX INFO: renamed from: c */
    public final C12163m f17301c = new C12163m("(coupon|voucher|promo|discount|offer|deal|claim|redeem|save|code=)", EnumC12164n.IGNORE_CASE);

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractor$Companion;", "", "<init>", "()V", "TAG", "", "SEC_MP_URI", "Landroid/net/Uri;", "COLUMN_DISPLAY_NAME", "COLUMN_URL", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/coupon/CouponExtractor$Coupon;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Coupon {

        /* JADX INFO: renamed from: a */
        public final String f17302a;

        /* JADX INFO: renamed from: b */
        public final String f17303b;

        /* JADX INFO: renamed from: c */
        public final String f17304c;

        /* JADX INFO: renamed from: d */
        public final String f17305d;

        /* JADX INFO: renamed from: e */
        public final String f17306e;

        /* JADX INFO: renamed from: f */
        public final String f17307f;

        /* JADX INFO: renamed from: g */
        public String f17308g = null;

        /* JADX INFO: renamed from: h */
        public String f17309h;

        /* JADX INFO: renamed from: i */
        public final BarcodeEntity f17310i;

        public Coupon(String str, String str2, String str3, String str4, String str5, String str6, String str7, BarcodeEntity barcodeEntity) {
            this.f17302a = str;
            this.f17303b = str2;
            this.f17304c = str3;
            this.f17305d = str4;
            this.f17306e = str5;
            this.f17307f = str6;
            this.f17309h = str7;
            this.f17310i = barcodeEntity;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Coupon)) {
                return false;
            }
            Coupon coupon = (Coupon) obj;
            return AbstractC6405j.m14274b(this.f17302a, coupon.f17302a) && AbstractC6405j.m14274b(this.f17303b, coupon.f17303b) && AbstractC6405j.m14274b(this.f17304c, coupon.f17304c) && AbstractC6405j.m14274b(this.f17305d, coupon.f17305d) && AbstractC6405j.m14274b(this.f17306e, coupon.f17306e) && AbstractC6405j.m14274b(this.f17307f, coupon.f17307f) && AbstractC6405j.m14274b(this.f17308g, coupon.f17308g) && AbstractC6405j.m14274b(this.f17309h, coupon.f17309h) && AbstractC6405j.m14274b(this.f17310i, coupon.f17310i);
        }

        public final int hashCode() {
            String str = this.f17302a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f17303b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f17304c;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f17305d;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f17306e;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f17307f;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.f17308g;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.f17309h;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            BarcodeEntity barcodeEntity = this.f17310i;
            return iHashCode8 + (barcodeEntity != null ? barcodeEntity.hashCode() : 0);
        }

        public final String toString() {
            String str = this.f17308g;
            String str2 = this.f17309h;
            StringBuilder sbM17555p = AbstractC8471a.m17555p("Coupon(couponName=", this.f17302a, ", shopOffer=", this.f17303b, ", validYear=");
            AbstractC0073a.m146B(sbM17555p, this.f17304c, ", validMonth=", this.f17305d, ", validDay=");
            AbstractC0073a.m146B(sbM17555p, this.f17306e, ", brandName=", this.f17307f, ", couponType=");
            AbstractC0073a.m146B(sbM17555p, str, ", couponCodeValue=", str2, ", barcodeData=");
            sbM17555p.append(this.f17310i);
            sbM17555p.append(")");
            return sbM17555p.toString();
        }
    }

    static {
        new Companion(0);
        f17298d = Uri.parse("content://secmedia/media");
    }

    /* JADX INFO: renamed from: d */
    public static String m8146d(String str) {
        String string;
        Matcher matcher = Pattern.compile("^(?:https?:\\/\\/)?(?:[^@\\n]+@)?(?:www\\.)?([^:\\/\\n?]+)").matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group(1);
            string = strGroup != null ? strGroup.toString() : null;
            AbstractC0073a.m148D("found domain ::  ", string, "CouponExtractor");
        } else {
            Log.m6504d("CouponExtractor", "domain not found");
            string = null;
        }
        if (string == null) {
            return null;
        }
        List listM21661P = AbstractC12165o.m21661P(string, new String[]{"."}, 6);
        int size = listM21661P.size() - 2;
        String str2 = "";
        if (size >= 0) {
            int i11 = 0;
            while (true) {
                if (i11 != listM21661P.size() - 2 || !AbstractC6405j.m14274b(listM21661P.get(i11), "co")) {
                    str2 = str2 + listM21661P.get(i11);
                }
                if (i11 == size) {
                    break;
                }
                i11++;
            }
        }
        Log.m6501a("CouponExtractor", "returning this url :: " + str2);
        return str2;
    }

    /* JADX INFO: renamed from: e */
    public static EnumMap m8147e(Context context, String str, EnumSet enumSet) {
        try {
            return EntropicEntityExtractor.m8203a(context, str, enumSet);
        } catch (IOException e2) {
            Log.m6502b("BLoom entities", e2.toString());
            return new EnumMap(ENTITY_TYPE.class);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX INFO: renamed from: g */
    public static String m8148g(Context context, String str) {
        Exception exc;
        ?? r12;
        Throwable th2;
        Integer numValueOf;
        ?? r5;
        AbstractC6405j.m14278f(context, "context");
        long jValueOf = 0L;
        ?? r13 = 0;
        ?? M8146d = 0;
        ?? r14 = 0;
        r13 = 0;
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(str), new String[]{"_id"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    cursorQuery.moveToNext();
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC12417gd.m21935a(cursorQuery, th3);
                        throw th4;
                    }
                }
            }
            Integer numValueOf2 = cursorQuery != null ? Integer.valueOf(cursorQuery.getColumnIndex("_id")) : null;
            if (numValueOf2 != null) {
                jValueOf = Long.valueOf(cursorQuery.getLong(numValueOf2.intValue()));
            }
            AbstractC12417gd.m21935a(cursorQuery, null);
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "cannot fetch media id information from SecMp : ", "CouponExtractor");
        }
        String string = AbstractC12165o.m21669X(AbstractC12166p.m21682c("\n            media_id == " + jValueOf + "\n        ")).toString();
        String[] strArr = {"_display_name", "captured_url"};
        StringBuilder sbM8501r = AbstractC2834b.m8501r("selection :: ", string, " projection :: ");
        sbM8501r.append(strArr);
        Log.m6504d("CouponExtractor", sbM8501r.toString());
        try {
            Cursor cursorQuery2 = context.getContentResolver().query(f17298d, strArr, string, null, null);
            if (cursorQuery2 != null) {
                try {
                    numValueOf = Integer.valueOf(cursorQuery2.getCount());
                } catch (Throwable th5) {
                    th2 = th5;
                    try {
                        throw th2;
                    } catch (Throwable th6) {
                        AbstractC12417gd.m21935a(cursorQuery2, th2);
                        throw th6;
                    }
                }
            } else {
                numValueOf = null;
            }
            Log.m6504d("CouponExtractor", "cursor size :: " + numValueOf);
            if (cursorQuery2 == null || !cursorQuery2.moveToFirst()) {
                Log.m6507g("CouponExtractor", "Got null cursor from table");
                AbstractC12417gd.m21935a(cursorQuery2, null);
                return (String) r14;
            }
            String string2 = cursorQuery2.getString(cursorQuery2.getColumnIndexOrThrow("_display_name"));
            String string3 = cursorQuery2.getString(cursorQuery2.getColumnIndexOrThrow("captured_url"));
            Log.m6504d("CouponExtractor", "title of the image, length " + (string2 != null ? Integer.valueOf(string2.length()) : null) + ", url length " + (string3 != null ? Integer.valueOf(string3.length()) : null));
            if (string3 == null || AbstractC12165o.m21648C(string3)) {
                AbstractC6405j.m14275c(string2);
                List listM21660O = AbstractC12165o.m21660O(string2, new char[]{'_'});
                ?? r11 = listM21660O.get(listM21660O.size() - 1);
                try {
                    String str2 = (String) r11;
                    r11 = str2 != null ? (String) AbstractC12165o.m21661P(str2, new String[]{"."}, 6).get(0) : 0;
                    if ((r11 != 0 ? AbstractC12172v.m21696q(r11) : null) != null) {
                        Log.m6502b("CouponExtractor", "Source app of the image not found");
                        Log.m6504d("CouponExtractor", "extractBrandNamesEN no url or app found for ".concat(str));
                        r5 = r11;
                    } else {
                        M8146d = r11;
                        r5 = r11;
                    }
                } catch (Throwable th7) {
                    th2 = th7;
                    r13 = r11;
                    throw th2;
                }
            } else {
                r5 = 0;
                M8146d = m8146d(string3);
            }
            try {
                cursorQuery2.close();
                return M8146d;
            } catch (Exception e11) {
                exc = e11;
                r12 = r5;
                AbstractC6317a.m14175s(exc, "Error occurred while getting data url/title data for image :: ", "CouponExtractor");
                r14 = r12;
                return (String) r14;
            }
        } catch (Exception e12) {
            exc = e12;
            r12 = r13;
            AbstractC6317a.m14175s(exc, "Error occurred while getting data url/title data for image :: ", "CouponExtractor");
            r14 = r12;
            return (String) r14;
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m8149h(String text) {
        AbstractC6405j.m14278f(text, "text");
        Pattern patternCompile = Pattern.compile("[.,!@#':\"%*+=;|-]");
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(text).replaceAll(" $0 ");
        AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    /* JADX INFO: renamed from: a */
    public abstract Pair mo8150a(Context context, BarcodeEntity barcodeEntity, TextInfo textInfo, String str, List list);

    /* JADX WARN: Code duplicated, block: B:38:0x009f  */
    /* JADX INFO: renamed from: b */
    public final Coupon m8151b(Context context, BarcodeEntity barcodeEntity, TextInfo textInfo, String str, List list) {
        Object obj;
        boolean z9;
        AbstractC6405j.m14278f(context, "context");
        Pair pairMo8150a = mo8150a(context, barcodeEntity, textInfo, str, list);
        if (((Boolean) pairMo8150a.f28131a).booleanValue() && (obj = pairMo8150a.f28132b) != null) {
            Coupon coupon = (Coupon) obj;
            String str2 = coupon.f17302a;
            String str3 = coupon.f17309h;
            boolean z11 = true;
            boolean z12 = str3 == null || str3.length() == 0;
            if (barcodeEntity != null) {
                String string = AbstractC12165o.m21669X(barcodeEntity.f16650d).toString();
                String strName = (AbstractC6405j.m14274b(barcodeEntity.f16651e.name(), C2paManifestList.UNKNOWN_VALUE) && string.length() > 0) ? "SERIALNUMBER" : barcodeEntity.f16651e.name();
                coupon.f17308g = strName;
                coupon.f17309h = string;
            }
            String str4 = coupon.f17309h;
            if (str4 == null) {
                str4 = barcodeEntity != null ? barcodeEntity.f16650d : null;
            }
            if (str4 == null || AbstractC12165o.m21648C(str4)) {
                z9 = false;
            } else {
                String lowerCase = AbstractC12165o.m21669X(str4).toString().toLowerCase(Locale.ROOT);
                AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
                if (AbstractC12172v.m21694o(lowerCase, "http://", false) || AbstractC12172v.m21694o(lowerCase, "https://", false) || AbstractC12165o.m21672s(lowerCase, "www.", false)) {
                    z9 = !this.f17301c.m21640a(lowerCase);
                } else {
                    z9 = false;
                }
            }
            if (!z9) {
                String str5 = coupon.f17303b;
                if (str5 == null || str5.length() == 0) {
                    if (str2 != null && str2.length() != 0) {
                        z11 = false;
                    }
                    if (!z11 || !z12) {
                    }
                }
                return coupon;
            }
            if (str2 != null && str2.length() != 0) {
                z11 = false;
            }
            if (!z11 || !z12) {
                return coupon;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public String mo8152c(Coupon coupon) {
        return coupon.f17302a;
    }

    /* JADX INFO: renamed from: f */
    public final C13113q m8153f(Coupon coupon) {
        C13113q c13113q = new C13113q();
        c13113q.m22593y("Classification", "Coupon");
        C13113q c13113q2 = new C13113q();
        String strMo8152c = mo8152c(coupon);
        if (strMo8152c == null) {
            strMo8152c = "N/A";
        }
        c13113q2.m22593y("CouponName", strMo8152c);
        String str = coupon.f17303b;
        if (str == null) {
            str = "N/A";
        }
        c13113q2.m22593y("ShopOffer", str);
        String str2 = coupon.f17304c;
        if (str2 == null) {
            str2 = "N/A";
        }
        c13113q2.m22593y("ValidYear", str2);
        String str3 = coupon.f17305d;
        if (str3 == null) {
            str3 = "N/A";
        }
        c13113q2.m22593y("ValidMonth", str3);
        String str4 = coupon.f17306e;
        if (str4 == null) {
            str4 = "N/A";
        }
        c13113q2.m22593y("ValidDay", str4);
        String str5 = coupon.f17307f;
        if (str5 == null) {
            str5 = "N/A";
        }
        c13113q2.m22593y("Brand", str5);
        String str6 = coupon.f17308g;
        if (str6 == null) {
            str6 = "N/A";
        }
        c13113q2.m22593y("CouponType", str6);
        String str7 = coupon.f17309h;
        if (str7 == null) {
            str7 = "N/A";
        }
        c13113q2.m22593y("CouponCodeValue", str7);
        c13113q2.m22593y("HowToUse", "N/A");
        c13113q.m22590v("Coupon", c13113q2);
        BarcodeEntity barcodeEntity = coupon.f17310i;
        if (barcodeEntity != null) {
            C13113q c13113q3 = new C13113q();
            c13113q3.m22593y("VALUE", barcodeEntity.f16650d);
            c13113q3.m22593y("TYPE", barcodeEntity.f16651e.name());
            c13113q3.m22593y("RECT", barcodeEntity.f16647a.flattenToString());
            c13113q.m22590v("BARCODE", c13113q3);
        }
        return c13113q;
    }
}
