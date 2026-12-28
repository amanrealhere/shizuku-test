package com.samsung.android.app.smartcapture.screenshot;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/ThumbnailBorder;", "Landroid/view/View;", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ThumbnailBorder extends View {

    /* JADX INFO: renamed from: a */
    public float f14841a;

    /* JADX INFO: renamed from: b */
    public Path f14842b;

    /* JADX INFO: renamed from: c */
    public int[] f14843c;

    /* JADX INFO: renamed from: d */
    public Paint f14844d;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawPath(this.f14842b, this.f14844d);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        Path path = new Path();
        float f11 = this.f14841a;
        path.moveTo(f11, f11);
        float f12 = i11;
        path.lineTo(f12 - f11, f11);
        float f13 = i12;
        path.lineTo(f12 - f11, f13 - f11);
        path.lineTo(f11, f13 - f11);
        this.f14842b = path;
        path.close();
        this.f14844d.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f13, this.f14843c, (float[]) null, Shader.TileMode.CLAMP));
    }
}
