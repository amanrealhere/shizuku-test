package com.samsung.android.app.sdk.deepsky.barcode.action.abstraction;

import android.content.Context;
import android.content.Intent;
import com.samsung.android.app.sdk.deepsky.barcode.logger.LibLogger;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0003H\u0016R\u0014\u0010\u0006\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", StateHandler.KEY_APP_STATE, StateHandler.ACTION_GET_APP_STATE, "()Landroid/content/Context;", "getTitleId", "", "getIntent", "Landroid/content/Intent;", "getActionId", "", "getTag", "execute", "", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class Action {
    private final Context appContext;

    public Action(Context context) {
        AbstractC6405j.m14278f(context, "context");
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
    }

    public boolean execute() {
        Object objM20541a;
        try {
            this.appContext.startActivity(getIntent());
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            return true;
        }
        LibLogger.m5207i(getTag(), "execute failure " + thM14262a.getMessage());
        return false;
    }

    public abstract String getActionId();

    public final Context getAppContext() {
        return this.appContext;
    }

    public abstract Intent getIntent();

    public String getTag() {
        return "Action";
    }

    public abstract int getTitleId();

    public boolean execute(Context context) {
        Object objM20541a;
        AbstractC6405j.m14278f(context, "context");
        try {
            context.startActivity(getIntent());
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            return true;
        }
        LibLogger.m5207i(getTag(), "execute failure " + thM14262a.getMessage());
        return false;
    }
}
