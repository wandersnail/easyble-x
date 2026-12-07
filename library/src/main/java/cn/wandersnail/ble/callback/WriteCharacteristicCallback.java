package cn.wandersnail.ble.callback;

import androidx.annotation.NonNull;

import cn.wandersnail.ble.Request;

/**
 * date: 2019/8/3 17:40
 * author: zengfansheng
 */
public interface WriteCharacteristicCallback extends RequestFailedCallback {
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
    void onCharacteristicWrite(@NonNull Request request, int chunkIndex, int totalChunkCount,
                                       @NonNull byte[] value, @NonNull byte[] data);
}
