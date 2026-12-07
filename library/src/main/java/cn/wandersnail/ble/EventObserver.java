package cn.wandersnail.ble;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.UUID;

import cn.wandersnail.commons.observer.Observer;

/**
 * 各种事件。蓝牙状态，连接状态，读取到特征值，写入结果回调等等
 * <p>
 * date: 2019/8/3 13:15
 * author: zengfansheng
 */
public interface EventObserver extends Observer {
    /**
     * 蓝牙开关状态变化
     *
     * @param state {@link BluetoothAdapter#STATE_OFF}等
     */
    default void onBluetoothAdapterStateChanged(int state) {
    }

    /**
     * 读取到特征值
     *
     * @param request 请求
     * @param value   读取到的数据
     */
    default void onCharacteristicRead(@NonNull Request request, @NonNull byte[] value) {
    }

    /**
     * 特征值变化
     *
     * @param device         设备
     * @param service        服务UUID
     * @param characteristic 特征UUID
     * @param value          数据
     */
    default void onCharacteristicChanged(@NonNull Device device, @NonNull UUID service, @NonNull UUID characteristic,
                                         @NonNull byte[] value) {
    }

    /**
     * 成功写入特征值
     *
     * @param request 请求
     * @param value   写入的数据
     * @deprecated 无法获知分包信息，请改用
     * {@link #onCharacteristicWrite(Request, int, int, byte[], byte[])}
     */
    @Deprecated
    default void onCharacteristicWrite(@NonNull Request request, @NonNull byte[] value) {
    }

    /**
     * 成功写入特征值（带分包信息），每写入一个分包回调一次
     *
     * @param request         请求
     * @param chunkIndex      完整数据分包后，本次写入的是第几包，从0开始
     * @param totalChunkCount 完整数据分包后的总包数
     * @param value           本次分包写入的数据
     * @param data            完整的数据
     */
    default void onCharacteristicWrite(@NonNull Request request, int chunkIndex, int totalChunkCount,
                                       @NonNull byte[] value, @NonNull byte[] data) {
    }

    /**
     * 读取到设备的信号强度
     *
     * @param request 请求
     * @param rssi    信号强度
     */
    default void onRssiRead(@NonNull Request request, int rssi) {
    }

    /**
     * 读取到描述符值
     *
     * @param request 请求
     * @param value   读取到的数据
     */
    default void onDescriptorRead(@NonNull Request request, @NonNull byte[] value) {
    }

    /**
     * 通知开关变化
     *
     * @param request   请求
     * @param isEnabled 开启或关闭
     */
    default void onNotificationChanged(@NonNull Request request, boolean isEnabled) {
    }

    /**
     * Indication开关变化
     *
     * @param request   请求
     * @param isEnabled 开启或关闭
     */
    default void onIndicationChanged(@NonNull Request request, boolean isEnabled) {
    }

    /**
     * 最大传输单元变化
     *
     * @param request 请求
     * @param mtu     最大传输单元新的值
     */
    default void onMtuChanged(@NonNull Request request, int mtu) {
    }

    /**
     * @param request 请求
     * @param txPhy   物理层发送器偏好。{@link BluetoothDevice#PHY_LE_1M_MASK}等
     * @param rxPhy   物理层接收器偏好。{@link BluetoothDevice#PHY_LE_1M_MASK}等
     */
    default void onPhyChange(@NonNull Request request, int txPhy, int rxPhy) {
    }

    /**
     * 连接参数更新（连接间隔、从机延迟、超时）。
     * <br>仅在 Android 8.0（API 26）及以上、且底层实际上报了参数变化时回调。
     * <br>该事件不依附于某个请求，请求连接优先级后实际生效的参数通过此回调获取。
     *
     * @param device   设备
     * @param interval 连接间隔，单位 1.25ms
     * @param latency  从机延迟，单位为连接事件个数
     * @param timeout  连接超时，单位 10ms
     * @param status   状态值。{@link BluetoothGatt#GATT_SUCCESS}表示成功
     */
    default void onConnectionUpdated(@NonNull Device device, int interval, int latency, int timeout, int status) {
    }

    /**
     * 请求失败
     *
     * @param request  请求
     * @param failType 失败类型。{@link Connection#REQUEST_FAIL_TYPE_GATT_IS_NULL}等
     * @param value    请求时带的数据，可能为null
     */
    @Deprecated
    default void onRequestFailed(@NonNull Request request, int failType, @Nullable Object value) {
    }

    /**
     * 请求失败
     *
     * @param request    请求
     * @param failType   失败类型。{@link Connection#REQUEST_FAIL_TYPE_GATT_IS_NULL}等
     * @param gattStatus 状态值。当值为-1时，无效。{@link BluetoothGatt#GATT_READ_NOT_PERMITTED}等
     * @param value      请求时带的数据，可能为null
     */
    default void onRequestFailed(@NonNull Request request, int failType, int gattStatus, @Nullable Object value) {}

    /**
     * 连接状态变化
     *
     * @param device 设备。状态{@link Device#getConnectionState()}，可能的值{@link ConnectionState#CONNECTED}等
     */
    default void onConnectionStateChanged(@NonNull Device device) {
    }

    /**
     * 连接失败
     *
     * @param device   设备
     * @param failType 失败类型。{@link Connection#CONNECT_FAIL_TYPE_MAXIMUM_RECONNECTION}等
     */
    default void onConnectFailed(@NonNull Device device, int failType) {
    }

    /**
     * 连接超时
     *
     * @param device 设备
     * @param type   原因。{@link Connection#TIMEOUT_TYPE_CANNOT_CONNECT}
     */
    default void onConnectTimeout(@NonNull Device device, int type) {
    }

    /**
     * 连接错误
     * 
     * @param status 状态码
     */
    @Deprecated
    default void onConnectionError(int status) {}

    /**
     * 连接错误
     *
     * @param device 设备
     * @param status 状态码
     */
    default void onConnectionError(@NonNull Device device, int status) {}
}
