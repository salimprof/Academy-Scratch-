package com.example.i18n

import com.example.domain.engine.BlockCategory
import com.example.domain.engine.BlockCondition
import com.example.domain.engine.BlockInstance
import com.example.domain.engine.BlockType
import com.example.domain.engine.ConditionType

object BlockLocalization {
    fun categoryLabel(category: BlockCategory, lang: AppLanguage): String = when (category) {
        BlockCategory.EVENTS -> lt("الأحداث", "Événements", "Events").get(lang)
        BlockCategory.MOTION -> lt("الحركة", "Mouvement", "Motion").get(lang)
        BlockCategory.LOOKS -> lt("المظهر", "Apparence", "Looks").get(lang)
        BlockCategory.SOUND -> lt("الصوت", "Son", "Sound").get(lang)
        BlockCategory.CONTROL -> lt("التحكم", "Contrôle", "Control").get(lang)
        BlockCategory.SENSING -> lt("الاستشعار", "Capteurs", "Sensing").get(lang)
        BlockCategory.VARIABLES -> lt("المتغيرات", "Variables", "Variables").get(lang)
    }

    fun paletteLabel(type: BlockType, lang: AppLanguage): String = when (type) {
        BlockType.ON_GREEN_FLAG -> lt("عند نقر العلم الأخضر", "Quand drapeau vert cliqué", "When green flag clicked").get(lang)
        BlockType.ON_SPRITE_CLICK -> lt("عند نقر الكائن", "Quand ce lutin cliqué", "When this sprite clicked").get(lang)
        BlockType.ON_KEY_PRESS -> lt("عند ضغط زر الاتجاه", "Quand touche direction", "When direction key pressed").get(lang)
        BlockType.ON_RECEIVE_MESSAGE -> lt("عندما أستقبل رسالة", "Quand je reçois message", "When I receive message").get(lang)
        BlockType.MOVE_STEPS -> lt("تحرك خطوات", "Avancer de pas", "Move steps").get(lang)
        BlockType.TURN_RIGHT -> lt("استدر لليمين", "Tourner à droite", "Turn right").get(lang)
        BlockType.TURN_LEFT -> lt("استدر لليسار", "Tourner à gauche", "Turn left").get(lang)
        BlockType.POINT_DIRECTION -> lt("اتجه نحو", "S'orienter à", "Point in direction").get(lang)
        BlockType.GO_TO_XY -> lt("اذهب إلى (س، ص)", "Aller à (x, y)", "Go to (x, y)").get(lang)
        BlockType.CHANGE_X -> lt("غيّر س بمقدار", "Ajouter à x", "Change x by").get(lang)
        BlockType.CHANGE_Y -> lt("غيّر ص بمقدار", "Ajouter à y", "Change y by").get(lang)
        BlockType.SAY -> lt("قل رسالة", "Dire message", "Say message").get(lang)
        BlockType.NEXT_COSTUME -> lt("المظهر التالي", "Costume suivant", "Next costume").get(lang)
        BlockType.SET_SIZE -> lt("اجعل الحجم %", "Mettre taille à %", "Set size to %").get(lang)
        BlockType.SET_LAMP -> lt("تحكم بالمصباح", "État de la lampe", "Set lamp state").get(lang)
        BlockType.SET_TRAFFIC_LIGHT -> lt("لون إشارة المرور", "Couleur du feu", "Set traffic light").get(lang)
        BlockType.PLAY_BEEP -> lt("شغّل نغمة", "Jouer un bip", "Play tone").get(lang)
        BlockType.WAIT -> lt("انتظر ثوانٍ", "Attendre secondes", "Wait seconds").get(lang)
        BlockType.REPEAT -> lt("كرّر مرات", "Répéter fois", "Repeat times").get(lang)
        BlockType.IF_THEN -> lt("إذا تحقق الشرط", "Si condition alors", "If condition then").get(lang)
        BlockType.IF_ELSE -> lt("إذا وإلا", "Si ... sinon", "If ... else").get(lang)
        BlockType.BROADCAST -> lt("بثّ رسالة", "Envoyer à tous", "Broadcast message").get(lang)
        BlockType.COLLECT_STAR -> lt("التقط النجمة", "Collecter l'étoile", "Collect star").get(lang)
        BlockType.SET_VAR -> lt("اجعل المتغير يساوي", "Mettre variable à", "Set variable to").get(lang)
        BlockType.CHANGE_VAR -> lt("غيّر المتغير بمقدار", "Ajouter à variable", "Change variable by").get(lang)
        BlockType.RESET_TIMER -> lt("أعد ضبط المؤقت", "Réinitialiser chrono", "Reset timer").get(lang)
    }

    fun formatBlock(block: BlockInstance, lang: AppLanguage): String = when (block.type) {
        BlockType.ON_GREEN_FLAG -> lt("عند نقر العلم الأخضر", "Quand drapeau vert cliqué", "When green flag clicked").get(lang)
        BlockType.ON_SPRITE_CLICK -> lt("عند نقر الكائن", "Quand ce lutin est cliqué", "When sprite clicked").get(lang)
        BlockType.ON_KEY_PRESS -> lt(
            "عند ضغط زر [${block.textParam}]",
            "Quand touche [${block.textParam}]",
            "When [${block.textParam}] pressed"
        ).get(lang)
        BlockType.ON_RECEIVE_MESSAGE -> lt(
            "عندما أستقبل [${block.textParam}]",
            "Quand je reçois [${block.textParam}]",
            "When I receive [${block.textParam}]"
        ).get(lang)
        BlockType.MOVE_STEPS -> lt(
            "تحرّك (${block.numParam}) خطوة",
            "Avancer de (${block.numParam}) pas",
            "Move (${block.numParam}) steps"
        ).get(lang)
        BlockType.TURN_RIGHT -> lt(
            "استدر يميناً (${block.numParam}°)",
            "Tourner à droite (${block.numParam}°)",
            "Turn right (${block.numParam}°)"
        ).get(lang)
        BlockType.TURN_LEFT -> lt(
            "استدر يساراً (${block.numParam}°)",
            "Tourner à gauche (${block.numParam}°)",
            "Turn left (${block.numParam}°)"
        ).get(lang)
        BlockType.POINT_DIRECTION -> lt(
            "اتجه نحو (${block.numParam}°)",
            "S'orienter à (${block.numParam}°)",
            "Point in direction (${block.numParam}°)"
        ).get(lang)
        BlockType.GO_TO_XY -> lt(
            "اذهب إلى س:(${block.numParam}) ص:(${block.numParam2})",
            "Aller à x:(${block.numParam}) y:(${block.numParam2})",
            "Go to x:(${block.numParam}) y:(${block.numParam2})"
        ).get(lang)
        BlockType.CHANGE_X -> lt(
            "غيّر س بمقدار (${block.numParam})",
            "Ajouter (${block.numParam}) à x",
            "Change x by (${block.numParam})"
        ).get(lang)
        BlockType.CHANGE_Y -> lt(
            "غيّر ص بمقدار (${block.numParam})",
            "Ajouter (${block.numParam}) à y",
            "Change y by (${block.numParam})"
        ).get(lang)
        BlockType.SAY -> lt(
            "قل «${block.textParam}» لمدة (${block.numParam})ث",
            "Dire « ${block.textParam} » (${block.numParam})s",
            "Say \"${block.textParam}\" (${block.numParam})s"
        ).get(lang)
        BlockType.NEXT_COSTUME -> lt("المظهر التالي", "Costume suivant", "Next costume").get(lang)
        BlockType.SET_SIZE -> lt(
            "اجعل الحجم (${block.numParam}%)",
            "Mettre taille à (${block.numParam}%)",
            "Set size to (${block.numParam}%)"
        ).get(lang)
        BlockType.SET_LAMP -> if (block.numParam != 0) {
            lt("شغّل المصباح", "Allumer la lampe", "Turn lamp ON").get(lang)
        } else {
            lt("أطفئ المصباح", "Éteindre la lampe", "Turn lamp OFF").get(lang)
        }
        BlockType.SET_TRAFFIC_LIGHT -> lt(
            "إشارة المرور: ${trafficLabel(block.textParam, lang)}",
            "Feu tricolore : ${trafficLabel(block.textParam, lang)}",
            "Traffic light: ${trafficLabel(block.textParam, lang)}"
        ).get(lang)
        BlockType.PLAY_BEEP -> lt(
            "شغّل نغمة (${block.numParam})",
            "Jouer bip (${block.numParam})",
            "Play beep (${block.numParam})"
        ).get(lang)
        BlockType.WAIT -> lt(
            "انتظر (${block.numParam}) ثانية",
            "Attendre (${block.numParam}) sec",
            "Wait (${block.numParam}) sec"
        ).get(lang)
        BlockType.REPEAT -> lt(
            "كرّر (${block.numParam}) مرات",
            "Répéter (${block.numParam}) fois",
            "Repeat (${block.numParam}) times"
        ).get(lang)
        BlockType.IF_THEN -> lt(
            "إذا <${formatCondition(block.condition, lang)}>",
            "Si <${formatCondition(block.condition, lang)}>",
            "If <${formatCondition(block.condition, lang)}>"
        ).get(lang)
        BlockType.IF_ELSE -> lt(
            "إذا <${formatCondition(block.condition, lang)}> وإلا",
            "Si <${formatCondition(block.condition, lang)}> sinon",
            "If <${formatCondition(block.condition, lang)}> else"
        ).get(lang)
        BlockType.BROADCAST -> lt(
            "بثّ رسالة [${block.textParam}]",
            "Diffuser [${block.textParam}]",
            "Broadcast [${block.textParam}]"
        ).get(lang)
        BlockType.COLLECT_STAR -> lt("التقط النجمة", "Collecter étoile", "Collect star").get(lang)
        BlockType.SET_VAR -> lt(
            "اجعل [${block.textParam}] = (${block.numParam})",
            "Mettre [${block.textParam}] à (${block.numParam})",
            "Set [${block.textParam}] to (${block.numParam})"
        ).get(lang)
        BlockType.CHANGE_VAR -> lt(
            "غيّر [${block.textParam}] بمقدار (${block.numParam})",
            "Ajouter (${block.numParam}) à [${block.textParam}]",
            "Change [${block.textParam}] by (${block.numParam})"
        ).get(lang)
        BlockType.RESET_TIMER -> lt("أعد ضبط المؤقت", "Réinitialiser chrono", "Reset timer").get(lang)
    }

    fun formatCondition(c: BlockCondition, lang: AppLanguage): String = when (c.type) {
        ConditionType.ALWAYS_TRUE -> lt("دائماً صحيح", "Toujours vrai", "Always true").get(lang)
        ConditionType.TOUCHING_GOAL -> lt("ملامس للهدف", "Touche l'arrivée", "Touching goal").get(lang)
        ConditionType.TOUCHING_STAR -> lt("ملامس لنجمة", "Touche une étoile", "Touching star").get(lang)
        ConditionType.TOUCHING_WALL -> lt("جدار أمامي", "Mur devant", "Wall ahead").get(lang)
        ConditionType.VAR_EQUALS -> "${c.varName} = ${c.threshold}"
        ConditionType.VAR_GREATER_THAN -> "${c.varName} > ${c.threshold}"
        ConditionType.TIMER_GREATER_THAN -> lt(
            "المؤقت > ${c.threshold}",
            "Chrono > ${c.threshold}",
            "Timer > ${c.threshold}"
        ).get(lang)
        ConditionType.LAMP_IS_ON -> lt("المصباح مضاء", "Lampe allumée", "Lamp is ON").get(lang)
        ConditionType.KEY_MATCHES -> lt(
            "الزر [${c.keyName}] مضغوط",
            "Touche [${c.keyName}]",
            "Key [${c.keyName}]"
        ).get(lang)
    }

    private fun trafficLabel(raw: String, lang: AppLanguage): String = when (raw.uppercase()) {
        "RED" -> lt("أحمر", "Rouge", "Red").get(lang)
        "YELLOW" -> lt("أصفر", "Jaune", "Yellow").get(lang)
        "GREEN" -> lt("أخضر", "Vert", "Green").get(lang)
        else -> lt("مطفأ", "Éteint", "Off").get(lang)
    }
}
