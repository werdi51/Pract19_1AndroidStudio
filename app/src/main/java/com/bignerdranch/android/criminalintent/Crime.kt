package com.bignerdranch.android.criminalintent

import java.util.Date
import java.util.UUID

data class Crime (

    val ID:UUID=UUID.randomUUID(),

    var title:String,

    val date:Date=Date(),

    var status:Boolean=false,


    )
{
}