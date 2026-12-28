package com.samsung.android.sdk.scs.p071ai.text.unit;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.text.TextServiceExecutor;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p008a7.CallableC0148o0;

/* JADX INFO: loaded from: classes2.dex */
public class UnitConverter {
    private static final String TAG = "ScsApi@UnitConverter";
    private final boolean isUnitConverterSupported;
    private final TextServiceExecutor mServiceExecutor;

    public UnitConverter(Context context) {
        this.isUnitConverterSupported = Feature.checkFeature(context, "FEATURE_TEXT_CONVERT_UNIT") == 0;
        Log.m9289d(TAG, "initConnection");
        this.mServiceExecutor = new TextServiceExecutor(context);
    }

    private Bundle getBundleFromInput(String str) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new CallableC0148o0(1, this, str));
        try {
            return (Bundle) futureSubmit.get(3000L, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e2) {
            futureSubmit.cancel(true);
            Log.m9291e(TAG, "Timeout in getSupportedSymbolList:getBundleFromInput : " + e2.getMessage());
            return null;
        } catch (Exception e11) {
            Log.m9291e(TAG, "Exception occurred in getSupportedSymbolList:getBundleFromInput : " + e11.getMessage());
            return null;
        } finally {
            executorServiceNewSingleThreadExecutor.shutdownNow();
        }
    }

    private Quantity getQuantityFromBundle(Bundle bundle) {
        try {
            if (bundle == null) {
                Log.m9291e(TAG, "UnitConverter.convert(). ContentResolver result is null!");
                return new Quantity();
            }
            int i11 = bundle.getInt("resultCode");
            if (i11 != 1) {
                Log.m9291e(TAG, "unexpected resultCode!!! resultCode: " + i11);
                return new Quantity();
            }
            String string = bundle.getString(TextConst.KEY_UNIT_TYPE);
            String string2 = bundle.getString(TextConst.KEY_UNIT_NAME);
            String string3 = bundle.getString(TextConst.KEY_UNIT_SYMBOL);
            BigDecimal bigDecimal = (BigDecimal) bundle.getSerializable(TextConst.KEY_UNIT_VALUE);
            if (string != null && string2 != null && string3 != null && bigDecimal != null) {
                return new Quantity(string, string2, string3, bigDecimal);
            }
            Log.m9291e(TAG, "null!! type: " + string + ", name: " + string2 + ", symbol: " + string3 + ", value: " + bigDecimal);
            return new Quantity();
        } catch (Exception e2) {
            Log.m9292e(TAG, "Exception: getQuantityFromBundle", e2);
            return new Quantity();
        }
    }

    private List<String> getSymbolListFromBundle(Bundle bundle) {
        try {
            if (bundle == null) {
                Log.m9291e(TAG, "UnitConverter.getSupportedSymbolList(). ContentResolver result is null!");
                return Collections.EMPTY_LIST;
            }
            int i11 = bundle.getInt("resultCode");
            if (i11 != 1) {
                Log.m9291e(TAG, "unexpected resultCode!!! resultCode: " + i11);
                return Collections.EMPTY_LIST;
            }
            ArrayList<String> stringArrayList = bundle.getStringArrayList(TextConst.KEY_SYMBOL_LIST);
            if (stringArrayList != null) {
                return stringArrayList;
            }
            Log.m9291e(TAG, "null!! symbolList: " + stringArrayList);
            return Collections.EMPTY_LIST;
        } catch (Exception e2) {
            Log.m9292e(TAG, "Exception: getSymbolListFromBundle", e2);
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bundle lambda$getBundleFromInput$0(String str) throws Exception {
        try {
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundle = new Bundle();
            bundle.putString(TextConst.KEY_PARAM_SOURCE, str);
            return textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_SUPPORTED_UNIT, (String) null, bundle);
        } catch (Exception e2) {
            Log.m9292e(TAG, "Exception: getSupportedSymbolList getBundleFromInput", e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bundle lambda$getBundleFromInput$1(BigDecimal bigDecimal, String str, String str2, String str3) throws Exception {
        try {
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundle = new Bundle();
            bundle.putSerializable(TextConst.KEY_PARAM_NUMBER, bigDecimal);
            bundle.putString(TextConst.KEY_PARAM_SOURCE, str);
            bundle.putString("target", str2);
            bundle.putString(TextConst.KEY_PARAM_COUNTRY, str3);
            return textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_CONVERT_UNIT, (String) null, bundle);
        } catch (Exception e2) {
            Log.m9292e(TAG, "Exception: convert getBundleFromInput", e2);
            return null;
        }
    }

    public Quantity convert(BigDecimal bigDecimal, String str, String str2, String str3) {
        Log.m9289d(TAG, "UnitConverter convert - country : " + str3);
        if (this.isUnitConverterSupported) {
            return getQuantityFromBundle(getBundleFromInput(bigDecimal, str, str2, str3));
        }
        Log.m9291e(TAG, "Feature.FEATURE_TEXT_CONVERT_UNIT not supported!");
        return new Quantity();
    }

    public List<String> getSupportedSymbolList(String str) {
        Log.m9289d(TAG, "UnitConverter getSupportedSymbolList");
        if (this.isUnitConverterSupported) {
            return getSymbolListFromBundle(getBundleFromInput(str));
        }
        Log.m9291e(TAG, "Feature.FEATURE_TEXT_CONVERT_UNIT not supported!");
        return Collections.EMPTY_LIST;
    }

    private Bundle getBundleFromInput(final BigDecimal bigDecimal, final String str, final String str2, final String str3) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new Callable() { // from class: am.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f804a.lambda$getBundleFromInput$1(bigDecimal, str, str2, str3);
            }
        });
        try {
            return (Bundle) futureSubmit.get(3000L, TimeUnit.MILLISECONDS);
        } catch (Exception e2) {
            Log.m9291e(TAG, "Exception occurred in convert:getBundleFromInput : " + e2.getMessage());
            return null;
        } catch (TimeoutException e11) {
            futureSubmit.cancel(true);
            Log.m9291e(TAG, "Timeout in convert:getBundleFromInput : " + e11.getMessage());
            return null;
        } finally {
            executorServiceNewSingleThreadExecutor.shutdownNow();
        }
    }
}
