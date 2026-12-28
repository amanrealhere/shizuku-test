package p137f3;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: f3.k */
/* JADX INFO: loaded from: classes.dex */
public final class C4545k {

    /* JADX INFO: renamed from: a */
    public final float f22300a;

    /* JADX INFO: renamed from: b */
    public final float f22301b;

    /* JADX INFO: renamed from: c */
    public final float f22302c;

    /* JADX INFO: renamed from: d */
    public final float f22303d;

    /* JADX INFO: renamed from: e */
    public final int f22304e;

    public C4545k(Context context, XmlResourceParser xmlResourceParser) {
        this.f22300a = Float.NaN;
        this.f22301b = Float.NaN;
        this.f22302c = Float.NaN;
        this.f22303d = Float.NaN;
        this.f22304e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC4555u.f22434j);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == 0) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f22304e);
                this.f22304e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new C4552r().m11992b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f22303d = typedArrayObtainStyledAttributes.getDimension(index, this.f22303d);
            } else if (index == 2) {
                this.f22301b = typedArrayObtainStyledAttributes.getDimension(index, this.f22301b);
            } else if (index == 3) {
                this.f22302c = typedArrayObtainStyledAttributes.getDimension(index, this.f22302c);
            } else if (index == 4) {
                this.f22300a = typedArrayObtainStyledAttributes.getDimension(index, this.f22300a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
