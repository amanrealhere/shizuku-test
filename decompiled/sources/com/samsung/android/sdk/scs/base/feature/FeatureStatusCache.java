package com.samsung.android.sdk.scs.base.feature;

import bm.C1142a;
import com.samsung.android.sdk.scs.base.StatusCodes;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class FeatureStatusCache {
    private static final String TAG = "ScsApi@FeatureHolder";
    private static final HashMap<String, Integer> statusMap;

    static {
        HashMap<String, Integer> map = new HashMap<>();
        statusMap = map;
        Integer numValueOf = Integer.valueOf(StatusCodes.UNDEFINED);
        map.put("FEATURE_IMAGE_GET_BOUNDARIES", numValueOf);
        map.put("FEATURE_IMAGE_GET_LARGEST_BOUNDARY", numValueOf);
        map.put("FEATURE_SUGGESTION_SUGGEST_KEYWORD", numValueOf);
        map.put("FEATURE_SUGGESTION_SUGGEST_APP_CATEGORY", numValueOf);
        map.put("FEATURE_SUGGESTION_SUGGEST_APP_CATEGORY_DETAILS", numValueOf);
        map.put("FEATURE_SUGGESTION_SUGGEST_FOLDER_NAME", numValueOf);
        map.put("FEATURE_TEXT_GET_ENTITY", numValueOf);
        map.put("FEATURE_TEXT_GET_ENTITY_DATETIME_NUMERAL", numValueOf);
        map.put("FEATURE_TEXT_GET_ENTITY_DATETIME_SEARCH", numValueOf);
        map.put("FEATURE_TEXT_GET_ENTITY_PHONE_NUMBER", numValueOf);
        map.put("FEATURE_TEXT_GET_ENTITY_POI", numValueOf);
        map.put("FEATURE_TEXT_GET_ENTITY_BANK", numValueOf);
        map.put("FEATURE_TEXT_GET_ENTITY_IS_MAPPABLE", numValueOf);
        map.put("FEATURE_TEXT_GET_ENTITY_IS_RELATIVE", numValueOf);
        map.put("FEATURE_TEXT_GET_ENTITY_IS_SPECIAL_DAY", numValueOf);
        map.put("FEATURE_TEXT_GET_ENTITY_HAS_YEAR_MONTH_DAY", numValueOf);
        map.put("FEATURE_TEXT_GET_ENTITY_UPI_ID", numValueOf);
        map.put("FEATURE_TEXT_GET_ENTITY_UNIT", numValueOf);
        map.put("FEATURE_TEXT_GET_ENTITY_START_OF_WEEK", numValueOf);
        map.put("FEATURE_TEXT_GET_ENTITY_LOCAL_DATE_TIME", numValueOf);
        map.put("FEATURE_TEXT_GET_EVENT", numValueOf);
        map.put("FEATURE_TEXT_GET_EVENT_HAS_YEAR_MONTH_DAY", numValueOf);
        map.put("FEATURE_TEXT_GET_EVENT_INDEX", numValueOf);
        map.put("FEATURE_TEXT_GET_KEY_PHRASE", numValueOf);
        map.put("FEATURE_TEXT_GET_KEY_PHRASE_EVENT_TITLE", numValueOf);
        map.put("FEATURE_TEXT_GET_DOCUMENT_CATEGORY", numValueOf);
        map.put("FEATURE_TEXT_GET_BNLP", numValueOf);
        map.put("FEATURE_TEXT_GET_BNLP_TOKEN", numValueOf);
        map.put("FEATURE_TEXT_GET_BNLP_LIGHT_MODEL", numValueOf);
        map.put("FEATURE_TEXT_DETECT_LANGUAGE", numValueOf);
        map.put("FEATURE_TEXT_CONVERT_UNIT", numValueOf);
        map.put("FEATURE_TEXT_GET_REMINDER_ENTITY", numValueOf);
        map.put("FEATURE_TEXT_GET_EVENT_CATEGORY", numValueOf);
        map.put("FEATURE_NATURAL_LANGUAGE_QUERY", numValueOf);
    }

    public static void clear() {
        statusMap.replaceAll(new C1142a());
    }

    @StatusCodes.checkFeatureResult
    public static int getStatus(@Feature.featureName String str) {
        Integer num = statusMap.get(str);
        return num == null ? StatusCodes.UNDEFINED : num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$clear$0(String str, Integer num) {
        return Integer.valueOf(StatusCodes.UNDEFINED);
    }

    public static void setStatus(@Feature.featureName String str, @StatusCodes.checkFeatureResult int i11) {
        statusMap.put(str, Integer.valueOf(i11));
        Log.m9293i(TAG, "setStatus() : " + str + " : " + i11);
    }
}
