package cn.wandersnail.ble;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanResult;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

import java.util.Objects;

/**
 * BLE设备实体类
 * <p>
 * date: 2019/8/3 00:08
 * author: zengfansheng
 */
public class Device implements Comparable<Device>, Cloneable, Parcelable {
    private final transient BluetoothDevice originDevice;
    ConnectionState connectionState = ConnectionState.DISCONNECTED;
    @RequiresApi(Build.VERSION_CODES.LOLLIPOP)
    @Nullable
    transient ScanResult scanResult;
    @Nullable
    byte[] scanRecord;
    String name = "";
    String address = "";
    int rssi = -120;

    public Device(@NonNull BluetoothDevice originDevice) {
        this.originDevice = originDevice;
        this.address = originDevice.getAddress();
        //Android 12+获取设备名需要BLUETOOTH_CONNECT权限，缺失时不能崩溃
        String n = null;
        try {
            n = originDevice.getName();
        } catch (Throwable ignore) {
        }
        this.name = n == null ? "" : n;
    }

    @NonNull
    public BluetoothDevice getOriginDevice() {
        return originDevice;
    }

    @RequiresApi(Build.VERSION_CODES.LOLLIPOP)
    @Nullable
    public ScanResult getScanResult() {
        return scanResult;
    }

    @Nullable
    public byte[] getScanRecord() {
        return scanRecord;
    }

    public void setRssi(int rssi) {
        this.rssi = rssi;
    }

    @NonNull
    public String getName() {
        return name == null ? "" : name;
    }

    public void setName(@NonNull String name) {
        this.name = name;
    }

    @NonNull
    public String getAddress() {
        return address == null ? "" : address;
    }

    public int getRssi() {
        return rssi;
    }

    @NonNull
    public ConnectionState getConnectionState() {
        //使用getActiveInstance避免在实例销毁后重新创建单例
        EasyBLE ble = EasyBLE.getActiveInstance();
        Connection connection = ble == null ? null : ble.getConnection(this);
        return connection == null ? connectionState : connection.getConnectionState();
    }

    @Nullable
    public Boolean isConnectable() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            if (scanResult != null) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    return scanResult.isConnectable();
                }
            }
        }
        return null;
    }

    /**
     * 是否已连接并成功发现服务
     */
    public boolean isConnected() {
        return getConnectionState() == ConnectionState.SERVICE_DISCOVERED;
    }

    /**
     * 是否已断开连接
     */
    public boolean isDisconnected() {
        ConnectionState state = getConnectionState();
        return state == ConnectionState.DISCONNECTED || state == ConnectionState.RELEASED;
    }

    /**
     * 是否正在连接
     */
    public boolean isConnecting() {
        ConnectionState state = getConnectionState();
        return state != ConnectionState.DISCONNECTED && state != ConnectionState.SERVICE_DISCOVERED &&
                state != ConnectionState.RELEASED;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Device)) return false;

        Device device = (Device) o;

        return address.equals(device.address);
    }

    @Override
    public int hashCode() {
        return address.hashCode();
    }

    @Override
    public int compareTo(@NonNull Device other) {
        int result = Integer.compare(other.rssi, rssi);
        if (result == 0) {
            result = name.compareTo(other.name);
        }
        return result;
    }

    @NonNull
    @Override
    public String toString() {
        return "Device{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.originDevice, flags);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            dest.writeParcelable(this.scanResult, flags);
        }
        if (this.scanRecord != null) {
            dest.writeInt(this.scanRecord.length);
            dest.writeByteArray(this.scanRecord);
        } else {
            dest.writeInt(-1);
        }
        dest.writeString(this.name);
        dest.writeString(this.address);
        dest.writeInt(this.rssi);
        for (ConnectionState state : ConnectionState.values()) {
            if (state == connectionState) {
                dest.writeString(this.connectionState.name());
                break;
            }
        }
    }

    protected Device(Parcel in) {
        this.originDevice = in.readParcelable(BluetoothDevice.class.getClassLoader());
        readFromParcel(in);
    }

    public void readFromParcel(Parcel in) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            this.scanResult = in.readParcelable(ScanResult.class.getClassLoader());
        }
        int scanRecordLen = in.readInt();
        if (scanRecordLen > 0) {
            this.scanRecord = new byte[scanRecordLen];
            in.readByteArray(this.scanRecord);
        }
        String inName = in.readString();
        this.name = inName == null ? "" : inName;
        this.address = Objects.requireNonNull(in.readString());
        this.rssi = in.readInt();
        this.connectionState = ConnectionState.valueOf(in.readString());
    }

    public static final Creator<Device> CREATOR = new Creator<Device>() {
        @Override
        public Device createFromParcel(Parcel source) {
            return new Device(source);
        }

        @Override
        public Device[] newArray(int size) {
            return new Device[size];
        }
    };

    @NonNull
    @Override
    public Device clone() {
        try {
            return (Device) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
