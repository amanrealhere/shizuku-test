package com.samsung.android.app.sdk.deepsky.screenai.normalizer;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.DateTimeParameter;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import gd.C5130a;
import java.time.LocalDateTime;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12172v;
import p610zc.C13107k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/JsonFormatParser;", "", "<init>", "()V", "parse", "Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;", "dateTimeString", "", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class JsonFormatParser {
    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    public final ParsedDate parse(String dateTimeString) {
        Object objM20541a;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Object objM20541a2;
        Object objM20541a3;
        AbstractC6405j.m14278f(dateTimeString, "dateTimeString");
        try {
            Object objM22572e = new C13107k().m22572e(dateTimeString, new C5130a<Map<String, ? extends Object>>() { // from class: com.samsung.android.app.sdk.deepsky.screenai.normalizer.JsonFormatParser$parse$1$typeToken$1
            }.getType());
            AbstractC6405j.m14277e(objM22572e, "fromJson(...)");
            Map map = (Map) objM22572e;
            if (map.isEmpty()) {
                objM20541a = null;
            } else {
                Object obj = map.get(DateTimeParameter.FIELD_YEAR);
                Double d11 = obj instanceof Double ? (Double) obj : null;
                if (d11 != null) {
                    int iDoubleValue = (int) d11.doubleValue();
                    numValueOf = Integer.valueOf(iDoubleValue);
                    if (iDoubleValue == 0) {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
                Object obj2 = map.get(DateTimeParameter.FIELD_MONTH);
                Double d12 = obj2 instanceof Double ? (Double) obj2 : null;
                if (d12 != null) {
                    int iDoubleValue2 = (int) d12.doubleValue();
                    numValueOf2 = Integer.valueOf(iDoubleValue2);
                    if (iDoubleValue2 == 0) {
                        numValueOf2 = null;
                    }
                } else {
                    numValueOf2 = null;
                }
                Object obj3 = map.get(DateTimeParameter.FIELD_DAY);
                Double d13 = obj3 instanceof Double ? (Double) obj3 : null;
                if (d13 != null) {
                    int iDoubleValue3 = (int) d13.doubleValue();
                    numValueOf3 = Integer.valueOf(iDoubleValue3);
                    if (iDoubleValue3 == 0) {
                        numValueOf3 = null;
                    }
                } else {
                    numValueOf3 = null;
                }
                Object obj4 = map.get(ImageConst.KEY_PARAM_TIME);
                String str = obj4 instanceof String ? (String) obj4 : null;
                if (str != null) {
                    try {
                        String strSubstring = str.substring(0, 2);
                        AbstractC6405j.m14277e(strSubstring, "substring(...)");
                        objM20541a2 = AbstractC12172v.m21695p(strSubstring);
                    } catch (Throwable th2) {
                        objM20541a2 = AbstractC11267qe.m20541a(th2);
                    }
                } else {
                    objM20541a2 = null;
                }
                if (objM20541a2 instanceof C6864m) {
                    objM20541a2 = null;
                }
                Integer num = (Integer) objM20541a2;
                if (str != null) {
                    try {
                        String strSubstring2 = str.substring(3, 5);
                        AbstractC6405j.m14277e(strSubstring2, "substring(...)");
                        objM20541a3 = AbstractC12172v.m21695p(strSubstring2);
                    } catch (Throwable th3) {
                        objM20541a3 = AbstractC11267qe.m20541a(th3);
                    }
                } else {
                    objM20541a3 = null;
                }
                if (objM20541a3 instanceof C6864m) {
                    objM20541a3 = null;
                }
                Integer num2 = (Integer) objM20541a3;
                LocalDateTime localDateTimeNow = LocalDateTime.now();
                LocalDateTime localDateTimeOf = LocalDateTime.of(numValueOf != null ? numValueOf.intValue() : localDateTimeNow.getYear(), numValueOf2 != null ? numValueOf2.intValue() : localDateTimeNow.getMonthValue(), numValueOf3 != null ? numValueOf3.intValue() : localDateTimeNow.getDayOfMonth(), num != null ? num.intValue() : localDateTimeNow.getHour(), num2 != null ? num2.intValue() : localDateTimeNow.getMinute());
                AbstractC6405j.m14277e(localDateTimeOf, "of(...)");
                objM20541a = new ParsedDate(localDateTimeOf, numValueOf != null, numValueOf2 != null, numValueOf3 != null, (num == null && num2 == null) ? false : true);
            }
        } catch (Throwable th4) {
            objM20541a = AbstractC11267qe.m20541a(th4);
        }
        return (ParsedDate) (objM20541a instanceof C6864m ? null : objM20541a);
    }
}
