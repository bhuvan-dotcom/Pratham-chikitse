package com.prathamchikitse.data

import android.graphics.Color
import com.prathamchikitse.model.Emergency
import com.prathamchikitse.model.FirstAidStep

object EmergencyRepository {
    private val red = Color.rgb(183, 28, 28)
    private val orange = Color.rgb(216, 96, 24)
    private val blue = Color.rgb(21, 101, 192)
    private val green = Color.rgb(46, 125, 50)
    private val purple = Color.rgb(106, 27, 154)
    private val teal = Color.rgb(0, 108, 103)

    val emergencies: List<Emergency> = listOf(
        emergency(
            id = 1,
            nameEnglish = "Snake Bite",
            nameKannada = "ಹಾವು ಕಚ್ಚುವುದು",
            icon = "🚑",
            color = red,
            actionsEnglish = listOf(
                "Keep the person calm and still",
                "Immobilize the bitten limb",
                "Remove tight clothing or jewelry",
                "Take to hospital immediately"
            ),
            actionsKannada = listOf(
                "ವ್ಯಕ್ತಿಯನ್ನು ಶಾಂತವಾಗಿರಿಸಿ ಮತ್ತು ಚಲಿಸದಂತೆ ಮಾಡಿ",
                "ಕಚ್ಚಿದ ಅಂಗವನ್ನು ಚಲಿಸದಂತೆ ಇಡಿ",
                "ಬಿಗಿಯಾದ ವಸ್ತುಗಳನ್ನು ತೆಗೆದುಹಾಕಿ",
                "ತಕ್ಷಣ ಆಸ್ಪತ್ರೆಗೆ ಕರೆದೊಯ್ಯಿರಿ"
            ),
            dosEnglish = listOf("Keep limb below heart", "Note time of bite"),
            dosKannada = listOf("ಅಂಗವನ್ನು ಹೃದಯದ ಕೆಳಗೆ ಇಡಿ", "ಕಚ್ಚಿದ ಸಮಯವನ್ನು ಗಮನಿಸಿ"),
            dontsEnglish = listOf("Do not cut or suck", "Do not tie tightly"),
            dontsKannada = listOf("ಕತ್ತರಿಸಬೇಡಿ / ಹೀರಬೇಡಿ", "ಬಿಗಿಯಾಗಿ ಕಟ್ಟಬೇಡಿ")
        ),
        emergency(
            id = 2,
            nameEnglish = "Dog Bite",
            nameKannada = "ನಾಯಿ ಕಚ್ಚುವುದು",
            icon = "🐕",
            color = orange,
            actionsEnglish = listOf(
                "Wash wound with soap and water",
                "Apply antiseptic",
                "Cover with clean cloth",
                "Visit hospital for vaccine"
            ),
            actionsKannada = listOf(
                "ಗಾಯವನ್ನು ಸಾಬೂನು ಮತ್ತು ನೀರಿನಿಂದ ತೊಳೆಯಿರಿ",
                "ಅಂಟಿಸೆಪ್ಟಿಕ್ ಬಳಸಿ",
                "ಸ್ವಚ್ಛ ಬಟ್ಟೆಯಿಂದ ಮುಚ್ಚಿ",
                "ಲಸಿಕೆಗಾಗಿ ಆಸ್ಪತ್ರೆಗೆ ಹೋಗಿ"
            ),
            dosEnglish = listOf("Clean for 10 minutes", "Take rabies vaccine"),
            dosKannada = listOf("10 ನಿಮಿಷ ತೊಳೆಯಿರಿ", "ರೇಬೀಸ್ ಲಸಿಕೆ ತೆಗೆದುಕೊಳ್ಳಿ"),
            dontsEnglish = listOf("Do not ignore", "Do not apply oil"),
            dontsKannada = listOf("ನಿರ್ಲಕ್ಷಿಸಬೇಡಿ", "ಎಣ್ಣೆ ಬಳಸದಿರಿ")
        ),
        emergency(
            id = 3,
            nameEnglish = "Choking (Adult)",
            nameKannada = "ಉಸಿರುಗಟ್ಟಿಕೆ - ವಯಸ್ಕ",
            icon = "😮‍💨",
            color = blue,
            actionsEnglish = listOf(
                "Ask if they can cough",
                "Give 5 back blows",
                "Give abdominal thrusts",
                "Call emergency if needed"
            ),
            actionsKannada = listOf(
                "ಕೆಮ್ಮಬಹುದೇ ಎಂದು ಕೇಳಿ",
                "ಬೆನ್ನಿಗೆ 5 ಬಾರಿ ಹೊಡೆದು ಸಹಾಯ ಮಾಡಿ",
                "ಹೊಟ್ಟೆಗೆ ಒತ್ತಡ ನೀಡಿ",
                "ಅಗತ್ಯವಿದ್ದರೆ ತುರ್ತು ಸಹಾಯ ಕರೆ ಮಾಡಿ"
            ),
            dosEnglish = listOf("Act quickly", "Stay calm"),
            dosKannada = listOf("ತಕ್ಷಣ ಕ್ರಮ ಕೈಗೊಳ್ಳಿ", "ಶಾಂತವಾಗಿರಿ"),
            dontsEnglish = listOf("Do not give water", "Do not panic"),
            dontsKannada = listOf("ನೀರು ಕೊಡಬೇಡಿ", "ಗಾಬರಿಯಾಗಬೇಡಿ")
        ),
        emergency(
            id = 4,
            nameEnglish = "Choking (Child)",
            nameKannada = "ಮಕ್ಕಳ ಉಸಿರುಗಟ್ಟಿಕೆ",
            icon = "👶",
            color = green,
            actionsEnglish = listOf(
                "Hold child face down",
                "Give gentle back blows",
                "Give chest thrusts",
                "Call emergency"
            ),
            actionsKannada = listOf(
                "ಮಗುವನ್ನು ಮುಖ ಕೆಳಗಿಟ್ಟು ಹಿಡಿಯಿರಿ",
                "ನಿಧಾನವಾಗಿ ಬೆನ್ನಿಗೆ ಹೊಡೆದು ಸಹಾಯ ಮಾಡಿ",
                "ಎದೆಗೆ ಒತ್ತಡ ನೀಡಿ",
                "ತುರ್ತು ಸಹಾಯ ಕರೆ ಮಾಡಿ"
            ),
            dosEnglish = listOf("Support head", "Keep airway clear"),
            dosKannada = listOf("ತಲೆ ಬೆಂಬಲಿಸಿ", "ಉಸಿರಿನ ದಾರಿ ತೆರೆದಿರಲಿ"),
            dontsEnglish = listOf("Do not shake child", "Do not put fingers blindly in mouth"),
            dontsKannada = listOf("ಮಗುವನ್ನು ಅಲುಗಾಡಿಸಬೇಡಿ", "ಬಾಯಿಗೆ ಅಂಧವಾಗಿ ಬೆರಳು ಹಾಕಬೇಡಿ")
        ),
        emergency(
            id = 5,
            nameEnglish = "Heart Attack",
            nameKannada = "ಹೃದಯಾಘಾತ",
            icon = "❤️",
            color = red,
            actionsEnglish = listOf(
                "Make person sit and rest",
                "Loosen tight clothes",
                "Give aspirin if available",
                "Call ambulance"
            ),
            actionsKannada = listOf(
                "ವ್ಯಕ್ತಿಯನ್ನು ಕುಳ್ಳಿರಿಸಿ ವಿಶ್ರಾಂತಿ ಕೊಡಿಸಿ",
                "ಬಿಗಿಯಾದ ಬಟ್ಟೆ ಸಡಿಲಗೊಳಿಸಿ",
                "ಆಸ್ಪಿರಿನ್ ಕೊಡಿ (ಲಭ್ಯವಿದ್ದರೆ)",
                "ಆಂಬುಲೆನ್ಸ್ ಕರೆ ಮಾಡಿ"
            ),
            dosEnglish = listOf("Stay calm", "Monitor breathing"),
            dosKannada = listOf("ಶಾಂತವಾಗಿರಿ", "ಉಸಿರಾಟ ಗಮನಿಸಿ"),
            dontsEnglish = listOf("Do not let them walk", "Do not delay"),
            dontsKannada = listOf("ನಡೆಯಲು ಬಿಡಬೇಡಿ", "ವಿಳಂಬ ಮಾಡಬೇಡಿ")
        ),
        emergency(
            id = 6,
            nameEnglish = "Stroke",
            nameKannada = "ಸ್ಟ್ರೋಕ್",
            icon = "🧠",
            color = purple,
            actionsEnglish = listOf(
                "Check FAST signs",
                "Lay person safely",
                "Do not give food or water",
                "Call emergency"
            ),
            actionsKannada = listOf(
                "FAST ಲಕ್ಷಣಗಳನ್ನು ಪರಿಶೀಲಿಸಿ",
                "ಸುರಕ್ಷಿತವಾಗಿ ಮಲಗಿಸಿ",
                "ಆಹಾರ/ನೀರು ಕೊಡಬೇಡಿ",
                "ತುರ್ತು ಸಹಾಯ ಕರೆ ಮಾಡಿ"
            ),
            dosEnglish = listOf("Note time symptoms started", "Keep head slightly raised"),
            dosKannada = listOf("ಲಕ್ಷಣ ಆರಂಭವಾದ ಸಮಯ ಗಮನಿಸಿ", "ತಲೆಯನ್ನು ಸ್ವಲ್ಪ ಎತ್ತಿರಿಸಿ"),
            dontsEnglish = listOf("Do not give food or water", "Do not let them sleep without help"),
            dontsKannada = listOf("ಆಹಾರ/ನೀರು ಕೊಡಬೇಡಿ", "ಸಹಾಯವಿಲ್ಲದೆ ಮಲಗಲು ಬಿಡಬೇಡಿ")
        ),
        emergency(
            id = 7,
            nameEnglish = "Burns (Thermal)",
            nameKannada = "ಬಿಸಿ ಸುಟ್ಟು ಗಾಯ",
            icon = "🔥",
            color = orange,
            actionsEnglish = listOf(
                "Cool with running water",
                "Remove tight items",
                "Cover with clean cloth",
                "Seek medical help"
            ),
            actionsKannada = listOf(
                "ನೀರಿನಿಂದ ತಂಪುಮಾಡಿ",
                "ಬಿಗಿಯಾದ ವಸ್ತು ತೆಗೆದುಹಾಕಿ",
                "ಸ್ವಚ್ಛ ಬಟ್ಟೆಯಿಂದ ಮುಚ್ಚಿ",
                "ವೈದ್ಯರನ್ನು ಸಂಪರ್ಕಿಸಿ"
            ),
            dosEnglish = listOf("Cool burn for 20 minutes", "Cover with clean dry cloth"),
            dosKannada = listOf("20 ನಿಮಿಷ ಸುಟ್ಟ ಗಾಯ ತಂಪುಮಾಡಿ", "ಸ್ವಚ್ಛ ಒಣ ಬಟ್ಟೆಯಿಂದ ಮುಚ್ಚಿ"),
            dontsEnglish = listOf("No butter", "No ice"),
            dontsKannada = listOf("ಬೆಣ್ಣೆ ಹಾಕಬೇಡಿ", "ಐಸ್ ಹಾಕಬೇಡಿ")
        ),
        emergency(
            id = 8,
            nameEnglish = "Burns (Chemical)",
            nameKannada = "ರಾಸಾಯನಿಕ ಸುಟ್ಟು ಗಾಯ",
            icon = "🧪",
            color = teal,
            actionsEnglish = listOf(
                "Wash with water immediately",
                "Remove contaminated clothes",
                "Avoid touching chemical",
                "Go to hospital"
            ),
            actionsKannada = listOf(
                "ತಕ್ಷಣ ನೀರಿನಿಂದ ತೊಳೆಯಿರಿ",
                "ಬಟ್ಟೆ ತೆಗೆದುಹಾಕಿ",
                "ಸ್ಪರ್ಶಿಸಬೇಡಿ",
                "ಆಸ್ಪತ್ರೆಗೆ ಹೋಗಿ"
            ),
            dosEnglish = listOf("Wear gloves if available", "Rinse for at least 20 minutes"),
            dosKannada = listOf("ಲಭ್ಯವಿದ್ದರೆ ಕೈಗವಸು ಧರಿಸಿ", "ಕನಿಷ್ಠ 20 ನಿಮಿಷ ತೊಳೆಯಿರಿ"),
            dontsEnglish = listOf("Do not rub the skin", "Do not apply creams"),
            dontsKannada = listOf("ಚರ್ಮವನ್ನು ಒರೆಸಬೇಡಿ", "ಕ್ರೀಮ್ ಹಚ್ಚಬೇಡಿ")
        ),
        emergency(
            id = 9,
            nameEnglish = "Drowning",
            nameKannada = "ಮುಳುಗುವುದು",
            icon = "🌊",
            color = blue,
            actionsEnglish = listOf(
                "Remove from water",
                "Check breathing",
                "Start CPR if needed",
                "Call emergency"
            ),
            actionsKannada = listOf(
                "ನೀರಿನಿಂದ ಹೊರತೆಗೆಡಿ",
                "ಉಸಿರಾಟ ಪರಿಶೀಲಿಸಿ",
                "ಅಗತ್ಯವಿದ್ದರೆ CPR ಮಾಡಿ",
                "ತುರ್ತು ಸಹಾಯ ಕರೆ ಮಾಡಿ"
            ),
            dosEnglish = listOf("Keep person warm", "Place on side if breathing"),
            dosKannada = listOf("ವ್ಯಕ್ತಿಯನ್ನು ಬೆಚ್ಚಗಿರಿಸಿ", "ಉಸಿರಿದ್ದರೆ ಬದಿಗೆ ಮಲಗಿಸಿ"),
            dontsEnglish = listOf("Do not enter unsafe water", "Do not delay CPR"),
            dontsKannada = listOf("ಅಪಾಯಕಾರಿ ನೀರಿಗೆ ಇಳಿಯಬೇಡಿ", "CPR ವಿಳಂಬ ಮಾಡಬೇಡಿ")
        ),
        emergency(
            id = 10,
            nameEnglish = "Fracture",
            nameKannada = "ಎಲುಬು ಮುರಿತ",
            icon = "🦴",
            color = green,
            actionsEnglish = listOf(
                "Keep still",
                "Support with splint",
                "Apply ice",
                "Go to hospital"
            ),
            actionsKannada = listOf(
                "ಚಲಿಸದಂತೆ ಇಡಿ",
                "ಸ್ಪ್ಲಿಂಟ್ ಬಳಸಿ ಬೆಂಬಲಿಸಿ",
                "ಐಸ್ ಹಾಕಿ",
                "ಆಸ್ಪತ್ರೆಗೆ ಹೋಗಿ"
            ),
            dosEnglish = listOf("Support injured area", "Wrap ice in cloth"),
            dosKannada = listOf("ಗಾಯಗೊಂಡ ಭಾಗಕ್ಕೆ ಬೆಂಬಲ ನೀಡಿ", "ಐಸ್ ಅನ್ನು ಬಟ್ಟೆಯಲ್ಲಿ ಸುತ್ತಿ"),
            dontsEnglish = listOf("Do not straighten bone", "Do not move unnecessarily"),
            dontsKannada = listOf("ಎಲುಬನ್ನು ನೇರ ಮಾಡಬೇಡಿ", "ಅಗತ್ಯವಿಲ್ಲದೆ ಚಲಿಸಬೇಡಿ")
        ),
        emergency(
            id = 11,
            nameEnglish = "Severe Bleeding",
            nameKannada = "ತೀವ್ರ ರಕ್ತಸ್ರಾವ",
            icon = "🩸",
            color = red,
            actionsEnglish = listOf(
                "Apply direct pressure",
                "Elevate injured part",
                "Use bandage",
                "Call emergency"
            ),
            actionsKannada = listOf(
                "ಒತ್ತಡ ನೀಡಿ",
                "ಗಾಯಗೊಂಡ ಭಾಗ ಎತ್ತಿ",
                "ಬ್ಯಾಂಡೇಜ್ ಹಾಕಿ",
                "ತುರ್ತು ಸಹಾಯ ಕರೆ ಮಾಡಿ"
            ),
            dosEnglish = listOf("Use clean cloth or bandage", "Keep steady pressure"),
            dosKannada = listOf("ಸ್ವಚ್ಛ ಬಟ್ಟೆ ಅಥವಾ ಬ್ಯಾಂಡೇಜ್ ಬಳಸಿ", "ನಿರಂತರ ಒತ್ತಡ ನೀಡಿ"),
            dontsEnglish = listOf("Do not remove soaked cloth", "Do not press on embedded object"),
            dontsKannada = listOf("ರಕ್ತ ತೋಯ್ದ ಬಟ್ಟೆ ತೆಗೆದುಹಾಕಬೇಡಿ", "ಒಳಗೆ ಸಿಕ್ಕಿದ ವಸ್ತುವಿನ ಮೇಲೆ ಒತ್ತಬೇಡಿ")
        ),
        emergency(
            id = 12,
            nameEnglish = "Electric Shock",
            nameKannada = "ವಿದ್ಯುತ್ ಶಾಕ್",
            icon = "⚡",
            color = orange,
            actionsEnglish = listOf(
                "Turn off power",
                "Do not touch directly",
                "Check breathing",
                "Call help"
            ),
            actionsKannada = listOf(
                "ವಿದ್ಯುತ್ ನಿಲ್ಲಿಸಿ",
                "ನೇರವಾಗಿ ಮುಟ್ಟಬೇಡಿ",
                "ಉಸಿರಾಟ ಪರಿಶೀಲಿಸಿ",
                "ಸಹಾಯ ಕರೆ ಮಾಡಿ"
            ),
            dosEnglish = listOf("Use dry non-metal object if needed", "Start CPR if trained and needed"),
            dosKannada = listOf("ಅಗತ್ಯವಿದ್ದರೆ ಒಣ ಲೋಹವಲ್ಲದ ವಸ್ತು ಬಳಸಿ", "ತರಬೇತಿ ಇದ್ದರೆ ಮತ್ತು ಅಗತ್ಯವಿದ್ದರೆ CPR ಮಾಡಿ"),
            dontsEnglish = listOf("Do not touch before power is off", "Do not use wet hands"),
            dontsKannada = listOf("ವಿದ್ಯುತ್ ನಿಲ್ಲಿಸುವ ಮೊದಲು ಮುಟ್ಟಬೇಡಿ", "ಒದ್ದೆ ಕೈಗಳಿಂದ ಮುಟ್ಟಬೇಡಿ")
        ),
        emergency(
            id = 13,
            nameEnglish = "Poisoning",
            nameKannada = "ವಿಷ ಸೇವನೆ",
            icon = "☠️",
            color = purple,
            actionsEnglish = listOf(
                "Identify substance",
                "Do not induce vomiting",
                "Give water if safe",
                "Call hospital"
            ),
            actionsKannada = listOf(
                "ಯಾವ ವಿಷ ಎಂದು ಗುರುತಿಸಿ",
                "ವಾಂತಿ ಮಾಡಿಸಬೇಡಿ",
                "ಸುರಕ್ಷಿತವಾಗಿದ್ದರೆ ನೀರು ಕೊಡಿ",
                "ಆಸ್ಪತ್ರೆಗೆ ಸಂಪರ್ಕಿಸಿ"
            ),
            dosEnglish = listOf("Keep container or label", "Call poison help or hospital"),
            dosKannada = listOf("ಡಬ್ಬಿ ಅಥವಾ ಲೇಬಲ್ ಉಳಿಸಿ", "ವಿಷ ಸಹಾಯವಾಣಿ ಅಥವಾ ಆಸ್ಪತ್ರೆಗೆ ಕರೆ ಮಾಡಿ"),
            dontsEnglish = listOf("Do not induce vomiting", "Do not give anything if unconscious"),
            dontsKannada = listOf("ವಾಂತಿ ಮಾಡಿಸಬೇಡಿ", "ಅರಿವಿಲ್ಲದಿದ್ದರೆ ಏನೂ ಕೊಡಬೇಡಿ")
        ),
        emergency(
            id = 14,
            nameEnglish = "Eye Injury",
            nameKannada = "ಕಣ್ಣು ಗಾಯ",
            icon = "👁️",
            color = teal,
            actionsEnglish = listOf(
                "Do not rub eye",
                "Rinse with clean water",
                "Cover eye",
                "Visit doctor"
            ),
            actionsKannada = listOf(
                "ಕಣ್ಣು ಒರೆಸಬೇಡಿ",
                "ನೀರಿನಿಂದ ತೊಳೆಯಿರಿ",
                "ಮುಚ್ಚಿ",
                "ವೈದ್ಯರನ್ನು ನೋಡಿ"
            ),
            dosEnglish = listOf("Use clean running water", "Cover both eyes if movement hurts"),
            dosKannada = listOf("ಸ್ವಚ್ಛ ಹರಿಯುವ ನೀರು ಬಳಸಿ", "ಚಲನೆ ನೋವಾದರೆ ಎರಡೂ ಕಣ್ಣು ಮುಚ್ಚಿ"),
            dontsEnglish = listOf("Do not rub eye", "Do not remove stuck object"),
            dontsKannada = listOf("ಕಣ್ಣು ಒರೆಸಬೇಡಿ", "ಸಿಕ್ಕಿಕೊಂಡ ವಸ್ತು ತೆಗೆದುಹಾಕಬೇಡಿ")
        ),
        emergency(
            id = 15,
            nameEnglish = "Head Injury",
            nameKannada = "ತಲೆ ಗಾಯ",
            icon = "🧠",
            color = blue,
            actionsEnglish = listOf(
                "Keep still",
                "Check consciousness",
                "Stop bleeding",
                "Go to hospital"
            ),
            actionsKannada = listOf(
                "ಚಲಿಸದಂತೆ ಇಡಿ",
                "ಅರಿವು ಪರಿಶೀಲಿಸಿ",
                "ರಕ್ತ ನಿಲ್ಲಿಸಿ",
                "ಆಸ್ಪತ್ರೆಗೆ ಹೋಗಿ"
            ),
            dosEnglish = listOf("Apply gentle pressure to bleeding", "Watch for vomiting or confusion"),
            dosKannada = listOf("ರಕ್ತಸ್ರಾವಕ್ಕೆ ನಿಧಾನ ಒತ್ತಡ ನೀಡಿ", "ವಾಂತಿ ಅಥವಾ ಗೊಂದಲ ಗಮನಿಸಿ"),
            dontsEnglish = listOf("Do not give alcohol or sleeping pills", "Do not move if neck injury suspected"),
            dontsKannada = listOf("ಮದ್ಯ ಅಥವಾ ನಿದ್ರೆ ಮಾತ್ರೆ ಕೊಡಬೇಡಿ", "ಕುತ್ತಿಗೆ ಗಾಯ ಶಂಕೆ ಇದ್ದರೆ ಚಲಿಸಬೇಡಿ")
        ),
        emergency(
            id = 16,
            nameEnglish = "Asthma Attack",
            nameKannada = "ಆಸ್ತಮಾ ದಾಳಿ",
            icon = "😤",
            color = green,
            actionsEnglish = listOf(
                "Sit upright",
                "Use inhaler",
                "Stay calm",
                "Seek help"
            ),
            actionsKannada = listOf(
                "ನೇರವಾಗಿ ಕುಳ್ಳಿರಿಸಿ",
                "ಇನ್ಹೇಲರ್ ಬಳಸಿ",
                "ಶಾಂತವಾಗಿರಿ",
                "ಸಹಾಯ ಪಡೆಯಿರಿ"
            ),
            dosEnglish = listOf("Help use prescribed inhaler", "Loosen tight clothing"),
            dosKannada = listOf("ನಿರ್ದಿಷ್ಟ ಇನ್ಹೇಲರ್ ಬಳಸಲು ಸಹಾಯ ಮಾಡಿ", "ಬಿಗಿಯಾದ ಬಟ್ಟೆ ಸಡಿಲಗೊಳಿಸಿ"),
            dontsEnglish = listOf("Do not make them lie flat", "Do not expose to smoke or dust"),
            dontsKannada = listOf("ಸಮತಟ್ಟಾಗಿ ಮಲಗಿಸಬೇಡಿ", "ಹೊಗೆ ಅಥವಾ ಧೂಳಿಗೆ ಒಡ್ಡಬೇಡಿ")
        ),
        emergency(
            id = 17,
            nameEnglish = "Diabetic Emergency",
            nameKannada = "ಮಧುಮೇಹ ತುರ್ತು ಪರಿಸ್ಥಿತಿ",
            icon = "🍬",
            color = red,
            actionsEnglish = listOf(
                "Check symptoms",
                "Give sugar if conscious",
                "Monitor condition",
                "Go to hospital"
            ),
            actionsKannada = listOf(
                "ಲಕ್ಷಣ ಪರಿಶೀಲಿಸಿ",
                "ಅರಿವಿದ್ದರೆ ಸಕ್ಕರೆ ಕೊಡಿ",
                "ಸ್ಥಿತಿ ಗಮನಿಸಿ",
                "ಆಸ್ಪತ್ರೆಗೆ ಹೋಗಿ"
            ),
            dosEnglish = listOf("Give sweet drink if fully awake", "Recheck after 10 minutes"),
            dosKannada = listOf("ಪೂರ್ಣ ಅರಿವಿದ್ದರೆ ಸಿಹಿ ಪಾನೀಯ ಕೊಡಿ", "10 ನಿಮಿಷದ ನಂತರ ಮತ್ತೆ ಪರಿಶೀಲಿಸಿ"),
            dontsEnglish = listOf("Do not give food if unconscious", "Do not leave alone"),
            dontsKannada = listOf("ಅರಿವಿಲ್ಲದಿದ್ದರೆ ಆಹಾರ ಕೊಡಬೇಡಿ", "ಒಬ್ಬರನ್ನೇ ಬಿಡಬೇಡಿ")
        ),
        emergency(
            id = 18,
            nameEnglish = "Fever / Heat Stroke",
            nameKannada = "ಜ್ವರ / ಬಿಸಿಗಾಳಿ",
            icon = "🌡️",
            color = orange,
            actionsEnglish = listOf(
                "Move to cool place",
                "Give fluids",
                "Cool body",
                "Seek help"
            ),
            actionsKannada = listOf(
                "ತಂಪಾದ ಸ್ಥಳಕ್ಕೆ ತೆಗೆದುಕೊಳ್ಳಿ",
                "ದ್ರವ ನೀಡಿ",
                "ದೇಹ ತಂಪುಮಾಡಿ",
                "ಸಹಾಯ ಪಡೆಯಿರಿ"
            ),
            dosEnglish = listOf("Remove excess clothing", "Sip water or ORS if awake"),
            dosKannada = listOf("ಹೆಚ್ಚಿನ ಬಟ್ಟೆ ತೆಗೆದುಹಾಕಿ", "ಅರಿವಿದ್ದರೆ ನೀರು ಅಥವಾ ORS ಕುಡಿಯಿಸಿ"),
            dontsEnglish = listOf("Do not give very cold bath suddenly", "Do not give fluids if unconscious"),
            dontsKannada = listOf("ಹಠಾತ್ ತುಂಬಾ ಚಳಿ ಸ್ನಾನ ಮಾಡಿಸಬೇಡಿ", "ಅರಿವಿಲ್ಲದಿದ್ದರೆ ದ್ರವ ಕೊಡಬೇಡಿ")
        ),
        emergency(
            id = 19,
            nameEnglish = "Allergic Reaction",
            nameKannada = "ಅಲರ್ಜಿಯ ಪ್ರತಿಕ್ರಿಯೆ",
            icon = "🤧",
            color = purple,
            actionsEnglish = listOf(
                "Identify allergen",
                "Give medicine",
                "Use EpiPen if severe",
                "Call emergency"
            ),
            actionsKannada = listOf(
                "ಕಾರಣ ಗುರುತಿಸಿ",
                "ಔಷಧ ಕೊಡಿ",
                "ಗಂಭೀರವಾದರೆ ಎಪಿಪೆನ್ ಬಳಸಿ",
                "ತುರ್ತು ಸಹಾಯ ಕರೆ ಮಾಡಿ"
            ),
            dosEnglish = listOf("Remove allergen if safe", "Watch breathing and swelling"),
            dosKannada = listOf("ಸುರಕ್ಷಿತವಾಗಿದ್ದರೆ ಅಲರ್ಜನ್ ತೆಗೆದುಹಾಕಿ", "ಉಸಿರಾಟ ಮತ್ತು ಊತ ಗಮನಿಸಿ"),
            dontsEnglish = listOf("Do not delay epinephrine if severe", "Do not give oral medicine if choking"),
            dontsKannada = listOf("ಗಂಭೀರವಾದರೆ ಎಪಿನೆಫ್ರಿನ್ ವಿಳಂಬ ಮಾಡಬೇಡಿ", "ಉಸಿರುಗಟ್ಟುತ್ತಿದ್ದರೆ ಬಾಯಿಯಿಂದ ಔಷಧ ಕೊಡಬೇಡಿ")
        ),
        emergency(
            id = 20,
            nameEnglish = "Spinal Injury",
            nameKannada = "ಮೂಳೆಯ ಗಾಯ",
            icon = "🧍",
            color = teal,
            actionsEnglish = listOf(
                "Do not move person",
                "Keep head aligned",
                "Support neck",
                "Call emergency"
            ),
            actionsKannada = listOf(
                "ವ್ಯಕ್ತಿಯನ್ನು ಚಲಿಸಬೇಡಿ",
                "ತಲೆ ಸರಿಯಾಗಿ ಇಡಿ",
                "ಕುತ್ತಿಗೆ ಬೆಂಬಲಿಸಿ",
                "ತುರ್ತು ಸಹಾಯ ಕರೆ ಮಾಡಿ"
            ),
            dosEnglish = listOf("Keep person still", "Hold head and neck steady"),
            dosKannada = listOf("ವ್ಯಕ್ತಿಯನ್ನು ಸ್ಥಿರವಾಗಿರಿಸಿ", "ತಲೆ ಮತ್ತು ಕುತ್ತಿಗೆ ಸ್ಥಿರವಾಗಿ ಹಿಡಿಯಿರಿ"),
            dontsEnglish = listOf("Do not bend neck or back", "Do not remove helmet unless breathing is blocked"),
            dontsKannada = listOf("ಕುತ್ತಿಗೆ ಅಥವಾ ಬೆನ್ನು ಬಾಗಿಸಬೇಡಿ", "ಉಸಿರಾಟ ತಡೆಯದಿದ್ದರೆ ಹೆಲ್ಮೆಟ್ ತೆಗೆದುಹಾಕಬೇಡಿ")
        )
    )

    fun find(id: Int): Emergency = emergencies.first { it.id == id }

    private fun emergency(
        id: Int,
        nameEnglish: String,
        nameKannada: String,
        icon: String,
        color: Int,
        actionsEnglish: List<String>,
        actionsKannada: List<String>,
        dosEnglish: List<String>,
        dosKannada: List<String>,
        dontsEnglish: List<String>,
        dontsKannada: List<String>
    ): Emergency {
        val count = minOf(actionsEnglish.size, actionsKannada.size)
        val steps = (0 until count).map { index ->
            FirstAidStep(
                titleEnglish = "Step ${index + 1}",
                titleKannada = "ಹಂತ ${index + 1}",
                bodyEnglish = actionsEnglish[index],
                bodyKannada = actionsKannada[index]
            )
        }
        return Emergency(id, nameEnglish, nameKannada, icon, color, steps, dosEnglish, dosKannada, dontsEnglish, dontsKannada)
    }
}
