package com.mlls.music.desktop.audio

import com.mlls.music.desktop.natives.AudioDevice
import com.mlls.music.model.Song
import com.mlls.music.playback.ImpulseResponse
import com.mlls.music.playback.PcmLevelMeter
import com.mlls.music.playback.VisualizerController
import com.mlls.music.playback.chain.DspChainReport
import com.mlls.music.playback.chain.DspChainSettings
import com.mlls.music.playback.engine.RackNodeMeter
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow

interface PlaybackEngine : AutoCloseable {
    val state: StateFlow<EngineState>
    val events: SharedFlow<EngineEvent>
    val outputs: StateFlow<List<AudioDevice>>
    val exclusiveAvailable: Boolean get() = true
    val config: EngineConfig
    val beforeMeter: PcmLevelMeter
    val afterMeter: PcmLevelMeter
    var visualizer: VisualizerController?

    fun setQueue(songs: List<Song>, startIndex: Int = 0, startPositionMs: Long = 0, play: Boolean = true)
    fun insert(index: Int, songs: List<Song>)
    fun append(songs: List<Song>)
    fun move(from: Int, to: Int)
    fun remove(fromIndex: Int, toIndex: Int = fromIndex + 1)
    fun replace(index: Int, song: Song)
    fun clear()
    fun seekTo(index: Int, positionMs: Long)
    fun seekTo(positionMs: Long)
    /** Plays [index] again from the start with its stream looked up afresh, for when what it resolves to has changed. */
    fun reload(index: Int) = seekTo(index, 0)
    // puts [song] at [index] with its stream looked up afresh, carrying on from [positionMs]
    fun swap(index: Int, song: Song, positionMs: Long) { replace(index, song); seekTo(index, positionMs) }
    fun next()
    fun previousItem()
    fun play()
    fun pause()
    fun stop()
    fun setRepeat(mode: RepeatMode)
    fun setShuffle(target: ShuffleTarget, originalOrder: List<String>? = null)
    fun setSpeed(speed: Float)
    fun setVolume(volume: Float)
    fun sleepFade(fadeMs: Int)
    fun wakeFade(fadeMs: Int)
    fun configure(config: EngineConfig)
    fun setOutput(deviceId: String?, exclusive: Boolean)
    fun applyDsp(settings: DspChainSettings)
    fun setLegacyImpulse(impulse: ImpulseResponse?, makeupDb: Float)
    fun setRackImpulses(impulses: Map<String, ImpulseResponse>)
    fun setReverb(prefs: com.mlls.music.data.ReverbPrefs) {}
    fun dspReport(): DspChainReport?
    fun rackMeters(): List<RackNodeMeter>
}
