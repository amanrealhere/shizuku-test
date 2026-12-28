package com.samsung.android.lvmmanager.p065ai.rdu;

import android.content.Context;
import androidx.room.RoomDatabase;
import j50.AbstractC6104e;

/* JADX INFO: loaded from: classes.dex */
public abstract class RduTokenDatabase extends RoomDatabase {
    public static final String RDU_TOKEN_DATABASE_NAME = "rdu_token.db";
    private static RduTokenDatabase instance;

    public static RduTokenDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (RduToken.class) {
                instance = (RduTokenDatabase) AbstractC6104e.m13877a(context, RDU_TOKEN_DATABASE_NAME, RduTokenDatabase.class).m2068b();
            }
        }
        return instance;
    }

    public abstract RduTokenDao getRduTokenDao();
}
