package net.tommyhellwriter.demo;

import lombok.Getter;

@Getter
public enum RoleType {
    SCHOOL_STUDENT("SCHOOL_STUDENT", "Школьники"),
    COLLEGE_STUDENT("COLLEGE_STUDENT", "Обучающиеся СПО"),
    UNIVERSITY_STUDENT("UNIVERSITY_STUDENT", "Обучающиеся ВУЗов"),
    YOUNG_SCIENTIST("YOUNG_SCIENTIST", "Молодые ученые"),
    RURAL_YOUTH("RURAL_YOUTH", "Сельская молодежь"),
    YOUNG_FAMILY("YOUNG_FAMILY", "Молодые семьи"),
    YOUTH_WORKER("YOUTH_WORKER", "Спецы по работе с молодежью"),
    ENTREPRENEUR("ENTREPRENEUR", "Предприниматели"),
    WORKING_YOUTH("WORKING_YOUTH", "Работающая молодежь"),
    SELF_EMPLOYED("SELF_EMPLOYED", "Самозанятые"),
    UNEMPLOYED_YOUTH("UNEMPLOYED_YOUTH", "Безработная молодежь"),
    YOUTH_IN_DIFFICULTY("YOUTH_IN_DIFFICULTY", "Молодежь в трудной жизненной ситуации"),
    YOUNG_CIVIL_SERVANT("YOUNG_CIVIL_SERVANT", "Молодые госслужащие"),
    MENTOR("MENTOR", "Наставники"),
    SVO_VETERAN("SVO_VETERAN", "Ветераны СВО"),
    OTHER("OTHER", "Другое");

    private final String code;
    private final String displayName;

    RoleType(String code, String displayName) {
        this.code = code;
        this.displayName = displayName;
    }
}