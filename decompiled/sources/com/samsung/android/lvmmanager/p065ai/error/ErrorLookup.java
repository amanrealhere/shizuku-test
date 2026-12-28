package com.samsung.android.lvmmanager.p065ai.error;

import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.StringUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class ErrorLookup {
    private static final String TAG = "ErrorLookup";
    private static final Map<String, AIDelegate.ERROR_TYPE> mErrorLookup;
    private static final Map<String, AIDelegate.ERROR_TYPE> mErrorRegExLookup;

    static {
        HashMap map = new HashMap();
        mErrorLookup = map;
        HashMap map2 = new HashMap();
        mErrorRegExLookup = map2;
        AIDelegate.ERROR_TYPE error_type = AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE;
        map2.put("1\\d{3}", error_type);
        map.put("1023", error_type);
        map.put("1024", error_type);
        map.put("1025", error_type);
        map.put("1031", error_type);
        map.put("1100", error_type);
        map.put("1105", error_type);
        AIDelegate.ERROR_TYPE error_type2 = AIDelegate.ERROR_TYPE.ERROR_AUTH_FAILED;
        map2.put("2\\d{3}", error_type2);
        map.put("2100", error_type2);
        map.put("2200", error_type2);
        map.put("2500", error_type2);
        map.put("2600", error_type2);
        map.put("2601", error_type2);
        map.put("2602", error_type2);
        AIDelegate.ERROR_TYPE error_type3 = AIDelegate.ERROR_TYPE.ERROR_SAFETY_FILTER_UNKNOWN;
        map2.put("5\\d{3}", error_type3);
        map.put("5340", error_type3);
        map.put("5341", error_type3);
        map.put("5900", error_type3);
        AIDelegate.ERROR_TYPE error_type4 = AIDelegate.ERROR_TYPE.ERROR_SAFETY_FILTER;
        map.put("5350", error_type4);
        map.put("5353", error_type4);
        map.put("5531", error_type4);
        map.put("5560", error_type4);
        map.put("5551", error_type4);
        map.put("5552", error_type4);
        map.put("5561", error_type4);
        map.put("5553", error_type4);
        AIDelegate.ERROR_TYPE error_type5 = AIDelegate.ERROR_TYPE.ERROR_SKETCH_SAFETY_FILTER;
        map.put("5150", error_type5);
        map.put("5250", error_type5);
        map.put("5151", error_type5);
        map.put("5251", error_type5);
        map.put("5152", error_type5);
        map.put("5252", error_type5);
        map.put("5153", error_type5);
        map.put("5253", error_type5);
        AIDelegate.ERROR_TYPE error_type6 = AIDelegate.ERROR_TYPE.ERROR_SKETCH_SAFETY_FILTER_UNKNOWN;
        map.put("5100", error_type6);
        map.put("5200", error_type6);
        map.put("5312", AIDelegate.ERROR_TYPE.ERROR_FACE_DETECTION_FILTER);
        map.put("5360", AIDelegate.ERROR_TYPE.ERROR_PERSON_GENERATION_FILTER);
        map.put("5311", AIDelegate.ERROR_TYPE.ERROR_LOGO_FILTER);
        map.put("5502", AIDelegate.ERROR_TYPE.ERROR_SKETCH_LOGO_FILTER);
        map.put("5501", AIDelegate.ERROR_TYPE.ERROR_SKETCH_CHARACTER_FILTER);
        map.put("5600", AIDelegate.ERROR_TYPE.ERROR_SEMANTIC_FILTER);
        map2.put("8\\d{3}", error_type);
        map.put("8520", error_type);
        map.put("8522", error_type);
        map.put("8610", error_type);
        map2.put("9\\d{3}", error_type);
    }

    private static AIDelegate.ERROR_TYPE getCommonErrorTypeIfPossible(String errorCode) {
        AIDelegate.ERROR_TYPE orDefault = AIDelegate.ERROR_TYPE.ERROR_UNKNOWN;
        for (String str : mErrorRegExLookup.keySet()) {
            if (Pattern.matches(str, errorCode)) {
                orDefault = mErrorRegExLookup.getOrDefault(str, AIDelegate.ERROR_TYPE.ERROR_UNKNOWN);
                break;
            }
        }
        LogFilter.m8460i(TAG, "@getCommonErrorTypeIfPossible, " + errorCode + " to " + orDefault);
        return orDefault;
    }

    public static AIDelegate.ERROR_TYPE lookup(String errorCode) {
        if (StringUtil.isNullOrEmpty(errorCode)) {
            LogFilter.m8459e(TAG, "@lookup, input err code is null or empty");
            return AIDelegate.ERROR_TYPE.ERROR_UNKNOWN;
        }
        Map<String, AIDelegate.ERROR_TYPE> map = mErrorLookup;
        AIDelegate.ERROR_TYPE error_type = AIDelegate.ERROR_TYPE.ERROR_UNKNOWN;
        AIDelegate.ERROR_TYPE orDefault = map.getOrDefault(errorCode, error_type);
        if (orDefault == error_type) {
            orDefault = getCommonErrorTypeIfPossible(errorCode);
        }
        LogFilter.m8460i(TAG, "@lookup, err type is " + orDefault);
        return orDefault;
    }
}
