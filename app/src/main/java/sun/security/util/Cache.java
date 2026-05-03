package sun.security.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class Cache {

    public static class EqualByteArray {
        private final byte[] b;
        private volatile int hash;

        public EqualByteArray(byte[] bArr) {
            this.b = bArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof EqualByteArray) {
                return Arrays.equals(this.b, ((EqualByteArray) obj).b);
            }
            return false;
        }

        public int hashCode() {
            int length = this.hash;
            if (length == 0) {
                length = this.b.length + 1;
                int i = 0;
                while (true) {
                    byte[] bArr = this.b;
                    if (i >= bArr.length) {
                        break;
                    }
                    length += (bArr[i] & 255) * 37;
                    i++;
                }
                this.hash = length;
            }
            return length;
        }
    }

    protected Cache() {
    }

    public static Cache newHardMemoryCache(int i) {
        return new MemoryCache(false, i);
    }

    public static Cache newNullCache() {
        return NullCache.INSTANCE;
    }

    public static Cache newSoftMemoryCache(int i) {
        return new MemoryCache(true, i);
    }

    public abstract void clear();

    public abstract Object get(Object obj);

    public abstract void put(Object obj, Object obj2);

    public abstract void remove(Object obj);

    public abstract int size();

    public static Cache newHardMemoryCache(int i, int i2) {
        return new MemoryCache(false, i, i2);
    }

    public static Cache newSoftMemoryCache(int i, int i2) {
        return new MemoryCache(true, i, i2);
    }
}
