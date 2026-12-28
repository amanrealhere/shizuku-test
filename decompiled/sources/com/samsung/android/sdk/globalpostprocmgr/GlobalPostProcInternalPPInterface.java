package com.samsung.android.sdk.globalpostprocmgr;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Pair;
import com.samsung.android.sdk.globalpostprocmgr.util.Log;
import java.util.ArrayList;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class GlobalPostProcInternalPPInterface {
    public static final String SPLIT_REGEX = ",";
    private static final String TAG = "GlobalPostProcInternalPPInterface";
    private Context mContext;

    public static class SingletonHelper {
        private static final GlobalPostProcInternalPPInterface INSTANCE = new GlobalPostProcInternalPPInterface(0);

        private SingletonHelper() {
        }
    }

    public /* synthetic */ GlobalPostProcInternalPPInterface(int i11) {
        this();
    }

    public static synchronized GlobalPostProcInternalPPInterface getInstance() {
        return SingletonHelper.INSTANCE;
    }

    public int deletePipeline(Context context, long j11) {
        if (context == null) {
            Log.m8546e(TAG, "Context is null", new Object[0]);
            return -1;
        }
        try {
            return context.getContentResolver().delete(IGPPDBInterface.PIPELINE_TABLE_URI, "_id=?", new String[]{String.valueOf(j11)});
        } catch (Exception e2) {
            Log.m8546e(TAG, AbstractC10177l0.m19440f(e2, "Delete Pipelines Error: "), new Object[0]);
            return 0;
        }
    }

    public Pair<String, String> getPipelineInfo(Context context, String str) {
        Pair<String, String> pair;
        if (context == null) {
            return null;
        }
        Cursor cursorQuery = context.getContentResolver().query(IGPPDBInterface.PIPELINE_TABLE_URI, null, "name=?", new String[]{str}, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                    do {
                        pair = new Pair<>(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("name")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(IGPPDBInterface.IPipelineColumns.FIELD_PIPELINE_LIST)));
                    } while (cursorQuery.moveToNext());
                    cursorQuery.close();
                    return pair;
                }
            } catch (Throwable th2) {
                if (cursorQuery == null) {
                    throw th2;
                }
                try {
                    cursorQuery.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        }
        Log.m8546e(TAG, "Cursor is Empty", new Object[0]);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public ArrayList<PPPipelineData> getPipelineList(Context context) {
        if (context == null) {
            return null;
        }
        ArrayList<PPPipelineData> arrayList = new ArrayList<>();
        Cursor cursorQuery = context.getContentResolver().query(IGPPDBInterface.PIPELINE_TABLE_URI, null, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                    do {
                        arrayList.add(new PPPipelineData(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("name")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(IGPPDBInterface.IPipelineColumns.FIELD_PIPELINE_LIST)), cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("priority")), cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("version")), cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("update_time"))));
                    } while (cursorQuery.moveToNext());
                    cursorQuery.close();
                    return arrayList;
                }
            } catch (Throwable th2) {
                if (cursorQuery == null) {
                    throw th2;
                }
                try {
                    cursorQuery.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        }
        Log.m8546e(TAG, "Cursor is Empty", new Object[0]);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    public ArrayList<PPPluginData> getPluginList(Context context) {
        if (context == null) {
            return null;
        }
        ArrayList<PPPluginData> arrayList = new ArrayList<>();
        Cursor cursorQuery = context.getContentResolver().query(IGPPDBInterface.PLUGIN_TABLE_URI, null, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                    do {
                        arrayList.add(new PPPluginData(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("name")), cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("type")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("description")), cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("version")), cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("update_time"))));
                    } while (cursorQuery.moveToNext());
                    cursorQuery.close();
                    return arrayList;
                }
            } catch (Throwable th2) {
                if (cursorQuery == null) {
                    throw th2;
                }
                try {
                    cursorQuery.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        }
        Log.m8546e(TAG, "Cursor is Empty", new Object[0]);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    public ArrayList<PPRequestQueueData> getRequestQueueList(Context context, int i11) {
        if (context == null) {
            return null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        ArrayList<PPRequestQueueData> arrayList = new ArrayList<>();
        Cursor cursorQuery = contentResolver.query(IGPPDBInterface.REQUEST_QUEUE_TABLE_URI, null, "status=?", new String[]{String.valueOf(i11)}, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                    do {
                        arrayList.add(new PPRequestQueueData(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_PIPELINE_NAME)), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_FILE_PATH)), cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("sec_media_id")), cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("media_id")), cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("priority")), cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_DATETIME)), cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS)), cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("update_time"))));
                    } while (cursorQuery.moveToNext());
                    cursorQuery.close();
                    return arrayList;
                }
            } catch (Throwable th2) {
                if (cursorQuery == null) {
                    throw th2;
                }
                try {
                    cursorQuery.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        }
        Log.m8546e(TAG, "Cursor is Empty", new Object[0]);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    public boolean insertPipeline(Context context, String str, String str2) {
        if (getPipelineInfo(context, str) == null) {
            return insertPipeline(context, new PPPipelineData(str, str2, 1, 1L, System.currentTimeMillis())) != null;
        }
        Log.m8546e(TAG, "Pipeline is already Exist", new Object[0]);
        return false;
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public boolean updatePipeline(Context context, String str, String str2) {
        if (getPipelineInfo(context, str) == null) {
            Log.m8546e(TAG, "Pipeline is Not Exist", new Object[0]);
            return false;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            String[] strArr = {str};
            ContentValues contentValue = new PPPipelineData(str, str2, 1, 1L, System.currentTimeMillis()).getContentValue();
            contentValue.remove("_id");
            contentValue.remove("name");
            return contentResolver.update(IGPPDBInterface.PIPELINE_TABLE_URI, contentValue, "name=?", strArr) > 0;
        } catch (Exception e2) {
            Log.m8546e(TAG, AbstractC10177l0.m19440f(e2, "Update Pipelines Error: "), new Object[0]);
            return false;
        }
    }

    private GlobalPostProcInternalPPInterface() {
    }

    public Uri insertPipeline(Context context, PPPipelineData pPPipelineData) {
        if (context != null && pPPipelineData != null) {
            ContentResolver contentResolver = context.getContentResolver();
            try {
                ContentValues contentValue = pPPipelineData.getContentValue();
                contentValue.remove("_id");
                Log.m8546e(TAG, "Insert: " + contentValue, new Object[0]);
                return contentResolver.insert(IGPPDBInterface.PIPELINE_TABLE_URI, contentValue);
            } catch (Exception e2) {
                Log.m8546e(TAG, AbstractC10177l0.m19440f(e2, "Insert Pipeline Error: "), new Object[0]);
                return null;
            }
        }
        Log.m8546e(TAG, "Pipeline Data is null", new Object[0]);
        return null;
    }

    public boolean deletePipeline(Context context, String str) {
        int iDelete;
        if (context == null) {
            Log.m8546e(TAG, "Context is null", new Object[0]);
            return false;
        }
        try {
            iDelete = context.getContentResolver().delete(IGPPDBInterface.PIPELINE_TABLE_URI, "name=?", new String[]{str});
        } catch (Exception e2) {
            Log.m8546e(TAG, AbstractC10177l0.m19440f(e2, "Delete Pipelines Error: "), new Object[0]);
            iDelete = 0;
        }
        return iDelete > 0;
    }

    public int updatePipeline(Context context, long j11, PPPipelineData pPPipelineData) {
        if (context != null && pPPipelineData != null) {
            ContentResolver contentResolver = context.getContentResolver();
            try {
                String[] strArr = {String.valueOf(j11)};
                ContentValues contentValue = pPPipelineData.getContentValue();
                contentValue.remove("_id");
                return contentResolver.update(IGPPDBInterface.PIPELINE_TABLE_URI, contentValue, "_id=?", strArr);
            } catch (Exception e2) {
                Log.m8546e(TAG, AbstractC10177l0.m19440f(e2, "Update Pipelines Error: "), new Object[0]);
                return 0;
            }
        }
        Log.m8546e(TAG, "Context is null", new Object[0]);
        return -1;
    }
}
