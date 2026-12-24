CREATE TABLE classrooms (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    nm_course VARCHAR(100) NOT NULL,
    title VARCHAR(100) NOT NULL,
    txt_description VARCHAR(300),
    img_url VARCHAR(100) NOT NULL,

    creator_id UUID,
    FOREIGN KEY (creator_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE subjects (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,

    title VARCHAR(100) NOT NULL,
    txt_description VARCHAR(300),
    img_url VARCHAR(100) NOT NULL,

    dt_start DATE NOT NULL,
    dt_end DATE NOT NULL,

    nr_total_hour_count SMALLINT NOT NULL,
    nr_default_class_hours SMALLINT NOT NULL,

    creator_id UUID,
    FOREIGN KEY (creator_id) REFERENCES users(id) ON DELETE CASCADE,

    classroom_id UUID,
    FOREIGN KEY (classroom_id) REFERENCES classrooms(id) ON DELETE CASCADE
);

CREATE TABLE roles (
    id SMALLINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nm_role VARCHAR(30) NOT NULL UNIQUE
);

CREATE TABLE registers (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,

    user_id UUID,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,

    subject_id UUID,
    FOREIGN KEY (subject_id) REFERENCES subjects(id) ON DELETE CASCADE,

    role_id SMALLINT,
    FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE
);

CREATE TABLE absences (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    nr_hours SMALLINT NOT NULL,

    register_id UUID,
    FOREIGN KEY (register_id) REFERENCES registers(id) ON DELETE CASCADE
);

CREATE TABLE tasks (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,

    title VARCHAR(100) NOT NULL,
    txt_description VARCHAR(300),
    type VARCHAR(30) NOT NULL,

    dt_deadline DATE NOT NULL,

    nr_weight_percent REAL NOT NULL,
    nr_max_grades REAL NOT NULL,

    subject_id UUID,
    FOREIGN KEY (subject_id) REFERENCES subjects(id) ON DELETE CASCADE

);

CREATE TABLE grades (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    nr_grade REAL NOT NULL,

    register_id UUID,
    FOREIGN KEY (register_id) REFERENCES registers(id) ON DELETE CASCADE,

    task_id UUID,
    FOREIGN KEY (task_id) REFERENCES tasks(id) ON DELETE CASCADE
);