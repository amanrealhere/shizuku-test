package com.samsung.android.sdk.routines.p070v3.data.parameter;

import androidx.fragment.app.C0436e0;
import com.google.gson.JsonElement;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AudioFileListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AudioFileParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.BooleanListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.BooleanParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.DateTime;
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
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.MatchType;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.NoteListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.NoteParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.NumberListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.NumberParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ObjectListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ObjectParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterType;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.RawParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.SchemaTimeOfDay;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.StringListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.StringParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.TaskListParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.TaskParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.TimeOfDayParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.unit.ParameterUnit;
import com.samsung.android.sdk.routines.p070v3.internal.GsonWrapper;
import com.samsung.android.sdk.routines.p070v3.internal.Log;
import gd.C5130a;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p426rm.C8956d;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12171u;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12634sf;
import p610zc.C13109m;
import p610zc.C13113q;
import sy.AbstractC9563b0;
import sy.AbstractC9564c;
import sy.AbstractC9575m;
import sy.AbstractC9576n;
import sy.C9562b;
import sy.C9567e;
import sy.C9583u;
import sy.C9586x;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/ParameterFactory;", "", "", "jsonString", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "fromJsonString", "(Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ParameterType;", "type", "fromSchemaCompatibleJsonString", "(Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ParameterType;Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "parameter", "toJsonString", "(Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;)Ljava/lang/String;", "Ljava/lang/reflect/Type;", "matchingType", "(Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ParameterType;)Ljava/lang/reflect/Type;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ParameterFactory {
    public static final ParameterFactory INSTANCE = new ParameterFactory();

    /* JADX INFO: renamed from: a */
    public static final List f17975a = AbstractC7333p.m15780j(new C8956d(26), new C8956d(27), new C8956d(28), new C8956d(29));

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ParameterType.values().length];
            try {
                iArr[ParameterType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ParameterType.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ParameterType.NUMBER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ParameterType.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ParameterType.IMAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ParameterType.FILE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ParameterType.AUDIO_FILE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ParameterType.LOCATION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ParameterType.NOTE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ParameterType.OBJECT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ParameterType.TASK.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ParameterType.EVENT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ParameterType.ALARM.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ParameterType.DATE_TIME.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[ParameterType.TIME_OF_DAY.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[ParameterType.LIST_NUMBER.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[ParameterType.LIST_BOOLEAN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[ParameterType.LIST_STRING.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[ParameterType.LIST_ENUM.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[ParameterType.LIST_FILE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[ParameterType.LIST_AUDIO_FILE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[ParameterType.LIST_IMAGE.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[ParameterType.LIST_NOTE.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[ParameterType.LIST_TASK.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[ParameterType.LIST_EVENT.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[ParameterType.LIST_ALARM.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[ParameterType.LIST_OBJECT.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[ParameterType.ANY.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:19:0x003f A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static NumberParameter m8568a(BigDecimal bigDecimal) {
        NumberParameter numberParameter;
        BigDecimal number;
        String string = bigDecimal.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        Iterator it = f17975a.iterator();
        while (it.hasNext()) {
            numberParameter = (NumberParameter) ((Function1) it.next()).invoke(string);
            if (numberParameter == null || (number = numberParameter.getNumber()) == null || number.compareTo(bigDecimal) != 0) {
                numberParameter = null;
            }
            if (numberParameter != null) {
                if (numberParameter == null) {
                    return new NumberParameter(bigDecimal, (ParameterUnit) null, 2, (DefaultConstructorMarker) null);
                }
                return numberParameter;
            }
        }
        numberParameter = null;
        if (numberParameter == null) {
            return new NumberParameter(bigDecimal, (ParameterUnit) null, 2, (DefaultConstructorMarker) null);
        }
        return numberParameter;
    }

    /* JADX INFO: renamed from: b */
    public static final NumberParameter m8574b(String literal) {
        AbstractC6405j.m14278f(literal, "literal");
        Long lM21696q = AbstractC12172v.m21696q(literal);
        if (lM21696q != null) {
            return new NumberParameter(Long.valueOf(lM21696q.longValue()), (ParameterUnit) null, 2, (DefaultConstructorMarker) null);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final NumberParameter m8575c(String literal) {
        Float fValueOf;
        AbstractC6405j.m14278f(literal, "literal");
        try {
            fValueOf = AbstractC12171u.m21684e(literal) ? Float.valueOf(Float.parseFloat(literal)) : null;
        } catch (NumberFormatException unused) {
        }
        if (fValueOf == null) {
            return null;
        }
        if (Math.abs(fValueOf.floatValue()) > Float.MAX_VALUE) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            return new NumberParameter(Float.valueOf(fValueOf.floatValue()), null, null, 6, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final NumberParameter m8576d(String literal) {
        AbstractC6405j.m14278f(literal, "literal");
        Double dM21685f = AbstractC12171u.m21685f(literal);
        if (dM21685f != null) {
            if (Math.abs(dM21685f.doubleValue()) > Double.MAX_VALUE) {
                dM21685f = null;
            }
            if (dM21685f != null) {
                return new NumberParameter(Double.valueOf(dM21685f.doubleValue()), (ParameterUnit) null, 2, (DefaultConstructorMarker) null);
            }
        }
        return null;
    }

    public static final Parameter fromJsonString(String jsonString) {
        Object objM20541a;
        AbstractC6405j.m14278f(jsonString, "jsonString");
        Object obj = null;
        if (jsonString.length() == 0) {
            Log.m8644e("ParameterFactory", "fromJsonString: jsonString is empty.");
            return null;
        }
        RawParameter rawParameterFromJsonString$routine_plugin_sdk_4_0_27_release = RawParameter.INSTANCE.fromJsonString$routine_plugin_sdk_4_0_27_release(jsonString);
        if (rawParameterFromJsonString$routine_plugin_sdk_4_0_27_release == null) {
            Log.m8644e("ParameterFactory", "fromJsonString: failed to parse as RawParameter. jsonString=".concat(jsonString));
            return null;
        }
        try {
            INSTANCE.getClass();
            objM20541a = m8570a(rawParameterFromJsonString$routine_plugin_sdk_4_0_27_release);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            obj = objM20541a;
        } else {
            Log.m8644e("ParameterFactory", "fromJsonString: " + thM14262a.getMessage() + ", rawParameter=" + rawParameterFromJsonString$routine_plugin_sdk_4_0_27_release + ", jsonString=" + jsonString);
        }
        return (Parameter) obj;
    }

    public static final Parameter fromSchemaCompatibleJsonString(ParameterType type, String jsonString) {
        Object objM20541a;
        Object obj;
        Object objM20541a2;
        Object obj2;
        AbstractC6405j.m14278f(type, "type");
        AbstractC6405j.m14278f(jsonString, "jsonString");
        try {
            objM20541a = AbstractC9564c.f39263d.m18713b(jsonString);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            Log.m8645e("ParameterFactory", "fromSchemaCompatibleJsonString: malformed JSON input.", thM14262a);
            return null;
        }
        AbstractC9575m element = (AbstractC9575m) objM20541a;
        if (element instanceof C9583u) {
            return null;
        }
        ParameterFactory parameterFactory = INSTANCE;
        try {
            obj = null;
            try {
                switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                    case 1:
                    case 2:
                        parameterFactory.getClass();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        AbstractC6405j.m14278f(element, "element");
                        objM20541a2 = m8569a(type, new C9586x(linkedHashMap));
                        break;
                    case 3:
                        parameterFactory.getClass();
                        AbstractC9563b0 abstractC9563b0 = element instanceof AbstractC9563b0 ? (AbstractC9563b0) element : null;
                        if (abstractC9563b0 == null) {
                            throw new IllegalStateException("Number value is not a JSON primitive");
                        }
                        if (abstractC9563b0 instanceof C9583u) {
                            throw new IllegalArgumentException("Number value is JSON null");
                        }
                        objM20541a2 = m8568a(new BigDecimal(abstractC9563b0.mo18710e()));
                        break;
                        break;
                    case 4:
                        parameterFactory.getClass();
                        objM20541a2 = new EnumerationParameter(new EnumerationParameter.Enum(AbstractC9576n.m18720f(element).mo18710e()));
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        parameterFactory.getClass();
                        objM20541a2 = m8569a(type, element);
                        break;
                    case 11:
                        Set setM15659g = AbstractC7325h0.m15659g("dateTime");
                        parameterFactory.getClass();
                        objM20541a2 = m8569a(type, m8573a(element, setM15659g, false));
                        break;
                    case 12:
                        Set setM15683Q = AbstractC7329l.m15683Q(new String[]{EventParameter.FIELD_START_DATE, EventParameter.FIELD_END_DATE});
                        parameterFactory.getClass();
                        objM20541a2 = m8569a(type, m8573a(element, setM15683Q, true));
                        break;
                    case 13:
                        parameterFactory.getClass();
                        objM20541a2 = m8569a(type, m8572a(element));
                        break;
                    case 14:
                        objM20541a2 = new DateTimeParameter(AbstractC9576n.m18720f(element).mo18710e());
                        break;
                    case 15:
                        objM20541a2 = SchemaTimeOfDay.INSTANCE.parse(AbstractC9576n.m18720f(element).mo18710e());
                        break;
                    case 16:
                        C9567e c9567eM18719e = AbstractC9576n.m18719e(element);
                        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c9567eM18719e, 10));
                        for (AbstractC9575m abstractC9575m : c9567eM18719e.f39269a) {
                            parameterFactory.getClass();
                            AbstractC9563b0 abstractC9563b1 = abstractC9575m instanceof AbstractC9563b0 ? (AbstractC9563b0) abstractC9575m : null;
                            if (abstractC9563b1 == null) {
                                throw new IllegalStateException("Number value is not a JSON primitive");
                            }
                            if (abstractC9563b1 instanceof C9583u) {
                                throw new IllegalArgumentException("Number value is JSON null");
                            }
                            arrayList.add(m8568a(new BigDecimal(abstractC9563b1.mo18710e())));
                        }
                        objM20541a2 = new NumberListParameter(arrayList);
                        break;
                    case 17:
                    case 18:
                        C9567e c9567eM18719e2 = AbstractC9576n.m18719e(element);
                        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(c9567eM18719e2, 10));
                        for (AbstractC9575m element2 : c9567eM18719e2.f39269a) {
                            parameterFactory.getClass();
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            AbstractC6405j.m14278f(element2, "element");
                            arrayList2.add(new C9586x(linkedHashMap2));
                        }
                        parameterFactory.getClass();
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        objM20541a2 = m8569a(type, new C9586x(linkedHashMap3));
                        break;
                    case 19:
                        C9567e c9567eM18719e3 = AbstractC9576n.m18719e(element);
                        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(c9567eM18719e3, 10));
                        for (AbstractC9575m abstractC9575m2 : c9567eM18719e3.f39269a) {
                            parameterFactory.getClass();
                            arrayList3.add(new EnumerationParameter(new EnumerationParameter.Enum(AbstractC9576n.m18720f(abstractC9575m2).mo18710e())));
                        }
                        objM20541a2 = new EnumListParameter(arrayList3);
                        break;
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        C9567e c9567eM18719e4 = AbstractC9576n.m18719e(element);
                        parameterFactory.getClass();
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        objM20541a2 = m8569a(type, new C9586x(linkedHashMap4));
                        break;
                    case 24:
                        C9567e c9567eM18719e5 = AbstractC9576n.m18719e(element);
                        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(c9567eM18719e5, 10));
                        for (AbstractC9575m abstractC9575m3 : c9567eM18719e5.f39269a) {
                            Set setM15659g2 = AbstractC7325h0.m15659g("dateTime");
                            parameterFactory.getClass();
                            arrayList4.add(m8573a(abstractC9575m3, setM15659g2, false));
                        }
                        parameterFactory.getClass();
                        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                        objM20541a2 = m8569a(type, new C9586x(linkedHashMap5));
                        break;
                    case 25:
                        C9567e c9567eM18719e6 = AbstractC9576n.m18719e(element);
                        ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(c9567eM18719e6, 10));
                        for (AbstractC9575m abstractC9575m4 : c9567eM18719e6.f39269a) {
                            Set setM15683Q2 = AbstractC7329l.m15683Q(new String[]{EventParameter.FIELD_START_DATE, EventParameter.FIELD_END_DATE});
                            parameterFactory.getClass();
                            arrayList5.add(m8573a(abstractC9575m4, setM15683Q2, true));
                        }
                        parameterFactory.getClass();
                        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                        objM20541a2 = m8569a(type, new C9586x(linkedHashMap6));
                        break;
                    case 26:
                        C9567e c9567eM18719e7 = AbstractC9576n.m18719e(element);
                        ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(c9567eM18719e7, 10));
                        for (AbstractC9575m abstractC9575m5 : c9567eM18719e7.f39269a) {
                            parameterFactory.getClass();
                            arrayList6.add(m8572a(abstractC9575m5));
                        }
                        parameterFactory.getClass();
                        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                        objM20541a2 = m8569a(type, new C9586x(linkedHashMap7));
                        break;
                    case 27:
                        C9567e c9567eM18719e8 = AbstractC9576n.m18719e(element);
                        ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(c9567eM18719e8, 10));
                        Iterator it = c9567eM18719e8.f39269a.iterator();
                        while (it.hasNext()) {
                            ObjectParameter objectParameterFromJson = ObjectParameter.INSTANCE.fromJson(((AbstractC9575m) it.next()).toString());
                            if (objectParameterFromJson == null) {
                                throw new IllegalArgumentException(("SDK failed to decode JSON value as " + type).toString());
                            }
                            arrayList7.add(objectParameterFromJson);
                        }
                        objM20541a2 = new ObjectListParameter(arrayList7);
                        break;
                    case 28:
                        objM20541a2 = null;
                        break;
                    default:
                        throw new C0436e0(7);
                }
            } catch (Throwable th3) {
                th = th3;
                objM20541a2 = AbstractC11267qe.m20541a(th);
            }
        } catch (Throwable th4) {
            th = th4;
            obj = null;
        }
        Throwable thM14262a2 = Result.m14262a(objM20541a2);
        if (thM14262a2 == null) {
            obj2 = objM20541a2;
        } else {
            Log.m8645e("ParameterFactory", "fromSchemaCompatibleJsonString: failed to decode " + type + '.', thM14262a2);
            obj2 = obj;
        }
        return (Parameter) obj2;
    }

    public final Type matchingType(ParameterType type) {
        AbstractC6405j.m14278f(type, "type");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return new C5130a<List<? extends BooleanParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.1
                }.getType();
            case 2:
                return new C5130a<List<? extends StringParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.5
                }.getType();
            case 3:
                return new C5130a<List<? extends NumberParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.3
                }.getType();
            case 4:
                return new C5130a<List<? extends EnumerationParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.7
                }.getType();
            case 5:
                return new C5130a<List<? extends ImageParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.9
                }.getType();
            case 6:
                return new C5130a<List<? extends FileParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.11
                }.getType();
            case 7:
                return new C5130a<List<? extends AudioFileParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.13
                }.getType();
            case 8:
                return new C5130a<List<? extends LocationParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.15
                }.getType();
            case 9:
                return new C5130a<List<? extends NoteParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.18
                }.getType();
            case 10:
                return null;
            case 11:
                return new C5130a<List<? extends TaskParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.20
                }.getType();
            case 12:
                return new C5130a<List<? extends EventParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.22
                }.getType();
            case 13:
                return new C5130a<List<? extends AlarmParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.24
                }.getType();
            case 14:
                return new C5130a<List<? extends DateTimeParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.16
                }.getType();
            case 15:
                return new C5130a<List<? extends TimeOfDayParameter.Impl>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.17
                }.getType();
            case 16:
                return new C5130a<List<? extends NumberListParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.4
                }.getType();
            case 17:
                return new C5130a<List<? extends BooleanListParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.2
                }.getType();
            case 18:
                return new C5130a<List<? extends StringListParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.6
                }.getType();
            case 19:
                return new C5130a<List<? extends EnumListParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.8
                }.getType();
            case 20:
                return new C5130a<List<? extends FileListParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.12
                }.getType();
            case 21:
                return new C5130a<List<? extends AudioFileListParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.14
                }.getType();
            case 22:
                return new C5130a<List<? extends ImageListParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.10
                }.getType();
            case 23:
                return new C5130a<List<? extends NoteListParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.19
                }.getType();
            case 24:
                return new C5130a<List<? extends TaskListParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.21
                }.getType();
            case 25:
                return new C5130a<List<? extends EventListParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.23
                }.getType();
            case 26:
                return new C5130a<List<? extends AlarmListParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.25
                }.getType();
            case 27:
                return new C5130a<List<? extends ObjectListParameter>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.ParameterFactory.matchingType.26
                }.getType();
            case 28:
                Log.m8644e("ParameterFactory", "matchingType: not supported type=" + type);
                return null;
            default:
                throw new C0436e0(7);
        }
    }

    public final String toJsonString(Parameter parameter) {
        AbstractC6405j.m14278f(parameter, "parameter");
        return parameter.toJsonString();
    }

    /* JADX INFO: renamed from: a */
    public static final NumberParameter m8567a(String literal) {
        AbstractC6405j.m14278f(literal, "literal");
        Integer numM21695p = AbstractC12172v.m21695p(literal);
        if (numM21695p != null) {
            return new NumberParameter(Integer.valueOf(numM21695p.intValue()), (String) null, 2, (DefaultConstructorMarker) null);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C9586x m8573a(AbstractC9575m abstractC9575m, Set set, boolean z9) {
        C9586x c9586x = abstractC9575m instanceof C9586x ? (C9586x) abstractC9575m : null;
        if (c9586x != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!c9586x.containsKey("title")) {
                AbstractC9563b0 element = AbstractC9576n.m18716b("");
                AbstractC6405j.m14278f(element, "element");
            }
            if (z9 && !c9586x.containsKey("attendeeIds")) {
            }
            for (Map.Entry entry : c9586x.f39309a.entrySet()) {
                String key = (String) entry.getKey();
                AbstractC9575m element2 = (AbstractC9575m) entry.getValue();
                if (set.contains(key) && (element2 instanceof AbstractC9563b0)) {
                    AbstractC9563b0 abstractC9563b0 = (AbstractC9563b0) element2;
                    if (abstractC9563b0.mo18711f()) {
                        DateTime dateTime = new DateTimeParameter(abstractC9563b0.mo18710e()).getDateTime();
                        C9562b c9562b = AbstractC9564c.f39263d;
                        String json = GsonWrapper.INSTANCE.toJson(dateTime);
                        if (json == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        element2 = c9562b.m18713b(json);
                    } else {
                        continue;
                    }
                }
                AbstractC6405j.m14278f(key, "key");
                AbstractC6405j.m14278f(element2, "element");
            }
            return new C9586x(linkedHashMap);
        }
        throw new IllegalStateException("Dated record must be an object");
    }

    /* JADX INFO: renamed from: a */
    public static Parameter m8569a(ParameterType parameterType, AbstractC9575m abstractC9575m) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AbstractC9563b0 element = AbstractC9576n.m18716b(parameterType.getValue());
        AbstractC6405j.m14278f(element, "element");
        AbstractC9563b0 element2 = AbstractC9576n.m18716b(abstractC9575m.toString());
        AbstractC6405j.m14278f(element2, "element");
        return fromJsonString(new C9586x(linkedHashMap).toString());
    }

    /* JADX INFO: renamed from: a */
    public static C9586x m8572a(AbstractC9575m abstractC9575m) {
        C9586x c9586x;
        C9586x c9586x2 = abstractC9575m instanceof C9586x ? (C9586x) abstractC9575m : null;
        if (c9586x2 != null) {
            AbstractC9575m abstractC9575m2 = (AbstractC9575m) c9586x2.get(DateTimeParameter.FIELD_TIME_OF_DAY);
            if (abstractC9575m2 == null) {
                TimeOfDayParameter.Impl impl = new TimeOfDayParameter.Impl(0, 0, 0, 0, 15, null);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                c9586x = new C9586x(linkedHashMap);
            } else if (abstractC9575m2 instanceof C9586x) {
                c9586x = (C9586x) abstractC9575m2;
            } else if (abstractC9575m2 instanceof AbstractC9563b0) {
                AbstractC9563b0 abstractC9563b0 = (AbstractC9563b0) abstractC9575m2;
                if (abstractC9563b0.mo18711f()) {
                    TimeOfDayParameter.Impl impl2 = SchemaTimeOfDay.INSTANCE.parse(abstractC9563b0.mo18710e());
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    c9586x = new C9586x(linkedHashMap2);
                } else {
                    throw new IllegalArgumentException("ALARM timeOfDay must be a full-time string or a legacy object");
                }
            } else {
                throw new IllegalStateException("ALARM timeOfDay must be a full-time string or a legacy object");
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            if (!c9586x2.containsKey(AlarmParameter.FIELD_LABEL)) {
                AbstractC9563b0 element = AbstractC9576n.m18716b("");
                AbstractC6405j.m14278f(element, "element");
            }
            for (Map.Entry entry : c9586x2.f39309a.entrySet()) {
                String key = (String) entry.getKey();
                AbstractC9575m element2 = (AbstractC9575m) entry.getValue();
                AbstractC6405j.m14278f(key, "key");
                AbstractC6405j.m14278f(element2, "element");
            }
            return new C9586x(linkedHashMap3);
        }
        throw new IllegalStateException("ALARM must be an object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01be  */
    /* JADX WARN: Code duplicated, block: B:103:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [mu.v] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: a */
    public static Parameter m8570a(RawParameter rawParameter) {
        Object objM20541a;
        List listM15779i;
        ?? arrayList;
        if (rawParameter.getType() == null) {
            Log.m8644e("ParameterFactory", "toParameter: type is null. parsing might be failed.");
            return null;
        }
        ParameterType parameterTypeFromValue = ParameterType.INSTANCE.fromValue(rawParameter.getType());
        String jsonContents = rawParameter.getJsonContents();
        switch (WhenMappings.$EnumSwitchMapping$0[parameterTypeFromValue.ordinal()]) {
            case 1:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, BooleanParameter.class);
            case 2:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, StringParameter.class);
            case 3:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, NumberParameter.class);
            case 4:
                if (jsonContents == null) {
                    return null;
                }
                try {
                    objM20541a = AbstractC12634sf.m22163c(jsonContents).m3825q();
                    break;
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                if (objM20541a instanceof C6864m) {
                    objM20541a = null;
                }
                C13113q c13113q = (C13113q) objM20541a;
                if (c13113q == null) {
                    return null;
                }
                JsonElement jsonElementM22587A = c13113q.m22587A("value");
                if (jsonElementM22587A != null && (jsonElementM22587A instanceof C13113q)) {
                    EnumerationParameter enumerationParameter = (EnumerationParameter) GsonWrapper.INSTANCE.fromJson(jsonContents, EnumerationParameter.class);
                    if (enumerationParameter == null || !enumerationParameter.isValid()) {
                        return null;
                    }
                    return enumerationParameter;
                }
                JsonElement jsonElementM22587A2 = c13113q.m22587A(StateHandler.VALUES);
                if (jsonElementM22587A2 != null) {
                    if (!(jsonElementM22587A2 instanceof C13109m)) {
                        jsonElementM22587A2 = null;
                    }
                    if (jsonElementM22587A2 != null) {
                        C13109m c13109mM3824m = jsonElementM22587A2.m3824m();
                        arrayList = new ArrayList();
                        for (JsonElement jsonElement : c13109mM3824m.f48316a) {
                            jsonElement.getClass();
                            if (!(jsonElement instanceof C13113q)) {
                                jsonElement = null;
                            }
                            C13113q c13113qM3825q = jsonElement != null ? jsonElement.m3825q() : null;
                            if (c13113qM3825q != null) {
                                arrayList.add(c13113qM3825q);
                            }
                        }
                    } else {
                        listM15779i = AbstractC7333p.m15779i(c13113q);
                        if (c13113q.f48318a.containsKey("identifier")) {
                            arrayList = listM15779i;
                        } else {
                            arrayList = 0;
                        }
                        if (arrayList == 0) {
                            arrayList = C7339v.f30921a;
                        }
                    }
                } else {
                    listM15779i = AbstractC7333p.m15779i(c13113q);
                    if (c13113q.f48318a.containsKey("identifier")) {
                        arrayList = listM15779i;
                    } else {
                        arrayList = 0;
                    }
                    if (arrayList == 0) {
                        arrayList = C7339v.f30921a;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AbstractC7337t.m15788r(arrayList2, m8571a((C13113q) it.next()));
                }
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList2.get(i11);
                    i11++;
                    arrayList3.add(new EnumerationParameter(new EnumerationParameter.Enum((String) obj)));
                }
                int size2 = arrayList3.size();
                if (size2 == 0) {
                    return null;
                }
                if (size2 != 1) {
                    return new EnumListParameter(arrayList3);
                }
                return (Parameter) AbstractC7332o.m15749k0(arrayList3);
            case 5:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, ImageParameter.class);
            case 6:
                return (FileParameter) GsonWrapper.INSTANCE.fromJson(jsonContents, FileParameter.class);
            case 7:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, AudioFileParameter.class);
            case 8:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, LocationParameter.class);
            case 9:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, NoteParameter.class);
            case 10:
                ObjectParameter.Companion companion = ObjectParameter.INSTANCE;
                if (jsonContents == null) {
                    jsonContents = "";
                }
                return companion.fromJson(jsonContents);
            case 11:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, TaskParameter.class);
            case 12:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, EventParameter.class);
            case 13:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, AlarmParameter.class);
            case 14:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, DateTimeParameter.class);
            case 15:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, TimeOfDayParameter.Impl.class);
            case 16:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, NumberListParameter.class);
            case 17:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, BooleanListParameter.class);
            case 18:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, StringListParameter.class);
            case 19:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, EnumListParameter.class);
            case 20:
                return (FileListParameter) GsonWrapper.INSTANCE.fromJson(jsonContents, FileListParameter.class);
            case 21:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, AudioFileListParameter.class);
            case 22:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, ImageListParameter.class);
            case 23:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, NoteListParameter.class);
            case 24:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, TaskListParameter.class);
            case 25:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, EventListParameter.class);
            case 26:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, AlarmListParameter.class);
            case 27:
                return (Parameter) GsonWrapper.INSTANCE.fromJson(jsonContents, ObjectListParameter.class);
            case 28:
                Log.m8644e("ParameterFactory", "fromJsonString: not supported type=" + parameterTypeFromValue);
                return null;
            default:
                throw new C0436e0(7);
        }
    }

    /* JADX INFO: renamed from: a */
    public static List m8571a(C13113q c13113q) {
        String strMo3828t;
        List listM8571a;
        JsonElement jsonElementM22587A = c13113q.m22587A("identifier");
        List list = C7339v.f30921a;
        if (jsonElementM22587A != null && (strMo3828t = jsonElementM22587A.mo3828t()) != null) {
            JsonElement jsonElementM22587A2 = c13113q.m22587A("child");
            ArrayList arrayList = null;
            if (jsonElementM22587A2 != null) {
                if (!(jsonElementM22587A2 instanceof C13109m)) {
                    jsonElementM22587A2 = null;
                }
                if (jsonElementM22587A2 != null) {
                    C13109m c13109mM3824m = jsonElementM22587A2.m3824m();
                    arrayList = new ArrayList();
                    for (JsonElement jsonElement : c13109mM3824m.f48316a) {
                        jsonElement.getClass();
                        if (jsonElement instanceof C13113q) {
                            ParameterFactory parameterFactory = INSTANCE;
                            C13113q c13113qM3825q = jsonElement.m3825q();
                            parameterFactory.getClass();
                            listM8571a = m8571a(c13113qM3825q);
                        } else {
                            listM8571a = list;
                        }
                        AbstractC7337t.m15788r(arrayList, listM8571a);
                    }
                }
            }
            if (arrayList != null) {
                list = arrayList;
            }
            if (list.isEmpty()) {
                return AbstractC7333p.m15779i(strMo3828t);
            }
            if (MatchType.INSTANCE.from(strMo3828t) != null) {
                return AbstractC7332o.m15744f0(AbstractC7333p.m15779i(strMo3828t), list);
            }
        }
        return list;
    }
}
