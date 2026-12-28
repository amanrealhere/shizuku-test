package androidx.collection;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;
import mu.AbstractC7329l;
import p001a0.AbstractC0001a;
import p600z.AbstractC12946m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001d\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0015\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0017J\u0018\u0010\u001b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0096\u0002¢\u0006\u0002\u0010\u001cJ\u001d\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\u0007H\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u0004H\u0016J\u001d\u0010%\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0014J\u0018\u0010&\u001a\u00020\u00102\u000e\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0000H\u0016J\u001f\u0010(\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001eJ\u0010\u0010)\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001d\u0010)\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010*J\u0010\u0010+\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0004H\u0016J\u001f\u0010,\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001eJ%\u0010,\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010-\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010/J\u001d\u00100\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00101J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u00102\u001a\u000203H\u0016J\u0015\u00104\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0002\u00105R\u0012\u0010\u0006\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0004\n\u0002\u0010\u000e¨\u00066"}, m14256d2 = {"Landroidx/collection/LongSparseArray;", "E", "", "initialCapacity", "", "(I)V", "garbage", "", "keys", "", CaptureRoutineContract.Tool.PARAM_SIZE, StateHandler.VALUES, "", "", "[Ljava/lang/Object;", "append", "", "key", "", "value", "(JLjava/lang/Object;)V", ExtensionConst.VALUE_SCS_OP_CLEAR, "clone", "containsKey", "containsValue", "(Ljava/lang/Object;)Z", "delete", "get", "(J)Ljava/lang/Object;", EternalContract.ATTRIBUTE_DEFAULT_VALUE, "(JLjava/lang/Object;)Ljava/lang/Object;", "indexOfKey", "indexOfValue", "(Ljava/lang/Object;)I", "isEmpty", "keyAt", "index", "put", "putAll", "other", "putIfAbsent", "remove", "(JLjava/lang/Object;)Z", "removeAt", "replace", "oldValue", "newValue", "(JLjava/lang/Object;Ljava/lang/Object;)Z", "setValueAt", "(ILjava/lang/Object;)V", "toString", "", "valueAt", "(I)Ljava/lang/Object;", "collection"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public class LongSparseArray<E> implements Cloneable {
    public /* synthetic */ boolean garbage;
    public /* synthetic */ long[] keys;
    public /* synthetic */ int size;
    public /* synthetic */ Object[] values;

    public LongSparseArray() {
        this(0, 1, null);
    }

    public void append(long key, E value) {
        int i11 = this.size;
        if (i11 != 0 && key <= this.keys[i11 - 1]) {
            put(key, value);
            return;
        }
        if (this.garbage) {
            long[] jArr = this.keys;
            if (i11 >= jArr.length) {
                Object[] objArr = this.values;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj = objArr[i13];
                    if (obj != AbstractC12946m.f47868a) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                this.garbage = false;
                this.size = i12;
            }
        }
        int i14 = this.size;
        if (i14 >= this.keys.length) {
            int i15 = (i14 + 1) * 8;
            for (int i16 = 4; i16 < 32; i16++) {
                int i17 = (1 << i16) - 12;
                if (i15 <= i17) {
                    i15 = i17;
                    break;
                }
            }
            int i18 = i15 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.keys, i18);
            AbstractC6405j.m14277e(jArrCopyOf, "copyOf(...)");
            this.keys = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, i18);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
            this.values = objArrCopyOf;
        }
        this.keys[i14] = key;
        this.values[i14] = value;
        this.size = i14 + 1;
    }

    public void clear() {
        int i11 = this.size;
        Object[] objArr = this.values;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = null;
        }
        this.size = 0;
        this.garbage = false;
    }

    public boolean containsKey(long key) {
        return indexOfKey(key) >= 0;
    }

    public boolean containsValue(E value) {
        return indexOfValue(value) >= 0;
    }

    @InterfaceC6854c
    public void delete(long key) {
        int iM4b = AbstractC0001a.m4b(this.size, key, this.keys);
        if (iM4b >= 0) {
            Object[] objArr = this.values;
            Object obj = objArr[iM4b];
            Object obj2 = AbstractC12946m.f47868a;
            if (obj != obj2) {
                objArr[iM4b] = obj2;
                this.garbage = true;
            }
        }
    }

    public E get(long key) {
        E e2;
        int iM4b = AbstractC0001a.m4b(this.size, key, this.keys);
        if (iM4b < 0 || (e2 = (E) this.values[iM4b]) == AbstractC12946m.f47868a) {
            return null;
        }
        return e2;
    }

    public int indexOfKey(long key) {
        if (this.garbage) {
            int i11 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != AbstractC12946m.f47868a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.garbage = false;
            this.size = i12;
        }
        return AbstractC0001a.m4b(this.size, key, this.keys);
    }

    public int indexOfValue(E value) {
        if (this.garbage) {
            int i11 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != AbstractC12946m.f47868a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.garbage = false;
            this.size = i12;
        }
        int i14 = this.size;
        for (int i15 = 0; i15 < i14; i15++) {
            if (this.values[i15] == value) {
                return i15;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public long keyAt(int index) {
        if (!(index >= 0 && index < this.size)) {
            AbstractC0001a.m5c("Expected index to be within 0..size()-1, but was " + index);
            throw null;
        }
        if (this.garbage) {
            int i11 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != AbstractC12946m.f47868a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.garbage = false;
            this.size = i12;
        }
        return this.keys[index];
    }

    public void put(long key, E value) {
        Object obj = AbstractC12946m.f47868a;
        int iM4b = AbstractC0001a.m4b(this.size, key, this.keys);
        if (iM4b >= 0) {
            this.values[iM4b] = value;
            return;
        }
        int i11 = ~iM4b;
        int i12 = this.size;
        if (i11 < i12) {
            Object[] objArr = this.values;
            if (objArr[i11] == obj) {
                this.keys[i11] = key;
                objArr[i11] = value;
                return;
            }
        }
        if (this.garbage) {
            long[] jArr = this.keys;
            if (i12 >= jArr.length) {
                Object[] objArr2 = this.values;
                int i13 = 0;
                for (int i14 = 0; i14 < i12; i14++) {
                    Object obj2 = objArr2[i14];
                    if (obj2 != obj) {
                        if (i14 != i13) {
                            jArr[i13] = jArr[i14];
                            objArr2[i13] = obj2;
                            objArr2[i14] = null;
                        }
                        i13++;
                    }
                }
                this.garbage = false;
                this.size = i13;
                i11 = ~AbstractC0001a.m4b(i13, key, this.keys);
            }
        }
        int i15 = this.size;
        if (i15 >= this.keys.length) {
            int i16 = (i15 + 1) * 8;
            for (int i17 = 4; i17 < 32; i17++) {
                int i18 = (1 << i17) - 12;
                if (i16 <= i18) {
                    i16 = i18;
                    break;
                }
            }
            int i19 = i16 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.keys, i19);
            AbstractC6405j.m14277e(jArrCopyOf, "copyOf(...)");
            this.keys = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, i19);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
            this.values = objArrCopyOf;
        }
        int i21 = this.size - i11;
        if (i21 != 0) {
            long[] jArr2 = this.keys;
            int i22 = i11 + 1;
            AbstractC6405j.m14278f(jArr2, "<this>");
            System.arraycopy(jArr2, i11, jArr2, i22, i21);
            Object[] objArr3 = this.values;
            AbstractC7329l.m15691h(i22, i11, this.size, objArr3, objArr3);
        }
        this.keys[i11] = key;
        this.values[i11] = value;
        this.size++;
    }

    public void putAll(LongSparseArray<? extends E> other) {
        AbstractC6405j.m14278f(other, "other");
        int size = other.size();
        for (int i11 = 0; i11 < size; i11++) {
            put(other.keyAt(i11), other.valueAt(i11));
        }
    }

    public E putIfAbsent(long key, E value) {
        E e2 = get(key);
        if (e2 == null) {
            put(key, value);
        }
        return e2;
    }

    public void remove(long key) {
        int iM4b = AbstractC0001a.m4b(this.size, key, this.keys);
        if (iM4b >= 0) {
            Object[] objArr = this.values;
            Object obj = objArr[iM4b];
            Object obj2 = AbstractC12946m.f47868a;
            if (obj != obj2) {
                objArr[iM4b] = obj2;
                this.garbage = true;
            }
        }
    }

    public void removeAt(int index) {
        Object[] objArr = this.values;
        Object obj = objArr[index];
        Object obj2 = AbstractC12946m.f47868a;
        if (obj != obj2) {
            objArr[index] = obj2;
            this.garbage = true;
        }
    }

    public E replace(long key, E value) {
        int iIndexOfKey = indexOfKey(key);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = this.values;
        E e2 = (E) objArr[iIndexOfKey];
        objArr[iIndexOfKey] = value;
        return e2;
    }

    public void setValueAt(int index, E value) {
        if (!(index >= 0 && index < this.size)) {
            AbstractC0001a.m5c("Expected index to be within 0..size()-1, but was " + index);
            throw null;
        }
        if (this.garbage) {
            int i11 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != AbstractC12946m.f47868a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.garbage = false;
            this.size = i12;
        }
        this.values[index] = value;
    }

    public int size() {
        if (this.garbage) {
            int i11 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != AbstractC12946m.f47868a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.garbage = false;
            this.size = i12;
        }
        return this.size;
    }

    public String toString() {
        if (size() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.size * 28);
        sb2.append('{');
        int i11 = this.size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            sb2.append(keyAt(i12));
            sb2.append('=');
            E eValueAt = valueAt(i12);
            if (eValueAt != sb2) {
                sb2.append(eValueAt);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    public E valueAt(int index) {
        if (!(index >= 0 && index < this.size)) {
            AbstractC0001a.m5c("Expected index to be within 0..size()-1, but was " + index);
            throw null;
        }
        if (this.garbage) {
            int i11 = this.size;
            long[] jArr = this.keys;
            Object[] objArr = this.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != AbstractC12946m.f47868a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.garbage = false;
            this.size = i12;
        }
        return (E) this.values[index];
    }

    public LongSparseArray(int i11) {
        if (i11 == 0) {
            this.keys = AbstractC0001a.f1b;
            this.values = AbstractC0001a.f2c;
            return;
        }
        int i12 = i11 * 8;
        for (int i13 = 4; i13 < 32; i13++) {
            int i14 = (1 << i13) - 12;
            if (i12 <= i14) {
                i12 = i14;
                break;
            }
        }
        int i15 = i12 / 8;
        this.keys = new long[i15];
        this.values = new Object[i15];
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public LongSparseArray<E> m22713clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        AbstractC6405j.m14276d(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        LongSparseArray<E> longSparseArray = (LongSparseArray) objClone;
        longSparseArray.keys = (long[]) this.keys.clone();
        longSparseArray.values = (Object[]) this.values.clone();
        return longSparseArray;
    }

    public E get(long key, E defaultValue) {
        E e2;
        int iM4b = AbstractC0001a.m4b(this.size, key, this.keys);
        return (iM4b < 0 || (e2 = (E) this.values[iM4b]) == AbstractC12946m.f47868a) ? defaultValue : e2;
    }

    public boolean replace(long key, E oldValue, E newValue) {
        int iIndexOfKey = indexOfKey(key);
        if (iIndexOfKey < 0 || !AbstractC6405j.m14274b(this.values[iIndexOfKey], oldValue)) {
            return false;
        }
        this.values[iIndexOfKey] = newValue;
        return true;
    }

    public boolean remove(long key, E value) {
        int iIndexOfKey = indexOfKey(key);
        if (iIndexOfKey < 0 || !AbstractC6405j.m14274b(value, valueAt(iIndexOfKey))) {
            return false;
        }
        removeAt(iIndexOfKey);
        return true;
    }

    public /* synthetic */ LongSparseArray(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 10 : i11);
    }
}
