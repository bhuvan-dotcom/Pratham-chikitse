package com.prathamchikitse.data

import com.prathamchikitse.model.Hospital

object HospitalRepository {
    val hospitals = listOf(
        Hospital(
            name = "District Government Hospital",
            address = "Main Road, City Centre",
            phone = "108",
            distanceHint = "Emergency ambulance"
        ),
        Hospital(
            name = "Community Health Centre",
            address = "Primary Health Campus",
            phone = "104",
            distanceHint = "Nearest public clinic"
        ),
        Hospital(
            name = "Taluk General Hospital",
            address = "Hospital Road",
            phone = "112",
            distanceHint = "24/7 emergency desk"
        )
    )
}
