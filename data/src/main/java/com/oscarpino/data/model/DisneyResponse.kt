package com.oscarpino.data.model

import com.google.gson.annotations.SerializedName

data class DisneyResponse(@SerializedName("data") val characters:List<DisneyRemote>)