package com.samsung.android.lvmmanager.utils.logger;

import com.samsung.android.lvmmanager.utils.LogFilter;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class LogItemTemplate {
    private static final String TAG = "LogItemTemplate";
    protected final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
    protected NumberFormat numberFormat = NumberFormat.getNumberInstance(Locale.US);
    protected boolean visible = true;

    private boolean getVisibility() {
        return this.visible;
    }

    public StringBuilder build(StringBuilder builder) {
        try {
            if (!getVisibility()) {
                return builder;
            }
            if (getParams() == null) {
                LogFilter.m8459e(TAG, "null params are not allowed");
                return builder;
            }
            if (getParams().length == getParamCount()) {
                builder.append(new Formatter(Locale.US).format(getFormat(), getParams()).toString());
                return builder;
            }
            Locale locale = Locale.US;
            LogFilter.m8459e(TAG, "wrong param count. expected " + getParamCount() + ", input " + getParams().length);
            return builder;
        } catch (Exception e2) {
            LogFilter.m8459e(TAG, e2.getMessage());
            return builder;
        }
    }

    public abstract String getFormat();

    public abstract int getParamCount();

    public abstract Object[] getParams();

    public abstract void interpretParams(Object... params);

    public LogItemTemplate setParams(Object... params) {
        try {
            if (params == null) {
                LogFilter.m8459e(TAG, "null param is not allowed");
                return this;
            }
            if (params.length == getParamCount()) {
                interpretParams(params);
                return this;
            }
            Locale locale = Locale.US;
            LogFilter.m8459e(TAG, "wrong param count. expected " + getParamCount() + ", input " + params.length);
            return this;
        } catch (Exception e2) {
            LogFilter.m8459e(TAG, e2.getMessage());
            return this;
        }
    }

    public void setVisibility(boolean visible) {
        this.visible = visible;
    }
}
