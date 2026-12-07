package com.captainstove.medialistener

import android.util.Log
import android.widget.Toast
import com.godotengine.godot.Godot
import com.godotengine.godot.plugin.GodotPlugin
import com.godotengine.godot.plugin.UsedByGodot

class GodotAndroidPlugin(godot: Godot) : GodotPlugin(godot) {

    override fun getPluginName() = BuildConfig.GODOT_PLUGIN_NAME

    /** Shows a 'Hello World' toast. */
    @UsedByGodot
    fun helloWorld() {
        runOnHostThread {
            Toast.makeText(activity, "Hello World", Toast.LENGTH_LONG).show()
            Log.v(pluginName, "Hello World")
        }
    }
}
