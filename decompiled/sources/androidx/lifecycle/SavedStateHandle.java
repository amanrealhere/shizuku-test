package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import p085d6.InterfaceC3938d;
import p131ey.InterfaceC4424w0;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandle {

    /* JADX INFO: renamed from: f */
    public static final Class[] f2107f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f2108a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f2109b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f2110c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f2111d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC3938d f2112e;

    public SavedStateHandle(HashMap map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f2108a = linkedHashMap;
        this.f2109b = new LinkedHashMap();
        this.f2110c = new LinkedHashMap();
        this.f2111d = new LinkedHashMap();
        this.f2112e = new C0562s0(0, this);
        linkedHashMap.putAll(map);
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m1483a(SavedStateHandle savedStateHandle) {
        LinkedHashMap linkedHashMap = savedStateHandle.f2108a;
        Iterator it = AbstractC7313b0.m15644k(savedStateHandle.f2109b).entrySet().iterator();
        while (true) {
            int i11 = 0;
            if (!it.hasNext()) {
                Set<String> setKeySet = linkedHashMap.keySet();
                ArrayList arrayList = new ArrayList(setKeySet.size());
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (String str : setKeySet) {
                    arrayList.add(str);
                    arrayList2.add(linkedHashMap.get(str));
                }
                Pair[] pairArr = {new Pair("keys", arrayList), new Pair(StateHandler.VALUES, arrayList2)};
                Bundle bundle = new Bundle(2);
                while (i11 < 2) {
                    Pair pair = pairArr[i11];
                    String str2 = (String) pair.f28131a;
                    Object obj = pair.f28132b;
                    if (obj == null) {
                        bundle.putString(str2, null);
                    } else if (obj instanceof Boolean) {
                        bundle.putBoolean(str2, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Byte) {
                        bundle.putByte(str2, ((Number) obj).byteValue());
                    } else if (obj instanceof Character) {
                        bundle.putChar(str2, ((Character) obj).charValue());
                    } else if (obj instanceof Double) {
                        bundle.putDouble(str2, ((Number) obj).doubleValue());
                    } else if (obj instanceof Float) {
                        bundle.putFloat(str2, ((Number) obj).floatValue());
                    } else if (obj instanceof Integer) {
                        bundle.putInt(str2, ((Number) obj).intValue());
                    } else if (obj instanceof Long) {
                        bundle.putLong(str2, ((Number) obj).longValue());
                    } else if (obj instanceof Short) {
                        bundle.putShort(str2, ((Number) obj).shortValue());
                    } else if (obj instanceof Bundle) {
                        bundle.putBundle(str2, (Bundle) obj);
                    } else if (obj instanceof CharSequence) {
                        bundle.putCharSequence(str2, (CharSequence) obj);
                    } else if (obj instanceof Parcelable) {
                        bundle.putParcelable(str2, (Parcelable) obj);
                    } else if (obj instanceof boolean[]) {
                        bundle.putBooleanArray(str2, (boolean[]) obj);
                    } else if (obj instanceof byte[]) {
                        bundle.putByteArray(str2, (byte[]) obj);
                    } else if (obj instanceof char[]) {
                        bundle.putCharArray(str2, (char[]) obj);
                    } else if (obj instanceof double[]) {
                        bundle.putDoubleArray(str2, (double[]) obj);
                    } else if (obj instanceof float[]) {
                        bundle.putFloatArray(str2, (float[]) obj);
                    } else if (obj instanceof int[]) {
                        bundle.putIntArray(str2, (int[]) obj);
                    } else if (obj instanceof long[]) {
                        bundle.putLongArray(str2, (long[]) obj);
                    } else if (obj instanceof short[]) {
                        bundle.putShortArray(str2, (short[]) obj);
                    } else if (obj instanceof Object[]) {
                        Class<?> componentType = obj.getClass().getComponentType();
                        AbstractC6405j.m14275c(componentType);
                        if (Parcelable.class.isAssignableFrom(componentType)) {
                            bundle.putParcelableArray(str2, (Parcelable[]) obj);
                        } else if (String.class.isAssignableFrom(componentType)) {
                            bundle.putStringArray(str2, (String[]) obj);
                        } else if (CharSequence.class.isAssignableFrom(componentType)) {
                            bundle.putCharSequenceArray(str2, (CharSequence[]) obj);
                        } else {
                            if (!Serializable.class.isAssignableFrom(componentType)) {
                                throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str2 + '\"');
                            }
                            bundle.putSerializable(str2, (Serializable) obj);
                        }
                    } else if (obj instanceof Serializable) {
                        bundle.putSerializable(str2, (Serializable) obj);
                    } else if (obj instanceof IBinder) {
                        bundle.putBinder(str2, (IBinder) obj);
                    } else if (obj instanceof Size) {
                        bundle.putSize(str2, (Size) obj);
                    } else {
                        if (!(obj instanceof SizeF)) {
                            throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str2 + '\"');
                        }
                        bundle.putSizeF(str2, (SizeF) obj);
                    }
                    i11++;
                }
                return bundle;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String key = (String) entry.getKey();
            Bundle bundleMo1335a = ((InterfaceC3938d) entry.getValue()).mo1335a();
            AbstractC6405j.m14278f(key, "key");
            if (bundleMo1335a != null) {
                while (true) {
                    if (i11 >= 29) {
                        throw new IllegalArgumentException("Can't put value with type " + bundleMo1335a.getClass() + " into saved state");
                    }
                    Class cls = f2107f[i11];
                    AbstractC6405j.m14275c(cls);
                    if (cls.isInstance(bundleMo1335a)) {
                        break;
                    }
                    i11++;
                }
            }
            Object obj2 = savedStateHandle.f2110c.get(key);
            C0533f0 c0533f0 = obj2 instanceof C0533f0 ? (C0533f0) obj2 : null;
            if (c0533f0 != null) {
                c0533f0.mo1501d(bundleMo1335a);
            } else {
                linkedHashMap.put(key, bundleMo1335a);
            }
            InterfaceC4424w0 interfaceC4424w0 = (InterfaceC4424w0) savedStateHandle.f2111d.get(key);
            if (interfaceC4424w0 != null) {
                interfaceC4424w0.setValue(bundleMo1335a);
            }
        }
    }

    public SavedStateHandle() {
        this.f2108a = new LinkedHashMap();
        this.f2109b = new LinkedHashMap();
        this.f2110c = new LinkedHashMap();
        this.f2111d = new LinkedHashMap();
        this.f2112e = new C0562s0(0, this);
    }
}
