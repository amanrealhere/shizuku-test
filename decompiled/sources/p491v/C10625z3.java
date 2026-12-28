package p491v;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import com.samsung.android.app.smartcapture.R;
import p083d4.AbstractC3898n0;
import p179h.AbstractC5200a;
import p306m8.C7238b;

/* JADX INFO: renamed from: v.z3 */
/* JADX INFO: loaded from: classes.dex */
public final class C10625z3 implements InterfaceC10506c1 {

    /* JADX INFO: renamed from: a */
    public final Toolbar f42434a;

    /* JADX INFO: renamed from: b */
    public int f42435b;

    /* JADX INFO: renamed from: c */
    public final View f42436c;

    /* JADX INFO: renamed from: d */
    public Drawable f42437d;

    /* JADX INFO: renamed from: e */
    public Drawable f42438e;

    /* JADX INFO: renamed from: f */
    public final Drawable f42439f;

    /* JADX INFO: renamed from: g */
    public boolean f42440g;

    /* JADX INFO: renamed from: h */
    public CharSequence f42441h;

    /* JADX INFO: renamed from: i */
    public final CharSequence f42442i;

    /* JADX INFO: renamed from: j */
    public final CharSequence f42443j;

    /* JADX INFO: renamed from: k */
    public Window.Callback f42444k;

    /* JADX INFO: renamed from: l */
    public boolean f42445l;

    /* JADX INFO: renamed from: m */
    public C10551l f42446m;

    /* JADX INFO: renamed from: n */
    public final int f42447n;

    /* JADX INFO: renamed from: o */
    public final Drawable f42448o;

    public C10625z3(Toolbar toolbar, boolean z9) {
        Drawable drawable;
        this.f42447n = 0;
        this.f42434a = toolbar;
        this.f42441h = toolbar.getTitle();
        this.f42442i = toolbar.getSubtitle();
        this.f42440g = this.f42441h != null;
        this.f42439f = toolbar.getNavigationIcon();
        C7238b c7238bM15540C = C7238b.m15540C(toolbar.getContext(), null, AbstractC5200a.f24257a, R.attr.actionBarStyle);
        TypedArray typedArray = (TypedArray) c7238bM15540C.f30698c;
        int i11 = 15;
        this.f42448o = c7238bM15540C.m15566s(15);
        if (z9) {
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                this.f42440g = true;
                this.f42441h = text;
                if ((this.f42435b & 8) != 0) {
                    toolbar.setTitle(text);
                    if (this.f42440g) {
                        AbstractC3898n0.m11323i(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.f42442i = text2;
                if ((this.f42435b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable drawableM15566s = c7238bM15540C.m15566s(20);
            if (drawableM15566s != null) {
                this.f42438e = drawableM15566s;
                m19928c();
            }
            Drawable drawableM15566s2 = c7238bM15540C.m15566s(17);
            if (drawableM15566s2 != null) {
                this.f42437d = drawableM15566s2;
                m19928c();
            }
            if (this.f42439f == null && (drawable = this.f42448o) != null) {
                this.f42439f = drawable;
                if ((this.f42435b & 4) != 0) {
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            m19926a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.f42436c;
                if (view != null && (this.f42435b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f42436c = viewInflate;
                if (viewInflate != null && (this.f42435b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                m19926a(this.f42435b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                toolbar.m714e();
                toolbar.f1210o2.m19807a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = toolbar.getContext();
                toolbar.f1194V1 = resourceId2;
                AppCompatTextView appCompatTextView = toolbar.f1198b;
                if (appCompatTextView != null) {
                    appCompatTextView.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.f1203h2 = resourceId3;
                AppCompatTextView appCompatTextView2 = toolbar.f1199c;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f42448o = toolbar.getNavigationIcon();
            } else {
                i11 = 11;
            }
            this.f42435b = i11;
        }
        c7238bM15540C.m15545F();
        if (R.string.sesl_action_bar_up_description != this.f42447n) {
            this.f42447n = R.string.sesl_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i12 = this.f42447n;
                this.f42443j = i12 != 0 ? toolbar.getContext().getString(i12) : null;
                m19927b();
            }
        }
        this.f42443j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new ViewOnClickListenerC10620y3(this));
    }

    /* JADX INFO: renamed from: a */
    public final void m19926a(int i11) {
        View view;
        int i12 = this.f42435b ^ i11;
        this.f42435b = i11;
        if (i12 != 0) {
            int i13 = i12 & 4;
            Toolbar toolbar = this.f42434a;
            if (i13 != 0) {
                if ((i11 & 4) != 0) {
                    m19927b();
                }
                if ((this.f42435b & 4) != 0) {
                    Drawable drawable = this.f42439f;
                    if (drawable == null) {
                        drawable = this.f42448o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i12 & 3) != 0) {
                m19928c();
            }
            if ((i12 & 8) != 0) {
                if ((i11 & 8) != 0) {
                    toolbar.setTitle(this.f42441h);
                    toolbar.setSubtitle(this.f42442i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i12 & 16) == 0 || (view = this.f42436c) == null) {
                return;
            }
            if ((i11 & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m19927b() {
        if ((this.f42435b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f42443j);
            Toolbar toolbar = this.f42434a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f42447n);
            } else {
                toolbar.setNavigationContentDescription(this.f42443j);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m19928c() {
        Drawable drawable;
        int i11 = this.f42435b;
        if ((i11 & 2) == 0) {
            drawable = null;
        } else if ((i11 & 1) == 0 || (drawable = this.f42438e) == null) {
            drawable = this.f42437d;
        }
        this.f42434a.setLogo(drawable);
    }
}
