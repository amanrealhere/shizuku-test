package com.samsung.android.app.smartcapture.aiassist.controller.selectionrect;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.selectionrect.CropBoundaryRectData;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.PolygonRenderer;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.aiassist.view.CropHandlerView;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mh.RunnableC7272e;
import mu.AbstractC7333p;
import tm.C9809a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerViewController;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CropHandlerViewController {

    /* JADX INFO: renamed from: A */
    public static final int f11667A;

    /* JADX INFO: renamed from: B */
    public static final int f11668B;

    /* JADX INFO: renamed from: C */
    public static final int f11669C;

    /* JADX INFO: renamed from: D */
    public static final int f11670D;

    /* JADX INFO: renamed from: E */
    public static final int f11671E;

    /* JADX INFO: renamed from: F */
    public static final long f11672F;

    /* JADX INFO: renamed from: x */
    public static final int f11673x;

    /* JADX INFO: renamed from: y */
    public static final int f11674y;

    /* JADX INFO: renamed from: z */
    public static final int f11675z;

    /* JADX INFO: renamed from: a */
    public final Context f11676a;

    /* JADX INFO: renamed from: b */
    public final FrameLayout f11677b;

    /* JADX INFO: renamed from: c */
    public final OverlayViewController f11678c;

    /* JADX INFO: renamed from: d */
    public final Window f11679d;

    /* JADX INFO: renamed from: e */
    public final LoggerBase f11680e;

    /* JADX INFO: renamed from: f */
    public LinearLayout f11681f;

    /* JADX INFO: renamed from: g */
    public LinearLayout f11682g;

    /* JADX INFO: renamed from: h */
    public LinearLayout f11683h;

    /* JADX INFO: renamed from: i */
    public LinearLayout f11684i;

    /* JADX INFO: renamed from: j */
    public CropHandlerView f11685j;

    /* JADX INFO: renamed from: k */
    public CropHandlerView f11686k;

    /* JADX INFO: renamed from: l */
    public CropHandlerView f11687l;

    /* JADX INFO: renamed from: m */
    public CropHandlerView f11688m;

    /* JADX INFO: renamed from: n */
    public int f11689n;

    /* JADX INFO: renamed from: o */
    public boolean f11690o;

    /* JADX INFO: renamed from: p */
    public boolean f11691p;

    /* JADX INFO: renamed from: q */
    public boolean f11692q;

    /* JADX INFO: renamed from: r */
    public AnimatorSet f11693r;

    /* JADX INFO: renamed from: s */
    public final C9809a f11694s;

    /* JADX INFO: renamed from: t */
    public final ScreenBoundaryInfo f11695t;

    /* JADX INFO: renamed from: u */
    public final float f11696u;

    /* JADX INFO: renamed from: v */
    public final Handler f11697v;

    /* JADX INFO: renamed from: w */
    public final RunnableC7272e f11698w;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\n¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerViewController$Companion;", "", "<init>", "()V", "", "DELAY_DISABLE_FULLSCREEN_FLAG_FOR_STATUSBAR", "J", "DELAY_SHOW_CROP_HANDLER", "", "OVERLAP_LEFT", "I", "OVERLAP_RIGHT", "OVERLAP_TOP", "OVERLAP_BOTTOM", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f11673x = 1;
        f11674y = 2;
        f11675z = 3;
        f11667A = 4;
        f11668B = 5;
        f11669C = 6;
        f11670D = 7;
        f11671E = 8;
        f11672F = 300L;
    }

    public CropHandlerViewController(Context context, FrameLayout rootView, OverlayViewController overlayViewController, Window window) {
        AbstractC6405j.m14278f(rootView, "rootView");
        this.f11676a = context;
        this.f11677b = rootView;
        this.f11678c = overlayViewController;
        this.f11679d = window;
        Logger.f13199a.getClass();
        this.f11680e = Logger.Companion.m6513b("CropHandlerController");
        this.f11689n = 0;
        this.f11693r = new AnimatorSet();
        this.f11695t = ScreenBoundaryInfo.Companion.m5981a(ScreenBoundaryInfo.f11993o, context);
        this.f11696u = context.getResources().getDimension(R.dimen.ai_select_selection_min_height_width_without_border);
        this.f11697v = new Handler();
        this.f11694s = new C9809a(window, window.getDecorView());
        this.f11698w = new RunnableC7272e(14, this);
    }

    /* JADX INFO: renamed from: d */
    public static void m5897d(int i11, Rect rect) {
        rect.left -= i11;
        rect.right += i11;
        rect.top -= i11;
        rect.bottom += i11;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m5898e(MotionEvent motionEvent, Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        if (rect3.intersect(rect2)) {
            return rect3.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m5899a() {
        Handler handler = this.f11697v;
        RunnableC7272e runnableC7272e = this.f11698w;
        handler.removeCallbacks(runnableC7272e);
        if (this.f11692q) {
            return;
        }
        handler.postDelayed(runnableC7272e, f11672F);
        this.f11680e.mo6511c("Handler is under the status bar area.", new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0251 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0253 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x025e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0262 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x026c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x0283  */
    /* JADX WARN: Code duplicated, block: B:132:0x0286  */
    /* JADX WARN: Code duplicated, block: B:134:0x028c  */
    /* JADX WARN: Code duplicated, block: B:136:0x028f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0295  */
    /* JADX WARN: Code duplicated, block: B:141:0x029d  */
    /* JADX WARN: Code duplicated, block: B:142:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:144:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:147:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:149:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:153:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:156:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:159:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:162:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:96:0x0222  */
    /* JADX WARN: Code duplicated, block: B:98:0x0226  */
    /* JADX INFO: renamed from: b */
    public final TouchedHandlerView m5900b(MotionEvent event, boolean z9) {
        char c11;
        TouchedHandlerView touchedHandlerView;
        Rect rect;
        char c12;
        Pair pair;
        Pair pair2;
        AbstractC6405j.m14278f(event, "event");
        int x2 = (int) event.getX();
        int y6 = (int) event.getY();
        if (!this.f11690o) {
            this.f11689n = 0;
            return TouchedHandlerView.NONE;
        }
        Rect rect2 = new Rect();
        LinearLayout linearLayout = this.f11684i;
        if (linearLayout != null) {
            linearLayout.getHitRect(rect2);
        }
        Rect rect3 = new Rect();
        LinearLayout linearLayout2 = this.f11681f;
        if (linearLayout2 != null) {
            linearLayout2.getHitRect(rect3);
        }
        Rect rect4 = new Rect();
        LinearLayout linearLayout3 = this.f11683h;
        if (linearLayout3 != null) {
            linearLayout3.getHitRect(rect4);
        }
        Rect rect5 = new Rect();
        LinearLayout linearLayout4 = this.f11682g;
        if (linearLayout4 != null) {
            linearLayout4.getHitRect(rect5);
        }
        Rect rect6 = new Rect(rect2);
        Rect rect7 = new Rect(rect3);
        Rect rect8 = new Rect(rect4);
        Rect rect9 = new Rect(rect5);
        int iWidth = rect6.width();
        int iHeight = rect6.height();
        int toolType = (event.isFromSource(8194) || event.isFromSource(1048584)) ? 3 : event.getToolType(0);
        CropBoundaryRectUtils.f11660a.getClass();
        ScreenBoundaryInfo screenBoundaryInfo = this.f11695t;
        CropBoundaryRectUtils.m5896e(rect6, screenBoundaryInfo, toolType);
        CropBoundaryRectUtils.m5896e(rect7, screenBoundaryInfo, toolType);
        CropBoundaryRectUtils.m5896e(rect8, screenBoundaryInfo, toolType);
        CropBoundaryRectUtils.m5896e(rect9, screenBoundaryInfo, toolType);
        Rect rect10 = new Rect(rect8);
        Rect rect11 = new Rect(rect7);
        CropBoundaryRectUtils.m5894c(rect6, rect8);
        CropBoundaryRectUtils.m5894c(rect7, rect9);
        CropBoundaryRectUtils.m5895d(rect6, rect7);
        CropBoundaryRectUtils.m5895d(rect8, rect9);
        Rect rect12 = new Rect(rect6.left, rect6.bottom, Math.min(rect11.right - iWidth, rect7.right), rect7.top);
        Rect rect13 = new Rect(Math.max(rect10.left + iWidth, rect8.left), rect6.bottom, rect9.right, rect7.top);
        Rect rect14 = new Rect(rect6.right, rect6.top, rect8.left, Math.min(rect10.bottom - iHeight, rect8.bottom));
        Rect rect15 = new Rect(rect7.right, Math.max(rect11.top + iHeight, rect7.top), rect9.left, rect9.bottom);
        if (!rect6.contains(x2, y6)) {
            rect6 = null;
        }
        int i11 = f11667A;
        int i12 = f11674y;
        int i13 = f11675z;
        int i14 = f11673x;
        LoggerBase loggerBase = this.f11680e;
        if (rect6 != null) {
            c11 = 0;
            loggerBase.m6514d("LEFT_TOP is pressed", new Object[0]);
            this.f11689n = i14;
            touchedHandlerView = TouchedHandlerView.HANDLER;
        } else {
            c11 = 0;
            if (!rect7.contains(x2, y6)) {
                rect7 = null;
            }
            if (rect7 != null) {
                loggerBase.m6514d("LEFT_BOTTOM is pressed", new Object[0]);
                this.f11689n = i13;
                touchedHandlerView = TouchedHandlerView.HANDLER;
            } else {
                if (!rect8.contains(x2, y6)) {
                    rect8 = null;
                }
                if (rect8 != null) {
                    loggerBase.m6514d("RIGHT_TOP is pressed", new Object[0]);
                    this.f11689n = i12;
                    touchedHandlerView = TouchedHandlerView.HANDLER;
                } else {
                    if (!rect9.contains(x2, y6)) {
                        rect9 = null;
                    }
                    if (rect9 != null) {
                        loggerBase.m6514d("RIGHT_BOTTOM is pressed", new Object[0]);
                        this.f11689n = i11;
                        touchedHandlerView = TouchedHandlerView.HANDLER;
                    } else {
                        if (!rect12.contains(x2, y6)) {
                            rect12 = null;
                        }
                        if (rect12 != null) {
                            loggerBase.m6514d("LEFT is pressed", new Object[0]);
                            this.f11689n = f11668B;
                            touchedHandlerView = TouchedHandlerView.LINE;
                        } else {
                            if (!rect14.contains(x2, y6)) {
                                rect14 = null;
                            }
                            if (rect14 != null) {
                                loggerBase.m6514d("TOP is pressed", new Object[0]);
                                this.f11689n = f11670D;
                                touchedHandlerView = TouchedHandlerView.LINE;
                            } else {
                                if (!rect13.contains(x2, y6)) {
                                    rect13 = null;
                                }
                                if (rect13 != null) {
                                    loggerBase.m6514d("RIGHT is pressed", new Object[0]);
                                    this.f11689n = f11669C;
                                    touchedHandlerView = TouchedHandlerView.LINE;
                                } else {
                                    if (!rect15.contains(x2, y6)) {
                                        rect15 = null;
                                    }
                                    if (rect15 != null) {
                                        c11 = 0;
                                        loggerBase.m6514d("BOTTOM is pressed", new Object[0]);
                                        this.f11689n = f11671E;
                                        touchedHandlerView = TouchedHandlerView.LINE;
                                    } else {
                                        c11 = 0;
                                        loggerBase.m6514d("Crop handler isn't selected", new Object[0]);
                                        this.f11689n = 0;
                                        if (!z9) {
                                            m5901c();
                                        }
                                        touchedHandlerView = TouchedHandlerView.NONE;
                                    }
                                }
                            }
                        }
                        c11 = 0;
                    }
                }
            }
        }
        if (((int) screenBoundaryInfo.m5976f()) == rect4.right) {
            rect = rect2;
            if (Rect.intersects(rect4, rect)) {
                c12 = 2;
            }
            if (((int) screenBoundaryInfo.m5971a()) != rect5.bottom && Rect.intersects(rect5, rect4)) {
                c11 = 2;
            } else if (rect4.top == 0 && Rect.intersects(rect4, rect5)) {
                c11 = 1;
            }
            if (c12 > 0 || c11 <= 0) {
                if (c12 == 1) {
                    if (m5898e(event, rect, rect4)) {
                        this.f11689n = i12;
                    }
                    if (m5898e(event, rect3, rect5)) {
                        this.f11689n = i11;
                    }
                } else if (c12 == 2) {
                    if (m5898e(event, rect, rect4)) {
                        this.f11689n = i14;
                    }
                    if (m5898e(event, rect3, rect5)) {
                        this.f11689n = i13;
                    }
                }
                if (c11 == 1) {
                    if (m5898e(event, rect, rect3)) {
                        this.f11689n = i13;
                    }
                    if (m5898e(event, rect4, rect5)) {
                        this.f11689n = i11;
                    }
                } else if (c11 == 2) {
                    if (m5898e(event, rect, rect3)) {
                        this.f11689n = i14;
                    }
                    if (m5898e(event, rect4, rect5)) {
                        this.f11689n = i12;
                    }
                }
            } else if (c12 != 1 || c11 != 1) {
                if (c12 == 1 && c11 == 2) {
                    i11 = i12;
                } else if (c12 == 2 && c11 == 1) {
                    i11 = i13;
                } else if (c12 == 2 && c11 == 2) {
                    i11 = i14;
                }
                if (c12 == 1 || c11 != 1) {
                    if (c12 != 1 && c11 == 2) {
                        pair2 = new Pair(rect4, rect3);
                    } else if (c12 != 2 && c11 == 1) {
                        pair2 = new Pair(rect4, rect3);
                    } else if (c12 == 2 && c11 == 2) {
                        pair = new Pair(rect5, rect);
                    }
                    pair = pair2;
                } else {
                    pair = new Pair(rect5, rect);
                }
                if (m5898e(event, (Rect) pair.f28131a, (Rect) pair.f28132b)) {
                    this.f11689n = i11;
                }
            } else if (c12 == 1) {
                if (c12 != 1) {
                    if (c12 != 2) {
                    }
                    if (c12 == 2) {
                        pair = new Pair(rect5, rect);
                        if (m5898e(event, (Rect) pair.f28131a, (Rect) pair.f28132b)) {
                            this.f11689n = i11;
                        }
                    }
                } else {
                    if (c12 != 2) {
                    }
                    if (c12 == 2) {
                        pair = new Pair(rect5, rect);
                        if (m5898e(event, (Rect) pair.f28131a, (Rect) pair.f28132b)) {
                            this.f11689n = i11;
                        }
                    }
                }
            } else if (c12 != 1) {
                if (c12 != 2) {
                }
                if (c12 == 2) {
                    pair = new Pair(rect5, rect);
                    if (m5898e(event, (Rect) pair.f28131a, (Rect) pair.f28132b)) {
                        this.f11689n = i11;
                    }
                }
            } else {
                if (c12 != 2) {
                }
                if (c12 == 2) {
                    pair = new Pair(rect5, rect);
                    if (m5898e(event, (Rect) pair.f28131a, (Rect) pair.f28132b)) {
                        this.f11689n = i11;
                    }
                }
            }
            if (touchedHandlerView == TouchedHandlerView.NONE && !z9) {
                ViewHelper.m6764k(this.f11679d.getDecorView(), new ArrayList());
            }
            return touchedHandlerView;
        }
        rect = rect2;
        c12 = (rect.left == 0 && Rect.intersects(rect, rect4)) ? (char) 1 : c11;
        if (((int) screenBoundaryInfo.m5971a()) != rect5.bottom) {
            if (rect4.top == 0) {
                c11 = 1;
            }
        } else if (rect4.top == 0) {
            c11 = 1;
        }
        if (c12 > 0) {
            if (c12 == 1) {
                if (m5898e(event, rect, rect4)) {
                    this.f11689n = i12;
                }
                if (m5898e(event, rect3, rect5)) {
                    this.f11689n = i11;
                }
            } else if (c12 == 2) {
                if (m5898e(event, rect, rect4)) {
                    this.f11689n = i14;
                }
                if (m5898e(event, rect3, rect5)) {
                    this.f11689n = i13;
                }
            }
            if (c11 == 1) {
                if (m5898e(event, rect, rect3)) {
                    this.f11689n = i13;
                }
                if (m5898e(event, rect4, rect5)) {
                    this.f11689n = i11;
                }
            } else if (c11 == 2) {
                if (m5898e(event, rect, rect3)) {
                    this.f11689n = i14;
                }
                if (m5898e(event, rect4, rect5)) {
                    this.f11689n = i12;
                }
            }
        } else {
            if (c12 == 1) {
                if (m5898e(event, rect, rect4)) {
                    this.f11689n = i12;
                }
                if (m5898e(event, rect3, rect5)) {
                    this.f11689n = i11;
                }
            } else if (c12 == 2) {
                if (m5898e(event, rect, rect4)) {
                    this.f11689n = i14;
                }
                if (m5898e(event, rect3, rect5)) {
                    this.f11689n = i13;
                }
            }
            if (c11 == 1) {
                if (m5898e(event, rect, rect3)) {
                    this.f11689n = i13;
                }
                if (m5898e(event, rect4, rect5)) {
                    this.f11689n = i11;
                }
            } else if (c11 == 2) {
                if (m5898e(event, rect, rect3)) {
                    this.f11689n = i14;
                }
                if (m5898e(event, rect4, rect5)) {
                    this.f11689n = i12;
                }
            }
        }
        if (touchedHandlerView == TouchedHandlerView.NONE) {
            ViewHelper.m6764k(this.f11679d.getDecorView(), new ArrayList());
        }
        return touchedHandlerView;
    }

    /* JADX INFO: renamed from: c */
    public final void m5901c() {
        CropHandlerView cropHandlerView = this.f11688m;
        if (cropHandlerView != null) {
            cropHandlerView.setVisibility(4);
        }
        CropHandlerView cropHandlerView2 = this.f11687l;
        if (cropHandlerView2 != null) {
            cropHandlerView2.setVisibility(4);
        }
        CropHandlerView cropHandlerView3 = this.f11685j;
        if (cropHandlerView3 != null) {
            cropHandlerView3.setVisibility(4);
        }
        CropHandlerView cropHandlerView4 = this.f11686k;
        if (cropHandlerView4 != null) {
            cropHandlerView4.setVisibility(4);
        }
        this.f11690o = false;
        this.f11691p = false;
        m5899a();
    }

    /* JADX INFO: renamed from: f */
    public final void m5902f(RectF modifiedRect, CropBoundaryRectData cropBoundaryRectData) {
        AbstractC6405j.m14278f(modifiedRect, "modifiedRect");
        AbstractC6405j.m14278f(cropBoundaryRectData, "cropBoundaryRectData");
        float dimension = this.f11676a.getResources().getDimension(R.dimen.ai_select_crop_handle_offset) + this.f11696u;
        float f11 = modifiedRect.right;
        ScreenBoundaryInfo screenBoundaryInfo = this.f11695t;
        modifiedRect.right = Math.min(f11, screenBoundaryInfo.m5976f());
        modifiedRect.left = Math.max(modifiedRect.left, screenBoundaryInfo.m5975e());
        modifiedRect.bottom = Math.min(modifiedRect.bottom, screenBoundaryInfo.m5971a());
        modifiedRect.top = Math.max(modifiedRect.top, screenBoundaryInfo.m5980j());
        float fHeight = modifiedRect.height();
        int i11 = f11667A;
        int i12 = f11675z;
        int i13 = f11674y;
        int i14 = f11673x;
        if (fHeight <= dimension) {
            int i15 = this.f11689n;
            if (i15 == i14 || i15 == i13 || i15 == f11670D) {
                modifiedRect.top = cropBoundaryRectData.f12082a.bottom - dimension;
            } else if (i15 == i12 || i15 == i11 || i15 == f11671E) {
                modifiedRect.bottom = cropBoundaryRectData.f12082a.top + dimension;
            } else if (i15 == 0) {
                if (modifiedRect.top == screenBoundaryInfo.m5980j()) {
                    modifiedRect.bottom = modifiedRect.top + dimension;
                } else if (modifiedRect.bottom == screenBoundaryInfo.m5971a()) {
                    modifiedRect.top = modifiedRect.bottom - dimension;
                }
            }
        }
        if (modifiedRect.width() <= dimension) {
            int i16 = this.f11689n;
            if (i16 == i14 || i16 == i12 || i16 == f11668B) {
                modifiedRect.left = cropBoundaryRectData.f12082a.right - dimension;
            } else if (i16 == i13 || i16 == i11 || i16 == f11669C) {
                modifiedRect.right = cropBoundaryRectData.f12082a.left + dimension;
            } else if (i16 == 0) {
                if (modifiedRect.left == screenBoundaryInfo.m5975e()) {
                    modifiedRect.right = modifiedRect.left + dimension;
                } else if (modifiedRect.right == screenBoundaryInfo.m5976f()) {
                    modifiedRect.left = modifiedRect.right - dimension;
                }
            }
        }
        boolean z9 = modifiedRect.top < screenBoundaryInfo.m5979i();
        boolean z11 = modifiedRect.bottom > screenBoundaryInfo.m5971a();
        if (z9 && z11) {
            int i17 = this.f11689n;
            if (i17 == i14 || i17 == i13) {
                modifiedRect.top = screenBoundaryInfo.m5979i();
            } else if (i17 == i12 || i17 == i11) {
                modifiedRect.bottom = screenBoundaryInfo.m5971a();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5903g(CropBoundaryRectData cropBoundaryRectData, boolean z9) {
        AbstractC6405j.m14278f(cropBoundaryRectData, "cropBoundaryRectData");
        if (!z9) {
            ViewHelper.m6764k(this.f11679d.getDecorView(), new ArrayList());
        }
        RectF rectF = cropBoundaryRectData.f12083b;
        float f11 = rectF.left;
        float f12 = rectF.right;
        float f13 = rectF.top;
        float f14 = rectF.bottom;
        boolean z11 = !rectF.isEmpty();
        Context context = this.f11676a;
        float dimension = context.getResources().getDimension(R.dimen.ai_select_handler_dimen_size);
        float dimension2 = context.getResources().getDimension(R.dimen.ai_select_crop_handle_offset);
        LinearLayout linearLayout = this.f11684i;
        ScreenBoundaryInfo screenBoundaryInfo = this.f11695t;
        if (linearLayout != null) {
            CommonUtil commonUtil = CommonUtil.f12429a;
            float f15 = f11 - dimension2;
            float fM5975e = screenBoundaryInfo.m5975e();
            commonUtil.getClass();
            if (f15 < fM5975e) {
                f15 = fM5975e;
            }
            linearLayout.setX(f15);
            float f16 = f13 - dimension2;
            if (f16 < 0.0f) {
                f16 = 0.0f;
            }
            linearLayout.setY(f16);
            m5905i(linearLayout, z11);
        }
        LinearLayout linearLayout2 = this.f11681f;
        if (linearLayout2 != null) {
            CommonUtil commonUtil2 = CommonUtil.f12429a;
            float f17 = f11 - dimension2;
            float fM5975e2 = screenBoundaryInfo.m5975e();
            commonUtil2.getClass();
            if (f17 < fM5975e2) {
                f17 = fM5975e2;
            }
            linearLayout2.setX(f17);
            float f18 = (f14 - dimension) + dimension2;
            float fM5971a = screenBoundaryInfo.m5971a() - dimension;
            if (f18 > fM5971a) {
                f18 = fM5971a;
            }
            linearLayout2.setY(f18);
        }
        LinearLayout linearLayout3 = this.f11683h;
        if (linearLayout3 != null) {
            CommonUtil commonUtil3 = CommonUtil.f12429a;
            float f19 = (f12 - dimension) + dimension2;
            float fM5976f = screenBoundaryInfo.m5976f() - dimension;
            commonUtil3.getClass();
            if (f19 > fM5976f) {
                f19 = fM5976f;
            }
            linearLayout3.setX(f19);
            float f21 = f13 - dimension2;
            linearLayout3.setY(f21 >= 0.0f ? f21 : 0.0f);
            m5905i(linearLayout3, z11);
        }
        LinearLayout linearLayout4 = this.f11682g;
        if (linearLayout4 != null) {
            CommonUtil commonUtil4 = CommonUtil.f12429a;
            float f22 = (f12 - dimension) + dimension2;
            float fM5976f2 = screenBoundaryInfo.m5976f() - dimension;
            commonUtil4.getClass();
            if (f22 > fM5976f2) {
                f22 = fM5976f2;
            }
            linearLayout4.setX(f22);
            float f23 = (f14 - dimension) + dimension2;
            float fM5971a2 = screenBoundaryInfo.m5971a() - dimension;
            if (f23 > fM5971a2) {
                f23 = fM5971a2;
            }
            linearLayout4.setY(f23);
        }
        m5906j();
        if (z9) {
            return;
        }
        Rect rect = new Rect();
        LinearLayout linearLayout5 = this.f11684i;
        if (linearLayout5 != null) {
            linearLayout5.getHitRect(rect);
        }
        Rect rect2 = new Rect();
        LinearLayout linearLayout6 = this.f11681f;
        if (linearLayout6 != null) {
            linearLayout6.getHitRect(rect2);
        }
        Rect rect3 = new Rect();
        LinearLayout linearLayout7 = this.f11683h;
        if (linearLayout7 != null) {
            linearLayout7.getHitRect(rect3);
        }
        Rect rect4 = new Rect();
        LinearLayout linearLayout8 = this.f11682g;
        if (linearLayout8 != null) {
            linearLayout8.getHitRect(rect4);
        }
        CropBoundaryRectUtils.f11660a.getClass();
        CropBoundaryRectUtils.m5896e(rect, screenBoundaryInfo, 1);
        CropBoundaryRectUtils.m5896e(rect2, screenBoundaryInfo, 1);
        CropBoundaryRectUtils.m5896e(rect3, screenBoundaryInfo, 1);
        CropBoundaryRectUtils.m5896e(rect4, screenBoundaryInfo, 1);
        ViewHelper.m6764k(this.f11677b, AbstractC7333p.m15771a(rect, rect2, rect3, rect4));
    }

    /* JADX INFO: renamed from: h */
    public final void m5904h() {
        this.f11693r.cancel();
        AnimatorSet animatorSet = new AnimatorSet();
        this.f11693r = animatorSet;
        CropHandlerView cropHandlerView = this.f11688m;
        if (cropHandlerView != null) {
            AiSelectAnimator.f12476a.getClass();
            animatorSet.play(AiSelectAnimator.m6113f(cropHandlerView));
        }
        CropHandlerView cropHandlerView2 = this.f11687l;
        if (cropHandlerView2 != null) {
            AnimatorSet animatorSet2 = this.f11693r;
            AiSelectAnimator.f12476a.getClass();
            animatorSet2.play(AiSelectAnimator.m6113f(cropHandlerView2));
        }
        CropHandlerView cropHandlerView3 = this.f11685j;
        if (cropHandlerView3 != null) {
            AnimatorSet animatorSet3 = this.f11693r;
            AiSelectAnimator.f12476a.getClass();
            animatorSet3.play(AiSelectAnimator.m6113f(cropHandlerView3));
        }
        CropHandlerView cropHandlerView4 = this.f11686k;
        if (cropHandlerView4 != null) {
            AnimatorSet animatorSet4 = this.f11693r;
            AiSelectAnimator.f12476a.getClass();
            animatorSet4.play(AiSelectAnimator.m6113f(cropHandlerView4));
        }
        AnimatorSet animatorSet5 = this.f11693r;
        AiSelectAnimator.f12476a.getClass();
        animatorSet5.setInterpolator(AiSelectAnimator.f12479d);
        animatorSet5.setDuration(400L);
        animatorSet5.start();
        this.f11690o = true;
        this.f11691p = false;
    }

    /* JADX INFO: renamed from: i */
    public final void m5905i(LinearLayout linearLayout, boolean z9) {
        if (z9) {
            float y6 = linearLayout.getY();
            ScreenBoundaryInfo screenBoundaryInfo = this.f11695t;
            if (y6 >= screenBoundaryInfo.m5978h()) {
                if (linearLayout.getY() <= screenBoundaryInfo.m5978h() * 2 || !this.f11691p) {
                    return;
                }
                this.f11691p = false;
                m5899a();
                return;
            }
            if (this.f11691p) {
                return;
            }
            this.f11691p = true;
            this.f11697v.removeCallbacks(this.f11698w);
            this.f11694s.m19034A(1);
            this.f11680e.mo6511c("Hide status bar", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m5906j() {
        LinearLayout linearLayout;
        FrameLayout frameLayout = this.f11677b;
        this.f11684i = (LinearLayout) frameLayout.findViewById(R.id.resizable_area_left_top_container);
        this.f11688m = (CropHandlerView) frameLayout.findViewById(R.id.resizable_area_left_top);
        this.f11683h = (LinearLayout) frameLayout.findViewById(R.id.resizable_area_right_top_container);
        this.f11687l = (CropHandlerView) frameLayout.findViewById(R.id.resizable_area_right_top);
        this.f11681f = (LinearLayout) frameLayout.findViewById(R.id.resizable_area_left_bottom_container);
        this.f11685j = (CropHandlerView) frameLayout.findViewById(R.id.resizable_area_left_bottom);
        this.f11682g = (LinearLayout) frameLayout.findViewById(R.id.resizable_area_right_bottom_container);
        this.f11686k = (CropHandlerView) frameLayout.findViewById(R.id.resizable_area_right_bottom);
        Context context = this.f11676a;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.ai_select_handler_min_size_gap_offset);
        Rect rect = new Rect();
        LinearLayout linearLayout2 = this.f11684i;
        if (linearLayout2 != null) {
            linearLayout2.getHitRect(rect);
        }
        m5897d(dimensionPixelSize, rect);
        Rect rect2 = new Rect();
        LinearLayout linearLayout3 = this.f11683h;
        if (linearLayout3 != null) {
            linearLayout3.getHitRect(rect2);
        }
        m5897d(dimensionPixelSize, rect2);
        Rect rect3 = new Rect();
        LinearLayout linearLayout4 = this.f11684i;
        if (linearLayout4 != null) {
            linearLayout4.getHitRect(rect3);
        }
        m5897d(dimensionPixelSize, rect3);
        Rect rect4 = new Rect();
        LinearLayout linearLayout5 = this.f11681f;
        if (linearLayout5 != null) {
            linearLayout5.getHitRect(rect4);
        }
        m5897d(dimensionPixelSize, rect4);
        int iMax = Math.max(rect.intersect(rect2) ? rect.width() : 0, rect3.intersect(rect4) ? rect3.height() : 0) / 2;
        float dimension = context.getResources().getDimension(R.dimen.ai_select_crop_handle_offset);
        OverlayViewController overlayViewController = this.f11678c;
        if (overlayViewController != null) {
            LinearLayout linearLayout6 = this.f11684i;
            float fMax = 0.0f;
            if (linearLayout6 != null && (linearLayout = this.f11682g) != null) {
                float x2 = linearLayout6.getX();
                ScreenBoundaryInfo screenBoundaryInfo = this.f11695t;
                fMax = (Math.max(0.0f, dimension - Math.min(linearLayout6.getY() - screenBoundaryInfo.m5980j(), (screenBoundaryInfo.m5971a() - linearLayout.getY()) + linearLayout.getHeight())) + Math.max(0.0f, dimension - Math.min(x2 - screenBoundaryInfo.m5975e(), (screenBoundaryInfo.m5976f() - linearLayout.getX()) + linearLayout.getWidth()))) / 2;
            }
            OverlayConfigs.f12500a.getClass();
            OverlayConfigs.f12506g = (OverlayConfigs.f12504e - iMax) + fMax;
            PolygonRenderer polygonRenderer = overlayViewController.f12735a.f12706H;
            polygonRenderer.getClass();
            polygonRenderer.f12629c = OverlayConfigs.f12507h;
            polygonRenderer.m6134b(OverlayConfigs.f12506g);
        }
        CropHandlerView cropHandlerView = this.f11688m;
        if (cropHandlerView != null) {
            cropHandlerView.m6140a(cropHandlerView.getLEFT_TOP(), iMax);
        }
        CropHandlerView cropHandlerView2 = this.f11687l;
        if (cropHandlerView2 != null) {
            cropHandlerView2.m6140a(cropHandlerView2.getRIGHT_TOP(), iMax);
        }
        CropHandlerView cropHandlerView3 = this.f11685j;
        if (cropHandlerView3 != null) {
            cropHandlerView3.m6140a(cropHandlerView3.getLEFT_BOTTOM(), iMax);
        }
        CropHandlerView cropHandlerView4 = this.f11686k;
        if (cropHandlerView4 != null) {
            cropHandlerView4.m6140a(cropHandlerView4.getRIGHT_BOTTOM(), iMax);
        }
    }
}
