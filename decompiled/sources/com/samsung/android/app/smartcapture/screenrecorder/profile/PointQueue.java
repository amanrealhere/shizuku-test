package com.samsung.android.app.smartcapture.screenrecorder.profile;

import android.graphics.PointF;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class PointQueue extends LinkedList<PointF> {

    /* JADX INFO: renamed from: a */
    public int f14098a;

    /* JADX INFO: renamed from: e */
    public final void m7070e(PointF pointF) {
        super.offer(pointF);
        if (size() > this.f14098a) {
            poll();
        }
    }

    @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
    public final /* bridge */ /* synthetic */ boolean offer(Object obj) {
        m7070e((PointF) obj);
        return true;
    }
}
