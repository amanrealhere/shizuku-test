package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\by\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010#\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001c\u0010&\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u0004\u001a\u0004\b%\u0010\u0006R\u001c\u0010)\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u0004\u001a\u0004\b(\u0010\u0006R\u001c\u0010,\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\u0004\u001a\u0004\b+\u0010\u0006R\u001c\u0010.\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u001c\u00101\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\u0004\u001a\u0004\b0\u0010\u0006R\u001c\u00104\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010\u0004\u001a\u0004\b3\u0010\u0006R\u001c\u00107\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010\u0004\u001a\u0004\b6\u0010\u0006R\u001c\u0010:\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010\u0004\u001a\u0004\b9\u0010\u0006R\u001c\u0010=\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010\u0004\u001a\u0004\b<\u0010\u0006R\u001c\u0010@\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010\u0004\u001a\u0004\b?\u0010\u0006R\u001c\u0010C\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bA\u0010\u0004\u001a\u0004\bB\u0010\u0006R\u001c\u0010F\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bD\u0010\u0004\u001a\u0004\bE\u0010\u0006R\u001c\u0010I\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bG\u0010\u0004\u001a\u0004\bH\u0010\u0006R\u001c\u0010L\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bJ\u0010\u0004\u001a\u0004\bK\u0010\u0006R\u001c\u0010O\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bM\u0010\u0004\u001a\u0004\bN\u0010\u0006R\u001c\u0010R\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bP\u0010\u0004\u001a\u0004\bQ\u0010\u0006R\u001c\u0010U\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bS\u0010\u0004\u001a\u0004\bT\u0010\u0006R\u001c\u0010X\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bV\u0010\u0004\u001a\u0004\bW\u0010\u0006R\u001c\u0010[\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bY\u0010\u0004\u001a\u0004\bZ\u0010\u0006R\u001c\u0010^\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\\\u0010\u0004\u001a\u0004\b]\u0010\u0006R\u001c\u0010a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b_\u0010\u0004\u001a\u0004\b`\u0010\u0006R\u001c\u0010d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bb\u0010\u0004\u001a\u0004\bc\u0010\u0006R\u001c\u0010f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\be\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u001c\u0010i\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bg\u0010\u0004\u001a\u0004\bh\u0010\u0006R\u001c\u0010k\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bj\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u001c\u0010n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bl\u0010\u0004\u001a\u0004\bm\u0010\u0006R\u001c\u0010p\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bo\u0010\u0004\u001a\u0004\b \u0010\u0006R\u001c\u0010s\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bq\u0010\u0004\u001a\u0004\br\u0010\u0006R\u001c\u0010u\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bt\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010w\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bv\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010z\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bx\u0010\u0004\u001a\u0004\by\u0010\u0006¨\u0006{"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/CouponRule;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "G", "()Ljava/lang/String;", "parserFpInCoupon", "b", "M", "parserPatternHyphen", "c", "J", "parserPatternColorbar", "d", "O", "parserPatternOnlyCode", "e", "I", "parserPatternCode", "f", "P", "parserPatternUsing", "s", "K", "parserPatternCopy", "H", "L", "parserPatternCopyReverse", "N", "parserPatternKeywords", "parserPatternAlphaNumeric", "Q", "extractorExpiryDateKeywords", "X", "extractorKeywords", "Y", "z", "offerPatternPlus", "Z", "B", "offerPatternPlusRs", "V1", "A", "offerPatternPlusBonus", "h2", "offerPatternCodeCB", "i2", "t", "offerPatternCodePercent", "j2", "D", "offerPatternSave", "k2", "E", "offerPatternUpto", "l2", "q", "offerPatternBuyGet", "m2", "r", "offerPatternBuyGet2", "n2", "F", "offerPatternVoucher", "o2", "x", "offerPatternInterest", "p2", "u", "offerPatternFlat", "q2", "C", "offerPatternPrice", "r2", "o", "offerPatternAtTheRate", "s2", "y", "offerPatternNonKeywordHyphen", "t2", "p", "offerPatternBigBazaar", "u2", "w", "offerPatternHotelFree", "v2", "v", "offerPatternFreeGetWith", "w2", "l", "offerDescontode", "x2", "m", "offerMcOffer", "y2", "n", "offerPattern", "z2", "k", "numericGiftCardCouponKeyword", "A2", "filterCouponNameKeyword", "B2", "h", "negativeCouponNamePattern", "C2", "expiryRegexPattern", "D2", "j", "negativeExpiryRegexPattern", "E2", "rangeExpiryRegexPattern", "F2", "i", "negativeCouponRegexPattern", "G2", "excludeRegexPattern", "H2", "allUsedLetterRegexPattern", "I2", "g", "negativeBarcodeSchemePattern", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class CouponRule implements Parcelable {
    public static final Parcelable.Creator<CouponRule> CREATOR = new Creator();

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    @InterfaceC0241b("filterCouponNameKeyword")
    private final String filterCouponNameKeyword;

    /* JADX INFO: renamed from: B2, reason: from kotlin metadata */
    @InterfaceC0241b("negativeCouponNamePattern")
    private final String negativeCouponNamePattern;

    /* JADX INFO: renamed from: C2, reason: from kotlin metadata */
    @InterfaceC0241b("expiryRegexPattern")
    private final String expiryRegexPattern;

    /* JADX INFO: renamed from: D2, reason: from kotlin metadata */
    @InterfaceC0241b("negativeExpiryRegexPattern")
    private final String negativeExpiryRegexPattern;

    /* JADX INFO: renamed from: E2, reason: from kotlin metadata */
    @InterfaceC0241b("rangeExpiryRegexPattern")
    private final String rangeExpiryRegexPattern;

    /* JADX INFO: renamed from: F2, reason: from kotlin metadata */
    @InterfaceC0241b("negativeCouponRegexPattern")
    private final String negativeCouponRegexPattern;

    /* JADX INFO: renamed from: G2, reason: from kotlin metadata */
    @InterfaceC0241b("excludeRegexPattern")
    private final String excludeRegexPattern;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @InterfaceC0241b("parserPatternCopyReverse")
    private final String parserPatternCopyReverse;

    /* JADX INFO: renamed from: H2, reason: from kotlin metadata */
    @InterfaceC0241b("allUsedLetterRegexPattern")
    private final String allUsedLetterRegexPattern;

    /* JADX INFO: renamed from: I2, reason: from kotlin metadata */
    @InterfaceC0241b("negativeBarcodeSchemePattern")
    private final String negativeBarcodeSchemePattern;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @InterfaceC0241b("parserPatternKeywords")
    private final String parserPatternKeywords;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @InterfaceC0241b("parserPatternAlphaNumeric")
    private final String parserPatternAlphaNumeric;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @InterfaceC0241b("extractorExpiryDateKeywords")
    private final String extractorExpiryDateKeywords;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternPlusBonus")
    private final String offerPatternPlusBonus;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @InterfaceC0241b("extractorKeywords")
    private final String extractorKeywords;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternPlus")
    private final String offerPatternPlus;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternPlusRs")
    private final String offerPatternPlusRs;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("parserFpInCoupon")
    private final String parserFpInCoupon;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("parserPatternHyphen")
    private final String parserPatternHyphen;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("parserPatternColorbar")
    private final String parserPatternColorbar;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("parserPatternOnlyCode")
    private final String parserPatternOnlyCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @InterfaceC0241b("parserPatternCode")
    private final String parserPatternCode;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @InterfaceC0241b("parserPatternUsing")
    private final String parserPatternUsing;

    /* JADX INFO: renamed from: h2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternCodeCB")
    private final String offerPatternCodeCB;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternCodePercent")
    private final String offerPatternCodePercent;

    /* JADX INFO: renamed from: j2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternSave")
    private final String offerPatternSave;

    /* JADX INFO: renamed from: k2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternUpto")
    private final String offerPatternUpto;

    /* JADX INFO: renamed from: l2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternBuyGet")
    private final String offerPatternBuyGet;

    /* JADX INFO: renamed from: m2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternBuyGet2")
    private final String offerPatternBuyGet2;

    /* JADX INFO: renamed from: n2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternVoucher")
    private final String offerPatternVoucher;

    /* JADX INFO: renamed from: o2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternInterest")
    private final String offerPatternInterest;

    /* JADX INFO: renamed from: p2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternFlat")
    private final String offerPatternFlat;

    /* JADX INFO: renamed from: q2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternPrice")
    private final String offerPatternPrice;

    /* JADX INFO: renamed from: r2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternAtTheRate")
    private final String offerPatternAtTheRate;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @InterfaceC0241b("parserPatternCopy")
    private final String parserPatternCopy;

    /* JADX INFO: renamed from: s2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternNonKeywordHyphen")
    private final String offerPatternNonKeywordHyphen;

    /* JADX INFO: renamed from: t2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternBigBazaar")
    private final String offerPatternBigBazaar;

    /* JADX INFO: renamed from: u2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternHotelFree")
    private final String offerPatternHotelFree;

    /* JADX INFO: renamed from: v2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPatternFreeGetWith")
    private final String offerPatternFreeGetWith;

    /* JADX INFO: renamed from: w2, reason: from kotlin metadata */
    @InterfaceC0241b("offerDescontode")
    private final String offerDescontode;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    @InterfaceC0241b("offerMcOffer")
    private final String offerMcOffer;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    @InterfaceC0241b("offerPattern")
    private final String offerPattern;

    /* JADX INFO: renamed from: z2, reason: from kotlin metadata */
    @InterfaceC0241b("numericGiftCardCouponKeyword")
    private final String numericGiftCardCouponKeyword;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<CouponRule> {
        @Override // android.os.Parcelable.Creator
        public final CouponRule createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new CouponRule(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final CouponRule[] newArray(int i11) {
            return new CouponRule[i11];
        }
    }

    public CouponRule(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43) {
        this.parserFpInCoupon = str;
        this.parserPatternHyphen = str2;
        this.parserPatternColorbar = str3;
        this.parserPatternOnlyCode = str4;
        this.parserPatternCode = str5;
        this.parserPatternUsing = str6;
        this.parserPatternCopy = str7;
        this.parserPatternCopyReverse = str8;
        this.parserPatternKeywords = str9;
        this.parserPatternAlphaNumeric = str10;
        this.extractorExpiryDateKeywords = str11;
        this.extractorKeywords = str12;
        this.offerPatternPlus = str13;
        this.offerPatternPlusRs = str14;
        this.offerPatternPlusBonus = str15;
        this.offerPatternCodeCB = str16;
        this.offerPatternCodePercent = str17;
        this.offerPatternSave = str18;
        this.offerPatternUpto = str19;
        this.offerPatternBuyGet = str20;
        this.offerPatternBuyGet2 = str21;
        this.offerPatternVoucher = str22;
        this.offerPatternInterest = str23;
        this.offerPatternFlat = str24;
        this.offerPatternPrice = str25;
        this.offerPatternAtTheRate = str26;
        this.offerPatternNonKeywordHyphen = str27;
        this.offerPatternBigBazaar = str28;
        this.offerPatternHotelFree = str29;
        this.offerPatternFreeGetWith = str30;
        this.offerDescontode = str31;
        this.offerMcOffer = str32;
        this.offerPattern = str33;
        this.numericGiftCardCouponKeyword = str34;
        this.filterCouponNameKeyword = str35;
        this.negativeCouponNamePattern = str36;
        this.expiryRegexPattern = str37;
        this.negativeExpiryRegexPattern = str38;
        this.rangeExpiryRegexPattern = str39;
        this.negativeCouponRegexPattern = str40;
        this.excludeRegexPattern = str41;
        this.allUsedLetterRegexPattern = str42;
        this.negativeBarcodeSchemePattern = str43;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final String getOfferPatternPlusBonus() {
        return this.offerPatternPlusBonus;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getOfferPatternPlusRs() {
        return this.offerPatternPlusRs;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final String getOfferPatternPrice() {
        return this.offerPatternPrice;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getOfferPatternSave() {
        return this.offerPatternSave;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final String getOfferPatternUpto() {
        return this.offerPatternUpto;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final String getOfferPatternVoucher() {
        return this.offerPatternVoucher;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final String getParserFpInCoupon() {
        return this.parserFpInCoupon;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final String getParserPatternAlphaNumeric() {
        return this.parserPatternAlphaNumeric;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final String getParserPatternCode() {
        return this.parserPatternCode;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final String getParserPatternColorbar() {
        return this.parserPatternColorbar;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final String getParserPatternCopy() {
        return this.parserPatternCopy;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final String getParserPatternCopyReverse() {
        return this.parserPatternCopyReverse;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final String getParserPatternHyphen() {
        return this.parserPatternHyphen;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final String getParserPatternKeywords() {
        return this.parserPatternKeywords;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final String getParserPatternOnlyCode() {
        return this.parserPatternOnlyCode;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final String getParserPatternUsing() {
        return this.parserPatternUsing;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final String getRangeExpiryRegexPattern() {
        return this.rangeExpiryRegexPattern;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAllUsedLetterRegexPattern() {
        return this.allUsedLetterRegexPattern;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getExcludeRegexPattern() {
        return this.excludeRegexPattern;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getExpiryRegexPattern() {
        return this.expiryRegexPattern;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getExtractorExpiryDateKeywords() {
        return this.extractorExpiryDateKeywords;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getExtractorKeywords() {
        return this.extractorKeywords;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponRule)) {
            return false;
        }
        CouponRule couponRule = (CouponRule) obj;
        return AbstractC6405j.m14274b(this.parserFpInCoupon, couponRule.parserFpInCoupon) && AbstractC6405j.m14274b(this.parserPatternHyphen, couponRule.parserPatternHyphen) && AbstractC6405j.m14274b(this.parserPatternColorbar, couponRule.parserPatternColorbar) && AbstractC6405j.m14274b(this.parserPatternOnlyCode, couponRule.parserPatternOnlyCode) && AbstractC6405j.m14274b(this.parserPatternCode, couponRule.parserPatternCode) && AbstractC6405j.m14274b(this.parserPatternUsing, couponRule.parserPatternUsing) && AbstractC6405j.m14274b(this.parserPatternCopy, couponRule.parserPatternCopy) && AbstractC6405j.m14274b(this.parserPatternCopyReverse, couponRule.parserPatternCopyReverse) && AbstractC6405j.m14274b(this.parserPatternKeywords, couponRule.parserPatternKeywords) && AbstractC6405j.m14274b(this.parserPatternAlphaNumeric, couponRule.parserPatternAlphaNumeric) && AbstractC6405j.m14274b(this.extractorExpiryDateKeywords, couponRule.extractorExpiryDateKeywords) && AbstractC6405j.m14274b(this.extractorKeywords, couponRule.extractorKeywords) && AbstractC6405j.m14274b(this.offerPatternPlus, couponRule.offerPatternPlus) && AbstractC6405j.m14274b(this.offerPatternPlusRs, couponRule.offerPatternPlusRs) && AbstractC6405j.m14274b(this.offerPatternPlusBonus, couponRule.offerPatternPlusBonus) && AbstractC6405j.m14274b(this.offerPatternCodeCB, couponRule.offerPatternCodeCB) && AbstractC6405j.m14274b(this.offerPatternCodePercent, couponRule.offerPatternCodePercent) && AbstractC6405j.m14274b(this.offerPatternSave, couponRule.offerPatternSave) && AbstractC6405j.m14274b(this.offerPatternUpto, couponRule.offerPatternUpto) && AbstractC6405j.m14274b(this.offerPatternBuyGet, couponRule.offerPatternBuyGet) && AbstractC6405j.m14274b(this.offerPatternBuyGet2, couponRule.offerPatternBuyGet2) && AbstractC6405j.m14274b(this.offerPatternVoucher, couponRule.offerPatternVoucher) && AbstractC6405j.m14274b(this.offerPatternInterest, couponRule.offerPatternInterest) && AbstractC6405j.m14274b(this.offerPatternFlat, couponRule.offerPatternFlat) && AbstractC6405j.m14274b(this.offerPatternPrice, couponRule.offerPatternPrice) && AbstractC6405j.m14274b(this.offerPatternAtTheRate, couponRule.offerPatternAtTheRate) && AbstractC6405j.m14274b(this.offerPatternNonKeywordHyphen, couponRule.offerPatternNonKeywordHyphen) && AbstractC6405j.m14274b(this.offerPatternBigBazaar, couponRule.offerPatternBigBazaar) && AbstractC6405j.m14274b(this.offerPatternHotelFree, couponRule.offerPatternHotelFree) && AbstractC6405j.m14274b(this.offerPatternFreeGetWith, couponRule.offerPatternFreeGetWith) && AbstractC6405j.m14274b(this.offerDescontode, couponRule.offerDescontode) && AbstractC6405j.m14274b(this.offerMcOffer, couponRule.offerMcOffer) && AbstractC6405j.m14274b(this.offerPattern, couponRule.offerPattern) && AbstractC6405j.m14274b(this.numericGiftCardCouponKeyword, couponRule.numericGiftCardCouponKeyword) && AbstractC6405j.m14274b(this.filterCouponNameKeyword, couponRule.filterCouponNameKeyword) && AbstractC6405j.m14274b(this.negativeCouponNamePattern, couponRule.negativeCouponNamePattern) && AbstractC6405j.m14274b(this.expiryRegexPattern, couponRule.expiryRegexPattern) && AbstractC6405j.m14274b(this.negativeExpiryRegexPattern, couponRule.negativeExpiryRegexPattern) && AbstractC6405j.m14274b(this.rangeExpiryRegexPattern, couponRule.rangeExpiryRegexPattern) && AbstractC6405j.m14274b(this.negativeCouponRegexPattern, couponRule.negativeCouponRegexPattern) && AbstractC6405j.m14274b(this.excludeRegexPattern, couponRule.excludeRegexPattern) && AbstractC6405j.m14274b(this.allUsedLetterRegexPattern, couponRule.allUsedLetterRegexPattern) && AbstractC6405j.m14274b(this.negativeBarcodeSchemePattern, couponRule.negativeBarcodeSchemePattern);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getFilterCouponNameKeyword() {
        return this.filterCouponNameKeyword;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getNegativeBarcodeSchemePattern() {
        return this.negativeBarcodeSchemePattern;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getNegativeCouponNamePattern() {
        return this.negativeCouponNamePattern;
    }

    public final int hashCode() {
        String str = this.parserFpInCoupon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.parserPatternHyphen;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.parserPatternColorbar;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.parserPatternOnlyCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.parserPatternCode;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.parserPatternUsing;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.parserPatternCopy;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.parserPatternCopyReverse;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.parserPatternKeywords;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.parserPatternAlphaNumeric;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.extractorExpiryDateKeywords;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.extractorKeywords;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.offerPatternPlus;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.offerPatternPlusRs;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.offerPatternPlusBonus;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.offerPatternCodeCB;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.offerPatternCodePercent;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.offerPatternSave;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.offerPatternUpto;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.offerPatternBuyGet;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.offerPatternBuyGet2;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.offerPatternVoucher;
        int iHashCode22 = (iHashCode21 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.offerPatternInterest;
        int iHashCode23 = (iHashCode22 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.offerPatternFlat;
        int iHashCode24 = (iHashCode23 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.offerPatternPrice;
        int iHashCode25 = (iHashCode24 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.offerPatternAtTheRate;
        int iHashCode26 = (iHashCode25 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.offerPatternNonKeywordHyphen;
        int iHashCode27 = (iHashCode26 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.offerPatternBigBazaar;
        int iHashCode28 = (iHashCode27 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.offerPatternHotelFree;
        int iHashCode29 = (iHashCode28 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.offerPatternFreeGetWith;
        int iHashCode30 = (iHashCode29 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.offerDescontode;
        int iHashCode31 = (iHashCode30 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.offerMcOffer;
        int iHashCode32 = (iHashCode31 + (str32 == null ? 0 : str32.hashCode())) * 31;
        String str33 = this.offerPattern;
        int iHashCode33 = (iHashCode32 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.numericGiftCardCouponKeyword;
        int iHashCode34 = (iHashCode33 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.filterCouponNameKeyword;
        int iHashCode35 = (iHashCode34 + (str35 == null ? 0 : str35.hashCode())) * 31;
        String str36 = this.negativeCouponNamePattern;
        int iHashCode36 = (iHashCode35 + (str36 == null ? 0 : str36.hashCode())) * 31;
        String str37 = this.expiryRegexPattern;
        int iHashCode37 = (iHashCode36 + (str37 == null ? 0 : str37.hashCode())) * 31;
        String str38 = this.negativeExpiryRegexPattern;
        int iHashCode38 = (iHashCode37 + (str38 == null ? 0 : str38.hashCode())) * 31;
        String str39 = this.rangeExpiryRegexPattern;
        int iHashCode39 = (iHashCode38 + (str39 == null ? 0 : str39.hashCode())) * 31;
        String str40 = this.negativeCouponRegexPattern;
        int iHashCode40 = (iHashCode39 + (str40 == null ? 0 : str40.hashCode())) * 31;
        String str41 = this.excludeRegexPattern;
        int iHashCode41 = (iHashCode40 + (str41 == null ? 0 : str41.hashCode())) * 31;
        String str42 = this.allUsedLetterRegexPattern;
        int iHashCode42 = (iHashCode41 + (str42 == null ? 0 : str42.hashCode())) * 31;
        String str43 = this.negativeBarcodeSchemePattern;
        return iHashCode42 + (str43 != null ? str43.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getNegativeCouponRegexPattern() {
        return this.negativeCouponRegexPattern;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getNegativeExpiryRegexPattern() {
        return this.negativeExpiryRegexPattern;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getNumericGiftCardCouponKeyword() {
        return this.numericGiftCardCouponKeyword;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getOfferDescontode() {
        return this.offerDescontode;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getOfferMcOffer() {
        return this.offerMcOffer;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getOfferPattern() {
        return this.offerPattern;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getOfferPatternAtTheRate() {
        return this.offerPatternAtTheRate;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getOfferPatternBigBazaar() {
        return this.offerPatternBigBazaar;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getOfferPatternBuyGet() {
        return this.offerPatternBuyGet;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getOfferPatternBuyGet2() {
        return this.offerPatternBuyGet2;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getOfferPatternCodeCB() {
        return this.offerPatternCodeCB;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getOfferPatternCodePercent() {
        return this.offerPatternCodePercent;
    }

    public final String toString() {
        String str = this.parserFpInCoupon;
        String str2 = this.parserPatternHyphen;
        String str3 = this.parserPatternColorbar;
        String str4 = this.parserPatternOnlyCode;
        String str5 = this.parserPatternCode;
        String str6 = this.parserPatternUsing;
        String str7 = this.parserPatternCopy;
        String str8 = this.parserPatternCopyReverse;
        String str9 = this.parserPatternKeywords;
        String str10 = this.parserPatternAlphaNumeric;
        String str11 = this.extractorExpiryDateKeywords;
        String str12 = this.extractorKeywords;
        String str13 = this.offerPatternPlus;
        String str14 = this.offerPatternPlusRs;
        String str15 = this.offerPatternPlusBonus;
        String str16 = this.offerPatternCodeCB;
        String str17 = this.offerPatternCodePercent;
        String str18 = this.offerPatternSave;
        String str19 = this.offerPatternUpto;
        String str20 = this.offerPatternBuyGet;
        String str21 = this.offerPatternBuyGet2;
        String str22 = this.offerPatternVoucher;
        String str23 = this.offerPatternInterest;
        String str24 = this.offerPatternFlat;
        String str25 = this.offerPatternPrice;
        String str26 = this.offerPatternAtTheRate;
        String str27 = this.offerPatternNonKeywordHyphen;
        String str28 = this.offerPatternBigBazaar;
        String str29 = this.offerPatternHotelFree;
        String str30 = this.offerPatternFreeGetWith;
        String str31 = this.offerDescontode;
        String str32 = this.offerMcOffer;
        String str33 = this.offerPattern;
        String str34 = this.numericGiftCardCouponKeyword;
        String str35 = this.filterCouponNameKeyword;
        String str36 = this.negativeCouponNamePattern;
        String str37 = this.expiryRegexPattern;
        String str38 = this.negativeExpiryRegexPattern;
        String str39 = this.rangeExpiryRegexPattern;
        String str40 = this.negativeCouponRegexPattern;
        String str41 = this.excludeRegexPattern;
        String str42 = this.allUsedLetterRegexPattern;
        String str43 = this.negativeBarcodeSchemePattern;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("CouponRule(parserFpInCoupon=", str, ", parserPatternHyphen=", str2, ", parserPatternColorbar=");
        AbstractC0073a.m146B(sbM17555p, str3, ", parserPatternOnlyCode=", str4, ", parserPatternCode=");
        AbstractC0073a.m146B(sbM17555p, str5, ", parserPatternUsing=", str6, ", parserPatternCopy=");
        AbstractC0073a.m146B(sbM17555p, str7, ", parserPatternCopyReverse=", str8, ", parserPatternKeywords=");
        AbstractC0073a.m146B(sbM17555p, str9, ", parserPatternAlphaNumeric=", str10, ", extractorExpiryDateKeywords=");
        AbstractC0073a.m146B(sbM17555p, str11, ", extractorKeywords=", str12, ", offerPatternPlus=");
        AbstractC0073a.m146B(sbM17555p, str13, ", offerPatternPlusRs=", str14, ", offerPatternPlusBonus=");
        AbstractC0073a.m146B(sbM17555p, str15, ", offerPatternCodeCB=", str16, ", offerPatternCodePercent=");
        AbstractC0073a.m146B(sbM17555p, str17, ", offerPatternSave=", str18, ", offerPatternUpto=");
        AbstractC0073a.m146B(sbM17555p, str19, ", offerPatternBuyGet=", str20, ", offerPatternBuyGet2=");
        AbstractC0073a.m146B(sbM17555p, str21, ", offerPatternVoucher=", str22, ", offerPatternInterest=");
        AbstractC0073a.m146B(sbM17555p, str23, ", offerPatternFlat=", str24, ", offerPatternPrice=");
        AbstractC0073a.m146B(sbM17555p, str25, ", offerPatternAtTheRate=", str26, ", offerPatternNonKeywordHyphen=");
        AbstractC0073a.m146B(sbM17555p, str27, ", offerPatternBigBazaar=", str28, ", offerPatternHotelFree=");
        AbstractC0073a.m146B(sbM17555p, str29, ", offerPatternFreeGetWith=", str30, ", offerDescontode=");
        AbstractC0073a.m146B(sbM17555p, str31, ", offerMcOffer=", str32, ", offerPattern=");
        AbstractC0073a.m146B(sbM17555p, str33, ", numericGiftCardCouponKeyword=", str34, ", filterCouponNameKeyword=");
        AbstractC0073a.m146B(sbM17555p, str35, ", negativeCouponNamePattern=", str36, ", expiryRegexPattern=");
        AbstractC0073a.m146B(sbM17555p, str37, ", negativeExpiryRegexPattern=", str38, ", rangeExpiryRegexPattern=");
        AbstractC0073a.m146B(sbM17555p, str39, ", negativeCouponRegexPattern=", str40, ", excludeRegexPattern=");
        AbstractC0073a.m146B(sbM17555p, str41, ", allUsedLetterRegexPattern=", str42, ", negativeBarcodeSchemePattern=");
        return AbstractC0073a.m167s(sbM17555p, str43, ")");
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getOfferPatternFlat() {
        return this.offerPatternFlat;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getOfferPatternFreeGetWith() {
        return this.offerPatternFreeGetWith;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getOfferPatternHotelFree() {
        return this.offerPatternHotelFree;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.parserFpInCoupon);
        dest.writeString(this.parserPatternHyphen);
        dest.writeString(this.parserPatternColorbar);
        dest.writeString(this.parserPatternOnlyCode);
        dest.writeString(this.parserPatternCode);
        dest.writeString(this.parserPatternUsing);
        dest.writeString(this.parserPatternCopy);
        dest.writeString(this.parserPatternCopyReverse);
        dest.writeString(this.parserPatternKeywords);
        dest.writeString(this.parserPatternAlphaNumeric);
        dest.writeString(this.extractorExpiryDateKeywords);
        dest.writeString(this.extractorKeywords);
        dest.writeString(this.offerPatternPlus);
        dest.writeString(this.offerPatternPlusRs);
        dest.writeString(this.offerPatternPlusBonus);
        dest.writeString(this.offerPatternCodeCB);
        dest.writeString(this.offerPatternCodePercent);
        dest.writeString(this.offerPatternSave);
        dest.writeString(this.offerPatternUpto);
        dest.writeString(this.offerPatternBuyGet);
        dest.writeString(this.offerPatternBuyGet2);
        dest.writeString(this.offerPatternVoucher);
        dest.writeString(this.offerPatternInterest);
        dest.writeString(this.offerPatternFlat);
        dest.writeString(this.offerPatternPrice);
        dest.writeString(this.offerPatternAtTheRate);
        dest.writeString(this.offerPatternNonKeywordHyphen);
        dest.writeString(this.offerPatternBigBazaar);
        dest.writeString(this.offerPatternHotelFree);
        dest.writeString(this.offerPatternFreeGetWith);
        dest.writeString(this.offerDescontode);
        dest.writeString(this.offerMcOffer);
        dest.writeString(this.offerPattern);
        dest.writeString(this.numericGiftCardCouponKeyword);
        dest.writeString(this.filterCouponNameKeyword);
        dest.writeString(this.negativeCouponNamePattern);
        dest.writeString(this.expiryRegexPattern);
        dest.writeString(this.negativeExpiryRegexPattern);
        dest.writeString(this.rangeExpiryRegexPattern);
        dest.writeString(this.negativeCouponRegexPattern);
        dest.writeString(this.excludeRegexPattern);
        dest.writeString(this.allUsedLetterRegexPattern);
        dest.writeString(this.negativeBarcodeSchemePattern);
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getOfferPatternInterest() {
        return this.offerPatternInterest;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getOfferPatternNonKeywordHyphen() {
        return this.offerPatternNonKeywordHyphen;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getOfferPatternPlus() {
        return this.offerPatternPlus;
    }
}
