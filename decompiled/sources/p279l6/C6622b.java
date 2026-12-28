package p279l6;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: renamed from: l6.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6622b extends Property {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28926a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6622b(Class cls, String str, int i11) {
        super(cls, str);
        this.f28926a = i11;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f28926a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(((View) obj).getTransitionAlpha());
            case 6:
                return ((View) obj).getClipBounds();
            default:
                return Float.valueOf(((SwitchCompat) obj).f1165x2);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f28926a) {
            case 0:
                C6628e c6628e = (C6628e) obj;
                PointF pointF = (PointF) obj2;
                c6628e.getClass();
                c6628e.f28937a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                c6628e.f28938b = iRound;
                int i11 = c6628e.f28942f + 1;
                c6628e.f28942f = i11;
                if (i11 == c6628e.f28943g) {
                    View view = c6628e.f28941e;
                    int i12 = c6628e.f28937a;
                    int i13 = c6628e.f28939c;
                    int i14 = c6628e.f28940d;
                    C6622b c6622b = AbstractC6631f0.f28950a;
                    view.setLeftTopRightBottom(i12, iRound, i13, i14);
                    c6628e.f28942f = 0;
                    c6628e.f28943g = 0;
                }
                break;
            case 1:
                C6628e c6628e2 = (C6628e) obj;
                PointF pointF2 = (PointF) obj2;
                c6628e2.getClass();
                c6628e2.f28939c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                c6628e2.f28940d = iRound2;
                int i15 = c6628e2.f28943g + 1;
                c6628e2.f28943g = i15;
                if (c6628e2.f28942f == i15) {
                    View view2 = c6628e2.f28941e;
                    int i16 = c6628e2.f28937a;
                    int i17 = c6628e2.f28938b;
                    int i18 = c6628e2.f28939c;
                    C6622b c6622b2 = AbstractC6631f0.f28950a;
                    view2.setLeftTopRightBottom(i16, i17, i18, iRound2);
                    c6628e2.f28942f = 0;
                    c6628e2.f28943g = 0;
                }
                break;
            case 2:
                View view3 = (View) obj;
                PointF pointF3 = (PointF) obj2;
                int left = view3.getLeft();
                int top = view3.getTop();
                int iRound3 = Math.round(pointF3.x);
                int iRound4 = Math.round(pointF3.y);
                C6622b c6622b3 = AbstractC6631f0.f28950a;
                view3.setLeftTopRightBottom(left, top, iRound3, iRound4);
                break;
            case 3:
                View view4 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                int iRound5 = Math.round(pointF4.x);
                int iRound6 = Math.round(pointF4.y);
                int right = view4.getRight();
                int bottom = view4.getBottom();
                C6622b c6622b4 = AbstractC6631f0.f28950a;
                view4.setLeftTopRightBottom(iRound5, iRound6, right, bottom);
                break;
            case 4:
                View view5 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound7 = Math.round(pointF5.x);
                int iRound8 = Math.round(pointF5.y);
                int width = view5.getWidth() + iRound7;
                int height = view5.getHeight() + iRound8;
                C6622b c6622b5 = AbstractC6631f0.f28950a;
                view5.setLeftTopRightBottom(iRound7, iRound8, width, height);
                break;
            case 5:
                ((View) obj).setTransitionAlpha(((Float) obj2).floatValue());
                break;
            case 6:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
            default:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
        }
    }
}
