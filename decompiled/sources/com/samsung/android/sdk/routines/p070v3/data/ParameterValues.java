package com.samsung.android.sdk.routines.p070v3.data;

import android.content.Intent;
import androidx.annotation.Keep;
import bd.C1115k;
import bd.C1116l;
import bd.C1117m;
import com.google.gson.JsonElement;
import com.samsung.android.lvmmanager.utils.logger.C2829a;
import com.samsung.android.sdk.routines.p070v3.data.parameter.ParameterFactory;
import com.samsung.android.sdk.routines.p070v3.data.parameter.connection.ParameterConnection;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ValueType;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AudioFileListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AudioFileParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.BooleanListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.BooleanParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.DateTimeParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.EnumListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.EnumerationParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.EventListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.EventParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.FileListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.FileParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ImageListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ImageParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.LocationParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.NoteListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.NoteParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.NumberListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.NumberParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ObjectListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ObjectParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterType;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.StringListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.StringParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.TaskListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.TaskParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.TimeOfDayParameter;
import com.samsung.android.sdk.routines.p070v3.internal.ExtraKey;
import com.samsung.android.sdk.routines.p070v3.internal.GsonWrapper;
import com.samsung.android.sdk.routines.p070v3.internal.Log;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p578y9.AbstractC12634sf;
import p610zc.C13113q;
import p610zc.C13115s;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class ParameterValues {
    private static final String PARAMETER_VALUE_EXTRA_KEY = "PARAMETER_VALUE_EXTRA_KEY";
    private static final String TAG = "ParameterValues";
    private Map<String, Object> mValueMap;

    /* JADX INFO: renamed from: com.samsung.android.sdk.routines.v3.data.ParameterValues$1 */
    public static /* synthetic */ class C28881 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17967a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f17968b;

        static {
            int[] iArr = new int[ParameterType.values().length];
            f17968b = iArr;
            try {
                iArr[ParameterType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17968b[ParameterType.LIST_BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17968b[ParameterType.NUMBER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17968b[ParameterType.LIST_NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17968b[ParameterType.STRING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17968b[ParameterType.LIST_STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[ValueType.values().length];
            f17967a = iArr2;
            try {
                iArr2[ValueType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f17967a[ValueType.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f17967a[ValueType.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f17967a[ValueType.LIST_BOOLEAN.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f17967a[ValueType.LIST_NUMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f17967a[ValueType.LIST_STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public ParameterValues() {
        this.mValueMap = new HashMap();
    }

    public static ParameterValues fromIntent(Intent intent) {
        String stringExtra = intent.getStringExtra(ExtraKey.PARAMETER_VALUES.getValue());
        return stringExtra != null ? fromJsonString(stringExtra) : newInstance();
    }

    public static ParameterValues fromJsonString(String str) {
        HashMap map = new HashMap();
        if (str == null || str.isEmpty()) {
            return new ParameterValues(map);
        }
        try {
            Iterator it = ((C1116l) AbstractC12634sf.m22163c(str).m3825q().f48318a.entrySet()).iterator();
            while (((C1115k) it).hasNext()) {
                C1117m c1117mM2789b = ((C1115k) it).m2789b();
                String str2 = (String) c1117mM2789b.getKey();
                try {
                    JsonElement jsonElement = (JsonElement) c1117mM2789b.getValue();
                    jsonElement.getClass();
                    if (jsonElement instanceof C13113q) {
                        Parameter parameterFromJsonString = ParameterFactory.fromJsonString(jsonElement.toString());
                        if (parameterFromJsonString != null) {
                            map.put(str2, parameterFromJsonString);
                        }
                    } else if ((jsonElement instanceof C13115s) && (jsonElement.m3826r().f48319a instanceof String)) {
                        String strMo3828t = jsonElement.mo3828t();
                        boolean zIsLegacyParameterValue = isLegacyParameterValue(strMo3828t);
                        Object objFromJsonString = strMo3828t;
                        if (zIsLegacyParameterValue) {
                            objFromJsonString = ParameterValue.fromJsonString(strMo3828t);
                        }
                        map.put(str2, objFromJsonString);
                    } else if ((jsonElement instanceof C13115s) && (jsonElement.m3826r().f48319a instanceof Number)) {
                        map.put(str2, Float.valueOf(jsonElement.mo3822k()));
                    }
                } catch (Exception e2) {
                    Log.m8644e(TAG, "fromJsonString: failed to parse parameter key, " + e2.getMessage());
                }
            }
            return new ParameterValues(map);
        } catch (RuntimeException e11) {
            Log.m8644e(TAG, "fromJsonString: failed to parse jsonString as JsonObject" + e11.getMessage());
            return new ParameterValues(map);
        }
    }

    private static Parameter fromLegacyPrimitive(ParameterValue parameterValue) {
        Object value = parameterValue.getValue();
        if (value == null) {
            return null;
        }
        int i11 = C28881.f17967a[parameterValue.getValueType().ordinal()];
        if (i11 == 1) {
            if (value instanceof Boolean) {
                return new BooleanParameter(((Boolean) value).booleanValue());
            }
            return null;
        }
        if (i11 == 2) {
            if (value instanceof Float) {
                return new NumberParameter((Float) value, (String) null);
            }
            return null;
        }
        if (i11 != 3) {
            return fromLegacyPrimitiveList(parameterValue);
        }
        if (value instanceof String) {
            return fromLegacyString((String) value);
        }
        return null;
    }

    private static Parameter fromLegacyPrimitiveList(ParameterValue parameterValue) {
        Object value = parameterValue.getValue();
        if (value == null) {
            return null;
        }
        int i11 = C28881.f17967a[parameterValue.getValueType().ordinal()];
        if (i11 == 4) {
            if (value instanceof Boolean[]) {
                return BooleanListParameter.from((Boolean[]) value);
            }
            return null;
        }
        if (i11 == 5) {
            if (value instanceof Float[]) {
                return NumberListParameter.from((Float[]) value);
            }
            return null;
        }
        if (i11 == 6 && (value instanceof String[])) {
            return StringListParameter.from((String[]) value);
        }
        return null;
    }

    private static Parameter fromLegacyString(String value) {
        Parameter parameterFromJsonString = ParameterFactory.fromJsonString(value);
        return parameterFromJsonString != null ? parameterFromJsonString : new StringParameter(value);
    }

    private String getRawString(String key) {
        try {
            Object obj = this.mValueMap.get(key);
            if (obj instanceof Parameter) {
                return ((Parameter) obj).toJsonString();
            }
            if (obj instanceof ParameterValue) {
                Object value = ((ParameterValue) obj).getValue();
                if (value instanceof String) {
                    return (String) value;
                }
            }
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        } catch (Exception e2) {
            Log.m8644e(TAG, "getRaw: " + e2.getMessage());
            return null;
        }
    }

    private static Parameter getTypedOutputParameter(Object value) {
        if (value instanceof Parameter) {
            return (Parameter) value;
        }
        if (!(value instanceof ParameterValue)) {
            return null;
        }
        ParameterValue parameterValue = (ParameterValue) value;
        Object value2 = parameterValue.getValue();
        if (!(value2 instanceof String)) {
            return fromLegacyPrimitiveList(parameterValue);
        }
        Parameter parameterFromJsonString = ParameterFactory.fromJsonString((String) value2);
        if (parameterFromJsonString == null || ValueType.from(parameterFromJsonString.getType()) != parameterValue.getValueType()) {
            return null;
        }
        return parameterFromJsonString;
    }

    private static boolean isLegacyParameterValue(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            return jSONObject.has("TYPE") && jSONObject.has("VALUE");
        } catch (JSONException unused) {
        }
    }

    private static boolean isObjectJson(String jsonString) {
        try {
            new JSONObject(jsonString);
            return true;
        } catch (JSONException e2) {
            Log.m8644e(TAG, "putObject: value is not a JSON object. " + e2.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getJsonStringMap$1(Map map, String str, Object obj) {
        ParameterValue parameterValue;
        if (str == null || obj == null) {
            return;
        }
        if (obj instanceof Parameter) {
            Parameter parameter = (Parameter) obj;
            switch (C28881.f17968b[parameter.getType().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    parameterValue = new ParameterValue(parameter.toJsonString());
                    break;
                default:
                    parameterValue = new ParameterValue(parameter);
                    break;
            }
            map.put(str, parameterValue.toJsonString());
            return;
        }
        if (obj instanceof ParameterValue) {
            map.put(str, ((ParameterValue) obj).toJsonString());
        } else if (obj instanceof String) {
            map.put(str, new ParameterValue((String) obj).toJsonString());
        } else if (obj instanceof Float) {
            map.put(str, new ParameterValue((Float) obj).toJsonString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toJsonString$0(C13113q c13113q, String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        try {
            c13113q.m22590v(str, toNewJsonValue(obj));
        } catch (Exception e2) {
            Log.m8644e(TAG, "toJsonString: " + e2.getMessage());
        }
    }

    public static ParameterValues newInstance() {
        return new ParameterValues();
    }

    private static JsonElement toNewJsonValue(Object value) {
        if (value instanceof Parameter) {
            return AbstractC12634sf.m22163c(toStructuredJsonString((Parameter) value)).m3825q();
        }
        if (value instanceof ParameterValue) {
            ParameterValue parameterValue = (ParameterValue) value;
            if (parameterValue.getValueType() == ValueType.STRING) {
                Object value2 = parameterValue.getValue();
                if (value2 instanceof String) {
                    String str = (String) value2;
                    Parameter parameterFromJsonString = ParameterFactory.fromJsonString(str);
                    return parameterFromJsonString != null ? AbstractC12634sf.m22163c(toStructuredJsonString(parameterFromJsonString)).m3825q() : new C13115s(str);
                }
            }
            Parameter parameterFromLegacyPrimitive = fromLegacyPrimitive(parameterValue);
            if (parameterFromLegacyPrimitive == null) {
                parameterFromLegacyPrimitive = getTypedOutputParameter(parameterValue);
            }
            if (parameterFromLegacyPrimitive != null) {
                return AbstractC12634sf.m22163c(toStructuredJsonString(parameterFromLegacyPrimitive)).m3825q();
            }
            value = parameterValue.getValue() != null ? parameterValue.getValue() : JSONObject.NULL;
        }
        return AbstractC12634sf.m22163c(new JSONObject().put("value", value).toString()).m3825q().m22587A("value");
    }

    private static String toStructuredJsonString(Parameter parameter) {
        String jsonString = parameter.toJsonString();
        try {
            C13113q c13113qM3825q = AbstractC12634sf.m22163c(jsonString).m3825q();
            JsonElement jsonElementM22587A = c13113qM3825q.m22587A("jsonContents");
            if (jsonElementM22587A != null && (jsonElementM22587A instanceof C13115s) && (jsonElementM22587A.m3826r().f48319a instanceof String)) {
                try {
                    c13113qM3825q.m22590v("jsonContents", AbstractC12634sf.m22163c(jsonElementM22587A.mo3828t()));
                } catch (RuntimeException unused) {
                    return c13113qM3825q.toString();
                }
            }
            return c13113qM3825q.toString();
        } catch (RuntimeException unused2) {
            return jsonString;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ParameterValues)) {
            return false;
        }
        ParameterValues parameterValues = (ParameterValues) obj;
        if (size() != parameterValues.size()) {
            return false;
        }
        for (String str : this.mValueMap.keySet()) {
            if (!Objects.equals(this.mValueMap.get(str), parameterValues.mValueMap.get(str))) {
                return false;
            }
        }
        return true;
    }

    public AlarmListParameter getAlarmListParameter(String key) {
        return (AlarmListParameter) getParameter(key, AlarmListParameter.class);
    }

    public AlarmParameter getAlarmParameter(String key) {
        return (AlarmParameter) getParameter(key, AlarmParameter.class);
    }

    public AudioFileListParameter getAudioFileListParameter(String key) {
        return (AudioFileListParameter) getParameter(key, AudioFileListParameter.class);
    }

    public AudioFileParameter getAudioFileParameter(String key) {
        return (AudioFileParameter) getParameter(key, AudioFileParameter.class);
    }

    public BooleanListParameter getBooleanListParameter(String key) {
        return (BooleanListParameter) getParameter(key, BooleanListParameter.class);
    }

    public BooleanParameter getBooleanParameter(String key) {
        return (BooleanParameter) getParameter(key, BooleanParameter.class);
    }

    public DateTimeParameter getDateTimeParameter(String key) {
        return (DateTimeParameter) getParameter(key, DateTimeParameter.class);
    }

    public EnumListParameter getEnumListParameter(String key) {
        return (EnumListParameter) getParameter(key, EnumListParameter.class);
    }

    public EnumerationParameter getEnumerationParameter(String key) {
        return (EnumerationParameter) getParameter(key, EnumerationParameter.class);
    }

    public EventListParameter getEventListParameter(String key) {
        return (EventListParameter) getParameter(key, EventListParameter.class);
    }

    public EventParameter getEventParameter(String key) {
        return (EventParameter) getParameter(key, EventParameter.class);
    }

    public String getExtras() {
        return getRaw(PARAMETER_VALUE_EXTRA_KEY);
    }

    public FileListParameter getFileListParameter(String key) {
        return (FileListParameter) getParameter(key, FileListParameter.class);
    }

    public FileParameter getFileParameter(String key) {
        return (FileParameter) getParameter(key, FileParameter.class);
    }

    public ImageListParameter getImageListParameter(String key) {
        return (ImageListParameter) getParameter(key, ImageListParameter.class);
    }

    public ImageParameter getImageParameter(String key) {
        return (ImageParameter) getParameter(key, ImageParameter.class);
    }

    @Deprecated
    public Map<String, String> getJsonStringMap() {
        HashMap map = new HashMap();
        this.mValueMap.forEach(new C2829a(2, map));
        return map;
    }

    public LocationParameter getLocationParameter(String key) {
        return (LocationParameter) getParameter(key, LocationParameter.class);
    }

    public NoteListParameter getNoteListParameter(String key) {
        return (NoteListParameter) getParameter(key, NoteListParameter.class);
    }

    public NoteParameter getNoteParameter(String key) {
        return (NoteParameter) getParameter(key, NoteParameter.class);
    }

    public NumberListParameter getNumberListParameter(String key) {
        return (NumberListParameter) getParameter(key, NumberListParameter.class);
    }

    public NumberParameter getNumberParameter(String key) {
        return (NumberParameter) getParameter(key, NumberParameter.class);
    }

    @Deprecated
    public <T> T getObject(String str, Class<T> cls) {
        String objectJson = getObjectJson(str);
        if (objectJson == null) {
            return null;
        }
        return (T) GsonWrapper.INSTANCE.fromJson(objectJson, (Class) cls);
    }

    @Deprecated
    public String getObjectJson(String key) {
        ObjectParameter objectParameter = getObjectParameter(key);
        if (objectParameter != null) {
            return objectParameter.getJsonContents();
        }
        return null;
    }

    public ObjectListParameter getObjectListParameter(String key) {
        return (ObjectListParameter) getParameter(key, ObjectListParameter.class);
    }

    public ObjectParameter getObjectParameter(String key) {
        Parameter parameter = getParameter(key);
        if (parameter instanceof ObjectParameter) {
            return (ObjectParameter) parameter;
        }
        return null;
    }

    public Parameter getParameter(String key) {
        try {
            Object obj = this.mValueMap.get(key);
            if (obj instanceof Parameter) {
                return (Parameter) obj;
            }
            ParameterConnection parameterConnection = getParameterConnection(key);
            if (parameterConnection != null) {
                return parameterConnection.getInjectedParameter();
            }
            if (!(obj instanceof ParameterValue)) {
                if (obj instanceof String) {
                    return fromLegacyString((String) obj);
                }
                if (obj instanceof Float) {
                    return new NumberParameter((Float) obj, (String) null);
                }
                return null;
            }
            ParameterValue parameterValue = (ParameterValue) obj;
            Object value = parameterValue.getValue();
            if (value instanceof JSONObject) {
                return ObjectParameter.fromJson(((JSONObject) value).toString());
            }
            Parameter parameterFromLegacyPrimitive = fromLegacyPrimitive(parameterValue);
            return parameterFromLegacyPrimitive != null ? parameterFromLegacyPrimitive : getTypedOutputParameter(parameterValue);
        } catch (Exception e2) {
            Log.m8644e(TAG, "getParameter: " + e2.getMessage());
        }
    }

    public ParameterConnection getParameterConnection(String key) {
        try {
            String rawString = getRawString(key);
            if (rawString != null) {
                return ParameterConnection.fromJsonString(rawString);
            }
            return null;
        } catch (Exception e2) {
            Log.m8644e(TAG, "getParameterConnection: " + e2.getMessage());
            return null;
        }
    }

    public String getRaw(String key) {
        return getRawString(key);
    }

    public StringListParameter getStringListParameter(String key) {
        return (StringListParameter) getParameter(key, StringListParameter.class);
    }

    public StringParameter getStringParameter(String key) {
        return (StringParameter) getParameter(key, StringParameter.class);
    }

    public TaskListParameter getTaskListParameter(String key) {
        return (TaskListParameter) getParameter(key, TaskListParameter.class);
    }

    public TaskParameter getTaskParameter(String key) {
        return (TaskParameter) getParameter(key, TaskParameter.class);
    }

    public TimeOfDayParameter getTimeOfDayParameter(String key) {
        return (TimeOfDayParameter) getParameter(key, TimeOfDayParameter.Impl.class);
    }

    public boolean isEmpty() {
        return this.mValueMap.isEmpty();
    }

    public ParameterValues put(String key, Parameter parameter) {
        if (parameter != null) {
            this.mValueMap.put(key, parameter);
            return this;
        }
        remove(key);
        return this;
    }

    public ParameterValues putExtras(String jsonString) {
        this.mValueMap.put(PARAMETER_VALUE_EXTRA_KEY, jsonString);
        return this;
    }

    @Deprecated
    public <T> ParameterValues putObject(String key, T value) {
        if (value == null) {
            remove(key);
            return this;
        }
        String json = GsonWrapper.INSTANCE.toJson(value);
        if (json != null && isObjectJson(json)) {
            putObjectJson(key, json);
        }
        return this;
    }

    @Deprecated
    public ParameterValues putObjectJson(String key, String jsonString) {
        ObjectParameter objectParameterFromJson = ObjectParameter.fromJson(jsonString);
        if (objectParameterFromJson != null) {
            this.mValueMap.put(key, objectParameterFromJson);
            return this;
        }
        Log.m8644e(TAG, "putObjectJson: value is not a JSON object.");
        return this;
    }

    public <T> ParameterValues putObjectParameter(String key, T value) {
        if (value == null) {
            remove(key);
            return this;
        }
        ObjectParameter objectParameterFrom = ObjectParameter.from(value);
        if (objectParameterFrom == null || !objectParameterFrom.isValid()) {
            Log.m8644e(TAG, "putObjectParameter: value must serialize to a JSON object.");
            return this;
        }
        this.mValueMap.put(key, objectParameterFrom);
        return this;
    }

    public ParameterValues putParameterConnection(String key, ParameterConnection connection) {
        return putRaw(key, connection.toJsonString());
    }

    public ParameterValues putRaw(String key, String value) {
        this.mValueMap.put(key, value);
        return this;
    }

    public void remove(String key) {
        this.mValueMap.remove(key);
    }

    public int size() {
        return this.mValueMap.size();
    }

    public String toJsonString() {
        C13113q c13113q = new C13113q();
        this.mValueMap.forEach(new C2829a(1, c13113q));
        return c13113q.toString();
    }

    public String toSchemaCompatibleJsonString() {
        Parameter typedOutputParameter;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : this.mValueMap.entrySet()) {
            String key = entry.getKey();
            if (!PARAMETER_VALUE_EXTRA_KEY.equals(key) && (typedOutputParameter = getTypedOutputParameter(entry.getValue())) != null && typedOutputParameter.getType() != ParameterType.ANY) {
                linkedHashMap.put(key, typedOutputParameter);
            }
        }
        return ParameterJsonSchemaValueSerializer.toSchemaCompatibleJsonString(linkedHashMap);
    }

    @Deprecated
    public ParameterValues putRaw(String key, float value) {
        this.mValueMap.put(key, Float.valueOf(value));
        return this;
    }

    private ParameterValues(Map<String, ?> valueMap) {
        HashMap map = new HashMap();
        this.mValueMap = map;
        map.putAll(valueMap);
    }

    @Deprecated
    public <T> T getObject(String str, Type type) {
        String objectJson = getObjectJson(str);
        if (objectJson == null) {
            return null;
        }
        return (T) GsonWrapper.INSTANCE.fromJson(objectJson, type);
    }

    private <T extends Parameter> T getParameter(String key, Class<T> clazz) {
        Parameter parameter = getParameter(key);
        if (clazz.isInstance(parameter)) {
            return clazz.cast(parameter);
        }
        return null;
    }
}
