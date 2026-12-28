package p491v;

import android.graphics.Canvas;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.R;
import p272l.C6468a;

/* JADX INFO: renamed from: v.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C10543j1 extends C6468a {

    /* JADX INFO: renamed from: b */
    public boolean f42086b;

    /* JADX INFO: renamed from: c */
    public C10553l1 f42087c;

    @Override // p272l.C6468a, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f42086b) {
            C10553l1 c10553l1 = this.f42087c;
            if (c10553l1 != null) {
                Rect bounds = getBounds();
                Rect rect = c10553l1.f42147a;
                if (c10553l1.f42153h2 && Rect.intersects(bounds, rect) && Math.abs(bounds.centerY() - rect.centerY()) < rect.height() / 2) {
                    return;
                }
                C10553l1 c10553l2 = this.f42087c;
                Rect bounds2 = getBounds();
                if (c10553l2.f42142H != null && c10553l2.f42144M) {
                    float dimension = c10553l2.getResources().getDimension(R.dimen.sesl_menu_popup_corner_radius);
                    int i11 = 0;
                    if (!bounds2.isEmpty()) {
                        i11 = ((float) bounds2.top) < dimension ? 1 : 0;
                        if (bounds2.bottom > c10553l2.getHeight() - dimension) {
                            i11 |= 2;
                        }
                    }
                    if (i11 != c10553l2.f42143L) {
                        c10553l2.f42143L = i11;
                        float f11 = (i11 & 1) != 0 ? dimension : 0.0f;
                        if ((i11 & 2) == 0) {
                            dimension = 0.0f;
                        }
                        c10553l2.f42142H.m837o(f11, f11, dimension, dimension);
                    }
                }
            }
            super.draw(canvas);
        }
    }

    @Override // p272l.C6468a, android.graphics.drawable.Drawable
    public final void setHotspot(float f11, float f12) {
        if (this.f42086b) {
            super.setHotspot(f11, f12);
        }
    }

    @Override // p272l.C6468a, android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i11, int i12, int i13, int i14) {
        if (this.f42086b) {
            super.setHotspotBounds(i11, i12, i13, i14);
        }
    }

    @Override // p272l.C6468a, android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        if (!this.f42086b) {
            return false;
        }
        C10553l1 c10553l1 = this.f42087c;
        if (c10553l1 != null && c10553l1.f42145Q) {
            int i11 = 0;
            for (int i12 : iArr) {
                if (i12 == 16842908) {
                    i11++;
                }
            }
            if (i11 != 0) {
                int[] iArr2 = new int[iArr.length - i11];
                int i13 = 0;
                for (int i14 : iArr) {
                    if (i14 != 16842908) {
                        iArr2[i13] = i14;
                        i13++;
                    }
                }
                iArr = iArr2;
            }
        }
        return this.f28274a.setState(iArr);
    }

    @Override // p272l.C6468a, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z9, boolean z11) {
        if (this.f42086b) {
            return super.setVisible(z9, z11);
        }
        return false;
    }
}
