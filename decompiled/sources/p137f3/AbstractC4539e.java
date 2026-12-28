package p137f3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
import p043c3.C1515a;

/* JADX INFO: renamed from: f3.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4539e extends View {

    /* JADX INFO: renamed from: a */
    public int[] f22212a;

    /* JADX INFO: renamed from: b */
    public int f22213b;

    /* JADX INFO: renamed from: c */
    public Context f22214c;

    /* JADX INFO: renamed from: d */
    public C1515a f22215d;

    /* JADX INFO: renamed from: e */
    public String f22216e;

    /* JADX INFO: renamed from: f */
    public String f22217f;

    /* JADX INFO: renamed from: s */
    public HashMap f22218s;

    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX INFO: renamed from: a */
    public final void m11965a(String str) {
        int identifier;
        HashMap map;
        Context context = this.f22214c;
        if (str == null || str.length() == 0 || context == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (!isInEditMode() || constraintLayout == null) {
            identifier = 0;
        } else {
            Object obj = (strTrim == null || (map = constraintLayout.f1438h2) == null || !map.containsKey(strTrim)) ? null : constraintLayout.f1438h2.get(strTrim);
            if (obj instanceof Integer) {
                identifier = ((Integer) obj).intValue();
            } else {
                identifier = 0;
            }
        }
        if (identifier == 0 && constraintLayout != null) {
            identifier = m11968d(constraintLayout, strTrim);
        }
        if (identifier == 0) {
            try {
                identifier = AbstractC4554t.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (identifier == 0) {
            identifier = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
        }
        if (identifier != 0) {
            this.f22218s.put(Integer.valueOf(identifier), strTrim);
            m11966b(identifier);
        } else {
            Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11966b(int i11) {
        if (i11 == getId()) {
            return;
        }
        int i12 = this.f22213b + 1;
        int[] iArr = this.f22212a;
        if (i12 > iArr.length) {
            this.f22212a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f22212a;
        int i13 = this.f22213b;
        iArr2[i13] = i11;
        this.f22213b = i13 + 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m11967c(String str) {
        if (str == null || str.length() == 0 || this.f22214c == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = constraintLayout.getChildAt(i11);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof C4542h) && strTrim.equals(((C4542h) layoutParams).f22245Y)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    m11966b(childAt.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m11968d(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str != null && (resources = this.f22214c.getResources()) != null) {
            int childCount = constraintLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = constraintLayout.getChildAt(i11);
                if (childAt.getId() != -1) {
                    try {
                        resourceEntryName = resources.getResourceEntryName(childAt.getId());
                    } catch (Resources.NotFoundException unused) {
                        resourceEntryName = null;
                    }
                    if (str.equals(resourceEntryName)) {
                        return childAt.getId();
                    }
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m11969e() {
        if (this.f22215d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof C4542h) {
            ((C4542h) layoutParams).f22278p0 = this.f22215d;
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f22212a, this.f22213b);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f22216e;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f22217f;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String idList) {
        this.f22216e = idList;
        if (idList == null) {
            return;
        }
        int i11 = 0;
        this.f22213b = 0;
        while (true) {
            int iIndexOf = idList.indexOf(44, i11);
            if (iIndexOf == -1) {
                m11965a(idList.substring(i11));
                return;
            } else {
                m11965a(idList.substring(i11, iIndexOf));
                i11 = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String tagList) {
        this.f22217f = tagList;
        if (tagList == null) {
            return;
        }
        int i11 = 0;
        this.f22213b = 0;
        while (true) {
            int iIndexOf = tagList.indexOf(44, i11);
            if (iIndexOf == -1) {
                m11967c(tagList.substring(i11));
                return;
            } else {
                m11967c(tagList.substring(i11, iIndexOf));
                i11 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] ids) {
        this.f22216e = null;
        this.f22213b = 0;
        for (int i11 : ids) {
            m11966b(i11);
        }
    }

    @Override // android.view.View
    public final void setTag(int i11, Object obj) {
        super.setTag(i11, obj);
        if (obj == null && this.f22216e == null) {
            m11966b(i11);
        }
    }
}
