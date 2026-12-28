package p491v;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: renamed from: v.s2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10589s2 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public Drawable f42325a;

    /* JADX INFO: renamed from: b */
    public Drawable f42326b;

    /* JADX INFO: renamed from: c */
    public boolean f42327c;

    /* JADX INFO: renamed from: d */
    public final ImageView f42328d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10589s2(Context context) {
        super(context, null);
        Integer num = 0;
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(this.f42326b);
        addView(imageView);
        if (num.intValue() == 1) {
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.sesl_viewpager_indicator_size_lg);
            imageView.getLayoutParams().width = dimensionPixelSize;
            imageView.getLayoutParams().height = dimensionPixelSize;
        }
        this.f42328d = imageView;
    }

    /* JADX INFO: renamed from: a */
    public final void m19892a(boolean z9) {
        this.f42328d.setImageDrawable(z9 ? this.f42326b : this.f42325a);
        setSelected(z9);
        this.f42327c = z9;
    }
}
