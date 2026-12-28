package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic;

/* JADX INFO: loaded from: classes.dex */
public enum RESOURCE_DIRNAME {
    DE_MEMBERSHIP("key_membership_resource_etag/de"),
    EN_MEMBERSHIP("key_membership_resource_etag/en"),
    FR_MEMBERSHIP("key_membership_resource_etag/fr"),
    IT_MEMBERSHIP("key_membership_resource_etag/it"),
    PT_MEMBERSHIP("key_membership_resource_etag/pt"),
    KO_MEMBERSHIP("key_membership_resource_etag/ko"),
    JA_MEMBERSHIP("key_membership_resource_etag/ja"),
    ES_MEMBERSHIP("key_membership_resource_etag/es"),
    DE_COUPON("key_coupon_resource_etag/de"),
    EN_COUPON("key_coupon_resource_etag/en"),
    FR_COUPON("key_coupon_resource_etag/fr"),
    IT_COUPON("key_coupon_resource_etag/it"),
    PT_COUPON("key_coupon_resource_etag/pt"),
    KO_COUPON("key_coupon_resource_etag/ko"),
    JA_COUPON("key_coupon_resource_etag/ja"),
    ES_COUPON("key_coupon_resource_etag/es");

    private final String directoryName;

    RESOURCE_DIRNAME(String str) {
        this.directoryName = str;
    }

    /* JADX INFO: renamed from: a */
    public static String m8204a(String str) {
        str.getClass();
        switch (str) {
            case "membership_brand_names_de":
                return DE_MEMBERSHIP.directoryName;
            case "membership_brand_names_en":
                return EN_MEMBERSHIP.directoryName;
            case "membership_brand_names_es":
                return ES_MEMBERSHIP.directoryName;
            case "membership_brand_names_fr":
                return FR_MEMBERSHIP.directoryName;
            case "membership_brand_names_it":
                return IT_MEMBERSHIP.directoryName;
            case "membership_brand_names_ja":
                return JA_MEMBERSHIP.directoryName;
            case "membership_brand_names_ko":
                return KO_MEMBERSHIP.directoryName;
            case "membership_brand_names_pt":
                return PT_MEMBERSHIP.directoryName;
            case "coupon_brand_names_de":
                return DE_COUPON.directoryName;
            case "coupon_brand_names_en":
                return EN_COUPON.directoryName;
            case "coupon_brand_names_es":
                return ES_COUPON.directoryName;
            case "coupon_brand_names_fr":
                return FR_COUPON.directoryName;
            case "coupon_brand_names_it":
                return IT_COUPON.directoryName;
            case "coupon_brand_names_pt":
                return PT_COUPON.directoryName;
            case "brand_names_ja":
                return JA_COUPON.directoryName;
            case "brand_names_ko":
                return KO_COUPON.directoryName;
            default:
                return null;
        }
    }
}
