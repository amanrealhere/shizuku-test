package p449t;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: renamed from: t.d */
/* JADX INFO: loaded from: classes.dex */
public final class C9606d extends ContextWrapper {

    /* JADX INFO: renamed from: f */
    public static Configuration f39674f;

    /* JADX INFO: renamed from: a */
    public int f39675a;

    /* JADX INFO: renamed from: b */
    public Resources.Theme f39676b;

    /* JADX INFO: renamed from: c */
    public LayoutInflater f39677c;

    /* JADX INFO: renamed from: d */
    public Configuration f39678d;

    /* JADX INFO: renamed from: e */
    public Resources f39679e;

    public C9606d(Context context, int i11) {
        super(context);
        this.f39675a = i11;
    }

    /* JADX INFO: renamed from: a */
    public final void m18725a(Configuration configuration) {
        if (this.f39679e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f39678d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f39678d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* JADX INFO: renamed from: b */
    public final void m18726b() {
        if (this.f39676b == null) {
            this.f39676b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f39676b.setTo(theme);
            }
        }
        this.f39676b.applyStyle(this.f39675a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f39679e == null) {
            Configuration configuration = this.f39678d;
            if (configuration == null) {
                this.f39679e = super.getResources();
            } else {
                if (f39674f == null) {
                    Configuration configuration2 = new Configuration();
                    configuration2.fontScale = 0.0f;
                    f39674f = configuration2;
                }
                if (configuration.equals(f39674f)) {
                    this.f39679e = super.getResources();
                } else {
                    this.f39679e = createConfigurationContext(this.f39678d).getResources();
                }
            }
        }
        return this.f39679e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f39677c == null) {
            this.f39677c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f39677c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f39676b;
        if (theme != null) {
            return theme;
        }
        if (this.f39675a == 0) {
            this.f39675a = R.style.Theme_AppCompat_Light;
        }
        m18726b();
        return this.f39676b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i11) {
        if (this.f39675a != i11) {
            this.f39675a = i11;
            m18726b();
        }
    }
}
