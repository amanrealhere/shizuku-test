package com.samsung.android.app.smartcapture.screenshot.debug;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: loaded from: classes.dex */
public class ScrollInfoView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public Rect f14884a;

    /* JADX INFO: renamed from: b */
    public Rect f14885b;

    /* JADX INFO: renamed from: c */
    public int f14886c;

    /* JADX INFO: renamed from: d */
    public final Paint f14887d;

    /* JADX INFO: renamed from: e */
    public final Paint f14888e;

    public ScrollInfoView(Context context) {
        super(context);
        this.f14887d = new Paint();
        this.f14888e = new Paint();
        addView(LayoutInflater.from(context).inflate(R.layout.scroll_capture_info, (ViewGroup) null), new FrameLayout.LayoutParams(-1, -1));
        setWillNotDraw(false);
    }

    /* JADX INFO: renamed from: a */
    public final void m7363a(String str) {
        TextView textView = (TextView) findViewById(R.id.log_text);
        if (textView != null) {
            textView.append(str + "\n");
            ((ScrollView) findViewById(R.id.log_scroller)).scrollTo(0, textView.getHeight());
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.f14887d;
        paint.setStyle(style);
        paint.setStrokeWidth(5.0f);
        Paint.Style style2 = Paint.Style.FILL;
        Paint paint2 = this.f14888e;
        paint2.setStyle(style2);
        if (this.f14884a != null) {
            paint.setColor(-16711936);
            canvas.drawRect(this.f14884a, paint);
        }
        if (this.f14885b != null) {
            paint.setColor(-16776961);
            paint2.setColor(-16776961);
            paint2.setAlpha(16);
            Rect rect = new Rect(this.f14885b);
            rect.right = this.f14886c;
            canvas.drawRect(rect, paint2);
            Rect rect2 = new Rect(this.f14885b);
            rect2.left = rect2.right - this.f14886c;
            canvas.drawRect(rect2, paint2);
            paint.setColor(-65536);
            paint2.setColor(-65536);
            paint2.setAlpha(16);
            canvas.drawRect(this.f14885b, paint);
        }
    }

    public void setScrollTargetViewRect(Rect rect) {
        this.f14884a = rect;
        invalidate();
    }
}
