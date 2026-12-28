package com.samsung.android.imagetranslation.data;

import android.content.Context;
import com.samsung.android.imagetranslation.LttEngineListener;

/* JADX INFO: loaded from: classes.dex */
public class Session {
    private Context context;
    private boolean isInpainterModuleEnabled;
    private LttEngineListener lttEngineListener;

    public Session(Context context, LttEngineListener lttEngineListener) {
        this.isInpainterModuleEnabled = true;
        this.context = context;
        this.lttEngineListener = lttEngineListener;
    }

    public Context getContext() {
        return this.context;
    }

    public LttEngineListener getLttEngineListener() {
        return this.lttEngineListener;
    }

    public boolean isInpainterModuleEnabled() {
        return this.isInpainterModuleEnabled;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public void setInpainterModuleEnabled(boolean z9) {
        this.isInpainterModuleEnabled = z9;
    }

    public void setLttEngineListener(LttEngineListener lttEngineListener) {
        this.lttEngineListener = lttEngineListener;
    }

    public Session(Context context, LttEngineListener lttEngineListener, boolean z9) {
        this.context = context;
        this.lttEngineListener = lttEngineListener;
        this.isInpainterModuleEnabled = z9;
    }
}
