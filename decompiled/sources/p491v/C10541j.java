package p491v;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: renamed from: v.j */
/* JADX INFO: loaded from: classes.dex */
public final class C10541j extends FrameLayout implements InterfaceC10556m {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f42079a;

    /* JADX INFO: renamed from: b */
    public final TextView f42080b;

    /* JADX INFO: renamed from: c */
    public final View f42081c;

    /* JADX INFO: renamed from: d */
    public CharSequence f42082d;

    /* JADX INFO: renamed from: e */
    public String f42083e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C10551l f42084f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10541j(C10551l c10551l, Context context) {
        super(context);
        this.f42084f = c10551l;
        setClipChildren(false);
        setClipToPadding(false);
        View c10546k = c10551l.f42138p2 ? new C10546k(c10551l, context) : new C10536i(c10551l, context);
        this.f42081c = c10546k;
        addView(c10546k, new FrameLayout.LayoutParams(-2, -2));
        Resources resources = getResources();
        if (c10546k instanceof C10536i) {
            this.f42082d = c10546k.getContentDescription();
            this.f42083e = ((Object) this.f42082d) + resources.getString(R.string.sesl_action_menu_overflow_comma) + " " + resources.getString(R.string.sesl_preferecne_badge_description);
        }
        if (TextUtils.isEmpty(this.f42082d)) {
            CharSequence string = resources.getString(R.string.sesl_action_menu_overflow_description);
            this.f42082d = string;
            c10546k.setContentDescription(string);
        }
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.sesl_action_menu_item_badge, (ViewGroup) this, false);
        this.f42079a = viewGroup;
        this.f42080b = (TextView) viewGroup.getChildAt(0);
        addView(viewGroup);
    }

    @Override // p491v.InterfaceC10556m
    /* JADX INFO: renamed from: a */
    public final boolean mo621a() {
        return false;
    }

    @Override // p491v.InterfaceC10556m
    /* JADX INFO: renamed from: b */
    public final boolean mo622b() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j11) {
        if (view.getWidth() == view.getMeasuredWidth() && view.getHeight() == view.getMeasuredHeight()) {
            return super.drawChild(canvas, view, j11);
        }
        int iSave = canvas.save();
        canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        try {
            return super.drawChild(canvas, view, j11);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        float dimension;
        super.onConfigurationChanged(configuration);
        Resources resources = getResources();
        float dimension2 = (int) resources.getDimension(R.dimen.sesl_menu_item_badge_text_size);
        TextView textView = this.f42080b;
        textView.setTextSize(0, dimension2);
        ViewGroup viewGroup = this.f42079a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
        CharSequence text = textView.getText();
        if (text == null || text.toString() == null) {
            float dimension3 = resources.getDimension(R.dimen.sesl_badge_default_width);
            if (text != null) {
                dimension = resources.getDimension(R.dimen.sesl_badge_additional_width) * text.length();
            } else {
                dimension = 0.0f;
            }
            marginLayoutParams.width = (int) (dimension3 + dimension);
            marginLayoutParams.height = (int) (resources.getDimension(R.dimen.sesl_badge_additional_width) + resources.getDimension(R.dimen.sesl_badge_default_width));
            marginLayoutParams.topMargin = (int) getResources().getDimension(R.dimen.sesl_menu_item_number_badge_top_margin);
            marginLayoutParams.setMarginEnd((int) resources.getDimension(R.dimen.sesl_menu_item_number_badge_end_margin));
        } else {
            marginLayoutParams.width = (int) resources.getDimension(R.dimen.sesl_menu_item_badge_size);
            marginLayoutParams.height = (int) resources.getDimension(R.dimen.sesl_menu_item_badge_size);
        }
        viewGroup.setLayoutParams(marginLayoutParams);
        View view = this.f42081c;
        boolean z9 = view instanceof C10536i;
        if (z9) {
            this.f42082d = getContentDescription();
            this.f42083e = ((Object) this.f42082d) + resources.getString(R.string.sesl_action_menu_overflow_comma) + " " + resources.getString(R.string.sesl_preferecne_badge_description);
        }
        if (TextUtils.isEmpty(this.f42082d)) {
            this.f42082d = resources.getString(R.string.sesl_action_menu_overflow_description);
            this.f42083e = ((Object) this.f42082d) + resources.getString(R.string.sesl_action_menu_overflow_comma) + " " + resources.getString(R.string.sesl_preferecne_badge_description);
        }
        if (viewGroup.getVisibility() == 0) {
            if (z9) {
                view.setContentDescription(this.f42083e);
                AbstractC10497a4.m19792a(view, this.f42083e);
                return;
            }
            return;
        }
        if (z9) {
            view.setContentDescription(this.f42082d);
            AbstractC10497a4.m19792a(view, this.f42082d);
        }
    }
}
