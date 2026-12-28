package com.samsung.android.sdk.routines.p070v3.internal;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineHandlerRegistry;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class RoutineSdkContentProvider extends ContentProvider {

    /* JADX INFO: renamed from: com.samsung.android.sdk.routines.v3.internal.RoutineSdkContentProvider$1 */
    public static /* synthetic */ class C29201 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18073a;

        static {
            int[] iArr = new int[ExtraValue.values().length];
            f18073a = iArr;
            try {
                iArr[ExtraValue.CALL_TYPE_CONDITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18073a[ExtraValue.CALL_TYPE_ACTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // android.content.ContentProvider
    public Bundle call(String method, String arg, Bundle extras) {
        ExtraValue extraValue;
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (getContext() == null) {
                Log.m8644e("RoutineSdkContentProvider", "call - context is null");
                return null;
            }
            if (extras == null) {
                Log.m8644e("RoutineSdkContentProvider", "call - extras is null");
                return null;
            }
            long j11 = extras.getLong(ExtraKey.INSTANCE_ID.getValue(), 0L);
            if ("getSuspendedActionResult".equals(method)) {
                Bundle bundleM8653a = SuspendedActionResultStore.m8653a(getContext(), j11);
                if (bundleM8653a == null) {
                    bundleM8653a = Bundle.EMPTY;
                }
                return bundleM8653a;
            }
            if ("ackSuspendedActionResult".equals(method)) {
                SuspendedActionResultStore.m8656c(getContext(), j11);
                return Bundle.EMPTY;
            }
            if ("getSuspendedActionProgress".equals(method)) {
                Bundle bundleM8655b = SuspendedActionResultStore.m8655b(getContext(), j11);
                if (bundleM8655b == null) {
                    bundleM8655b = Bundle.EMPTY;
                }
                return bundleM8655b;
            }
            if ("getSupportStates".equals(method)) {
                return SupportStateDispatcher.m8652a(getContext(), extras);
            }
            String string = extras.getString(ExtraKey.CALL_TYPE.getValue());
            if (string == null) {
                Log.m8644e("RoutineSdkContentProvider", "call - callType is null");
                return null;
            }
            int[] iArr = C29201.f18073a;
            ExtraValue[] extraValueArrValues = ExtraValue.values();
            int length = extraValueArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    Log.m8644e("ExtraValue", "ExtraValue - not supported value: " + string);
                    extraValue = ExtraValue.UNKNOWN;
                    break;
                }
                extraValue = extraValueArrValues[i11];
                if (extraValue.f18063a.equals(string)) {
                    break;
                }
                i11++;
            }
            int i12 = iArr[extraValue.ordinal()];
            if (i12 == 1) {
                return ConditionDispatcher.m8623a(getContext(), method, extras);
            }
            if (i12 == 2) {
                return ActionDispatcher.m8599a(getContext(), method, extras);
            }
            Log.m8644e("RoutineSdkContentProvider", "call - not supported callType: " + string);
            return null;
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return -1;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            return true;
        }
        RoutineSdkImpl routineSdkImpl = RoutineSdkImpl.LazyHolder.f18081a;
        routineSdkImpl.getClass();
        Log.m8646i("RoutineSdkImpl", "initializeHandlers: package=" + context.getPackageName());
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(HandlerFactoryMetadata.load(context));
        } catch (Exception | LinkageError e2) {
            Log.m8645e("RoutineSdkImpl", "initializeHandlers: metadata failed; falling back to generated/manual handlers", e2);
        }
        String str = context.getPackageName() + ".routines.generated.GeneratedRoutineHandlerRegistry";
        try {
            Class.forName(str, false, context.getClassLoader());
            arrayList.add(RoutineSdkImpl.m8649a(context, str));
            Log.m8646i("RoutineSdkImpl", "initializeHandlers: loaded generated registry=" + str);
        } catch (ClassNotFoundException unused) {
            Log.m8646i("RoutineSdkImpl", "initializeHandlers: no legacy generated registry=" + str);
        } catch (Exception | LinkageError e11) {
            Log.m8645e("RoutineSdkImpl", "initializeHandlers: generated registry failed=" + str + "; retaining metadata/manual handlers", e11);
        }
        routineSdkImpl.f18077d = context.getApplicationContext();
        routineSdkImpl.f18078e = (RoutineHandlerRegistry[]) arrayList.toArray(new RoutineHandlerRegistry[0]);
        Log.m8646i("RoutineSdkImpl", "initializeHandlers: complete, registries=" + routineSdkImpl.f18078e.length);
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return -1;
    }
}
