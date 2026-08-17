package com.neoscoder.signora.core.model

/**
 * Executes a [DeviceCommand] once it's been received. Deliberately unaware of
 * how it arrived — heartbeat-response polling today, a push/MQTT/WebSocket
 * listener later — none of those transports touch this interface or its
 * implementation, only how a [PendingCommand] gets handed to [handle].
 */
interface DeviceCommandHandler {
    suspend fun handle(command: PendingCommand): AppResult<Unit>
}
