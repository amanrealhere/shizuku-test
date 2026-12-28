package p491v;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.graphics.drawable.SeslRecoilDrawable;
import androidx.appcompat.widget.AppCompatImageView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p179h.AbstractC5200a;
import p573y3.C12263a;

/* JADX INFO: renamed from: v.i */
/* JADX INFO: loaded from: classes.dex */
public final class C10536i extends AppCompatImageView {

    /* JADX INFO: renamed from: a */
    public Configuration f42072a;

    /* JADX INFO: renamed from: b */
    public boolean f42073b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10551l f42074c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10536i(C10551l c10551l, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.f42074c = c10551l;
        setClickable(true);
        setFocusable(true);
        setLongClickable(true);
        String string = getResources().getString(R.string.sesl_action_menu_overflow_description);
        c10551l.getClass();
        AbstractC10497a4.m19792a(this, string);
        this.f42072a = c10551l.f42125b.getResources().getConfiguration();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Configuration configuration2 = this.f42072a;
        int iDiff = configuration2 != null ? configuration2.diff(configuration) : 4096;
        this.f42072a = configuration;
        Context context = getContext();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC5200a.f24254C, R.attr.actionOverflowButtonStyle, 0);
        setMinimumHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0));
        typedArrayObtainStyledAttributes.recycle();
        context.getResources().getString(R.string.sesl_action_menu_overflow_description);
        if ((iDiff & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(null, AbstractC5200a.f24262f, R.attr.actionOverflowButtonStyle, 0);
            Drawable drawable = context.getDrawable(typedArrayObtainStyledAttributes2.getResourceId(0, -1));
            if (drawable != null) {
                setImageDrawable(drawable);
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i11) {
        return !this.f42073b ? super.onCreateDrawableState(i11) : View.mergeDrawableStates(super.onCreateDrawableState(i11 + 1), ImageView.PRESSED_STATE_SET);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (!super.performClick()) {
            playSoundEffect(0);
            if (this.f42074c.m19830o()) {
                isHovered();
            }
        }
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i11, int i12, int i13, int i14) {
        boolean frame = super.setFrame(i11, i12, i13, i14);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int paddingLeft = (getPaddingLeft() - getPaddingRight()) / 2;
            background.setHotspotBounds(paddingLeft, 0, paddingLeft + width, height);
            C12263a.m21801g(this);
            if (background instanceof SeslRecoilDrawable) {
                C12263a.m21796b(this, getResources().getDimension(R.dimen.sesl_action_menu_item_text_ripple_radius), width, height, paddingLeft);
            }
        }
        return frame;
    }
}
