package com.samsung.android.app.smartcapture.screenshot.assistcontent;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.google.gson.JsonElement;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p578y9.AbstractC12634sf;
import p610zc.C13113q;
import p610zc.C13114r;
import p610zc.C13115s;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/assistcontent/AssistContentUpdateReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Companion", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AssistContentUpdateReceiver extends BroadcastReceiver {

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/assistcontent/AssistContentUpdateReceiver$Companion;", "", "<init>", "()V", "ACTION_PENDING_UPDATE", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(intent, "intent");
        if ("com.samsung.android.app.smartcapture.PENDING_UPDATE".equals(intent.getAction())) {
            AssistContentUpdater.f14853a.getClass();
            String stringExtra = intent.getStringExtra("updateId");
            if (stringExtra == null) {
                Log.m6504d("AssistContentUpdater", "update id null");
                return;
            }
            String stringExtra2 = intent.getStringExtra("url");
            SharedPreferences sharedPreferences = context.getSharedPreferences("assist_content_url_update", 0);
            AbstractC6405j.m14275c(sharedPreferences);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            String string = sharedPreferences.getString(stringExtra, null);
            C13113q c13113q = new C13113q();
            if (string != null) {
                Log.m6504d("AssistContentUpdater", "IPC already called");
                try {
                    JsonElement jsonElementM22163c = AbstractC12634sf.m22163c(string);
                    if (jsonElementM22163c instanceof C13113q) {
                        C13113q c13113qM3825q = jsonElementM22163c.m3825q();
                        if (c13113qM3825q.m22587A("url") != null) {
                            Log.m6502b("AssistContentUpdater", "Unexpected duplicate intent");
                        } else {
                            JsonElement jsonElementM22587A = c13113qM3825q.m22587A("filePath");
                            if (jsonElementM22587A != null && (jsonElementM22587A instanceof C13115s) && (jsonElementM22587A.m3826r().f48319a instanceof String)) {
                                String strMo3828t = jsonElementM22587A.mo3828t();
                                if (MediaUtils.m6433c(context, strMo3828t) == -1) {
                                    Log.m6501a("AssistContentUpdater", "File not saved");
                                    if (stringExtra2 == null) {
                                        stringExtra2 = "null";
                                    }
                                    editorEdit.putString(strMo3828t, stringExtra2);
                                } else {
                                    Log.m6501a("AssistContentUpdater", "Update url to secmp");
                                    MediaUtils.m6439i(context, strMo3828t, stringExtra2);
                                }
                                editorEdit.remove(stringExtra);
                            } else {
                                Log.m6502b("AssistContentUpdater", "Invalid pending update file path");
                            }
                        }
                    } else {
                        Log.m6502b("AssistContentUpdater", "Invalid pending update state");
                    }
                } catch (C13114r unused) {
                    Log.m6502b("AssistContentUpdater", "Invalid pending update JSON");
                }
            } else {
                if (stringExtra2 == null) {
                    stringExtra2 = "null";
                }
                c13113q.m22593y("url", stringExtra2);
                editorEdit.putString(stringExtra, c13113q.toString());
                Log.m6504d("AssistContentUpdater", "IPC not called");
            }
            editorEdit.apply();
        }
    }
}
