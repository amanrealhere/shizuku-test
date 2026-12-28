package p228j;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.collection.LongSparseArray;
import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.lifecycle.AbstractC0568v0;
import fi.RunnableC4741b;
import java.util.ArrayList;
import p085d6.C3935a;
import p232j3.AbstractC6025b;
import p449t.AbstractC9604b;
import p449t.C9606d;
import p449t.C9611i;
import p449t.InterfaceC9603a;
import p474u9.AbstractC10266t6;
import p474u9.AbstractC10269u;
import p491v.AbstractC10503b4;
import p491v.C10513d2;
import p491v.C10596u;
import p522w9.AbstractC11094hb;

/* JADX INFO: renamed from: j.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC5956p extends AbstractActivityC0464l0 implements InterfaceC5958q {

    /* JADX INFO: renamed from: r2 */
    public LayoutInflaterFactory2C5937f0 f26745r2;

    public AbstractActivityC5956p() {
        this.f5216d.f20548b.m11372c("androidx:appcompat", new C3935a(this));
        m2979q(new C5954o(this));
    }

    /* JADX INFO: renamed from: A */
    public final void m13644A() {
        AbstractC0568v0.m1525j(getWindow().getDecorView(), this);
        AbstractC0568v0.m1526k(getWindow().getDecorView(), this);
        AbstractC10266t6.m19537b(getWindow().getDecorView(), this);
        AbstractC10269u.m19540a(getWindow().getDecorView(), this);
    }

    /* JADX INFO: renamed from: B */
    public boolean mo5028B() {
        Intent intentM13840a = AbstractC6025b.m13840a(this);
        if (intentM13840a == null) {
            return false;
        }
        if (!shouldUpRecreateTask(intentM13840a)) {
            navigateUpTo(intentM13840a);
            return true;
        }
        ArrayList arrayList = new ArrayList();
        Intent intentM13840a2 = AbstractC6025b.m13840a(this);
        if (intentM13840a2 == null) {
            intentM13840a2 = AbstractC6025b.m13840a(this);
        }
        if (intentM13840a2 != null) {
            ComponentName component = intentM13840a2.getComponent();
            if (component == null) {
                component = intentM13840a2.resolveActivity(getPackageManager());
            }
            int size = arrayList.size();
            try {
                Intent intentM13841b = AbstractC6025b.m13841b(this, component);
                while (intentM13841b != null) {
                    arrayList.add(size, intentM13841b);
                    intentM13841b = AbstractC6025b.m13841b(this, intentM13841b.getComponent());
                }
                arrayList.add(intentM13840a2);
            } catch (PackageManager.NameNotFoundException e2) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e2);
            }
        }
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        startActivities(intentArr, null);
        try {
            finishAffinity();
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m13645C(Toolbar toolbar) {
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) m13646y();
        if (layoutInflaterFactory2C5937f0.f26628H instanceof Activity) {
            layoutInflaterFactory2C5937f0.m13578A();
            AbstractC11094hb abstractC11094hb = layoutInflaterFactory2C5937f0.f26651Y;
            if (abstractC11094hb instanceof C5961r0) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            layoutInflaterFactory2C5937f0.f26652Z = null;
            if (abstractC11094hb != null) {
                abstractC11094hb.mo13629h();
            }
            layoutInflaterFactory2C5937f0.f26651Y = null;
            if (toolbar != null) {
                Object obj = layoutInflaterFactory2C5937f0.f26628H;
                C5951m0 c5951m0 = new C5951m0(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : layoutInflaterFactory2C5937f0.f26646V1, layoutInflaterFactory2C5937f0.f26640Q);
                layoutInflaterFactory2C5937f0.f26651Y = c5951m0;
                layoutInflaterFactory2C5937f0.f26640Q.f26562b = c5951m0.f26726c;
                toolbar.setBackInvokedCallbackEnabled(true);
                Window window = layoutInflaterFactory2C5937f0.f26635M;
                if (window != null) {
                    window.setCallback(layoutInflaterFactory2C5937f0.f26640Q);
                }
            } else {
                layoutInflaterFactory2C5937f0.f26640Q.f26562b = null;
            }
            layoutInflaterFactory2C5937f0.mo13590d();
        }
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m13644A();
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) m13646y();
        layoutInflaterFactory2C5937f0.m13606w();
        ((ViewGroup) layoutInflaterFactory2C5937f0.f26662q2.findViewById(R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C5937f0.f26640Q.m13573a(layoutInflaterFactory2C5937f0.f26635M.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x0106  */
    /* JADX WARN: Code duplicated, block: B:70:0x0115  */
    /* JADX WARN: Code duplicated, block: B:73:0x0124  */
    /* JADX WARN: Code duplicated, block: B:76:0x0133  */
    /* JADX WARN: Code duplicated, block: B:79:0x0142  */
    /* JADX WARN: Code duplicated, block: B:82:0x0151  */
    /* JADX WARN: Code duplicated, block: B:85:0x015c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0164  */
    /* JADX WARN: Code duplicated, block: B:91:0x016c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0174  */
    /* JADX WARN: Code duplicated, block: B:98:0x018b  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Configuration configuration;
        Configuration configuration2;
        C9606d c9606d;
        float f11;
        float f12;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        int i48;
        int i49;
        int i51;
        int i52;
        int i53;
        int i54;
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) m13646y();
        int i55 = 1;
        layoutInflaterFactory2C5937f0.f26625E2 = true;
        int i56 = layoutInflaterFactory2C5937f0.f26630I2;
        if (i56 == -100) {
            i56 = AbstractC5964u.f26785b;
        }
        int iM13580C = layoutInflaterFactory2C5937f0.m13580C(context, i56);
        if (AbstractC5964u.m13671e(context) && AbstractC5964u.m13671e(context) && !AbstractC5964u.f26787d) {
            AbstractC5964u.f26784a.execute(new RunnableC4741b(context, i55));
        }
        Configuration configuration3 = null;
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(LayoutInflaterFactory2C5937f0.m13577t(context, iM13580C, null, false));
            } catch (IllegalStateException unused) {
                if (context instanceof C9606d) {
                    try {
                        ((C9606d) context).m18725a(LayoutInflaterFactory2C5937f0.m13577t(context, iM13580C, null, false));
                    } catch (IllegalStateException unused2) {
                        if (LayoutInflaterFactory2C5937f0.f26617a3) {
                            Configuration configuration4 = new Configuration();
                            configuration4.uiMode = -1;
                            configuration4.fontScale = 0.0f;
                            configuration = context.createConfigurationContext(configuration4).getResources().getConfiguration();
                            configuration2 = context.getResources().getConfiguration();
                            configuration.uiMode = configuration2.uiMode;
                            if (!configuration.equals(configuration2)) {
                                configuration3 = new Configuration();
                                configuration3.fontScale = 0.0f;
                                if (configuration.diff(configuration2) != 0) {
                                    f11 = configuration.fontScale;
                                    f12 = configuration2.fontScale;
                                    if (f11 != f12) {
                                        configuration3.fontScale = f12;
                                    }
                                    i11 = configuration.mcc;
                                    i12 = configuration2.mcc;
                                    if (i11 != i12) {
                                        configuration3.mcc = i12;
                                    }
                                    i13 = configuration.mnc;
                                    i14 = configuration2.mnc;
                                    if (i13 != i14) {
                                        configuration3.mnc = i14;
                                    }
                                    AbstractC5969z.m13675a(configuration, configuration2, configuration3);
                                    i15 = configuration.touchscreen;
                                    i16 = configuration2.touchscreen;
                                    if (i15 != i16) {
                                        configuration3.touchscreen = i16;
                                    }
                                    i17 = configuration.keyboard;
                                    i18 = configuration2.keyboard;
                                    if (i17 != i18) {
                                        configuration3.keyboard = i18;
                                    }
                                    i19 = configuration.keyboardHidden;
                                    i21 = configuration2.keyboardHidden;
                                    if (i19 != i21) {
                                        configuration3.keyboardHidden = i21;
                                    }
                                    i22 = configuration.navigation;
                                    i23 = configuration2.navigation;
                                    if (i22 != i23) {
                                        configuration3.navigation = i23;
                                    }
                                    i24 = configuration.navigationHidden;
                                    i25 = configuration2.navigationHidden;
                                    if (i24 != i25) {
                                        configuration3.navigationHidden = i25;
                                    }
                                    i26 = configuration.orientation;
                                    i27 = configuration2.orientation;
                                    if (i26 != i27) {
                                        configuration3.orientation = i27;
                                    }
                                    i28 = configuration.screenLayout & 15;
                                    i29 = configuration2.screenLayout & 15;
                                    if (i28 != i29) {
                                        configuration3.screenLayout |= i29;
                                    }
                                    i31 = configuration.screenLayout & 192;
                                    i32 = configuration2.screenLayout & 192;
                                    if (i31 != i32) {
                                        configuration3.screenLayout |= i32;
                                    }
                                    i33 = configuration.screenLayout & 48;
                                    i34 = configuration2.screenLayout & 48;
                                    if (i33 != i34) {
                                        configuration3.screenLayout |= i34;
                                    }
                                    i35 = configuration.screenLayout & 768;
                                    i36 = configuration2.screenLayout & 768;
                                    if (i35 != i36) {
                                        configuration3.screenLayout |= i36;
                                    }
                                    i37 = configuration.colorMode & 3;
                                    i38 = configuration2.colorMode & 3;
                                    if (i37 != i38) {
                                        configuration3.colorMode |= i38;
                                    }
                                    i39 = configuration.colorMode & 12;
                                    i41 = configuration2.colorMode & 12;
                                    if (i39 != i41) {
                                        configuration3.colorMode |= i41;
                                    }
                                    i42 = configuration.uiMode & 15;
                                    i43 = configuration2.uiMode & 15;
                                    if (i42 != i43) {
                                        configuration3.uiMode |= i43;
                                    }
                                    i44 = configuration.uiMode & 48;
                                    i45 = configuration2.uiMode & 48;
                                    if (i44 != i45) {
                                        configuration3.uiMode |= i45;
                                    }
                                    i46 = configuration.screenWidthDp;
                                    i47 = configuration2.screenWidthDp;
                                    if (i46 != i47) {
                                        configuration3.screenWidthDp = i47;
                                    }
                                    i48 = configuration.screenHeightDp;
                                    i49 = configuration2.screenHeightDp;
                                    if (i48 != i49) {
                                        configuration3.screenHeightDp = i49;
                                    }
                                    i51 = configuration.smallestScreenWidthDp;
                                    i52 = configuration2.smallestScreenWidthDp;
                                    if (i51 != i52) {
                                        configuration3.smallestScreenWidthDp = i52;
                                    }
                                    i53 = configuration.densityDpi;
                                    i54 = configuration2.densityDpi;
                                    if (i53 != i54) {
                                        configuration3.densityDpi = i54;
                                    }
                                }
                            }
                            Configuration configurationM13577t = LayoutInflaterFactory2C5937f0.m13577t(context, iM13580C, configuration3, true);
                            c9606d = new C9606d(context, com.samsung.android.app.smartcapture.R.style.Theme_AppCompat_Empty);
                            c9606d.m18725a(configurationM13577t);
                            try {
                                if (context.getTheme() != null) {
                                    c9606d.getTheme().rebase();
                                }
                            } catch (NullPointerException unused3) {
                            }
                            context = c9606d;
                        }
                    }
                } else if (LayoutInflaterFactory2C5937f0.f26617a3) {
                    Configuration configuration5 = new Configuration();
                    configuration5.uiMode = -1;
                    configuration5.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration5).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (!configuration.equals(configuration2)) {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f11 = configuration.fontScale;
                            f12 = configuration2.fontScale;
                            if (f11 != f12) {
                                configuration3.fontScale = f12;
                            }
                            i11 = configuration.mcc;
                            i12 = configuration2.mcc;
                            if (i11 != i12) {
                                configuration3.mcc = i12;
                            }
                            i13 = configuration.mnc;
                            i14 = configuration2.mnc;
                            if (i13 != i14) {
                                configuration3.mnc = i14;
                            }
                            AbstractC5969z.m13675a(configuration, configuration2, configuration3);
                            i15 = configuration.touchscreen;
                            i16 = configuration2.touchscreen;
                            if (i15 != i16) {
                                configuration3.touchscreen = i16;
                            }
                            i17 = configuration.keyboard;
                            i18 = configuration2.keyboard;
                            if (i17 != i18) {
                                configuration3.keyboard = i18;
                            }
                            i19 = configuration.keyboardHidden;
                            i21 = configuration2.keyboardHidden;
                            if (i19 != i21) {
                                configuration3.keyboardHidden = i21;
                            }
                            i22 = configuration.navigation;
                            i23 = configuration2.navigation;
                            if (i22 != i23) {
                                configuration3.navigation = i23;
                            }
                            i24 = configuration.navigationHidden;
                            i25 = configuration2.navigationHidden;
                            if (i24 != i25) {
                                configuration3.navigationHidden = i25;
                            }
                            i26 = configuration.orientation;
                            i27 = configuration2.orientation;
                            if (i26 != i27) {
                                configuration3.orientation = i27;
                            }
                            i28 = configuration.screenLayout & 15;
                            i29 = configuration2.screenLayout & 15;
                            if (i28 != i29) {
                                configuration3.screenLayout |= i29;
                            }
                            i31 = configuration.screenLayout & 192;
                            i32 = configuration2.screenLayout & 192;
                            if (i31 != i32) {
                                configuration3.screenLayout |= i32;
                            }
                            i33 = configuration.screenLayout & 48;
                            i34 = configuration2.screenLayout & 48;
                            if (i33 != i34) {
                                configuration3.screenLayout |= i34;
                            }
                            i35 = configuration.screenLayout & 768;
                            i36 = configuration2.screenLayout & 768;
                            if (i35 != i36) {
                                configuration3.screenLayout |= i36;
                            }
                            i37 = configuration.colorMode & 3;
                            i38 = configuration2.colorMode & 3;
                            if (i37 != i38) {
                                configuration3.colorMode |= i38;
                            }
                            i39 = configuration.colorMode & 12;
                            i41 = configuration2.colorMode & 12;
                            if (i39 != i41) {
                                configuration3.colorMode |= i41;
                            }
                            i42 = configuration.uiMode & 15;
                            i43 = configuration2.uiMode & 15;
                            if (i42 != i43) {
                                configuration3.uiMode |= i43;
                            }
                            i44 = configuration.uiMode & 48;
                            i45 = configuration2.uiMode & 48;
                            if (i44 != i45) {
                                configuration3.uiMode |= i45;
                            }
                            i46 = configuration.screenWidthDp;
                            i47 = configuration2.screenWidthDp;
                            if (i46 != i47) {
                                configuration3.screenWidthDp = i47;
                            }
                            i48 = configuration.screenHeightDp;
                            i49 = configuration2.screenHeightDp;
                            if (i48 != i49) {
                                configuration3.screenHeightDp = i49;
                            }
                            i51 = configuration.smallestScreenWidthDp;
                            i52 = configuration2.smallestScreenWidthDp;
                            if (i51 != i52) {
                                configuration3.smallestScreenWidthDp = i52;
                            }
                            i53 = configuration.densityDpi;
                            i54 = configuration2.densityDpi;
                            if (i53 != i54) {
                                configuration3.densityDpi = i54;
                            }
                        }
                    }
                    Configuration configurationM13577t2 = LayoutInflaterFactory2C5937f0.m13577t(context, iM13580C, configuration3, true);
                    c9606d = new C9606d(context, com.samsung.android.app.smartcapture.R.style.Theme_AppCompat_Empty);
                    c9606d.m18725a(configurationM13577t2);
                    if (context.getTheme() != null) {
                        c9606d.getTheme().rebase();
                    }
                    context = c9606d;
                }
            }
        } else if (context instanceof C9606d) {
            ((C9606d) context).m18725a(LayoutInflaterFactory2C5937f0.m13577t(context, iM13580C, null, false));
        } else if (LayoutInflaterFactory2C5937f0.f26617a3) {
            Configuration configuration6 = new Configuration();
            configuration6.uiMode = -1;
            configuration6.fontScale = 0.0f;
            configuration = context.createConfigurationContext(configuration6).getResources().getConfiguration();
            configuration2 = context.getResources().getConfiguration();
            configuration.uiMode = configuration2.uiMode;
            if (!configuration.equals(configuration2)) {
                configuration3 = new Configuration();
                configuration3.fontScale = 0.0f;
                if (configuration.diff(configuration2) != 0) {
                    f11 = configuration.fontScale;
                    f12 = configuration2.fontScale;
                    if (f11 != f12) {
                        configuration3.fontScale = f12;
                    }
                    i11 = configuration.mcc;
                    i12 = configuration2.mcc;
                    if (i11 != i12) {
                        configuration3.mcc = i12;
                    }
                    i13 = configuration.mnc;
                    i14 = configuration2.mnc;
                    if (i13 != i14) {
                        configuration3.mnc = i14;
                    }
                    AbstractC5969z.m13675a(configuration, configuration2, configuration3);
                    i15 = configuration.touchscreen;
                    i16 = configuration2.touchscreen;
                    if (i15 != i16) {
                        configuration3.touchscreen = i16;
                    }
                    i17 = configuration.keyboard;
                    i18 = configuration2.keyboard;
                    if (i17 != i18) {
                        configuration3.keyboard = i18;
                    }
                    i19 = configuration.keyboardHidden;
                    i21 = configuration2.keyboardHidden;
                    if (i19 != i21) {
                        configuration3.keyboardHidden = i21;
                    }
                    i22 = configuration.navigation;
                    i23 = configuration2.navigation;
                    if (i22 != i23) {
                        configuration3.navigation = i23;
                    }
                    i24 = configuration.navigationHidden;
                    i25 = configuration2.navigationHidden;
                    if (i24 != i25) {
                        configuration3.navigationHidden = i25;
                    }
                    i26 = configuration.orientation;
                    i27 = configuration2.orientation;
                    if (i26 != i27) {
                        configuration3.orientation = i27;
                    }
                    i28 = configuration.screenLayout & 15;
                    i29 = configuration2.screenLayout & 15;
                    if (i28 != i29) {
                        configuration3.screenLayout |= i29;
                    }
                    i31 = configuration.screenLayout & 192;
                    i32 = configuration2.screenLayout & 192;
                    if (i31 != i32) {
                        configuration3.screenLayout |= i32;
                    }
                    i33 = configuration.screenLayout & 48;
                    i34 = configuration2.screenLayout & 48;
                    if (i33 != i34) {
                        configuration3.screenLayout |= i34;
                    }
                    i35 = configuration.screenLayout & 768;
                    i36 = configuration2.screenLayout & 768;
                    if (i35 != i36) {
                        configuration3.screenLayout |= i36;
                    }
                    i37 = configuration.colorMode & 3;
                    i38 = configuration2.colorMode & 3;
                    if (i37 != i38) {
                        configuration3.colorMode |= i38;
                    }
                    i39 = configuration.colorMode & 12;
                    i41 = configuration2.colorMode & 12;
                    if (i39 != i41) {
                        configuration3.colorMode |= i41;
                    }
                    i42 = configuration.uiMode & 15;
                    i43 = configuration2.uiMode & 15;
                    if (i42 != i43) {
                        configuration3.uiMode |= i43;
                    }
                    i44 = configuration.uiMode & 48;
                    i45 = configuration2.uiMode & 48;
                    if (i44 != i45) {
                        configuration3.uiMode |= i45;
                    }
                    i46 = configuration.screenWidthDp;
                    i47 = configuration2.screenWidthDp;
                    if (i46 != i47) {
                        configuration3.screenWidthDp = i47;
                    }
                    i48 = configuration.screenHeightDp;
                    i49 = configuration2.screenHeightDp;
                    if (i48 != i49) {
                        configuration3.screenHeightDp = i49;
                    }
                    i51 = configuration.smallestScreenWidthDp;
                    i52 = configuration2.smallestScreenWidthDp;
                    if (i51 != i52) {
                        configuration3.smallestScreenWidthDp = i52;
                    }
                    i53 = configuration.densityDpi;
                    i54 = configuration2.densityDpi;
                    if (i53 != i54) {
                        configuration3.densityDpi = i54;
                    }
                }
            }
            Configuration configurationM13577t3 = LayoutInflaterFactory2C5937f0.m13577t(context, iM13580C, configuration3, true);
            c9606d = new C9606d(context, com.samsung.android.app.smartcapture.R.style.Theme_AppCompat_Empty);
            c9606d.m18725a(configurationM13577t3);
            if (context.getTheme() != null) {
                c9606d.getTheme().rebase();
            }
            context = c9606d;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        AbstractC11094hb abstractC11094hbM13647z = m13647z();
        if (getWindow().hasFeature(0)) {
            if (abstractC11094hbM13647z == null || !abstractC11094hbM13647z.mo13622a()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC11094hb abstractC11094hbM13647z = m13647z();
        if (keyCode == 82 && abstractC11094hbM13647z != null && abstractC11094hbM13647z.mo13631j(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public final View findViewById(int i11) {
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) m13646y();
        layoutInflaterFactory2C5937f0.m13606w();
        return layoutInflaterFactory2C5937f0.f26635M.findViewById(i11);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) m13646y();
        if (layoutInflaterFactory2C5937f0.f26652Z == null) {
            layoutInflaterFactory2C5937f0.m13578A();
            AbstractC11094hb abstractC11094hb = layoutInflaterFactory2C5937f0.f26651Y;
            layoutInflaterFactory2C5937f0.f26652Z = new C9611i(abstractC11094hb != null ? abstractC11094hb.mo13626e() : layoutInflaterFactory2C5937f0.f26633L);
        }
        return layoutInflaterFactory2C5937f0.f26652Z;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i11 = AbstractC10503b4.f42021a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        m13646y().mo13590d();
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) m13646y();
        if (layoutInflaterFactory2C5937f0.f26667v2 && layoutInflaterFactory2C5937f0.f26661p2) {
            layoutInflaterFactory2C5937f0.m13578A();
            AbstractC11094hb abstractC11094hb = layoutInflaterFactory2C5937f0.f26651Y;
            if (abstractC11094hb != null) {
                abstractC11094hb.mo13628g();
            }
        }
        C10596u c10596uM19902a = C10596u.m19902a();
        Context context = layoutInflaterFactory2C5937f0.f26633L;
        synchronized (c10596uM19902a) {
            C10513d2 c10513d2 = c10596uM19902a.f42337a;
            synchronized (c10513d2) {
                LongSparseArray longSparseArray = (LongSparseArray) c10513d2.f42038a.get(context);
                if (longSparseArray != null) {
                    longSparseArray.clear();
                }
            }
        }
        layoutInflaterFactory2C5937f0.f26629H2 = new Configuration(layoutInflaterFactory2C5937f0.f26633L.getResources().getConfiguration());
        layoutInflaterFactory2C5937f0.m13599o(false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m13646y().mo13592g();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i11, MenuItem menuItem) {
        if (super.onMenuItemSelected(i11, menuItem)) {
            return true;
        }
        AbstractC11094hb abstractC11094hbM13647z = m13647z();
        if (menuItem.getItemId() != 16908332 || abstractC11094hbM13647z == null || (abstractC11094hbM13647z.mo13625d() & 4) == 0) {
            return false;
        }
        return mo5028B();
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((LayoutInflaterFactory2C5937f0) m13646y()).m13606w();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) m13646y();
        layoutInflaterFactory2C5937f0.m13578A();
        AbstractC11094hb abstractC11094hb = layoutInflaterFactory2C5937f0.f26651Y;
        if (abstractC11094hb != null) {
            abstractC11094hb.mo13635n(true);
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public void onStart() {
        super.onStart();
        ((LayoutInflaterFactory2C5937f0) m13646y()).m13599o(true);
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public void onStop() {
        super.onStop();
        m13646y().mo13593h();
    }

    @Override // p228j.InterfaceC5958q
    public final void onSupportActionModeFinished(AbstractC9604b abstractC9604b) {
    }

    @Override // p228j.InterfaceC5958q
    public final void onSupportActionModeStarted(AbstractC9604b abstractC9604b) {
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i11) {
        super.onTitleChanged(charSequence, i11);
        m13646y().mo13598n(charSequence);
    }

    @Override // p228j.InterfaceC5958q
    public final AbstractC9604b onWindowStartingSupportActionMode(InterfaceC9603a interfaceC9603a) {
        return null;
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        AbstractC11094hb abstractC11094hbM13647z = m13647z();
        if (getWindow().hasFeature(0)) {
            if (abstractC11094hbM13647z == null || !abstractC11094hbM13647z.mo13632k()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity
    public final void setContentView(int i11) {
        m13644A();
        m13646y().mo13595k(i11);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i11) {
        super.setTheme(i11);
        ((LayoutInflaterFactory2C5937f0) m13646y()).f26631J2 = i11;
    }

    /* JADX INFO: renamed from: y */
    public final AbstractC5964u m13646y() {
        if (this.f26745r2 == null) {
            ExecutorC5963t executorC5963t = AbstractC5964u.f26784a;
            this.f26745r2 = new LayoutInflaterFactory2C5937f0(this, null, this, this);
        }
        return this.f26745r2;
    }

    /* JADX INFO: renamed from: z */
    public final AbstractC11094hb m13647z() {
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) m13646y();
        layoutInflaterFactory2C5937f0.m13578A();
        return layoutInflaterFactory2C5937f0.f26651Y;
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity
    public void setContentView(View view) {
        m13644A();
        m13646y().mo13596l(view);
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m13644A();
        m13646y().mo13597m(view, layoutParams);
    }
}
