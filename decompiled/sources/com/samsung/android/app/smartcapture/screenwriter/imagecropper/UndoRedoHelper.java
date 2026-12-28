package com.samsung.android.app.smartcapture.screenwriter.imagecropper;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.ArrayDeque;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class UndoRedoHelper {

    /* JADX INFO: renamed from: a */
    public final ArrayDeque f15566a = new ArrayDeque();

    /* JADX INFO: renamed from: b */
    public final ArrayDeque f15567b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public final UndoRedoListener f15568c;

    public UndoRedoHelper(UndoRedoListener undoRedoListener) {
        this.f15568c = undoRedoListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m7541a(int i11, int i12) {
        ArrayDeque arrayDeque = this.f15566a;
        ArrayDeque arrayDeque2 = this.f15567b;
        if (i11 == 1 || i11 == 3) {
            arrayDeque.push(Integer.valueOf(i11));
        } else {
            arrayDeque2.push(Integer.valueOf(i11));
        }
        UndoRedoListener undoRedoListener = this.f15568c;
        if (i12 == 5) {
            arrayDeque2.clear();
            undoRedoListener.mo7507c();
        }
        undoRedoListener.mo7506b(!arrayDeque.isEmpty());
        undoRedoListener.mo7505a(!arrayDeque2.isEmpty());
    }

    /* JADX INFO: renamed from: b */
    public final void m7542b() {
        StringBuilder sb2 = new StringBuilder("clearCropStateFromUndoRedoStack, before : ");
        ArrayDeque arrayDeque = this.f15566a;
        sb2.append(arrayDeque.size());
        sb2.append(" ");
        ArrayDeque arrayDeque2 = this.f15567b;
        sb2.append(arrayDeque2.size());
        Log.m6501a("UndoRedoHelper", sb2.toString());
        if (!arrayDeque.isEmpty()) {
            arrayDeque.removeAll(Collections.singleton(1));
        }
        if (!arrayDeque2.isEmpty()) {
            arrayDeque2.removeAll(Collections.singleton(2));
        }
        Log.m6501a("UndoRedoHelper", "clearCropStateFromUndoRedoStack, after : " + arrayDeque.size() + " " + arrayDeque2.size());
        boolean zIsEmpty = arrayDeque.isEmpty() ^ true;
        UndoRedoListener undoRedoListener = this.f15568c;
        undoRedoListener.mo7506b(zIsEmpty);
        undoRedoListener.mo7505a(arrayDeque2.isEmpty() ^ true);
    }
}
