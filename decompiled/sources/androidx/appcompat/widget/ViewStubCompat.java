package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import java.lang.ref.WeakReference;
import p179h.AbstractC5200a;
import p312n1.C7441d;
import p491v.InterfaceC10509c4;

/* JADX INFO: loaded from: classes.dex */
public final class ViewStubCompat extends View {

    /* JADX INFO: renamed from: a */
    public int f1223a;

    /* JADX INFO: renamed from: b */
    public int f1224b;

    /* JADX INFO: renamed from: c */
    public WeakReference f1225c;

    /* JADX INFO: renamed from: d */
    public LayoutInflater f1226d;

    /* JADX INFO: renamed from: e */
    public InterfaceC10509c4 f1227e;

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: a */
    public final View m732a() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        }
        if (this.f1223a == 0) {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        LayoutInflater layoutInflaterFrom = this.f1226d;
        if (layoutInflaterFrom == null) {
            layoutInflaterFrom = LayoutInflater.from(getContext());
        }
        View viewInflate = layoutInflaterFrom.inflate(this.f1223a, viewGroup, false);
        int i11 = this.f1224b;
        if (i11 != -1) {
            viewInflate.setId(i11);
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(viewInflate, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(viewInflate, iIndexOfChild);
        }
        this.f1225c = new WeakReference(viewInflate);
        InterfaceC10509c4 interfaceC10509c4 = this.f1227e;
        if (interfaceC10509c4 != null) {
            ((C7441d) interfaceC10509c4).getClass();
            int i12 = FloatingToolbarLayout.f7093w3;
            ActionBarContextView actionBarContextView = viewInflate instanceof ActionBarContextView ? (ActionBarContextView) viewInflate : null;
            if (actionBarContextView != null) {
                actionBarContextView.f942s2 = true;
            }
        }
        return viewInflate;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.f1224b;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f1226d;
    }

    public int getLayoutResource() {
        return this.f1223a;
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i11) {
        this.f1224b = i11;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f1226d = layoutInflater;
    }

    public void setLayoutResource(int i11) {
        this.f1223a = i11;
    }

    public void setOnInflateListener(InterfaceC10509c4 interfaceC10509c4) {
        this.f1227e = interfaceC10509c4;
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        WeakReference weakReference = this.f1225c;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (view == null) {
                throw new IllegalStateException("setVisibility called on un-referenced view");
            }
            view.setVisibility(i11);
            return;
        }
        super.setVisibility(i11);
        if (i11 == 0 || i11 == 4) {
            m732a();
        }
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f1223a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5200a.f24256E, i11, 0);
        this.f1224b = typedArrayObtainStyledAttributes.getResourceId(2, -1);
        this.f1223a = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        setId(typedArrayObtainStyledAttributes.getResourceId(0, -1));
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }
}
