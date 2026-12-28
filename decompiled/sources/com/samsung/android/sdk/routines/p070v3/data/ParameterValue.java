package com.samsung.android.sdk.routines.p070v3.data;

import ad.InterfaceC0241b;
import androidx.annotation.Keep;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ValueType;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter;
import com.samsung.android.sdk.routines.p070v3.internal.GsonWrapper;
import com.samsung.android.sdk.routines.p070v3.internal.Log;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Deprecated
public final class ParameterValue extends Record {
    private static final String TAG = "ParameterValue";
    static final String TYPE_JSON_KEY = "TYPE";
    static final String VALUE_JSON_KEY = "VALUE";

    @InterfaceC0241b(VALUE_JSON_KEY)
    private final Object mValue;

    @InterfaceC0241b(TYPE_JSON_KEY)
    private final ValueType mValueType;

    /* JADX INFO: renamed from: com.samsung.android.sdk.routines.v3.data.ParameterValue$1 */
    public static /* synthetic */ class C28871 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17966a;

        static {
            int[] iArr = new int[ValueType.values().length];
            f17966a = iArr;
            try {
                iArr[ValueType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17966a[ValueType.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17966a[ValueType.LIST_BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17966a[ValueType.LIST_NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17966a[ValueType.STRING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17966a[ValueType.LIST_STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17966a[ValueType.ENUM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f17966a[ValueType.LIST_ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f17966a[ValueType.IMAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f17966a[ValueType.LIST_IMAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f17966a[ValueType.FILE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f17966a[ValueType.LIST_FILE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f17966a[ValueType.AUDIO_FILE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f17966a[ValueType.LIST_AUDIO_FILE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f17966a[ValueType.LOCATION.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f17966a[ValueType.TIME_OF_DAY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f17966a[ValueType.DATE_TIME.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f17966a[ValueType.NOTE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f17966a[ValueType.LIST_NOTE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f17966a[ValueType.TASK.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f17966a[ValueType.LIST_TASK.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f17966a[ValueType.EVENT.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f17966a[ValueType.LIST_EVENT.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f17966a[ValueType.ALARM.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f17966a[ValueType.LIST_ALARM.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f17966a[ValueType.UNKNOWN.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
        }
    }

    public ParameterValue(ValueType mValueType, Object mValue) {
        this.mValueType = mValueType;
        this.mValue = mValue;
    }

    public static ParameterValue fromJsonString(String str) {
        Object[] objArr;
        Object string;
        ValueType valueTypeFromName = ValueType.UNKNOWN;
        Object objValueOf = null;
        objValueOf = null;
        try {
            Log.m8643d(TAG, "fromJsonString: jsonString=" + str);
            JSONObject jSONObject = new JSONObject(str);
            valueTypeFromName = ValueType.fromName(jSONObject.getString(TYPE_JSON_KEY));
            int i11 = 0;
            switch (C28871.f17966a[valueTypeFromName.ordinal()]) {
                case 1:
                    String string2 = jSONObject.getString(VALUE_JSON_KEY);
                    if (!GsonWrapper.isRawParameterConvertableJsonString(string2)) {
                        objValueOf = Boolean.valueOf(string2);
                    } else {
                        string = string2;
                        objValueOf = string;
                    }
                    break;
                case 2:
                    String string3 = jSONObject.getString(VALUE_JSON_KEY);
                    if (!GsonWrapper.isRawParameterConvertableJsonString(string3)) {
                        objValueOf = Float.valueOf(string3);
                    } else {
                        string = string3;
                        objValueOf = string;
                    }
                    break;
                case 3:
                    Object obj = jSONObject.get(VALUE_JSON_KEY);
                    if (!(obj instanceof String)) {
                        JSONArray jSONArray = jSONObject.getJSONArray(VALUE_JSON_KEY);
                        objArr = new Boolean[jSONArray.length()];
                        while (i11 < jSONArray.length()) {
                            objArr[i11] = Boolean.valueOf(jSONArray.getString(i11));
                            i11++;
                        }
                        objValueOf = objArr;
                    } else {
                        string = (String) obj;
                        objValueOf = string;
                    }
                    break;
                case 4:
                    Object obj2 = jSONObject.get(VALUE_JSON_KEY);
                    if (!(obj2 instanceof String)) {
                        JSONArray jSONArray2 = jSONObject.getJSONArray(VALUE_JSON_KEY);
                        objArr = new Float[jSONArray2.length()];
                        while (i11 < jSONArray2.length()) {
                            objArr[i11] = Float.valueOf(jSONArray2.getString(i11));
                            i11++;
                        }
                        objValueOf = objArr;
                    } else {
                        string = (String) obj2;
                        objValueOf = string;
                    }
                    break;
                case 5:
                    string = jSONObject.getString(VALUE_JSON_KEY);
                    objValueOf = string;
                    break;
                case 6:
                    Object obj3 = jSONObject.get(VALUE_JSON_KEY);
                    if (!(obj3 instanceof String)) {
                        JSONArray jSONArray3 = jSONObject.getJSONArray(VALUE_JSON_KEY);
                        objArr = new String[jSONArray3.length()];
                        while (i11 < jSONArray3.length()) {
                            objArr[i11] = jSONArray3.getString(i11);
                            i11++;
                        }
                        objValueOf = objArr;
                    } else {
                        string = (String) obj3;
                        objValueOf = string;
                    }
                    break;
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                    string = jSONObject.get(VALUE_JSON_KEY);
                    objValueOf = string;
                    break;
                case 26:
                    Log.m8644e(TAG, "fromJsonString: unknown value type. get as it is.");
                    string = jSONObject.get(VALUE_JSON_KEY);
                    objValueOf = string;
                    break;
            }
        } catch (Exception e2) {
            Log.m8644e(TAG, "fromJsonString: " + e2.getMessage());
        }
        return new ParameterValue(valueTypeFromName, objValueOf);
    }

    public static ParameterValue fromObjectJsonString(String jsonString) {
        return new ParameterValue(ValueType.UNKNOWN, new JSONObject(jsonString));
    }

    @Override // java.lang.Record
    public final boolean equals(Object o6) {
        if (!(o6 instanceof ParameterValue)) {
            return false;
        }
        ParameterValue parameterValue = (ParameterValue) o6;
        return Objects.equals(this.mValueType, parameterValue.mValueType) && Objects.equals(this.mValue, parameterValue.mValue);
    }

    public Object getValue() {
        return this.mValue;
    }

    public ValueType getValueType() {
        return this.mValueType;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        ValueType valueType = this.mValueType;
        Object obj = this.mValue;
        return Objects.hashCode(obj) + (Objects.hashCode(valueType) * 31);
    }

    @InterfaceC0241b(VALUE_JSON_KEY)
    public Object mValue() {
        return this.mValue;
    }

    @InterfaceC0241b(TYPE_JSON_KEY)
    public ValueType mValueType() {
        return this.mValueType;
    }

    public String toJsonString() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.mValue == null) {
                Log.m8644e(TAG, "toJsonString: mValue is null. mValueType=" + this.mValueType);
                return jSONObject.toString();
            }
            Log.m8643d(TAG, "toJsonString: mValueType=" + this.mValueType + ", mValue=" + this.mValue);
            jSONObject.put(TYPE_JSON_KEY, this.mValueType.mName);
            int i11 = 0;
            switch (C28871.f17966a[this.mValueType.ordinal()]) {
                case 1:
                case 2:
                    jSONObject.put(VALUE_JSON_KEY, this.mValue.toString());
                    break;
                case 3:
                    Object obj = this.mValue;
                    if (!(obj instanceof String)) {
                        JSONArray jSONArray = new JSONArray();
                        Boolean[] boolArr = (Boolean[]) this.mValue;
                        int length = boolArr.length;
                        while (i11 < length) {
                            Boolean bool = boolArr[i11];
                            if (bool != null) {
                                jSONArray.put(bool.toString());
                            }
                            i11++;
                        }
                        jSONObject.put(VALUE_JSON_KEY, jSONArray);
                    } else {
                        jSONObject.put(VALUE_JSON_KEY, (String) obj);
                    }
                    break;
                case 4:
                    Object obj2 = this.mValue;
                    if (!(obj2 instanceof String)) {
                        JSONArray jSONArray2 = new JSONArray();
                        Float[] fArr = (Float[]) this.mValue;
                        int length2 = fArr.length;
                        while (i11 < length2) {
                            Float f11 = fArr[i11];
                            if (f11 != null) {
                                jSONArray2.put(f11.toString());
                            }
                            i11++;
                        }
                        jSONObject.put(VALUE_JSON_KEY, jSONArray2);
                    } else {
                        jSONObject.put(VALUE_JSON_KEY, (String) obj2);
                    }
                    break;
                case 5:
                    jSONObject.put(VALUE_JSON_KEY, this.mValue);
                    break;
                case 6:
                    Object obj3 = this.mValue;
                    if (!(obj3 instanceof String)) {
                        JSONArray jSONArray3 = new JSONArray();
                        String[] strArr = (String[]) this.mValue;
                        int length3 = strArr.length;
                        while (i11 < length3) {
                            String str = strArr[i11];
                            if (str != null) {
                                jSONArray3.put(str);
                            }
                            i11++;
                        }
                        jSONObject.put(VALUE_JSON_KEY, jSONArray3);
                    } else {
                        jSONObject.put(VALUE_JSON_KEY, (String) obj3);
                    }
                    break;
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                    jSONObject.put(VALUE_JSON_KEY, this.mValue);
                    break;
                case 26:
                    jSONObject.put(VALUE_JSON_KEY, this.mValue);
                    break;
            }
            return jSONObject.toString();
        } catch (Exception e2) {
            Log.m8644e(TAG, "toJsonString: " + e2.getMessage());
        }
    }

    @Override // java.lang.Record
    public final String toString() {
        Object[] objArr = {this.mValueType, this.mValue};
        String[] strArrSplit = "mValueType;mValue".length() == 0 ? new String[0] : "mValueType;mValue".split(";");
        StringBuilder sb2 = new StringBuilder("ParameterValue[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public ParameterValue(Boolean value) {
        this(ValueType.BOOLEAN, value);
    }

    public ParameterValue(Boolean[] values) {
        this(ValueType.LIST_BOOLEAN, values.clone());
    }

    public ParameterValue(Float value) {
        this(ValueType.NUMBER, value);
    }

    public ParameterValue(Float[] values) {
        this(ValueType.LIST_NUMBER, values.clone());
    }

    public ParameterValue(String value) {
        this(ValueType.STRING, value);
    }

    public ParameterValue(String[] values) {
        this(ValueType.LIST_STRING, values.clone());
    }

    public ParameterValue(Parameter parameter) {
        this(ValueType.from(parameter.getType()), parameter.toJsonString());
    }
}
