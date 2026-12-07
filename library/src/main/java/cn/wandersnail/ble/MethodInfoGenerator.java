package cn.wandersnail.ble;


import java.util.UUID;

import cn.wandersnail.commons.poster.MethodInfo;

/**
 * date: 2019/8/4 08:14
 * author: zengfansheng
 */
class MethodInfoGenerator {
    static MethodInfo onBluetoothAdapterStateChanged(int state) {
        return new MethodInfo("onBluetoothAdapterStateChanged", new MethodInfo.Parameter(int.class, state));
    }

    static MethodInfo onConnectionStateChanged(Device device) {
        return new MethodInfo("onConnectionStateChanged", new MethodInfo.Parameter(Device.class, device));
    }

    static MethodInfo onConnectFailed(Device device, int failType) {
        return new MethodInfo("onConnectFailed", new MethodInfo.Parameter(Device.class, device),
                new MethodInfo.Parameter(int.class, failType));
    }

    static MethodInfo onConnectionError(int status) {
        return new MethodInfo("onConnectionError", new MethodInfo.Parameter(int.class, status));
    }

    static MethodInfo onConnectionError(Device device, int status) {
        return new MethodInfo("onConnectionError", new MethodInfo.Parameter(Device.class, device),
                new MethodInfo.Parameter(int.class, status));
    }

    static MethodInfo onConnectTimeout(Device device, int type) {
        return new MethodInfo("onConnectTimeout", new MethodInfo.Parameter(Device.class, device),
                new MethodInfo.Parameter(int.class, type));
    }

    static MethodInfo onCharacteristicChanged(Device device, UUID service, UUID characteristic, byte[] value) {
        return new MethodInfo("onCharacteristicChanged", new MethodInfo.Parameter(Device.class, device),
                new MethodInfo.Parameter(UUID.class, service), new MethodInfo.Parameter(UUID.class, characteristic), 
                new MethodInfo.Parameter(byte[].class, value));
    }

    static MethodInfo onCharacteristicRead(Request request, byte[] value) {
        return new MethodInfo("onCharacteristicRead", new MethodInfo.Parameter(Request.class, request),
                new MethodInfo.Parameter(byte[].class, value));
    }

    static MethodInfo onCharacteristicWrite(Request request, byte[] value) {
        return new MethodInfo("onCharacteristicWrite", new MethodInfo.Parameter(Request.class, request),
                new MethodInfo.Parameter(byte[].class, value));
    }

    /**
     * 带分包信息的写回调：方法与旧回调同名，靠参数类型区分，反射分发按参数类型精确匹配
     */
    static MethodInfo onCharacteristicWrite(Request request, int chunkIndex, int totalChunkCount,
                                            byte[] value, byte[] data) {
        return new MethodInfo("onCharacteristicWrite", new MethodInfo.Parameter(Request.class, request),
                new MethodInfo.Parameter(int.class, chunkIndex), new MethodInfo.Parameter(int.class, totalChunkCount),
                new MethodInfo.Parameter(byte[].class, value), new MethodInfo.Parameter(byte[].class, data));
    }

    static MethodInfo onRssiRead(Request request, int rssi) {
        return new MethodInfo("onRssiRead", new MethodInfo.Parameter(Request.class, request),
                new MethodInfo.Parameter(int.class, rssi));
    }

    static MethodInfo onDescriptorRead(Request request, byte[] value) {
        return new MethodInfo("onDescriptorRead", new MethodInfo.Parameter(Request.class, request),
                new MethodInfo.Parameter(byte[].class, value));
    }

    static MethodInfo onNotificationChanged(Request request, boolean isEnabled) {
        return new MethodInfo("onNotificationChanged", new MethodInfo.Parameter(Request.class, request),
                new MethodInfo.Parameter(boolean.class, isEnabled));
    }
    
    static MethodInfo onIndicationChanged(Request request, boolean isEnabled) {
        return new MethodInfo("onIndicationChanged", new MethodInfo.Parameter(Request.class, request),
                new MethodInfo.Parameter(boolean.class, isEnabled));
    }

    static MethodInfo onMtuChanged(Request request, int mtu) {
        return new MethodInfo("onMtuChanged", new MethodInfo.Parameter(Request.class, request),
                new MethodInfo.Parameter(int.class, mtu));
    }

    static MethodInfo onPhyChange(Request request, int txPhy, int rxPhy) {
        return new MethodInfo("onPhyChange", new MethodInfo.Parameter(Request.class, request),
                new MethodInfo.Parameter(int.class, txPhy), new MethodInfo.Parameter(int.class, rxPhy));
    }

    static MethodInfo onConnectionUpdated(Device device, int interval, int latency, int timeout, int status) {
        return new MethodInfo("onConnectionUpdated", new MethodInfo.Parameter(Device.class, device),
                new MethodInfo.Parameter(int.class, interval), new MethodInfo.Parameter(int.class, latency),
                new MethodInfo.Parameter(int.class, timeout), new MethodInfo.Parameter(int.class, status));
    }

    static MethodInfo onConnectionPriorityRequested(Request request) {
        return new MethodInfo("onConnectionPriorityRequested", new MethodInfo.Parameter(Request.class, request));
    }

    @Deprecated
    static MethodInfo onRequestFailed(Request request, int failType, Object value) {
        return new MethodInfo("onRequestFailed", new MethodInfo.Parameter(Request.class, request),
                new MethodInfo.Parameter(int.class, failType), new MethodInfo.Parameter(Object.class, value));
    }

    static MethodInfo onRequestFailed(Request request, int failType, int gattStatus, Object value) {
        return new MethodInfo("onRequestFailed", new MethodInfo.Parameter(Request.class, request),
                new MethodInfo.Parameter(int.class, failType), new MethodInfo.Parameter(int.class, gattStatus), 
                new MethodInfo.Parameter(Object.class, value));
    }
}
