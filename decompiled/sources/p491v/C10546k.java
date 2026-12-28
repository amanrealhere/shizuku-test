package p491v;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.SeslRecoilDrawable;
import androidx.appcompat.widget.AppCompatTextView;
import com.samsung.android.app.smartcapture.R;
import p179h.AbstractC5200a;
import p545x9.AbstractC11782k8;
import p573y3.C12263a;

/* JADX INFO: renamed from: v.k */
/* JADX INFO: loaded from: classes.dex */
public final class C10546k extends AppCompatTextView {

    /* JADX INFO: renamed from: a */
    public boolean f42092a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10551l f42093b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10546k(C10551l c10551l, Context context) {
        C10546k c10546k;
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.f42093b = c10551l;
        setClickable(true);
        setFocusable(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, AbstractC5200a.f24266j, 0, 0);
        setTextAppearance(typedArrayObtainStyledAttributes.getResourceId(26, 0));
        typedArrayObtainStyledAttributes.recycle();
        Resources resources = getResources();
        setText(resources.getString(R.string.sesl_more_item_label));
        if (AbstractC11782k8.m21089a(context)) {
            setBackgroundResource(R.drawable.sesl_action_bar_item_text_background_light);
        } else {
            setBackgroundResource(R.drawable.sesl_action_bar_item_text_background_dark);
        }
        Drawable background = getBackground();
        if ((background instanceof InsetDrawable ? ((InsetDrawable) background).getDrawable() : background) instanceof SeslRecoilDrawable) {
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.sesl_action_item_show_button_background_inset_vertical);
            c10546k = this;
            C12263a.m21797c(c10546k, resources.getDimension(R.dimen.sesl_action_menu_item_text_ripple_radius), 0, dimensionPixelSize, 0, dimensionPixelSize);
        } else {
            c10546k = this;
        }
        c10546k.seslSetButtonShapeEnabled(true);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i11) {
        return !this.f42092a ? super.onCreateDrawableState(i11) : View.mergeDrawableStates(super.onCreateDrawableState(i11 + 1), TextView.PRESSED_STATE_SET);
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f42093b.m19830o();
        return true;
    }
}
