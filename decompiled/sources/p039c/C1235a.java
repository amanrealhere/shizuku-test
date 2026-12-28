package p039c;

import android.window.BackEvent;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: c.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1235a {

    /* JADX INFO: renamed from: a */
    public final float f5169a;

    /* JADX INFO: renamed from: b */
    public final float f5170b;

    /* JADX INFO: renamed from: c */
    public final float f5171c;

    /* JADX INFO: renamed from: d */
    public final int f5172d;

    public C1235a(BackEvent backEvent) {
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        float progress = backEvent.getProgress();
        int swipeEdge = backEvent.getSwipeEdge();
        this.f5169a = touchX;
        this.f5170b = touchY;
        this.f5171c = progress;
        this.f5172d = swipeEdge;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackEventCompat{touchX=");
        sb2.append(this.f5169a);
        sb2.append(", touchY=");
        sb2.append(this.f5170b);
        sb2.append(", progress=");
        sb2.append(this.f5171c);
        sb2.append(", swipeEdge=");
        return AbstractC0073a.m166r(sb2, this.f5172d, '}');
    }
}
