package com.samsung.android.app.smartcapture.pinscreen.controller;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.view.GifSupportedImageView;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinHoverController;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import fj.ViewOnHoverListenerC4748f;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p012ab.ViewOnTouchListenerC0203o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/PinHoverController;", "", "HoverHandler", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PinHoverController {

    /* JADX INFO: renamed from: r */
    public static final String f13571r;

    /* JADX INFO: renamed from: a */
    public final Context f13572a;

    /* JADX INFO: renamed from: b */
    public final ThumbnailView f13573b;

    /* JADX INFO: renamed from: c */
    public final String f13574c;

    /* JADX INFO: renamed from: d */
    public final Point f13575d;

    /* JADX INFO: renamed from: e */
    public final FloatingWindow$startCollapseAnimation$1 f13576e;

    /* JADX INFO: renamed from: f */
    public final PinLoggerImpl f13577f;

    /* JADX INFO: renamed from: g */
    public ViewGroup f13578g;

    /* JADX INFO: renamed from: h */
    public final HoverHandler f13579h;

    /* JADX INFO: renamed from: i */
    public final Rect f13580i;

    /* JADX INFO: renamed from: j */
    public boolean f13581j;

    /* JADX INFO: renamed from: k */
    public final GestureDetector f13582k;

    /* JADX INFO: renamed from: l */
    public View f13583l;

    /* JADX INFO: renamed from: m */
    public int f13584m;

    /* JADX INFO: renamed from: n */
    public GifSupportedImageView f13585n;

    /* JADX INFO: renamed from: o */
    public final ViewOnHoverListenerC4748f f13586o;

    /* JADX INFO: renamed from: p */
    public final ViewOnTouchListenerC0203o f13587p;

    /* JADX INFO: renamed from: q */
    public final ViewOnHoverListenerC4748f f13588q;

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/PinHoverController$Companion;", "", "<init>", "()V", "TAG", "", "MSG_KEEP_HOVER", "", "MSG_SHOW_HOVER", "MSG_DISMISS_HOVER", "TOP_RIGHT", "TOP_LEFT", "BOTTOM_LEFT", "BOTTOM_RIGHT", "DELAY_SHOW_HOVER_PREVIEW", "", "DELAY_DISMISS_HOVER_PREVIEW", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/PinHoverController$HoverHandler;", "Landroid/os/Handler;", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class HoverHandler extends Handler {

        /* JADX INFO: renamed from: a */
        public final PinHoverController f13590a;

        public HoverHandler(PinHoverController pinHoverController, Looper looper) {
            super(looper);
            this.f13590a = pinHoverController;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message msg) {
            AbstractC6405j.m14278f(msg, "msg");
            removeCallbacksAndMessages(null);
            int i11 = msg.what;
            PinHoverController pinHoverController = this.f13590a;
            if (i11 != 1) {
                if (i11 == 2 && !pinHoverController.f13581j) {
                    final int i12 = 1;
                    postDelayed(new Runnable(this) { // from class: fj.i

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ PinHoverController.HoverHandler f23121b;

                        {
                            this.f23121b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i13;
                            int iMin;
                            int i14;
                            boolean z9;
                            int iMin2;
                            int i15 = i12;
                            PinHoverController.HoverHandler hoverHandler = this.f23121b;
                            int i16 = 0;
                            switch (i15) {
                                case 0:
                                    PinHoverController pinHoverController2 = hoverHandler.f13590a;
                                    Rect rect = pinHoverController2.f13580i;
                                    Context context = pinHoverController2.f13572a;
                                    ThumbnailView thumbnailView = pinHoverController2.f13573b;
                                    if (pinHoverController2.f13578g == null) {
                                        pinHoverController2.m6960b();
                                    }
                                    ViewGroup viewGroup = pinHoverController2.f13578g;
                                    AbstractC6405j.m14275c(viewGroup);
                                    if (viewGroup.getParent() == null) {
                                        Resources resources = thumbnailView.getResources();
                                        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.pin_hover_max_dimen);
                                        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.pin_hover_min_height_dimen);
                                        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.pin_hover_min_width_dimen);
                                        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.pin_hover_menu_margin);
                                        int i17 = DeviceUtils.m6284I(thumbnailView.getContext(), WindowInsets.Type.statusBars(), false).top;
                                        int i18 = DeviceUtils.m6284I(thumbnailView.getContext(), WindowInsets.Type.navigationBars(), false).bottom;
                                        Point point = pinHoverController2.f13575d;
                                        int i19 = point.x;
                                        int i21 = point.y;
                                        Point framePosition = thumbnailView.getFramePosition();
                                        Rect frameRect = thumbnailView.getFrameRect();
                                        int iWidth = ((frameRect.width() - thumbnailView.getWidth()) / 2) + framePosition.x;
                                        int iHeight = ((frameRect.height() - thumbnailView.getHeight()) / 2) + framePosition.y;
                                        if (iWidth > 0) {
                                            pinHoverController2.f13584m = 1;
                                            if (iHeight > 0) {
                                                pinHoverController2.f13584m = 4;
                                            }
                                        } else {
                                            pinHoverController2.f13584m = 2;
                                            if (iHeight > 0) {
                                                pinHoverController2.f13584m = 3;
                                            }
                                        }
                                        ViewGroup viewGroup2 = pinHoverController2.f13578g;
                                        AbstractC6405j.m14275c(viewGroup2);
                                        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.findViewById(R.id.pin_hover_content);
                                        if (i19 > i21) {
                                            i13 = (int) ((dimensionPixelSize / i19) * i21);
                                            if (i13 < dimensionPixelSize3) {
                                                GifSupportedImageView gifSupportedImageView = pinHoverController2.f13585n;
                                                AbstractC6405j.m14275c(gifSupportedImageView);
                                                gifSupportedImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                                viewGroup3.setBackground(context.getDrawable(R.drawable.pin_to_screen_hover_boundary_background_black));
                                                i13 = dimensionPixelSize3;
                                            } else {
                                                viewGroup3.setBackground(context.getDrawable(R.drawable.pin_to_screen_hover_boundary_background_transparent));
                                            }
                                        } else {
                                            int i22 = (int) ((dimensionPixelSize / i21) * i19);
                                            if (i22 < dimensionPixelSize2) {
                                                GifSupportedImageView gifSupportedImageView2 = pinHoverController2.f13585n;
                                                AbstractC6405j.m14275c(gifSupportedImageView2);
                                                gifSupportedImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                                viewGroup3.setBackground(context.getDrawable(R.drawable.pin_to_screen_hover_boundary_background_black));
                                                i13 = dimensionPixelSize;
                                                dimensionPixelSize = dimensionPixelSize2;
                                            } else {
                                                viewGroup3.setBackground(context.getDrawable(R.drawable.pin_to_screen_hover_boundary_background_transparent));
                                                i13 = dimensionPixelSize;
                                                dimensionPixelSize = i22;
                                            }
                                        }
                                        Point point2 = new Point(dimensionPixelSize, i13);
                                        int i23 = point2.x;
                                        int i24 = point2.y;
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i23, i24);
                                        Point framePosition2 = thumbnailView.getFramePosition();
                                        Rect frameRect2 = thumbnailView.getFrameRect();
                                        int i25 = pinHoverController2.f13584m;
                                        if (i25 == 1 || i25 == 4) {
                                            iMin = (framePosition2.x - dimensionPixelSize4) - i23;
                                        } else {
                                            iMin = frameRect2.width() + framePosition2.x + dimensionPixelSize4;
                                        }
                                        int i26 = dimensionPixelSize4 / 2;
                                        if (iMin < i26 || iMin + i23 + i26 > thumbnailView.getWidth()) {
                                            i14 = i23;
                                            iMin = (int) Math.min((int) Math.max(((frameRect2.width() - i23) / 2) + framePosition2.x, i26), (thumbnailView.getWidth() - i14) - i26);
                                            z9 = true;
                                        } else {
                                            i14 = i23;
                                            z9 = false;
                                        }
                                        if (z9) {
                                            iMin2 = frameRect2.height() + framePosition2.y + dimensionPixelSize4;
                                            int i27 = pinHoverController2.f13584m;
                                            if (i27 == 4 || i27 == 3) {
                                                iMin2 = (framePosition2.y - dimensionPixelSize4) - i24;
                                            }
                                        } else {
                                            iMin2 = (int) Math.min(framePosition2.y, thumbnailView.getHeight() - i24);
                                            int i28 = pinHoverController2.f13584m;
                                            if (i28 == 4 || i28 == 3) {
                                                double dHeight = (frameRect2.height() + framePosition2.y) - i24;
                                                double d11 = i17;
                                                iMin2 = (int) Math.max(dHeight, d11);
                                                if (iMin2 + i24 > thumbnailView.getHeight() - i18) {
                                                    iMin2 = (int) Math.max((frameRect2.height() + framePosition2.y) - i24, d11);
                                                }
                                            }
                                        }
                                        if (thumbnailView.getLayoutDirection() == 0) {
                                            layoutParams.setMarginStart(iMin);
                                        } else {
                                            layoutParams.setMarginStart((DeviceUtils.m6342u(context).x - iMin) - i14);
                                        }
                                        layoutParams.topMargin = iMin2;
                                        if (thumbnailView.getLayoutDirection() == 0) {
                                            rect.set(layoutParams.getMarginStart(), layoutParams.topMargin, layoutParams.getMarginStart() + i14, layoutParams.topMargin + i24);
                                        } else {
                                            rect.set((DeviceUtils.m6342u(context).x - layoutParams.getMarginStart()) - i14, layoutParams.topMargin, DeviceUtils.m6342u(context).x - layoutParams.getMarginStart(), layoutParams.topMargin + i24);
                                        }
                                        ViewGroup viewGroup4 = pinHoverController2.f13578g;
                                        AbstractC6405j.m14275c(viewGroup4);
                                        viewGroup4.setAlpha(0.0f);
                                        ViewGroup viewGroup5 = pinHoverController2.f13578g;
                                        AbstractC6405j.m14275c(viewGroup5);
                                        viewGroup5.setOnHoverListener(pinHoverController2.f13588q);
                                        thumbnailView.addView(pinHoverController2.f13578g, layoutParams);
                                        ViewGroup viewGroup6 = pinHoverController2.f13578g;
                                        AbstractC6405j.m14275c(viewGroup6);
                                        viewGroup6.animate().alpha(1.0f).setDuration(120L).start();
                                        break;
                                    }
                                    break;
                                default:
                                    PinHoverController pinHoverController3 = hoverHandler.f13590a;
                                    if (pinHoverController3.f13578g != null) {
                                        pinHoverController3.f13580i.set(0, 0, 0, 0);
                                        ViewGroup viewGroup7 = pinHoverController3.f13578g;
                                        AbstractC6405j.m14275c(viewGroup7);
                                        viewGroup7.animate().alpha(0.0f).setDuration(120L).withEndAction(new RunnableC4750h(i16, pinHoverController3)).start();
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, 250L);
                }
            } else if (pinHoverController.f13581j) {
                if (pinHoverController.f13578g == null) {
                    pinHoverController.m6960b();
                }
                final int i13 = 0;
                postDelayed(new Runnable(this) { // from class: fj.i

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ PinHoverController.HoverHandler f23121b;

                    {
                        this.f23121b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i14;
                        int iMin;
                        int i15;
                        boolean z9;
                        int iMin2;
                        int i16 = i13;
                        PinHoverController.HoverHandler hoverHandler = this.f23121b;
                        int i17 = 0;
                        switch (i16) {
                            case 0:
                                PinHoverController pinHoverController2 = hoverHandler.f13590a;
                                Rect rect = pinHoverController2.f13580i;
                                Context context = pinHoverController2.f13572a;
                                ThumbnailView thumbnailView = pinHoverController2.f13573b;
                                if (pinHoverController2.f13578g == null) {
                                    pinHoverController2.m6960b();
                                }
                                ViewGroup viewGroup = pinHoverController2.f13578g;
                                AbstractC6405j.m14275c(viewGroup);
                                if (viewGroup.getParent() == null) {
                                    Resources resources = thumbnailView.getResources();
                                    int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.pin_hover_max_dimen);
                                    int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.pin_hover_min_height_dimen);
                                    int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.pin_hover_min_width_dimen);
                                    int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.pin_hover_menu_margin);
                                    int i18 = DeviceUtils.m6284I(thumbnailView.getContext(), WindowInsets.Type.statusBars(), false).top;
                                    int i19 = DeviceUtils.m6284I(thumbnailView.getContext(), WindowInsets.Type.navigationBars(), false).bottom;
                                    Point point = pinHoverController2.f13575d;
                                    int i110 = point.x;
                                    int i21 = point.y;
                                    Point framePosition = thumbnailView.getFramePosition();
                                    Rect frameRect = thumbnailView.getFrameRect();
                                    int iWidth = ((frameRect.width() - thumbnailView.getWidth()) / 2) + framePosition.x;
                                    int iHeight = ((frameRect.height() - thumbnailView.getHeight()) / 2) + framePosition.y;
                                    if (iWidth > 0) {
                                        pinHoverController2.f13584m = 1;
                                        if (iHeight > 0) {
                                            pinHoverController2.f13584m = 4;
                                        }
                                    } else {
                                        pinHoverController2.f13584m = 2;
                                        if (iHeight > 0) {
                                            pinHoverController2.f13584m = 3;
                                        }
                                    }
                                    ViewGroup viewGroup2 = pinHoverController2.f13578g;
                                    AbstractC6405j.m14275c(viewGroup2);
                                    ViewGroup viewGroup3 = (ViewGroup) viewGroup2.findViewById(R.id.pin_hover_content);
                                    if (i110 > i21) {
                                        i14 = (int) ((dimensionPixelSize / i110) * i21);
                                        if (i14 < dimensionPixelSize3) {
                                            GifSupportedImageView gifSupportedImageView = pinHoverController2.f13585n;
                                            AbstractC6405j.m14275c(gifSupportedImageView);
                                            gifSupportedImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                            viewGroup3.setBackground(context.getDrawable(R.drawable.pin_to_screen_hover_boundary_background_black));
                                            i14 = dimensionPixelSize3;
                                        } else {
                                            viewGroup3.setBackground(context.getDrawable(R.drawable.pin_to_screen_hover_boundary_background_transparent));
                                        }
                                    } else {
                                        int i22 = (int) ((dimensionPixelSize / i21) * i110);
                                        if (i22 < dimensionPixelSize2) {
                                            GifSupportedImageView gifSupportedImageView2 = pinHoverController2.f13585n;
                                            AbstractC6405j.m14275c(gifSupportedImageView2);
                                            gifSupportedImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                            viewGroup3.setBackground(context.getDrawable(R.drawable.pin_to_screen_hover_boundary_background_black));
                                            i14 = dimensionPixelSize;
                                            dimensionPixelSize = dimensionPixelSize2;
                                        } else {
                                            viewGroup3.setBackground(context.getDrawable(R.drawable.pin_to_screen_hover_boundary_background_transparent));
                                            i14 = dimensionPixelSize;
                                            dimensionPixelSize = i22;
                                        }
                                    }
                                    Point point2 = new Point(dimensionPixelSize, i14);
                                    int i23 = point2.x;
                                    int i24 = point2.y;
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i23, i24);
                                    Point framePosition2 = thumbnailView.getFramePosition();
                                    Rect frameRect2 = thumbnailView.getFrameRect();
                                    int i25 = pinHoverController2.f13584m;
                                    if (i25 == 1 || i25 == 4) {
                                        iMin = (framePosition2.x - dimensionPixelSize4) - i23;
                                    } else {
                                        iMin = frameRect2.width() + framePosition2.x + dimensionPixelSize4;
                                    }
                                    int i26 = dimensionPixelSize4 / 2;
                                    if (iMin < i26 || iMin + i23 + i26 > thumbnailView.getWidth()) {
                                        i15 = i23;
                                        iMin = (int) Math.min((int) Math.max(((frameRect2.width() - i23) / 2) + framePosition2.x, i26), (thumbnailView.getWidth() - i15) - i26);
                                        z9 = true;
                                    } else {
                                        i15 = i23;
                                        z9 = false;
                                    }
                                    if (z9) {
                                        iMin2 = frameRect2.height() + framePosition2.y + dimensionPixelSize4;
                                        int i27 = pinHoverController2.f13584m;
                                        if (i27 == 4 || i27 == 3) {
                                            iMin2 = (framePosition2.y - dimensionPixelSize4) - i24;
                                        }
                                    } else {
                                        iMin2 = (int) Math.min(framePosition2.y, thumbnailView.getHeight() - i24);
                                        int i28 = pinHoverController2.f13584m;
                                        if (i28 == 4 || i28 == 3) {
                                            double dHeight = (frameRect2.height() + framePosition2.y) - i24;
                                            double d11 = i18;
                                            iMin2 = (int) Math.max(dHeight, d11);
                                            if (iMin2 + i24 > thumbnailView.getHeight() - i19) {
                                                iMin2 = (int) Math.max((frameRect2.height() + framePosition2.y) - i24, d11);
                                            }
                                        }
                                    }
                                    if (thumbnailView.getLayoutDirection() == 0) {
                                        layoutParams.setMarginStart(iMin);
                                    } else {
                                        layoutParams.setMarginStart((DeviceUtils.m6342u(context).x - iMin) - i15);
                                    }
                                    layoutParams.topMargin = iMin2;
                                    if (thumbnailView.getLayoutDirection() == 0) {
                                        rect.set(layoutParams.getMarginStart(), layoutParams.topMargin, layoutParams.getMarginStart() + i15, layoutParams.topMargin + i24);
                                    } else {
                                        rect.set((DeviceUtils.m6342u(context).x - layoutParams.getMarginStart()) - i15, layoutParams.topMargin, DeviceUtils.m6342u(context).x - layoutParams.getMarginStart(), layoutParams.topMargin + i24);
                                    }
                                    ViewGroup viewGroup4 = pinHoverController2.f13578g;
                                    AbstractC6405j.m14275c(viewGroup4);
                                    viewGroup4.setAlpha(0.0f);
                                    ViewGroup viewGroup5 = pinHoverController2.f13578g;
                                    AbstractC6405j.m14275c(viewGroup5);
                                    viewGroup5.setOnHoverListener(pinHoverController2.f13588q);
                                    thumbnailView.addView(pinHoverController2.f13578g, layoutParams);
                                    ViewGroup viewGroup6 = pinHoverController2.f13578g;
                                    AbstractC6405j.m14275c(viewGroup6);
                                    viewGroup6.animate().alpha(1.0f).setDuration(120L).start();
                                    break;
                                }
                                break;
                            default:
                                PinHoverController pinHoverController3 = hoverHandler.f13590a;
                                if (pinHoverController3.f13578g != null) {
                                    pinHoverController3.f13580i.set(0, 0, 0, 0);
                                    ViewGroup viewGroup7 = pinHoverController3.f13578g;
                                    AbstractC6405j.m14275c(viewGroup7);
                                    viewGroup7.animate().alpha(0.0f).setDuration(120L).withEndAction(new RunnableC4750h(i17, pinHoverController3)).start();
                                    break;
                                }
                                break;
                        }
                    }
                }, 1000L);
            }
            super.handleMessage(msg);
        }
    }

    static {
        new Companion(0);
        f13571r = "PinHoverController";
    }

    public PinHoverController(Context context, ThumbnailView pinThumbnailView, String str, Point point, FloatingWindow$startCollapseAnimation$1 floatingWindow$startCollapseAnimation$1) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(pinThumbnailView, "pinThumbnailView");
        this.f13572a = context;
        this.f13573b = pinThumbnailView;
        this.f13574c = str;
        this.f13575d = point;
        this.f13576e = floatingWindow$startCollapseAnimation$1;
        PinLogger.f13827a.getClass();
        this.f13577f = PinLogger.Companion.m6994a(f13571r);
        Looper mainLooper = Looper.getMainLooper();
        AbstractC6405j.m14277e(mainLooper, "getMainLooper(...)");
        this.f13579h = new HoverHandler(this, mainLooper);
        this.f13580i = new Rect();
        this.f13586o = new ViewOnHoverListenerC4748f(0, this);
        this.f13587p = new ViewOnTouchListenerC0203o(5, this);
        this.f13588q = new ViewOnHoverListenerC4748f(1, this);
        this.f13582k = new GestureDetector(pinThumbnailView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.samsung.android.app.smartcapture.pinscreen.controller.PinHoverController.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e2) {
                AbstractC6405j.m14278f(e2, "e");
                View view = PinHoverController.this.f13583l;
                AbstractC6405j.m14275c(view);
                return view.performClick();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m6959a(boolean z9) {
        ThumbnailView thumbnailView = this.f13573b;
        thumbnailView.getThumbFrameView().setOnHoverListener(z9 ? this.f13586o : null);
        if (z9) {
            return;
        }
        thumbnailView.getThumbFrameView().semSetPointerIcon(2, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m6960b() {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.f13573b.getContext()).inflate(R.layout.pin_hover_layout, (ViewGroup) null);
        this.f13578g = viewGroup;
        AbstractC6405j.m14275c(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.pin_hover_content);
        ViewGroup viewGroup3 = this.f13578g;
        AbstractC6405j.m14275c(viewGroup3);
        GifSupportedImageView gifSupportedImageView = new GifSupportedImageView(viewGroup3.getContext(), this.f13574c);
        this.f13585n = gifSupportedImageView;
        gifSupportedImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        viewGroup2.addView(this.f13585n);
        ViewGroup viewGroup4 = this.f13578g;
        AbstractC6405j.m14275c(viewGroup4);
        viewGroup4.setOnHoverListener(this.f13588q);
        ViewGroup viewGroup5 = this.f13578g;
        AbstractC6405j.m14275c(viewGroup5);
        ViewOnTouchListenerC0203o viewOnTouchListenerC0203o = this.f13587p;
        viewGroup5.setOnTouchListener(viewOnTouchListenerC0203o);
        ViewOnHoverListenerC4748f viewOnHoverListenerC4748f = new ViewOnHoverListenerC4748f(2, this);
        ViewGroup viewGroup6 = this.f13578g;
        AbstractC6405j.m14275c(viewGroup6);
        View viewFindViewById = viewGroup6.findViewById(R.id.pin_hover_menu_save_button);
        final int i11 = 0;
        viewFindViewById.setOnClickListener(new View.OnClickListener(this) { // from class: fj.g

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ PinHoverController f23117b;

            {
                this.f23117b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View v5) {
                int i12 = i11;
                PinHoverController pinHoverController = this.f23117b;
                switch (i12) {
                    case 0:
                        String str = PinHoverController.f13571r;
                        AbstractC6405j.m14278f(v5, "v");
                        pinHoverController.f13576e.f13567a.f13553o.m6941d(v5);
                        break;
                    default:
                        String str2 = PinHoverController.f13571r;
                        AbstractC6405j.m14278f(v5, "v");
                        pinHoverController.f13576e.f13567a.f13553o.m6940c();
                        break;
                }
            }
        });
        viewFindViewById.setOnHoverListener(viewOnHoverListenerC4748f);
        viewFindViewById.setOnTouchListener(viewOnTouchListenerC0203o);
        ViewGroup viewGroup7 = this.f13578g;
        AbstractC6405j.m14275c(viewGroup7);
        View viewFindViewById2 = viewGroup7.findViewById(R.id.pin_hover_menu_close_button);
        final int i12 = 1;
        viewFindViewById2.setOnClickListener(new View.OnClickListener(this) { // from class: fj.g

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ PinHoverController f23117b;

            {
                this.f23117b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View v5) {
                int i13 = i12;
                PinHoverController pinHoverController = this.f23117b;
                switch (i13) {
                    case 0:
                        String str = PinHoverController.f13571r;
                        AbstractC6405j.m14278f(v5, "v");
                        pinHoverController.f13576e.f13567a.f13553o.m6941d(v5);
                        break;
                    default:
                        String str2 = PinHoverController.f13571r;
                        AbstractC6405j.m14278f(v5, "v");
                        pinHoverController.f13576e.f13567a.f13553o.m6940c();
                        break;
                }
            }
        });
        viewFindViewById2.setOnHoverListener(viewOnHoverListenerC4748f);
        viewFindViewById2.setOnTouchListener(viewOnTouchListenerC0203o);
    }

    /* JADX INFO: renamed from: c */
    public final void m6961c(View view, int i11) {
        AbstractC6405j.m14278f(view, "view");
        try {
            view.semSetPointerIcon(2, PointerIcon.getSystemIcon(this.f13573b.getContext(), i11));
        } catch (Resources.NotFoundException e2) {
            this.f13577f.mo6510b("setHoverPointerIcon: Could not change hover icon! " + e2, new Object[0]);
        }
    }
}
