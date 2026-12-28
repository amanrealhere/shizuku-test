package p228j;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.samsung.android.app.smartcapture.R;
import java.lang.ref.WeakReference;
import p012ab.C0204p;
import p179h.AbstractC5200a;

/* JADX INFO: renamed from: j.i */
/* JADX INFO: loaded from: classes.dex */
public final class C5942i {

    /* JADX INFO: renamed from: A */
    public final int f26675A;

    /* JADX INFO: renamed from: B */
    public final int f26676B;

    /* JADX INFO: renamed from: C */
    public final int f26677C;

    /* JADX INFO: renamed from: D */
    public final int f26678D;

    /* JADX INFO: renamed from: F */
    public int f26680F;

    /* JADX INFO: renamed from: G */
    public C0204p f26681G;

    /* JADX INFO: renamed from: H */
    public final boolean f26682H;

    /* JADX INFO: renamed from: I */
    public final HandlerC5938g f26683I;

    /* JADX INFO: renamed from: a */
    public final Context f26685a;

    /* JADX INFO: renamed from: b */
    public final DialogInterfaceC5952n f26686b;

    /* JADX INFO: renamed from: c */
    public final Window f26687c;

    /* JADX INFO: renamed from: d */
    public CharSequence f26688d;

    /* JADX INFO: renamed from: e */
    public CharSequence f26689e;

    /* JADX INFO: renamed from: f */
    public AlertController$RecycleListView f26690f;

    /* JADX INFO: renamed from: g */
    public View f26691g;

    /* JADX INFO: renamed from: i */
    public Button f26693i;

    /* JADX INFO: renamed from: j */
    public CharSequence f26694j;

    /* JADX INFO: renamed from: k */
    public Message f26695k;

    /* JADX INFO: renamed from: l */
    public Button f26696l;

    /* JADX INFO: renamed from: m */
    public CharSequence f26697m;

    /* JADX INFO: renamed from: n */
    public Message f26698n;

    /* JADX INFO: renamed from: o */
    public Button f26699o;

    /* JADX INFO: renamed from: p */
    public CharSequence f26700p;

    /* JADX INFO: renamed from: q */
    public Message f26701q;

    /* JADX INFO: renamed from: r */
    public NestedScrollView f26702r;

    /* JADX INFO: renamed from: s */
    public Drawable f26703s;

    /* JADX INFO: renamed from: t */
    public ImageView f26704t;

    /* JADX INFO: renamed from: u */
    public TextView f26705u;

    /* JADX INFO: renamed from: v */
    public TextView f26706v;

    /* JADX INFO: renamed from: w */
    public View f26707w;

    /* JADX INFO: renamed from: x */
    public ListAdapter f26708x;

    /* JADX INFO: renamed from: z */
    public final int f26710z;

    /* JADX INFO: renamed from: h */
    public boolean f26692h = false;

    /* JADX INFO: renamed from: y */
    public int f26709y = -1;

    /* JADX INFO: renamed from: E */
    public boolean f26679E = false;

    /* JADX INFO: renamed from: J */
    public final ViewOnClickListenerC5926a f26684J = new ViewOnClickListenerC5926a(0, this);

    public C5942i(Context context, DialogInterfaceC5952n dialogInterfaceC5952n, Window window) {
        this.f26685a = context;
        this.f26686b = dialogInterfaceC5952n;
        this.f26687c = window;
        HandlerC5938g handlerC5938g = new HandlerC5938g();
        handlerC5938g.f26673b = new WeakReference(dialogInterfaceC5952n);
        this.f26683I = handlerC5938g;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC5200a.f24261e, R.attr.alertDialogStyle, 0);
        this.f26710z = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.f26675A = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f26676B = typedArrayObtainStyledAttributes.getResourceId(6, 0);
        this.f26677C = typedArrayObtainStyledAttributes.getResourceId(9, 0);
        this.f26678D = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f26682H = typedArrayObtainStyledAttributes.getBoolean(8, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogInterfaceC5952n.supportRequestWindowFeature(1);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m13611a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m13611a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static ViewGroup m13612c(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* JADX INFO: renamed from: b */
    public final void m13613b(TextView textView, int i11) {
        float f11 = this.f26685a.getResources().getConfiguration().fontScale;
        if (f11 > 1.3f) {
            textView.setTextSize(0, (i11 / f11) * 1.3f);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m13614d(int i11, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message messageObtainMessage = onClickListener != null ? this.f26683I.obtainMessage(i11, onClickListener) : null;
        if (i11 == -3) {
            this.f26700p = charSequence;
            this.f26701q = messageObtainMessage;
        } else if (i11 == -2) {
            this.f26697m = charSequence;
            this.f26698n = messageObtainMessage;
        } else {
            if (i11 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f26694j = charSequence;
            this.f26695k = messageObtainMessage;
        }
    }
}
