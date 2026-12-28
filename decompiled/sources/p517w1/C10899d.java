package p517w1;

import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;
import p081d2.C3790r;
import p274l1.C6518c;
import p522w9.AbstractC11247pd;
import t00.C9699a;

/* JADX INFO: renamed from: w1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C10899d {

    /* JADX INFO: renamed from: a */
    public long f43450a;

    /* JADX INFO: renamed from: b */
    public final SparseLongArray f43451b = new SparseLongArray();

    /* JADX INFO: renamed from: c */
    public final SparseBooleanArray f43452c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d */
    public final ArrayList f43453d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public int f43454e = -1;

    /* JADX INFO: renamed from: f */
    public int f43455f = -1;

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:75:0x0138  */
    /* JADX INFO: renamed from: a */
    public final C9699a m20291a(MotionEvent motionEvent, C3790r c3790r) {
        long j11;
        int i11;
        int i12;
        long jValueAt;
        long jM20292a;
        long jM11148z;
        int i13;
        char c11;
        long jM20526a;
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.f43451b;
        SparseBooleanArray sparseBooleanArray = this.f43452c;
        int i14 = 3;
        if (actionMasked == 3 || actionMasked == 4) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType != this.f43454e || source != this.f43455f) {
                this.f43454e = toolType;
                this.f43455f = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            j11 = 1;
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j12 = this.f43450a;
                this.f43450a = j12 + 1;
                sparseLongArray.put(pointerId, j12);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else if (actionMasked2 != 9) {
            j11 = 1;
        } else {
            int pointerId2 = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                long j13 = this.f43450a;
                j11 = 1;
                this.f43450a = j13 + 1;
                sparseLongArray.put(pointerId2, j13);
            } else {
                j11 = 1;
            }
        }
        boolean z9 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z11 = actionMasked == 8;
        if (z9) {
            i11 = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i11 = 1;
        }
        int actionIndex2 = actionMasked != i11 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.f43453d;
        arrayList.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i15 = 0;
        while (i15 < pointerCount) {
            boolean z12 = (z9 || i15 == actionIndex2 || (z11 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i15);
            int iIndexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (iIndexOfKey >= 0) {
                jValueAt = sparseLongArray.valueAt(iIndexOfKey);
            } else {
                long j14 = this.f43450a;
                this.f43450a = j14 + j11;
                sparseLongArray.put(pointerId3, j14);
                jValueAt = j14;
            }
            float pressure = motionEvent.getPressure(i15);
            long jM14519a = C6518c.m14519a(i14, AbstractC11247pd.m20526a(motionEvent.getX(i15), motionEvent.getY(i15)));
            if (i15 == 0) {
                jM20292a = AbstractC11247pd.m20526a(motionEvent.getRawX(), motionEvent.getRawY());
                jM11148z = c3790r.m11148z(jM20292a);
            } else {
                jM20292a = C10900e.f43456a.m20292a(motionEvent, i15);
                jM11148z = c3790r.m11148z(jM20292a);
            }
            long j15 = jM20292a;
            long j16 = jM11148z;
            int toolType2 = motionEvent.getToolType(i15);
            if (toolType2 == 0) {
                i13 = 0;
            } else if (toolType2 == 1) {
                i13 = 1;
            } else if (toolType2 == 2) {
                i13 = i14;
            } else if (toolType2 == i14) {
                i13 = 2;
            } else if (toolType2 != 4) {
                i13 = 0;
            } else {
                i13 = 4;
            }
            ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
            int historySize = motionEvent.getHistorySize();
            for (int i16 = 0; i16 < historySize; i16++) {
                float historicalX = motionEvent.getHistoricalX(i15, i16);
                float historicalY = motionEvent.getHistoricalY(i15, i16);
                if (!Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                    long jM20526a2 = AbstractC11247pd.m20526a(historicalX, historicalY);
                    arrayList2.add(new C10898c(motionEvent.getHistoricalEventTime(i16), jM20526a2, jM20526a2));
                }
            }
            if (motionEvent.getActionMasked() == 8) {
                c11 = '\n';
                jM20526a = AbstractC11247pd.m20526a(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
            } else {
                c11 = '\n';
                jM20526a = 0;
            }
            arrayList.add(new C10911p(jValueAt, motionEvent.getEventTime(), j15, j16, z12, pressure, i13, sparseBooleanArray.get(motionEvent.getPointerId(i15), false), arrayList2, jM20526a, jM14519a));
            i15++;
            z11 = z11;
            z9 = z9;
            i14 = 3;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            i12 = 0;
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        } else {
            i12 = 0;
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i17 = i12;
                while (true) {
                    if (i17 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i17) == iKeyAt) {
                        break;
                    }
                    i17++;
                }
            }
        }
        motionEvent.getEventTime();
        return new C9699a(13, arrayList, motionEvent, false);
    }
}
