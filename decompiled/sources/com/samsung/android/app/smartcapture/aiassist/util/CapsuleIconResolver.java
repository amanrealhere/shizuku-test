package com.samsung.android.app.smartcapture.aiassist.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionType;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7329l;
import p127eq.C4291c;
import p314n3.C7464a;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/CapsuleIconResolver;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapsuleIconResolver {

    /* JADX INFO: renamed from: a */
    public static final CapsuleIconResolver f12425a = new CapsuleIconResolver();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f12426b;

    /* JADX INFO: renamed from: c */
    public static final C6866o f12427c;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12428a;

        static {
            int[] iArr = new int[ActionType.values().length];
            try {
                iArr[ActionType.WALLET_COUPON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ActionType.WALLET_BOARDING_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ActionType.WALLET_MEMBERSHIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ActionType.MULTIMODAL_ADD_EVENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ActionType.MULTIMODAL_ADD_REMINDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ActionType.MULTIMODAL_MUSIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f12428a = iArr;
        }
    }

    static {
        Logger.f13199a.getClass();
        f12426b = Logger.Companion.m6513b("CapsuleIconResolver");
        f12427c = AbstractC11248pe.m20529b(new C4291c(3));
    }

    private CapsuleIconResolver() {
    }

    /* JADX INFO: renamed from: a */
    public static C7464a m6076a(Context context, Uri uri) {
        if (uri == null) {
            return null;
        }
        CommonUtil.f12429a.getClass();
        if (!uri.equals(CommonUtil.m6081b(R.drawable.ic_cir_scalendar))) {
            return null;
        }
        try {
            Drawable drawableSemGetApplicationIconForIconTray = context.getPackageManager().semGetApplicationIconForIconTray("com.samsung.android.calendar", 1);
            if (drawableSemGetApplicationIconForIconTray == null) {
                return null;
            }
            f12425a.getClass();
            return m6079d(context, drawableSemGetApplicationIconForIconTray);
        } catch (Exception e2) {
            Object[] objArr = new Object[0];
            LoggerBase loggerBase = f12426b;
            loggerBase.getClass();
            if (loggerBase.f13204b < 2) {
                return null;
            }
            loggerBase.mo6496f(2, e2, AbstractC10177l0.m19442h(loggerBase.f13205c, " Failed to load Samsung Calendar icon ", AbstractC7329l.m15671E(objArr, " ", null, null, null, 54)));
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Uri m6077b(Context context, ActionType actionType) {
        Integer numValueOf;
        AbstractC6405j.m14278f(actionType, "actionType");
        Rune.f13043a.getClass();
        if (Rune.m6398q()) {
            switch (WhenMappings.f12428a[actionType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    numValueOf = Integer.valueOf(R.drawable.ic_cir_swallet);
                    break;
                case 4:
                    Integer numValueOf2 = Integer.valueOf(R.drawable.ic_cir_add_event_chooser);
                    boolean z9 = false;
                    try {
                        z9 = context.getPackageManager().getApplicationInfo("com.samsung.android.calendar", 0).enabled;
                        break;
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                    numValueOf = !z9 ? numValueOf2 : Integer.valueOf(R.drawable.ic_cir_scalendar);
                    break;
                case 5:
                    numValueOf = Integer.valueOf(R.drawable.ic_cir_reminder);
                    break;
                case 6:
                    numValueOf = Integer.valueOf(R.drawable.ic_cir_spotify);
                    break;
                default:
                    numValueOf = null;
                    break;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                CommonUtil.f12429a.getClass();
                return CommonUtil.m6081b(iIntValue);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6078c(Uri uri) {
        return uri != null && ((List) f12427c.getValue()).contains(uri);
    }

    /* JADX INFO: renamed from: d */
    public static C7464a m6079d(Context context, Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        C7464a c7464a = new C7464a(context.getResources(), bitmapCreateBitmap);
        c7464a.f31244k = true;
        c7464a.f31243j = true;
        c7464a.f31240g = Math.min(c7464a.f31246m, c7464a.f31245l) / 2;
        Paint paint = c7464a.f31237d;
        paint.setShader(c7464a.f31238e);
        c7464a.invalidateSelf();
        paint.setAntiAlias(true);
        c7464a.invalidateSelf();
        return c7464a;
    }
}
