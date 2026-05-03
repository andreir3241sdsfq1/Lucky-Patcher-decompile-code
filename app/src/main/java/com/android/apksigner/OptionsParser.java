package com.android.apksigner;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class OptionsParser {
    private int mIndex;
    private String mLastOptionOriginalForm;
    private String mLastOptionValue;
    private final String[] mParams;
    private int mPutBackIndex;
    private String mPutBackLastOptionOriginalForm;
    private String mPutBackLastOptionValue;

    public static class OptionsException extends Exception {
        private static final long serialVersionUID = 1;

        public OptionsException(String str) {
            super(str);
        }
    }

    public OptionsParser(String[] strArr) {
        this.mParams = (String[]) strArr.clone();
    }

    public String getOptionOriginalForm() {
        return this.mLastOptionOriginalForm;
    }

    public boolean getOptionalBooleanValue(boolean z) throws OptionsException {
        String str = this.mLastOptionValue;
        if (str != null) {
            this.mLastOptionValue = null;
            if ("true".equals(str)) {
                return true;
            }
            if ("false".equals(str)) {
                return false;
            }
            throw new OptionsException("Unsupported value for " + this.mLastOptionOriginalForm + ": " + str + ". Only true or false supported.");
        }
        int i = this.mIndex;
        String[] strArr = this.mParams;
        if (i >= strArr.length) {
            return z;
        }
        String str2 = strArr[i];
        if ("true".equals(str2)) {
            this.mIndex++;
            return true;
        }
        if (!"false".equals(str2)) {
            return z;
        }
        this.mIndex++;
        return false;
    }

    public String[] getRemainingParams() {
        int i = this.mIndex;
        String[] strArr = this.mParams;
        if (i >= strArr.length) {
            return new String[0];
        }
        if ("--".equals(strArr[i])) {
            String[] strArr2 = this.mParams;
            return (String[]) Arrays.copyOfRange(strArr2, this.mIndex + 1, strArr2.length);
        }
        String[] strArr3 = this.mParams;
        return (String[]) Arrays.copyOfRange(strArr3, this.mIndex, strArr3.length);
    }

    public int getRequiredIntValue(String str) throws OptionsException {
        String requiredValue = getRequiredValue(str);
        try {
            return Integer.parseInt(requiredValue);
        } catch (NumberFormatException unused) {
            throw new OptionsException(str + " (" + this.mLastOptionOriginalForm + ") must be a decimal number: " + requiredValue);
        }
    }

    public String getRequiredValue(String str) throws OptionsException {
        String str2 = this.mLastOptionValue;
        if (str2 != null) {
            this.mLastOptionValue = null;
            return str2;
        }
        int i = this.mIndex;
        String[] strArr = this.mParams;
        if (i >= strArr.length) {
            throw new OptionsException(str + " missing after " + this.mLastOptionOriginalForm);
        }
        String str3 = strArr[i];
        if (!"--".equals(str3)) {
            this.mIndex++;
            return str3;
        }
        throw new OptionsException(str + " missing after " + this.mLastOptionOriginalForm);
    }

    public String nextOption() {
        int i = this.mIndex;
        String[] strArr = this.mParams;
        if (i >= strArr.length) {
            return null;
        }
        String str = strArr[i];
        if (!str.startsWith("-")) {
            return null;
        }
        int i2 = this.mIndex;
        this.mPutBackIndex = i2;
        this.mIndex = i2 + 1;
        this.mPutBackLastOptionOriginalForm = this.mLastOptionOriginalForm;
        this.mLastOptionOriginalForm = str;
        this.mPutBackLastOptionValue = this.mLastOptionValue;
        this.mLastOptionValue = null;
        if (!str.startsWith("--")) {
            return str.substring(1);
        }
        if ("--".equals(str)) {
            return null;
        }
        int iIndexOf = str.indexOf(61);
        if (iIndexOf == -1) {
            return str.substring(2);
        }
        this.mLastOptionValue = str.substring(iIndexOf + 1);
        this.mLastOptionOriginalForm = str.substring(0, iIndexOf);
        return str.substring(2, iIndexOf);
    }

    public void putOption() {
        this.mIndex = this.mPutBackIndex;
        this.mLastOptionOriginalForm = this.mPutBackLastOptionOriginalForm;
        this.mLastOptionValue = this.mPutBackLastOptionValue;
    }
}
