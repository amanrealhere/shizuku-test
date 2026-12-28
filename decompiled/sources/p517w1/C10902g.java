package p517w1;

import android.view.MotionEvent;
import java.util.List;
import t00.C9699a;

/* JADX INFO: renamed from: w1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C10902g {

    /* JADX INFO: renamed from: a */
    public final Object f43465a;

    /* JADX INFO: renamed from: b */
    public int f43466b;

    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    public C10902g(List list, C9699a c9699a) {
        this.f43465a = list;
        MotionEvent motionEvent = c9699a != null ? (MotionEvent) ((C9699a) c9699a.f40027c).f40027c : null;
        if (motionEvent != null) {
            motionEvent.getButtonState();
        }
        MotionEvent motionEvent2 = c9699a != null ? (MotionEvent) ((C9699a) c9699a.f40027c).f40027c : null;
        if (motionEvent2 != null) {
            motionEvent2.getMetaState();
        }
        MotionEvent motionEvent3 = c9699a != null ? (MotionEvent) ((C9699a) c9699a.f40027c).f40027c : null;
        int i11 = 0;
        if (motionEvent3 != null) {
            int actionMasked = motionEvent3.getActionMasked();
            if (actionMasked == 0) {
                i11 = 1;
            } else if (actionMasked == 1) {
                i11 = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        i11 = 1;
                        break;
                    case 6:
                        i11 = 2;
                        break;
                    case 7:
                        i11 = 3;
                        break;
                    case 8:
                        i11 = 6;
                        break;
                    case 9:
                        i11 = 4;
                        break;
                    case 10:
                        i11 = 5;
                        break;
                }
            } else {
                i11 = 3;
            }
        } else {
            int size = list.size();
            while (true) {
                if (i11 < size) {
                    C10909n c10909n = (C10909n) list.get(i11);
                    if (AbstractC10914s.m20302b(c10909n)) {
                        i11 = 2;
                    } else if (AbstractC10914s.m20301a(c10909n)) {
                        i11 = 1;
                    } else {
                        i11++;
                    }
                } else {
                    i11 = 3;
                }
            }
        }
        this.f43466b = i11;
    }
}
