package com.samsung.android.sdk.scs.p071ai.text.entity;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.text.TextServiceExecutor;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import p008a7.CallableC0125d;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class BasicEntityExtractor {
    private static final int MAP_POI_STABLE_VERSION_CODE = 140032000;
    private static final Set<String> SUPPORTED_LANGUAGE = (Set) Stream.of((Object[]) new String[]{"KO", "ZH", "JA", "EN", "DE", "FR", "ES", "IT", "RU"}).collect(Collectors.collectingAndThen(Collectors.toSet(), new C2824b(6)));
    private static final String TAG = "ScsApi@BasicEntityExtractor";
    private final boolean isBankAccountSupported;
    private final boolean isBasicEntityBulkSupported;
    private final boolean isBasicEntitySupported;
    private final boolean isDateTimeNumeralSupported;
    private final boolean isDateTimeSearchSupported;
    private final boolean isMapAddressPoiSupported;
    private final boolean isPhoneNumberSupported;
    private final boolean isUnitSupported;
    private final boolean isUpiIdSupported;
    private TextServiceExecutor mServiceExecutor;
    private RequestType requestType;

    public enum DateTimeUnit {
        DATE,
        TIME,
        AMPM
    }

    public enum EntityType {
        DATE_TIME,
        DATE_TIME_NUMERAL,
        DATE_TIME_SEARCH,
        PHONE_NUMBER,
        EMAIL_ADDRESS,
        URL,
        MAP_ADDRESS,
        MAP_ADDRESS_POI,
        BANK_ACCOUNT,
        VERIFICATION_CODE,
        UPI_ID,
        UNIT
    }

    public enum Hemisphere {
        NORTHERN,
        SOUTHERN
    }

    public enum RecurrenceUnit {
        MONTH,
        WEEKDAY,
        DAY,
        START_TIME,
        END_TIME
    }

    public enum RequestType {
        CALENDAR,
        REMINDER,
        SUGGESTION,
        GALLERY,
        CAPTURE,
        DEFAULT
    }

    public BasicEntityExtractor(Context context) {
        this.isBasicEntitySupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_ENTITY") == 0;
        this.isBasicEntityBulkSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_ENTITY_BULK") == 0;
        this.isDateTimeNumeralSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_ENTITY_DATETIME_NUMERAL") == 0;
        this.isDateTimeSearchSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_ENTITY_DATETIME_SEARCH") == 0;
        this.isPhoneNumberSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_ENTITY_PHONE_NUMBER") == 0;
        this.isMapAddressPoiSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_ENTITY_POI") == 0 && Feature.getScsVersionCode(context) >= MAP_POI_STABLE_VERSION_CODE;
        this.isBankAccountSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_ENTITY_BANK") == 0;
        this.isUpiIdSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_ENTITY_UPI_ID") == 0;
        this.isUnitSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_ENTITY_UNIT") == 0;
        Log.m9289d(TAG, "initConnection");
        this.mServiceExecutor = new TextServiceExecutor(context);
    }

    private Bundle createInputBundle(String str, String str2, Set<EntityType> set, long j11, Hemisphere hemisphere, DayOfWeek dayOfWeek) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (EntityType entityType : set) {
            if (entityType != EntityType.DATE_TIME_NUMERAL || this.isDateTimeNumeralSupported) {
                if (entityType != EntityType.DATE_TIME_SEARCH || this.isDateTimeSearchSupported) {
                    if (entityType != EntityType.PHONE_NUMBER || this.isPhoneNumberSupported) {
                        if (entityType != EntityType.MAP_ADDRESS_POI || this.isMapAddressPoiSupported) {
                            if (entityType != EntityType.BANK_ACCOUNT || this.isBankAccountSupported) {
                                if (entityType != EntityType.UPI_ID || this.isUpiIdSupported) {
                                    if (entityType != EntityType.UNIT || this.isUnitSupported) {
                                        arrayList.add(entityType.name());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putString("language", str);
        bundle.putString(TextConst.KEY_PARAM_COUNTRY, str2);
        bundle.putStringArrayList("entityTypeList", arrayList);
        bundle.putLong(TextConst.KEY_PARAM_BASE_TIME, j11);
        bundle.putString(TextConst.KEY_PARAM_HEMISPHERE, hemisphere.name());
        bundle.putString(TextConst.KEY_PARAM_START_OF_WEEK, dayOfWeek.name());
        RequestType requestType = this.requestType;
        if (requestType != null) {
            bundle.putString(TextConst.KEY_PARAM_REQUEST_TYPE, requestType.name());
        }
        return bundle;
    }

    private static String getTruncatedText(String str) {
        int length = str.length();
        if (length <= 10000) {
            return str;
        }
        Log.m9293i(TAG, String.format("BasicEntity input length(%d) exceed MAX_VAL(%d), so cut to %d", Integer.valueOf(length), 10000, 10000));
        return str.substring(0, 10000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isSupported$0(String str, String str2) throws Exception {
        try {
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundle = new Bundle();
            bundle.putString("language", str);
            bundle.putString(TextConst.KEY_PARAM_COUNTRY, str2);
            Bundle bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_ENTITY_SUPPORTED, (String) null, bundle);
            if (bundleCall == null) {
                Log.m9291e(TAG, "BasicEntityExtractor.isSupported(). ContentResolver result is null!!");
                return Boolean.FALSE;
            }
            if (bundleCall.isEmpty()) {
                Log.m9291e(TAG, "BasicEntityExtractor.isSupported(). result is empty!! App version is lower than Sdk so just check in static Array");
                return Boolean.valueOf(SUPPORTED_LANGUAGE.contains(str.toUpperCase()));
            }
            int i11 = bundleCall.getInt("resultCode");
            if (i11 == 1) {
                return Boolean.valueOf(bundleCall.getBoolean(TextConst.KEY_TEXT_SUPPORTED_BOOLEAN));
            }
            Log.m9291e(TAG, "unexpected resultCode!!! resultCode: " + i11);
            return Boolean.FALSE;
        } catch (Exception e2) {
            Log.m9292e(TAG, "Exception :: isSupported", e2);
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bundle lambda$requestExtract$1(String str, String str2, String str3, Set set, long j11, Hemisphere hemisphere, DayOfWeek dayOfWeek) throws Exception {
        try {
            String truncatedText = getTruncatedText(str);
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundleCreateInputBundle = createInputBundle(str2, str3, set, j11, hemisphere, dayOfWeek);
            bundleCreateInputBundle.putString(TextConst.KEY_PARAM_STRING, truncatedText);
            return textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_ENTITY, (String) null, bundleCreateInputBundle);
        } catch (Exception e2) {
            Log.m9292e(TAG, "Exception :: requestExtract", e2);
            return null;
        }
    }

    public static List<BasicEntity> parseEntities(Bundle bundle) {
        Class cls;
        ArrayList<Integer> arrayList;
        int i11;
        ArrayList arrayList2;
        Set set;
        Set set2;
        ArrayList arrayList3 = new ArrayList();
        if (bundle == null) {
            return arrayList3;
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList("entityTypeList");
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(TextConst.KEY_START_INDEX_LIST);
        ArrayList<Integer> integerArrayList2 = bundle.getIntegerArrayList(TextConst.KEY_END_INDEX_LIST);
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("textList");
        ArrayList arrayList4 = (ArrayList) bundle.getSerializable(TextConst.KEY_START_DATE_LIST);
        ArrayList arrayList5 = (ArrayList) bundle.getSerializable(TextConst.KEY_END_DATE_LIST);
        ArrayList arrayList6 = (ArrayList) bundle.getSerializable(TextConst.KEY_START_LOCAL_DATE_TIME_LIST);
        ArrayList arrayList7 = (ArrayList) bundle.getSerializable(TextConst.KEY_END_LOCAL_DATE_TIME_LIST);
        ArrayList arrayList8 = (ArrayList) bundle.getSerializable(TextConst.KEY_UNRESOLVED_START_DATE_TIME_UNIT_LIST);
        ArrayList arrayList9 = (ArrayList) bundle.getSerializable(TextConst.KEY_UNRESOLVED_END_DATE_TIME_UNIT_LIST);
        ArrayList<String> stringArrayList3 = bundle.getStringArrayList(TextConst.KEY_REPEAT_INFO_LIST);
        ArrayList<String> stringArrayList4 = bundle.getStringArrayList(TextConst.KEY_BANK_NAME_LIST);
        ArrayList<String> stringArrayList5 = bundle.getStringArrayList(TextConst.KEY_BANK_ACCOUNT_NUMBER_LIST);
        ArrayList<String> stringArrayList6 = bundle.getStringArrayList(TextConst.KEY_BANK_TRANSFER_AMOUNT_LIST);
        ArrayList arrayList10 = arrayList3;
        boolean[] booleanArray = bundle.getBooleanArray(TextConst.KEY_POI_MAPPABLE_ARRAY);
        boolean[] booleanArray2 = bundle.getBooleanArray(TextConst.KEY_IS_RELATIVE_LIST);
        boolean[] booleanArray3 = bundle.getBooleanArray(TextConst.KEY_IS_SPECIAL_DAY_ARRAY);
        boolean[] booleanArray4 = bundle.getBooleanArray(TextConst.KEY_HAS_YEAR_ARRAY);
        boolean[] booleanArray5 = bundle.getBooleanArray(TextConst.KEY_HAS_MONTH_ARRAY);
        boolean[] booleanArray6 = bundle.getBooleanArray(TextConst.KEY_HAS_DAY_ARRAY);
        ArrayList<String> stringArrayList7 = bundle.getStringArrayList(TextConst.KEY_UNIT_VALUE);
        ArrayList<String> stringArrayList8 = bundle.getStringArrayList(TextConst.KEY_UNIT_SYMBOL);
        ArrayList arrayList11 = (ArrayList) bundle.getSerializable(TextConst.KEY_RECURRENCE_INFO_LIST);
        boolean[] booleanArray7 = bundle.getBooleanArray(TextConst.KEY_HAS_RECURRENCE_WITHIN_RANGE_ARRAY);
        if (stringArrayList == null || stringArrayList2 == null) {
            Log.m9291e(TAG, "null!! entityTypeList: " + stringArrayList + ", textList: " + stringArrayList2);
            return arrayList10;
        }
        int size = stringArrayList.size();
        ArrayList<String> arrayList12 = stringArrayList6;
        if (size != stringArrayList2.size()) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(size, "unexpected size!!! : ", " vs ");
            sbM19444j.append(stringArrayList2.size());
            Log.m9291e(TAG, sbM19444j.toString());
            return arrayList10;
        }
        int i12 = 0;
        while (i12 < size) {
            BasicEntity basicEntity = new BasicEntity();
            int i13 = size;
            basicEntity.setType(EntityType.valueOf(stringArrayList.get(i12)));
            basicEntity.setString(stringArrayList2.get(i12));
            if (integerArrayList != null) {
                basicEntity.setStartIndex(integerArrayList.get(i12).intValue());
            }
            if (integerArrayList2 != null) {
                basicEntity.setEndIndex(integerArrayList2.get(i12).intValue());
            }
            if (arrayList4 != null) {
                basicEntity.setStartDateTime((Date) arrayList4.get(i12));
            }
            if (arrayList5 != null) {
                basicEntity.setEndDateTime((Date) arrayList5.get(i12));
            }
            if (arrayList6 != null) {
                basicEntity.setStartLocalDateTime((LocalDateTime) arrayList6.get(i12));
            }
            if (arrayList7 != null) {
                basicEntity.setEndLocalDateTime((LocalDateTime) arrayList7.get(i12));
            }
            if (arrayList8 == null || (set2 = (Set) arrayList8.get(i12)) == null) {
                cls = DateTimeUnit.class;
                arrayList = integerArrayList;
            } else {
                cls = DateTimeUnit.class;
                EnumSet<DateTimeUnit> enumSetNoneOf = EnumSet.noneOf(cls);
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    enumSetNoneOf.add(DateTimeUnit.valueOf((String) it.next()));
                    integerArrayList = integerArrayList;
                }
                arrayList = integerArrayList;
                basicEntity.setUnresolvedStartDateTimeUnit(enumSetNoneOf);
            }
            if (arrayList9 != null && (set = (Set) arrayList9.get(i12)) != null) {
                EnumSet<DateTimeUnit> enumSetNoneOf2 = EnumSet.noneOf(cls);
                for (Iterator it2 = set.iterator(); it2.hasNext(); it2 = it2) {
                    enumSetNoneOf2.add(DateTimeUnit.valueOf((String) it2.next()));
                }
                basicEntity.setUnresolvedEndDateTimeUnit(enumSetNoneOf2);
            }
            if (stringArrayList3 != null) {
                basicEntity.setRepeatInfo(stringArrayList3.get(i12));
            }
            if (stringArrayList4 != null) {
                basicEntity.setBankName(stringArrayList4.get(i12));
            }
            if (stringArrayList5 != null) {
                basicEntity.setBankAccountNumber(stringArrayList5.get(i12));
            }
            arrayList12 = arrayList12;
            if (arrayList12 != null) {
                basicEntity.setBankAmount(arrayList12.get(i12));
            }
            if (booleanArray != null) {
                basicEntity.setMappable(booleanArray[i12]);
            }
            if (booleanArray2 != null) {
                basicEntity.setRelative(booleanArray2[i12]);
            }
            if (booleanArray3 != null) {
                basicEntity.setSpecialDay(booleanArray3[i12]);
            }
            if (booleanArray4 != null) {
                basicEntity.setHasYear(booleanArray4[i12]);
            }
            if (booleanArray5 != null) {
                basicEntity.setHasMonth(booleanArray5[i12]);
            }
            if (booleanArray6 != null) {
                basicEntity.setHasDay(booleanArray6[i12]);
            }
            if (stringArrayList7 != null) {
                stringArrayList7 = stringArrayList7;
                basicEntity.setUnitValue(stringArrayList7.get(i12));
            } else {
                stringArrayList7 = stringArrayList7;
            }
            if (stringArrayList8 != null) {
                basicEntity.setUnitSymbol(stringArrayList8.get(i12));
            }
            if (arrayList11 != null) {
                ArrayList arrayList13 = arrayList11;
                if (arrayList13.get(i12) != null) {
                    HashMap map = new HashMap();
                    for (Map.Entry entry : ((Map) arrayList13.get(i12)).entrySet()) {
                        map.put(RecurrenceUnit.valueOf((String) entry.getKey()), (List) entry.getValue());
                        i12 = i12;
                        arrayList13 = arrayList13;
                    }
                    arrayList2 = arrayList13;
                    i11 = i12;
                    basicEntity.setRecurrenceInfo(map);
                } else {
                    arrayList2 = arrayList13;
                    i11 = i12;
                }
            } else {
                i11 = i12;
                arrayList2 = arrayList11;
            }
            if (booleanArray7 != null) {
                basicEntity.setHasRecurrenceWithinRange(booleanArray7[i11]);
            }
            ArrayList arrayList14 = arrayList10;
            arrayList14.add(basicEntity);
            i12 = i11 + 1;
            arrayList10 = arrayList14;
            size = i13;
            arrayList11 = arrayList2;
            integerArrayList = arrayList;
        }
        return arrayList10;
    }

    private Bundle requestExtract(final String str, final String str2, final String str3, final Set<EntityType> set, final long j11, final Hemisphere hemisphere, final DayOfWeek dayOfWeek) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new Callable() { // from class: yl.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f47387a.lambda$requestExtract$1(str, str2, str3, set, j11, hemisphere, dayOfWeek);
            }
        });
        try {
            return (Bundle) futureSubmit.get(3000L, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e2) {
            futureSubmit.cancel(true);
            Log.m9291e(TAG, "Timeout in requestExtract : " + e2.getMessage());
            return null;
        } catch (Exception e11) {
            Log.m9291e(TAG, "Exception occurred in requestExtract : " + e11.getMessage());
            return null;
        } finally {
            executorServiceNewSingleThreadExecutor.shutdownNow();
        }
    }

    public List<BasicEntity> extract(String str, String str2, String str3, Set<EntityType> set) {
        return extract(str, str2, str3, set, System.currentTimeMillis());
    }

    public boolean isSupported(String str, String str2) {
        Boolean bool;
        Log.m9289d(TAG, "BasicEntityExtractor isSupported - language : " + str + ", country : " + str2);
        if (!this.isBasicEntitySupported) {
            return false;
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new CallableC0125d(5, this, str2, str));
        try {
            try {
                try {
                    bool = (Boolean) futureSubmit.get(3000L, TimeUnit.MILLISECONDS);
                } catch (TimeoutException e2) {
                    futureSubmit.cancel(true);
                    Log.m9291e(TAG, "Timeout in isSupported : " + e2.getMessage());
                    bool = Boolean.FALSE;
                }
            } catch (Exception e11) {
                Log.m9291e(TAG, "Exception occurred in isSupported : " + e11.getMessage());
                bool = Boolean.FALSE;
            }
            return bool.booleanValue();
        } finally {
            executorServiceNewSingleThreadExecutor.shutdownNow();
        }
    }

    public void setRequestType(RequestType requestType) {
        this.requestType = requestType;
    }

    public List<BasicEntity> extract(String str, String str2, String str3, Set<EntityType> set, long j11) {
        return extract(str, str2, str3, set, j11, Hemisphere.NORTHERN);
    }

    public List<BasicEntity> extract(String str, String str2, String str3, Set<EntityType> set, long j11, Hemisphere hemisphere) {
        return extract(str, str2, str3, set, j11, hemisphere, DayOfWeek.SUNDAY);
    }

    public List<BasicEntity> extract(String str, String str2, String str3, Set<EntityType> set, long j11, Hemisphere hemisphere, DayOfWeek dayOfWeek) {
        Log.m9289d(TAG, "BasicEntity extract - language:" + str2 + ", country:" + str3);
        ArrayList arrayList = new ArrayList();
        if (!this.isBasicEntitySupported) {
            Log.m9291e(TAG, "Feature.FEATURE_TEXT_GET_ENTITY not supported!");
            return arrayList;
        }
        if (str.length() < 2) {
            Log.m9291e(TAG, "BasicEntityExtractor.extract() input length is less than 2 so return empty");
            return arrayList;
        }
        Bundle bundleRequestExtract = requestExtract(str, str2, str3, set, j11, hemisphere, dayOfWeek);
        if (bundleRequestExtract == null) {
            Log.m9291e(TAG, "BasicEntityExtractor.extract(). ContentResolver result is null!!");
            return arrayList;
        }
        int i11 = bundleRequestExtract.getInt("resultCode");
        if (i11 != 1) {
            AbstractC2834b.m8506w(i11, "unexpected resultCode!!! resultCode: ", TAG);
            return arrayList;
        }
        return parseEntities(bundleRequestExtract);
    }

    public Task<List<List<BasicEntity>>> extract(ArrayList<String> arrayList, String str, String str2, Set<EntityType> set, long j11, Hemisphere hemisphere) {
        return extract(arrayList, str, str2, set, j11, hemisphere, DayOfWeek.SUNDAY);
    }

    public Task<List<List<BasicEntity>>> extract(ArrayList<String> arrayList, String str, String str2, Set<EntityType> set, long j11, Hemisphere hemisphere, DayOfWeek dayOfWeek) {
        Log.m9289d(TAG, "BasicEntity Extract for textList");
        BasicEntityExtractRunnable basicEntityExtractRunnable = new BasicEntityExtractRunnable(this.mServiceExecutor);
        basicEntityExtractRunnable.setBasicEntityBulkSupported(this.isBasicEntityBulkSupported);
        ArrayList<String> arrayList2 = new ArrayList<>();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(getTruncatedText(it.next()));
        }
        Bundle bundleCreateInputBundle = createInputBundle(str, str2, set, j11, hemisphere, dayOfWeek);
        bundleCreateInputBundle.putStringArrayList(TextConst.KEY_PARAM_STRING_LIST, arrayList2);
        basicEntityExtractRunnable.setInputBundle(bundleCreateInputBundle);
        this.mServiceExecutor.execute(basicEntityExtractRunnable);
        return basicEntityExtractRunnable.getTask();
    }
}
