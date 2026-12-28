package com.samsung.android.sdk.scs.p071ai.text.entity;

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
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class BasicEntityExtractRunnable extends TaskRunnable<List<List<BasicEntity>>> {
    private static final String TAG = "ScsApi@BasicEntityExtractRunnable";
    private Bundle inputBundle;
    private boolean isBasicEntityBulkSupported;
    private TextServiceExecutor mServiceExecutor;

    public BasicEntityExtractRunnable(TextServiceExecutor textServiceExecutor) {
        this.mServiceExecutor = textServiceExecutor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Class cls;
        ArrayList arrayList;
        int i11;
        ArrayList arrayList2;
        Set set;
        Set set2;
        if (this.isBasicEntityBulkSupported) {
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            if (this.inputBundle == null) {
                return;
            }
            Bundle bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_ENTITY_BULK, (String) null, this.inputBundle);
            if (bundleCall == null) {
                Log.m9291e(TAG, "BasicEntityExtractor.extract() for textList. ContentResolver result is null!!");
                AbstractC2834b.m8505v(5, "ContentResolver result is null", this.mSource);
                return;
            }
            int i12 = bundleCall.getInt("resultCode");
            if (i12 != 1) {
                AbstractC2834b.m8506w(i12, "unexpected resultCode!!! resultCode: ", TAG);
                if (i12 == 500) {
                    AbstractC2834b.m8504u(500, this.mSource);
                    return;
                } else {
                    this.mSource.setException(new ResultException(StatusCodes.ERROR, Integer.toString(i12)));
                    return;
                }
            }
            ArrayList arrayList3 = (ArrayList) bundleCall.getSerializable("entityTypeList");
            ArrayList arrayList4 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_START_INDEX_LIST);
            ArrayList arrayList5 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_END_INDEX_LIST);
            ArrayList arrayList6 = (ArrayList) bundleCall.getSerializable("textList");
            ArrayList arrayList7 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_START_DATE_LIST);
            ArrayList arrayList8 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_END_DATE_LIST);
            ArrayList arrayList9 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_START_LOCAL_DATE_TIME_LIST);
            ArrayList arrayList10 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_END_LOCAL_DATE_TIME_LIST);
            ArrayList arrayList11 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_UNRESOLVED_START_DATE_TIME_UNIT_LIST);
            ArrayList arrayList12 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_UNRESOLVED_END_DATE_TIME_UNIT_LIST);
            ArrayList arrayList13 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_REPEAT_INFO_LIST);
            ArrayList arrayList14 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_BANK_NAME_LIST);
            ArrayList arrayList15 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_BANK_ACCOUNT_NUMBER_LIST);
            ArrayList arrayList16 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_BANK_TRANSFER_AMOUNT_LIST);
            String str = TAG;
            ArrayList arrayList17 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_UNIT_VALUE);
            ArrayList arrayList18 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_UNIT_SYMBOL);
            ArrayList arrayList19 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_RECURRENCE_INFO_LIST);
            ArrayList arrayList20 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_POI_MAPPABLE_ARRAY);
            ArrayList arrayList21 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_IS_RELATIVE_LIST);
            ArrayList arrayList22 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_IS_SPECIAL_DAY_ARRAY);
            ArrayList arrayList23 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_HAS_YEAR_ARRAY);
            ArrayList arrayList24 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_HAS_MONTH_ARRAY);
            ArrayList arrayList25 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_HAS_DAY_ARRAY);
            ArrayList arrayList26 = (ArrayList) bundleCall.getSerializable(TextConst.KEY_HAS_RECURRENCE_WITHIN_RANGE_ARRAY);
            if (arrayList3 == null || arrayList4 == null || arrayList5 == null || arrayList6 == null || arrayList7 == null || arrayList8 == null || arrayList11 == null || arrayList12 == null || arrayList13 == null || arrayList14 == null || arrayList15 == null || arrayList16 == null || arrayList17 == null || arrayList18 == null || arrayList19 == null || arrayList20 == null || arrayList21 == null || arrayList22 == null || arrayList23 == null || arrayList24 == null || arrayList25 == null || arrayList26 == null) {
                Log.m9291e(str, "null!! entityTypeListResult : " + arrayList3 + ", startIndexListResult : " + arrayList4 + ", endIndexListResult : " + arrayList5 + ", textListResult : " + arrayList6 + ", startDateListResult : " + arrayList7 + ", endDateListResult : " + arrayList8 + ", unresolvedStartDateTimeUnitListResult : " + arrayList11 + ", unresolvedEndDateTimeUnitListResult : " + arrayList12 + ", repeatInfoListResult : " + arrayList13 + ", bankNameListResult : " + arrayList14 + ", bankAccountNumberListResult : " + arrayList15 + ", bankAmountListResult : " + arrayList16 + ", unitValuesResult : " + arrayList17 + ", unitSymbolsResult : " + arrayList18 + ", recurrenceInfoListResult : " + arrayList19 + ", mappableArrayResult : " + arrayList20 + ", isRelativeArrayResult : " + arrayList21 + ", isSpecialDayArrayResult : " + arrayList22 + ", hasYearArrayResult : " + arrayList23 + ", hasMonthArrayResult : " + arrayList24 + ", hasDayArrayResult : " + arrayList25 + ", hasRecurrenceWithinRangeArrayResult : " + arrayList26);
                AbstractC2834b.m8505v(StatusCodes.ERROR, "bundle content is null", this.mSource);
                return;
            }
            int size = arrayList3.size();
            ArrayList arrayList27 = arrayList26;
            ArrayList arrayList28 = arrayList16;
            String str2 = " vs ";
            if (size != arrayList4.size() || size != arrayList5.size() || size != arrayList6.size() || size != arrayList7.size() || size != arrayList8.size() || size != arrayList11.size() || size != arrayList12.size() || size != arrayList13.size() || size != arrayList14.size() || size != arrayList15.size() || size != arrayList28.size() || size != arrayList17.size() || size != arrayList18.size() || size != arrayList19.size() || size != arrayList20.size() || size != arrayList21.size() || size != arrayList22.size() || size != arrayList23.size() || size != arrayList24.size() || size != arrayList25.size() || size != arrayList27.size()) {
                String str3 = " vs ";
                StringBuilder sbM19444j = AbstractC10177l0.m19444j(size, "unexpected size!!! : ", str3);
                sbM19444j.append(arrayList4.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList5.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList6.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList7.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList8.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList11.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList12.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList13.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList14.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList15.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList28.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList17.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList18.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList19.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList20.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList21.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList22.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList23.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList24.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList25.size());
                sbM19444j.append(str3);
                sbM19444j.append(arrayList27.size());
                Log.m9291e(str, sbM19444j.toString());
                AbstractC2834b.m8505v(StatusCodes.ERROR, "final list size mismatched", this.mSource);
                return;
            }
            ArrayList arrayList29 = new ArrayList();
            int i13 = 0;
            while (i13 < size) {
                int i14 = size;
                ArrayList arrayList30 = new ArrayList();
                ArrayList arrayList31 = arrayList3;
                ArrayList arrayList32 = (ArrayList) arrayList3.get(i13);
                ArrayList arrayList33 = arrayList4;
                ArrayList arrayList34 = (ArrayList) arrayList4.get(i13);
                ArrayList arrayList35 = arrayList5;
                ArrayList arrayList36 = (ArrayList) arrayList5.get(i13);
                ArrayList arrayList37 = arrayList6;
                ArrayList arrayList38 = (ArrayList) arrayList6.get(i13);
                ArrayList arrayList39 = arrayList7;
                ArrayList arrayList40 = (ArrayList) arrayList7.get(i13);
                ArrayList arrayList41 = arrayList8;
                ArrayList arrayList42 = (ArrayList) arrayList8.get(i13);
                ArrayList arrayList43 = arrayList9 != null ? (ArrayList) arrayList9.get(i13) : null;
                ArrayList arrayList44 = arrayList10 != null ? (ArrayList) arrayList10.get(i13) : null;
                ArrayList arrayList45 = arrayList11;
                ArrayList arrayList46 = (ArrayList) arrayList11.get(i13);
                ArrayList arrayList47 = arrayList12;
                ArrayList arrayList48 = (ArrayList) arrayList12.get(i13);
                ArrayList arrayList49 = arrayList13;
                ArrayList arrayList50 = (ArrayList) arrayList13.get(i13);
                ArrayList arrayList51 = arrayList14;
                ArrayList arrayList52 = (ArrayList) arrayList14.get(i13);
                ArrayList arrayList53 = arrayList15;
                ArrayList arrayList54 = (ArrayList) arrayList15.get(i13);
                ArrayList arrayList55 = arrayList30;
                ArrayList arrayList56 = arrayList28;
                ArrayList arrayList57 = (ArrayList) arrayList56.get(i13);
                ArrayList arrayList58 = arrayList20;
                boolean[] zArr = (boolean[]) arrayList58.get(i13);
                ArrayList arrayList59 = arrayList21;
                boolean[] zArr2 = (boolean[]) arrayList59.get(i13);
                ArrayList arrayList60 = arrayList22;
                boolean[] zArr3 = (boolean[]) arrayList60.get(i13);
                ArrayList arrayList61 = arrayList23;
                boolean[] zArr4 = (boolean[]) arrayList61.get(i13);
                ArrayList arrayList62 = arrayList24;
                boolean[] zArr5 = (boolean[]) arrayList62.get(i13);
                ArrayList arrayList63 = arrayList25;
                boolean[] zArr6 = (boolean[]) arrayList63.get(i13);
                ArrayList arrayList64 = arrayList17;
                ArrayList arrayList65 = (ArrayList) arrayList64.get(i13);
                ArrayList arrayList66 = arrayList18;
                ArrayList arrayList67 = (ArrayList) arrayList66.get(i13);
                ArrayList arrayList68 = arrayList19;
                ArrayList arrayList69 = (ArrayList) arrayList68.get(i13);
                ArrayList arrayList70 = arrayList27;
                boolean[] zArr7 = (boolean[]) arrayList70.get(i13);
                if (arrayList32 == null || arrayList38 == null) {
                    Log.m9291e(str, "null!! entityTypeList: " + arrayList32 + ", textList: " + arrayList38);
                    AbstractC2834b.m8505v(StatusCodes.ERROR, "more than one of inner lists is null", this.mSource);
                    return;
                }
                int i15 = i13;
                int size2 = arrayList32.size();
                if (size2 != arrayList38.size()) {
                    StringBuilder sbM19444j2 = AbstractC10177l0.m19444j(size2, "unexpected size!!! : ", str2);
                    sbM19444j2.append(arrayList38.size());
                    Log.m9291e(str, sbM19444j2.toString());
                    AbstractC2834b.m8505v(StatusCodes.ERROR, "inner list size mismatched", this.mSource);
                    return;
                }
                String str4 = str;
                String str5 = str2;
                int i16 = 0;
                while (i16 < size2) {
                    int i17 = size2;
                    BasicEntity basicEntity = new BasicEntity();
                    String str6 = str4;
                    basicEntity.setType(BasicEntityExtractor.EntityType.valueOf((String) arrayList32.get(i16)));
                    basicEntity.setString((String) arrayList38.get(i16));
                    if (arrayList34 != null) {
                        basicEntity.setStartIndex(((Integer) arrayList34.get(i16)).intValue());
                    }
                    if (arrayList36 != null) {
                        basicEntity.setEndIndex(((Integer) arrayList36.get(i16)).intValue());
                    }
                    if (arrayList40 != null) {
                        basicEntity.setStartDateTime((Date) arrayList40.get(i16));
                    }
                    if (arrayList42 != null) {
                        basicEntity.setEndDateTime((Date) arrayList42.get(i16));
                    }
                    if (arrayList43 != null) {
                        basicEntity.setStartLocalDateTime((LocalDateTime) arrayList43.get(i16));
                    }
                    if (arrayList44 != null) {
                        basicEntity.setEndLocalDateTime((LocalDateTime) arrayList44.get(i16));
                    }
                    if (arrayList46 == null || (set2 = (Set) arrayList46.get(i16)) == null) {
                        cls = BasicEntityExtractor.DateTimeUnit.class;
                        arrayList = arrayList34;
                    } else {
                        cls = BasicEntityExtractor.DateTimeUnit.class;
                        EnumSet<BasicEntityExtractor.DateTimeUnit> enumSetNoneOf = EnumSet.noneOf(cls);
                        Iterator it = set2.iterator();
                        while (it.hasNext()) {
                            enumSetNoneOf.add(BasicEntityExtractor.DateTimeUnit.valueOf((String) it.next()));
                            arrayList34 = arrayList34;
                        }
                        arrayList = arrayList34;
                        basicEntity.setUnresolvedStartDateTimeUnit(enumSetNoneOf);
                    }
                    if (arrayList48 != null && (set = (Set) arrayList48.get(i16)) != null) {
                        EnumSet<BasicEntityExtractor.DateTimeUnit> enumSetNoneOf2 = EnumSet.noneOf(cls);
                        for (Iterator it2 = set.iterator(); it2.hasNext(); it2 = it2) {
                            enumSetNoneOf2.add(BasicEntityExtractor.DateTimeUnit.valueOf((String) it2.next()));
                        }
                        basicEntity.setUnresolvedEndDateTimeUnit(enumSetNoneOf2);
                    }
                    if (arrayList50 != null) {
                        basicEntity.setRepeatInfo((String) arrayList50.get(i16));
                    }
                    if (arrayList52 != null) {
                        basicEntity.setBankName((String) arrayList52.get(i16));
                    }
                    if (arrayList54 != null) {
                        basicEntity.setBankAccountNumber((String) arrayList54.get(i16));
                    }
                    arrayList57 = arrayList57;
                    if (arrayList57 != null) {
                        basicEntity.setBankAmount((String) arrayList57.get(i16));
                    }
                    if (zArr != null) {
                        basicEntity.setMappable(zArr[i16]);
                    }
                    if (zArr2 != null) {
                        basicEntity.setRelative(zArr2[i16]);
                    }
                    if (zArr3 != null) {
                        basicEntity.setSpecialDay(zArr3[i16]);
                    }
                    if (zArr4 != null) {
                        basicEntity.setHasYear(zArr4[i16]);
                    }
                    if (zArr5 != null) {
                        basicEntity.setHasMonth(zArr5[i16]);
                    }
                    if (zArr6 != null) {
                        basicEntity.setHasDay(zArr6[i16]);
                    }
                    if (arrayList65 != null) {
                        arrayList65 = arrayList65;
                        basicEntity.setUnitValue((String) arrayList65.get(i16));
                    } else {
                        arrayList65 = arrayList65;
                    }
                    if (arrayList67 != null) {
                        basicEntity.setUnitSymbol((String) arrayList67.get(i16));
                    }
                    if (arrayList69 != null) {
                        ArrayList arrayList71 = arrayList69;
                        if (arrayList71.get(i16) != null) {
                            HashMap map = new HashMap();
                            for (Map.Entry entry : ((Map) arrayList71.get(i16)).entrySet()) {
                                map.put(BasicEntityExtractor.RecurrenceUnit.valueOf((String) entry.getKey()), (List) entry.getValue());
                                arrayList71 = arrayList71;
                                i16 = i16;
                            }
                            i11 = i16;
                            arrayList2 = arrayList71;
                            basicEntity.setRecurrenceInfo(map);
                        } else {
                            i11 = i16;
                            arrayList2 = arrayList71;
                        }
                    } else {
                        i11 = i16;
                        arrayList2 = arrayList69;
                    }
                    if (zArr7 != null) {
                        basicEntity.setHasRecurrenceWithinRange(zArr7[i11]);
                    }
                    ArrayList arrayList72 = arrayList55;
                    arrayList72.add(basicEntity);
                    arrayList55 = arrayList72;
                    i16 = i11 + 1;
                    size2 = i17;
                    str4 = str6;
                    arrayList69 = arrayList2;
                    arrayList34 = arrayList;
                }
                String str7 = str4;
                arrayList29.add(arrayList55);
                size = i14;
                arrayList9 = arrayList9;
                arrayList3 = arrayList31;
                arrayList4 = arrayList33;
                arrayList5 = arrayList35;
                arrayList6 = arrayList37;
                arrayList7 = arrayList39;
                arrayList8 = arrayList41;
                arrayList10 = arrayList10;
                arrayList11 = arrayList45;
                arrayList12 = arrayList47;
                arrayList13 = arrayList49;
                arrayList14 = arrayList51;
                arrayList15 = arrayList53;
                arrayList28 = arrayList56;
                arrayList20 = arrayList58;
                arrayList21 = arrayList59;
                arrayList22 = arrayList60;
                arrayList23 = arrayList61;
                arrayList24 = arrayList62;
                arrayList25 = arrayList63;
                arrayList17 = arrayList64;
                arrayList18 = arrayList66;
                arrayList19 = arrayList68;
                arrayList27 = arrayList70;
                i13 = i15 + 1;
                str2 = str5;
                str = str7;
            }
            this.mSource.setResult((TResult) arrayList29);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_TEXT_GET_ENTITY_BULK";
    }

    public void setBasicEntityBulkSupported(boolean z9) {
        this.isBasicEntityBulkSupported = z9;
    }

    public void setInputBundle(Bundle bundle) {
        this.inputBundle = bundle;
    }
}
