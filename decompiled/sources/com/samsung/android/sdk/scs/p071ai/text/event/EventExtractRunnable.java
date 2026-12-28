package com.samsung.android.sdk.scs.p071ai.text.event;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.scs.base.ResultException;
import com.samsung.android.sdk.scs.base.StatusCodes;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.text.TextServiceExecutor;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class EventExtractRunnable extends TaskRunnable<List<Event>> {
    private static final String TAG = "ScsApi@EventExtractRunnable";
    private boolean isEventHasYearMonthDaySupported;
    private boolean isEventIndexSupported;
    private String mLanguage;
    private final TextServiceExecutor mServiceExecutor;
    private EventExtractor.SourceType mSourceType;
    private String mText;

    public EventExtractRunnable(TextServiceExecutor textServiceExecutor) {
        this.mServiceExecutor = textServiceExecutor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        ArrayList<Integer> arrayList;
        ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
        Bundle bundle = new Bundle();
        bundle.putString("language", this.mLanguage);
        bundle.putString(TextConst.KEY_PARAM_STRING, this.mText);
        bundle.putString(TextConst.KEY_PARAM_SOURCE_STRING, this.mSourceType.name());
        Bundle bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_EVENT, (String) null, bundle);
        if (bundleCall == null) {
            Log.m9291e(TAG, "EventExtractor.extract(). ContentResolver result is null!!");
            AbstractC2834b.m8505v(5, "ContentResolver result is null", this.mSource);
            return;
        }
        int i11 = bundleCall.getInt("resultCode");
        if (i11 != 1) {
            AbstractC2834b.m8506w(i11, "unexpected resultCode!!! resultCode: ", TAG);
            if (i11 == 500) {
                AbstractC2834b.m8504u(500, this.mSource);
                return;
            } else {
                this.mSource.setException(new ResultException(StatusCodes.ERROR, Integer.toString(i11)));
                return;
            }
        }
        ArrayList<String> stringArrayList = bundleCall.getStringArrayList(TextConst.KEY_EVENT_TITLE_LIST);
        ArrayList<String> stringArrayList2 = bundleCall.getStringArrayList(TextConst.KEY_EVENT_LOCATION_LIST);
        ArrayList arrayList2 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_EVENT_START_DATETIME_LIST);
        ArrayList arrayList3 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_EVENT_END_DATETIME_LIST);
        boolean[] booleanArray = bundleCall.getBooleanArray(TextConst.KEY_IS_ALL_DAY_LIST);
        boolean[] booleanArray2 = bundleCall.getBooleanArray(TextConst.KEY_UNTIL_FLAG_LIST);
        boolean[] booleanArray3 = bundleCall.getBooleanArray(TextConst.KEY_IS_RELATIVE_LIST);
        ArrayList<String> stringArrayList3 = bundleCall.getStringArrayList(TextConst.KEY_EVENT_CYCLIC_TIME_LIST);
        boolean[] booleanArray4 = bundleCall.getBooleanArray(TextConst.KEY_HAS_YEAR_ARRAY);
        boolean[] booleanArray5 = bundleCall.getBooleanArray(TextConst.KEY_HAS_MONTH_ARRAY);
        boolean[] booleanArray6 = bundleCall.getBooleanArray(TextConst.KEY_HAS_DAY_ARRAY);
        ArrayList<Integer> integerArrayList = bundleCall.getIntegerArrayList(TextConst.KEY_START_INDEX_LIST);
        ArrayList<Integer> integerArrayList2 = bundleCall.getIntegerArrayList(TextConst.KEY_END_INDEX_LIST);
        if (stringArrayList == null || stringArrayList2 == null || arrayList2 == null || arrayList3 == null || booleanArray == null || booleanArray2 == null || booleanArray3 == null || stringArrayList3 == null) {
            Log.m9291e(TAG, "null!! eventTitleList: " + stringArrayList + ", eventLocationList: " + stringArrayList2 + ", startDateTimeList: " + arrayList2 + ", endDateTimeList: " + arrayList3 + ", isAllDayList: " + Arrays.toString(booleanArray) + ", untilFlagList: " + Arrays.toString(booleanArray2) + ", isRelativeList : " + Arrays.toString(booleanArray3) + ", cyclicTimeList: " + stringArrayList3);
            AbstractC2834b.m8505v(StatusCodes.ERROR, "bundle content is null", this.mSource);
            return;
        }
        int size = stringArrayList.size();
        ArrayList<Integer> arrayList4 = integerArrayList2;
        if (size != stringArrayList2.size() || size != arrayList2.size() || size != arrayList3.size() || size != booleanArray.length || size != booleanArray2.length || size != booleanArray3.length || size != stringArrayList3.size()) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(size, "unexpected size!!! : ", " vs ");
            sbM19444j.append(booleanArray.length);
            sbM19444j.append(" vs ");
            sbM19444j.append(booleanArray2.length);
            sbM19444j.append(" vs ");
            sbM19444j.append(booleanArray3.length);
            sbM19444j.append(stringArrayList3.size());
            Log.m9291e(TAG, sbM19444j.toString());
            AbstractC2834b.m8505v(StatusCodes.ERROR, "list size mismatched", this.mSource);
            return;
        }
        if (this.isEventHasYearMonthDaySupported && (booleanArray4 == null || size != booleanArray4.length || booleanArray5 == null || size != booleanArray5.length || booleanArray6 == null || size != booleanArray6.length)) {
            Log.m9291e(TAG, "has year month day null or unexpected size!!!");
            AbstractC2834b.m8505v(StatusCodes.ERROR, "event has year month day mismatch", this.mSource);
            return;
        }
        if (this.isEventIndexSupported && (integerArrayList == null || size != integerArrayList.size() || arrayList4 == null || size != arrayList4.size())) {
            Log.m9291e(TAG, "start end index null or unexpected size!!!");
            AbstractC2834b.m8505v(StatusCodes.ERROR, "event start end index mismatch", this.mSource);
            return;
        }
        ArrayList arrayList5 = new ArrayList();
        int i12 = 0;
        while (i12 < size) {
            boolean[] zArr = booleanArray4;
            Event eventCreate = Event.create();
            boolean[] zArr2 = booleanArray5;
            eventCreate.setTitle(stringArrayList.get(i12));
            eventCreate.setLocation(stringArrayList2.get(i12));
            eventCreate.setStartDateTime((LocalDateTime) arrayList2.get(i12));
            eventCreate.setEndDateTime((LocalDateTime) arrayList3.get(i12));
            eventCreate.setAllDay(booleanArray[i12]);
            eventCreate.setUntilFlag(booleanArray2[i12]);
            eventCreate.setRelative(booleanArray3[i12]);
            eventCreate.setCyclicTime(stringArrayList3.get(i12));
            if (this.isEventHasYearMonthDaySupported) {
                eventCreate.setHasYear(zArr[i12]);
                eventCreate.setHasMonth(zArr2[i12]);
                eventCreate.setHasDay(booleanArray6[i12]);
            }
            if (this.isEventIndexSupported) {
                eventCreate.setStartIndex(integerArrayList.get(i12).intValue());
                arrayList = arrayList4;
                eventCreate.setEndIndex(arrayList.get(i12).intValue());
            } else {
                arrayList = arrayList4;
            }
            arrayList5.add(eventCreate);
            i12++;
            arrayList4 = arrayList;
            booleanArray4 = zArr;
            booleanArray5 = zArr2;
        }
        this.mSource.setResult((TResult) arrayList5);
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_TEXT_GET_EVENT";
    }

    public void setEventHasYearMonthDaySupported(boolean z9) {
        this.isEventHasYearMonthDaySupported = z9;
    }

    public void setEventIndexSupported(boolean z9) {
        this.isEventIndexSupported = z9;
    }

    public void setLanguage(String str) {
        this.mLanguage = str;
    }

    public void setSourceType(EventExtractor.SourceType sourceType) {
        this.mSourceType = sourceType;
    }

    public void setText(String str) {
        this.mText = str;
    }
}
