package p279l6;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import java.util.HashMap;

/* JADX INFO: renamed from: l6.h */
/* JADX INFO: loaded from: classes.dex */
public final class C6634h extends AbstractC6651u {

    /* JADX INFO: renamed from: x2 */
    public static final String[] f28953x2 = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: w2 */
    public final int f28954w2;

    public C6634h(int i11) {
        this();
        this.f28954w2 = i11;
    }

    /* JADX INFO: renamed from: W */
    public static void m14714W(C6627d0 c6627d0) {
        View view = c6627d0.f28935b;
        int visibility = view.getVisibility();
        HashMap map = c6627d0.f28934a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX INFO: renamed from: Y */
    public static float m14715Y(C6627d0 c6627d0, float f11) {
        Float f12;
        return (c6627d0 == null || (f12 = (Float) c6627d0.f28934a.get("android:fade:transitionAlpha")) == null) ? f11 : f12.floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    /* JADX INFO: renamed from: Z */
    public static C6641k0 m14716Z(C6627d0 c6627d0, C6627d0 c6627d1) {
        C6641k0 c6641k0 = new C6641k0();
        c6641k0.f28973a = false;
        c6641k0.f28974b = false;
        if (c6627d0 != null) {
            HashMap map = c6627d0.f28934a;
            if (map.containsKey("android:visibility:visibility")) {
                c6641k0.f28975c = ((Integer) map.get("android:visibility:visibility")).intValue();
                c6641k0.f28977e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                c6641k0.f28975c = -1;
                c6641k0.f28977e = null;
            }
        } else {
            c6641k0.f28975c = -1;
            c6641k0.f28977e = null;
        }
        if (c6627d1 != null) {
            HashMap map2 = c6627d1.f28934a;
            if (map2.containsKey("android:visibility:visibility")) {
                c6641k0.f28976d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                c6641k0.f28978f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                c6641k0.f28976d = -1;
                c6641k0.f28978f = null;
            }
        } else {
            c6641k0.f28976d = -1;
            c6641k0.f28978f = null;
        }
        if (c6627d0 != null && c6627d1 != null) {
            int i11 = c6641k0.f28975c;
            int i12 = c6641k0.f28976d;
            if (i11 != i12 || c6641k0.f28977e != c6641k0.f28978f) {
                if (i11 != i12) {
                    if (i11 == 0) {
                        c6641k0.f28974b = false;
                        c6641k0.f28973a = true;
                        return c6641k0;
                    }
                    if (i12 == 0) {
                        c6641k0.f28974b = true;
                        c6641k0.f28973a = true;
                        return c6641k0;
                    }
                } else {
                    if (c6641k0.f28978f == null) {
                        c6641k0.f28974b = false;
                        c6641k0.f28973a = true;
                        return c6641k0;
                    }
                    if (c6641k0.f28977e == null) {
                        c6641k0.f28974b = true;
                        c6641k0.f28973a = true;
                        return c6641k0;
                    }
                }
            }
        } else {
            if (c6627d0 == null && c6641k0.f28976d == 0) {
                c6641k0.f28974b = true;
                c6641k0.f28973a = true;
                return c6641k0;
            }
            if (c6627d1 == null && c6641k0.f28975c == 0) {
                c6641k0.f28974b = false;
                c6641k0.f28973a = true;
            }
        }
        return c6641k0;
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: B */
    public final boolean mo14684B() {
        return true;
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: C */
    public final boolean mo14717C(C6627d0 c6627d0, C6627d0 c6627d1) {
        if (c6627d0 == null && c6627d1 == null) {
            return false;
        }
        if (c6627d0 != null && c6627d1 != null && c6627d1.f28934a.containsKey("android:visibility:visibility") != c6627d0.f28934a.containsKey("android:visibility:visibility")) {
            return false;
        }
        C6641k0 c6641k0M14716Z = m14716Z(c6627d0, c6627d1);
        if (c6641k0M14716Z.f28973a) {
            return c6641k0M14716Z.f28975c == 0 || c6641k0M14716Z.f28976d == 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: X */
    public final ObjectAnimator m14718X(View view, float f11, float f12) {
        if (f11 == f12) {
            return null;
        }
        C6622b c6622b = AbstractC6631f0.f28950a;
        view.setTransitionAlpha(f11);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, AbstractC6631f0.f28950a, f12);
        C6632g c6632g = new C6632g(view);
        objectAnimatorOfFloat.addListener(c6632g);
        m14738u().m14732a(c6632g);
        return objectAnimatorOfFloat;
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: d */
    public final void mo14702d(C6627d0 c6627d0) {
        m14714W(c6627d0);
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: g */
    public final void mo14704g(C6627d0 c6627d0) {
        m14714W(c6627d0);
        View view = c6627d0.f28935b;
        Float fValueOf = (Float) view.getTag(R.id.transition_pause_alpha);
        if (fValueOf == null) {
            if (view.getVisibility() == 0) {
                C6622b c6622b = AbstractC6631f0.f28950a;
                fValueOf = Float.valueOf(view.getTransitionAlpha());
            } else {
                fValueOf = Float.valueOf(0.0f);
            }
        }
        c6627d0.f28934a.put("android:fade:transitionAlpha", fValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:58:0x012f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0131  */
    /* JADX WARN: Code duplicated, block: B:60:0x0139  */
    /* JADX WARN: Code duplicated, block: B:61:0x0151  */
    /* JADX WARN: Code duplicated, block: B:64:0x016d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:68:0x01af  */
    /* JADX WARN: Code duplicated, block: B:70:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ef  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (m14716Z(m14737q(r3, false), m14739z(r3, false)).f28973a != false) goto L9;
     */
    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator mo14711n(ViewGroup viewGroup, C6627d0 c6627d0, C6627d0 c6627d1) {
        boolean z9;
        View view;
        int i11;
        char c11;
        int i12;
        View view2;
        Animator animator;
        View view3;
        View view4;
        int id2;
        ImageView imageView;
        boolean zIsAttachedToWindow;
        boolean zIsAttachedToWindow2;
        ViewGroup viewGroup2;
        int i13;
        int iRound;
        Bitmap bitmapM14707a;
        C6641k0 c6641k0M14716Z = m14716Z(c6627d0, c6627d1);
        if (c6641k0M14716Z.f28973a && (c6641k0M14716Z.f28977e != null || c6641k0M14716Z.f28978f != null)) {
            boolean z11 = c6641k0M14716Z.f28974b;
            int i14 = this.f28954w2;
            int i15 = 1;
            if (!z11) {
                int i16 = c6641k0M14716Z.f28976d;
                if ((i14 & 2) == 2 && c6627d0 != null) {
                    View view5 = c6627d0.f28935b;
                    View view6 = c6627d1 != null ? c6627d1.f28935b : null;
                    View view7 = (View) view5.getTag(R.id.save_overlay_view);
                    if (view7 != null) {
                        i11 = i16;
                        c11 = 1;
                        i12 = 0;
                        view3 = null;
                        animator = null;
                    } else {
                        if (view6 == null || view6.getParent() == null) {
                            if (view6 != null) {
                                z9 = false;
                            }
                            view = null;
                            if (!z9) {
                                i11 = i16;
                                c11 = 1;
                                i12 = 0;
                                view2 = view;
                                animator = null;
                                view7 = view6;
                                i15 = i12;
                                view3 = view2;
                            } else if (view5.getParent() == null) {
                                i11 = i16;
                                c11 = 1;
                                i15 = 0;
                                i12 = 0;
                                view3 = view;
                                animator = null;
                                view7 = view5;
                            } else {
                                if (view5.getParent() instanceof View) {
                                    view4 = (View) view5.getParent();
                                    animator = null;
                                    i12 = 0;
                                    if (m14716Z(m14739z(view4, true), m14737q(view4, true)).f28973a) {
                                        i11 = i16;
                                        c11 = 1;
                                        view2 = view;
                                        id2 = view4.getId();
                                        if (view4.getParent() == null && id2 != -1) {
                                            viewGroup.findViewById(id2);
                                        }
                                    } else {
                                        Matrix matrix = new Matrix();
                                        matrix.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                        C6622b c6622b = AbstractC6631f0.f28950a;
                                        view5.transformMatrixToGlobal(matrix);
                                        viewGroup.transformMatrixToLocal(matrix);
                                        RectF rectF = new RectF(0.0f, 0.0f, view5.getWidth(), view5.getHeight());
                                        matrix.mapRect(rectF);
                                        int iRound2 = Math.round(rectF.left);
                                        int iRound3 = Math.round(rectF.top);
                                        c11 = 1;
                                        int iRound4 = Math.round(rectF.right);
                                        int iRound5 = Math.round(rectF.bottom);
                                        imageView = new ImageView(view5.getContext());
                                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        zIsAttachedToWindow = view5.isAttachedToWindow();
                                        zIsAttachedToWindow2 = viewGroup.isAttachedToWindow();
                                        if (zIsAttachedToWindow) {
                                            viewGroup2 = null;
                                            i13 = 0;
                                        } else {
                                            if (zIsAttachedToWindow2) {
                                                viewGroup2 = (ViewGroup) view5.getParent();
                                                int iIndexOfChild = viewGroup2.indexOfChild(view5);
                                                viewGroup.getOverlay().add(view5);
                                                i13 = iIndexOfChild;
                                            } else {
                                                i11 = i16;
                                                view2 = view;
                                                bitmapM14707a = null;
                                            }
                                            if (bitmapM14707a != null) {
                                                imageView.setImageBitmap(bitmapM14707a);
                                            }
                                            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                            imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                            view7 = imageView;
                                        }
                                        view2 = view;
                                        iRound = Math.round(rectF.width());
                                        i11 = i16;
                                        int iRound6 = Math.round(rectF.height());
                                        if (iRound > 0 || iRound6 <= 0) {
                                            bitmapM14707a = null;
                                        } else {
                                            float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound6));
                                            int iRound7 = Math.round(iRound * fMin);
                                            int iRound8 = Math.round(iRound6 * fMin);
                                            matrix.postTranslate(-rectF.left, -rectF.top);
                                            matrix.postScale(fMin, fMin);
                                            Picture picture = new Picture();
                                            Canvas canvasBeginRecording = picture.beginRecording(iRound7, iRound8);
                                            canvasBeginRecording.concat(matrix);
                                            view5.draw(canvasBeginRecording);
                                            picture.endRecording();
                                            bitmapM14707a = AbstractC6625c0.m14707a(picture);
                                        }
                                        if (!zIsAttachedToWindow) {
                                            viewGroup.getOverlay().remove(view5);
                                            viewGroup2.addView(view5, i13);
                                        }
                                        if (bitmapM14707a != null) {
                                            imageView.setImageBitmap(bitmapM14707a);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                        imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                        view7 = imageView;
                                    }
                                    i15 = i12;
                                    view3 = view2;
                                } else {
                                    i11 = i16;
                                    c11 = 1;
                                    i12 = 0;
                                    view2 = view;
                                    animator = null;
                                }
                                view7 = view6;
                                i15 = i12;
                                view3 = view2;
                            }
                        } else {
                            if (i16 == 4 || view5 == view6) {
                                z9 = false;
                                view = view6;
                                view6 = null;
                            }
                            if (!z9) {
                                i11 = i16;
                                c11 = 1;
                                i12 = 0;
                                view2 = view;
                                animator = null;
                                view7 = view6;
                                i15 = i12;
                                view3 = view2;
                            } else if (view5.getParent() == null) {
                                i11 = i16;
                                c11 = 1;
                                i15 = 0;
                                i12 = 0;
                                view3 = view;
                                animator = null;
                                view7 = view5;
                            } else {
                                if (view5.getParent() instanceof View) {
                                    view4 = (View) view5.getParent();
                                    animator = null;
                                    i12 = 0;
                                    if (m14716Z(m14739z(view4, true), m14737q(view4, true)).f28973a) {
                                        Matrix matrix2 = new Matrix();
                                        matrix2.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                        C6622b c6622b2 = AbstractC6631f0.f28950a;
                                        view5.transformMatrixToGlobal(matrix2);
                                        viewGroup.transformMatrixToLocal(matrix2);
                                        RectF rectF2 = new RectF(0.0f, 0.0f, view5.getWidth(), view5.getHeight());
                                        matrix2.mapRect(rectF2);
                                        int iRound9 = Math.round(rectF2.left);
                                        int iRound10 = Math.round(rectF2.top);
                                        c11 = 1;
                                        int iRound11 = Math.round(rectF2.right);
                                        int iRound12 = Math.round(rectF2.bottom);
                                        imageView = new ImageView(view5.getContext());
                                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        zIsAttachedToWindow = view5.isAttachedToWindow();
                                        zIsAttachedToWindow2 = viewGroup.isAttachedToWindow();
                                        if (zIsAttachedToWindow) {
                                            if (zIsAttachedToWindow2) {
                                                i11 = i16;
                                                view2 = view;
                                                bitmapM14707a = null;
                                            } else {
                                                viewGroup2 = (ViewGroup) view5.getParent();
                                                int iIndexOfChild2 = viewGroup2.indexOfChild(view5);
                                                viewGroup.getOverlay().add(view5);
                                                i13 = iIndexOfChild2;
                                            }
                                            if (bitmapM14707a != null) {
                                                imageView.setImageBitmap(bitmapM14707a);
                                            }
                                            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound11 - iRound9, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound12 - iRound10, 1073741824));
                                            imageView.layout(iRound9, iRound10, iRound11, iRound12);
                                            view7 = imageView;
                                        } else {
                                            viewGroup2 = null;
                                            i13 = 0;
                                        }
                                        view2 = view;
                                        iRound = Math.round(rectF2.width());
                                        i11 = i16;
                                        int iRound13 = Math.round(rectF2.height());
                                        if (iRound > 0) {
                                            bitmapM14707a = null;
                                        } else {
                                            bitmapM14707a = null;
                                        }
                                        if (!zIsAttachedToWindow) {
                                            viewGroup.getOverlay().remove(view5);
                                            viewGroup2.addView(view5, i13);
                                        }
                                        if (bitmapM14707a != null) {
                                            imageView.setImageBitmap(bitmapM14707a);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound11 - iRound9, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound12 - iRound10, 1073741824));
                                        imageView.layout(iRound9, iRound10, iRound11, iRound12);
                                        view7 = imageView;
                                    } else {
                                        i11 = i16;
                                        c11 = 1;
                                        view2 = view;
                                        id2 = view4.getId();
                                        if (view4.getParent() == null) {
                                            viewGroup.findViewById(id2);
                                        }
                                    }
                                    i15 = i12;
                                    view3 = view2;
                                } else {
                                    i11 = i16;
                                    c11 = 1;
                                    i12 = 0;
                                    view2 = view;
                                    animator = null;
                                }
                                view7 = view6;
                                i15 = i12;
                                view3 = view2;
                            }
                        }
                        z9 = true;
                        view6 = null;
                        view = null;
                        if (!z9) {
                            i11 = i16;
                            c11 = 1;
                            i12 = 0;
                            view2 = view;
                            animator = null;
                            view7 = view6;
                            i15 = i12;
                            view3 = view2;
                        } else if (view5.getParent() == null) {
                            i11 = i16;
                            c11 = 1;
                            i15 = 0;
                            i12 = 0;
                            view3 = view;
                            animator = null;
                            view7 = view5;
                        } else {
                            if (view5.getParent() instanceof View) {
                                view4 = (View) view5.getParent();
                                animator = null;
                                i12 = 0;
                                if (m14716Z(m14739z(view4, true), m14737q(view4, true)).f28973a) {
                                    Matrix matrix3 = new Matrix();
                                    matrix3.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                    C6622b c6622b3 = AbstractC6631f0.f28950a;
                                    view5.transformMatrixToGlobal(matrix3);
                                    viewGroup.transformMatrixToLocal(matrix3);
                                    RectF rectF3 = new RectF(0.0f, 0.0f, view5.getWidth(), view5.getHeight());
                                    matrix3.mapRect(rectF3);
                                    int iRound14 = Math.round(rectF3.left);
                                    int iRound15 = Math.round(rectF3.top);
                                    c11 = 1;
                                    int iRound16 = Math.round(rectF3.right);
                                    int iRound17 = Math.round(rectF3.bottom);
                                    imageView = new ImageView(view5.getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                    zIsAttachedToWindow = view5.isAttachedToWindow();
                                    zIsAttachedToWindow2 = viewGroup.isAttachedToWindow();
                                    if (zIsAttachedToWindow) {
                                        if (zIsAttachedToWindow2) {
                                            i11 = i16;
                                            view2 = view;
                                            bitmapM14707a = null;
                                        } else {
                                            viewGroup2 = (ViewGroup) view5.getParent();
                                            int iIndexOfChild3 = viewGroup2.indexOfChild(view5);
                                            viewGroup.getOverlay().add(view5);
                                            i13 = iIndexOfChild3;
                                        }
                                        if (bitmapM14707a != null) {
                                            imageView.setImageBitmap(bitmapM14707a);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound16 - iRound14, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound17 - iRound15, 1073741824));
                                        imageView.layout(iRound14, iRound15, iRound16, iRound17);
                                        view7 = imageView;
                                    } else {
                                        viewGroup2 = null;
                                        i13 = 0;
                                    }
                                    view2 = view;
                                    iRound = Math.round(rectF3.width());
                                    i11 = i16;
                                    int iRound18 = Math.round(rectF3.height());
                                    if (iRound > 0) {
                                        bitmapM14707a = null;
                                    } else {
                                        bitmapM14707a = null;
                                    }
                                    if (!zIsAttachedToWindow) {
                                        viewGroup.getOverlay().remove(view5);
                                        viewGroup2.addView(view5, i13);
                                    }
                                    if (bitmapM14707a != null) {
                                        imageView.setImageBitmap(bitmapM14707a);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound16 - iRound14, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound17 - iRound15, 1073741824));
                                    imageView.layout(iRound14, iRound15, iRound16, iRound17);
                                    view7 = imageView;
                                } else {
                                    i11 = i16;
                                    c11 = 1;
                                    view2 = view;
                                    id2 = view4.getId();
                                    if (view4.getParent() == null) {
                                        viewGroup.findViewById(id2);
                                    }
                                }
                                i15 = i12;
                                view3 = view2;
                            } else {
                                i11 = i16;
                                c11 = 1;
                                i12 = 0;
                                view2 = view;
                                animator = null;
                            }
                            view7 = view6;
                            i15 = i12;
                            view3 = view2;
                        }
                    }
                    if (view7 == null) {
                        if (view3 == null) {
                            return animator;
                        }
                        int visibility = view3.getVisibility();
                        C6622b c6622b4 = AbstractC6631f0.f28950a;
                        view3.setTransitionVisibility(i12);
                        ObjectAnimator objectAnimatorM14718X = m14718X(view3, m14715Y(c6627d0, 1.0f), 0.0f);
                        if (objectAnimatorM14718X == null) {
                            view3.setTransitionAlpha(m14715Y(c6627d1, 1.0f));
                        }
                        if (objectAnimatorM14718X == null) {
                            view3.setTransitionVisibility(visibility);
                            return objectAnimatorM14718X;
                        }
                        C6637i0 c6637i0 = new C6637i0(view3, i11);
                        objectAnimatorM14718X.addListener(c6637i0);
                        m14738u().m14732a(c6637i0);
                        return objectAnimatorM14718X;
                    }
                    if (i15 == 0) {
                        int[] iArr = (int[]) c6627d0.f28934a.get("android:visibility:screenLocation");
                        int i17 = iArr[i12];
                        int i18 = iArr[c11];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr2);
                        view7.offsetLeftAndRight((i17 - iArr2[i12]) - view7.getLeft());
                        view7.offsetTopAndBottom((i18 - iArr2[c11]) - view7.getTop());
                        viewGroup.getOverlay().add(view7);
                    }
                    C6622b c6622b5 = AbstractC6631f0.f28950a;
                    ObjectAnimator objectAnimatorM14718X2 = m14718X(view7, m14715Y(c6627d0, 1.0f), 0.0f);
                    if (objectAnimatorM14718X2 == null) {
                        view7.setTransitionAlpha(m14715Y(c6627d1, 1.0f));
                    }
                    if (i15 == 0) {
                        if (objectAnimatorM14718X2 == null) {
                            viewGroup.getOverlay().remove(view7);
                            return objectAnimatorM14718X2;
                        }
                        view5.setTag(R.id.save_overlay_view, view7);
                        C6639j0 c6639j0 = new C6639j0(this, viewGroup, view7, view5);
                        objectAnimatorM14718X2.addListener(c6639j0);
                        objectAnimatorM14718X2.addPauseListener(c6639j0);
                        m14738u().m14732a(c6639j0);
                    }
                    return objectAnimatorM14718X2;
                }
            } else if ((i14 & 1) == 1 && c6627d1 != null) {
                View view8 = c6627d1.f28935b;
                if (c6627d0 == null) {
                    View view9 = (View) view8.getParent();
                }
                C6622b c6622b6 = AbstractC6631f0.f28950a;
                return m14718X(view8, m14715Y(c6627d0, 0.0f), 1.0f);
            }
        }
        return null;
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: w */
    public final String[] mo14712w() {
        return f28953x2;
    }

    public C6634h() {
        this.f28954w2 = 3;
    }
}
