package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic;

/* JADX INFO: loaded from: classes.dex */
public enum BLOOM_VERSION {
    DE_MEMBERSHIP("key_last_membership_de_bloom_ver"),
    EN_MEMBERSHIP("key_last_membership_en_bloom_ver"),
    FR_MEMBERSHIP("key_last_membership_fr_bloom_ver"),
    IT_MEMBERSHIP("key_last_membership_it_bloom_ver"),
    PT_MEMBERSHIP("key_last_membership_pt_bloom_ver"),
    KO_MEMBERSHIP("key_last_membership_ko_bloom_ver"),
    JA_MEMBERSHIP("key_last_membership_ja_bloom_ver"),
    ES_MEMBERSHIP("key_last_membership_es_bloom_ver"),
    DE_COUPON("key_last_coupon_de_bloom_ver"),
    EN_COUPON("key_last_coupon_en_bloom_ver"),
    FR_COUPON("key_last_coupon_fr_bloom_ver"),
    IT_COUPON("key_last_coupon_it_bloom_ver"),
    PT_COUPON("key_last_coupon_pt_bloom_ver"),
    KO_COUPON("key_last_coupon_ko_bloom_ver"),
    JA_COUPON("key_last_coupon_ja_bloom_ver"),
    ES_COUPON("key_last_coupon_es_bloom_ver");

    private final String VersionKey;

    BLOOM_VERSION(String str) {
        this.VersionKey = str;
    }

    /* JADX INFO: renamed from: a */
    public static String m8201a(String str) {
        str.getClass();
        switch (str) {
            case "membership_brand_names_de":
                return DE_MEMBERSHIP.VersionKey;
            case "membership_brand_names_en":
                return EN_MEMBERSHIP.VersionKey;
            case "membership_brand_names_es":
                return ES_MEMBERSHIP.VersionKey;
            case "membership_brand_names_fr":
                return FR_MEMBERSHIP.VersionKey;
            case "membership_brand_names_it":
                return IT_MEMBERSHIP.VersionKey;
            case "membership_brand_names_ja":
                return JA_MEMBERSHIP.VersionKey;
            case "membership_brand_names_ko":
                return KO_MEMBERSHIP.VersionKey;
            case "membership_brand_names_pt":
                return PT_MEMBERSHIP.VersionKey;
            case "coupon_brand_names_de":
                return DE_COUPON.VersionKey;
            case "coupon_brand_names_en":
                return EN_COUPON.VersionKey;
            case "coupon_brand_names_es":
                return ES_COUPON.VersionKey;
            case "coupon_brand_names_fr":
                return FR_COUPON.VersionKey;
            case "coupon_brand_names_it":
                return IT_COUPON.VersionKey;
            case "coupon_brand_names_pt":
                return PT_COUPON.VersionKey;
            case "brand_names_ja":
                return JA_COUPON.VersionKey;
            case "brand_names_ko":
                return KO_COUPON.VersionKey;
            default:
                return null;
        }
    }
}
