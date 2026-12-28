package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import p179h.AbstractC5200a;

/* JADX INFO: loaded from: classes.dex */
public class AlertController$RecycleListView extends ListView {

    /* JADX INFO: renamed from: a */
    public final int f854a;

    /* JADX INFO: renamed from: b */
    public final int f855b;

    public AlertController$RecycleListView(Context context) {
        this(context, null);
    }

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5200a.f24277u);
        this.f855b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f854a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
