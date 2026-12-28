package ma;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p301m3.AbstractC7140c;
import p367p5.AbstractC8126b0;

/* JADX INFO: renamed from: ma.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7240b extends AbstractC8126b0 {

    /* JADX INFO: renamed from: a */
    public final Paint f30700a;

    /* JADX INFO: renamed from: b */
    public final List f30701b;

    public C7240b() {
        Paint paint = new Paint();
        this.f30700a = paint;
        this.f30701b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // p367p5.AbstractC8126b0
    /* JADX INFO: renamed from: b */
    public final void mo15577b(Canvas canvas, RecyclerView recyclerView) {
        Canvas canvas2;
        float dimension = recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width);
        Paint paint = this.f30700a;
        paint.setStrokeWidth(dimension);
        Iterator it = this.f30701b.iterator();
        while (it.hasNext()) {
            ((AbstractC7242d) it.next()).getClass();
            paint.setColor(AbstractC7140c.m15469c(0.0f, -65281, -16776961));
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).m3701N0()) {
                canvas2 = canvas;
                canvas2.drawLine(0.0f, ((CarouselLayoutManager) recyclerView.getLayoutManager()).f7087q.mo11341f(), 0.0f, ((CarouselLayoutManager) recyclerView.getLayoutManager()).f7087q.mo11337b(), paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).f7087q.mo11338c(), 0.0f, ((CarouselLayoutManager) recyclerView.getLayoutManager()).f7087q.mo11339d(), 0.0f, paint);
            }
            canvas = canvas2;
        }
    }
}
