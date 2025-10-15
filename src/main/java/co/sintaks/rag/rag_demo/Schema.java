package co.sintaks.rag.rag_demo;

public class Schema {
    public static final String schema = "create table BATCH_JOB_EXECUTION\n" +
            "(\n" +
            "    JOB_EXECUTION_ID unknown null,\n" +
            "    VERSION unknown null,\n" +
            "    JOB_INSTANCE_ID unknown null,\n" +
            "    CREATE_TIME unknown null,\n" +
            "    START_TIME unknown null,\n" +
            "    END_TIME unknown null,\n" +
            "    STATUS unknown null,\n" +
            "    EXIT_CODE unknown null,\n" +
            "    EXIT_MESSAGE unknown null,\n" +
            "    LAST_UPDATED unknown null,\n" +
            "    JOB_CONFIGURATION_LOCATION unknown null\n" +
            ");\n" +
            "\n" +
            "create table BATCH_JOB_EXECUTION_CONTEXT\n" +
            "(\n" +
            "    JOB_EXECUTION_ID unknown null,\n" +
            "    SHORT_CONTEXT unknown null,\n" +
            "    SERIALIZED_CONTEXT unknown null\n" +
            ");\n" +
            "\n" +
            "create table BATCH_JOB_EXECUTION_PARAMS\n" +
            "(\n" +
            "    JOB_EXECUTION_ID unknown null,\n" +
            "    TYPE_CD unknown null,\n" +
            "    KEY_NAME unknown null,\n" +
            "    STRING_VAL unknown null,\n" +
            "    DATE_VAL unknown null,\n" +
            "    LONG_VAL unknown null,\n" +
            "    DOUBLE_VAL unknown null,\n" +
            "    IDENTIFYING unknown null\n" +
            ");\n" +
            "\n" +
            "create table BATCH_JOB_EXECUTION_SEQ\n" +
            "(\n" +
            "    ID unknown null,\n" +
            "    UNIQUE_KEY unknown null\n" +
            ");\n" +
            "\n" +
            "create table BATCH_JOB_INSTANCE\n" +
            "(\n" +
            "    JOB_INSTANCE_ID unknown null,\n" +
            "    VERSION unknown null,\n" +
            "    JOB_NAME unknown null,\n" +
            "    JOB_KEY unknown null\n" +
            ");\n" +
            "\n" +
            "create table BATCH_JOB_SEQ\n" +
            "(\n" +
            "    ID unknown null,\n" +
            "    UNIQUE_KEY unknown null\n" +
            ");\n" +
            "\n" +
            "create table BATCH_STEP_EXECUTION\n" +
            "(\n" +
            "    STEP_EXECUTION_ID unknown null,\n" +
            "    VERSION unknown null,\n" +
            "    STEP_NAME unknown null,\n" +
            "    JOB_EXECUTION_ID unknown null,\n" +
            "    START_TIME unknown null,\n" +
            "    END_TIME unknown null,\n" +
            "    STATUS unknown null,\n" +
            "    COMMIT_COUNT unknown null,\n" +
            "    READ_COUNT unknown null,\n" +
            "    FILTER_COUNT unknown null,\n" +
            "    WRITE_COUNT unknown null,\n" +
            "    READ_SKIP_COUNT unknown null,\n" +
            "    WRITE_SKIP_COUNT unknown null,\n" +
            "    PROCESS_SKIP_COUNT unknown null,\n" +
            "    ROLLBACK_COUNT unknown null,\n" +
            "    EXIT_CODE unknown null,\n" +
            "    EXIT_MESSAGE unknown null,\n" +
            "    LAST_UPDATED unknown null\n" +
            ");\n" +
            "\n" +
            "create table BATCH_STEP_EXECUTION_CONTEXT\n" +
            "(\n" +
            "    STEP_EXECUTION_ID unknown null,\n" +
            "    SHORT_CONTEXT unknown null,\n" +
            "    SERIALIZED_CONTEXT unknown null\n" +
            ");\n" +
            "\n" +
            "create table BATCH_STEP_EXECUTION_SEQ\n" +
            "(\n" +
            "    ID unknown null,\n" +
            "    UNIQUE_KEY unknown null\n" +
            ");\n" +
            "\n" +
            "create table agents\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    agent_name unknown null,\n" +
            "    status unknown null,\n" +
            "    branch_id unknown null,\n" +
            "    agent_type unknown null,\n" +
            "    champion unknown null,\n" +
            "    date_joined unknown null,\n" +
            "    designation unknown null,\n" +
            "    dob unknown null,\n" +
            "    email unknown null,\n" +
            "    gender unknown null,\n" +
            "    national_id unknown null,\n" +
            "    phone unknown null,\n" +
            "    team_leader unknown null,\n" +
            "    created_at unknown null,\n" +
            "    manager unknown null,\n" +
            "    tax_percentage unknown null,\n" +
            "    account_number unknown null,\n" +
            "    regional_manager unknown null,\n" +
            "    teamLeader unknown null\n" +
            ");\n" +
            "\n" +
            "create table banking_details\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    account_number unknown null,\n" +
            "    branch unknown null,\n" +
            "    name unknown null,\n" +
            "    timestamp unknown null,\n" +
            "    updated_at unknown null\n" +
            ");\n" +
            "\n" +
            "create table birthdaydto\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    name unknown null,\n" +
            "    phone unknown null\n" +
            ");\n" +
            "\n" +
            "create table branches\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    branch_name unknown null,\n" +
            "    address unknown null,\n" +
            "    phone unknown null,\n" +
            "    email unknown null,\n" +
            "    created_at unknown null,\n" +
            "    region unknown null\n" +
            ");\n" +
            "\n" +
            "create table charges\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    updated_at unknown null,\n" +
            "    charge_interval unknown null,\n" +
            "    charge_name unknown null,\n" +
            "    entry_type unknown null,\n" +
            "    fixed_charge unknown null,\n" +
            "    charge_percentage unknown null,\n" +
            "    status unknown null\n" +
            ");\n" +
            "\n" +
            "create table claim_charges\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    amount unknown null,\n" +
            "    charge_name unknown null,\n" +
            "    claim_id unknown null,\n" +
            "    funeral_claim_id unknown null,\n" +
            "    medical_claim_id unknown null,\n" +
            "    currency unknown null,\n" +
            "    updated_at unknown null,\n" +
            "    status unknown null,\n" +
            "    rate unknown null\n" +
            ");\n" +
            "\n" +
            "create table claims\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    approver_email unknown null,\n" +
            "    arrears_issues unknown null,\n" +
            "    bill unknown null,\n" +
            "    claim_date unknown null,\n" +
            "    claim_id unknown null,\n" +
            "    client_is unknown null,\n" +
            "    comment unknown null,\n" +
            "    created_at unknown null,\n" +
            "    description unknown null,\n" +
            "    is_fees_paid unknown null,\n" +
            "    months_active unknown null,\n" +
            "    notes unknown null,\n" +
            "    outcome unknown null,\n" +
            "    premium_status unknown null,\n" +
            "    reason_for_rejection unknown null,\n" +
            "    referral_conditions unknown null,\n" +
            "    second_approver_email unknown null,\n" +
            "    status unknown null,\n" +
            "    transport_and_subsistence unknown null,\n" +
            "    user_email unknown null,\n" +
            "    branch_id unknown null,\n" +
            "    dependent_id unknown null,\n" +
            "    legal_firm_id unknown null,\n" +
            "    nature_of_case_id unknown null,\n" +
            "    policy_id unknown null,\n" +
            "    type_of_case_id unknown null,\n" +
            "    balance unknown null\n" +
            ");\n" +
            "\n" +
            "create table claims_old\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    approver_email unknown null,\n" +
            "    arrears_issues unknown null,\n" +
            "    bill unknown null,\n" +
            "    claim_date unknown null,\n" +
            "    claim_id unknown null,\n" +
            "    client_is unknown null,\n" +
            "    comment unknown null,\n" +
            "    created_at unknown null,\n" +
            "    description unknown null,\n" +
            "    is_fees_paid unknown null,\n" +
            "    months_active unknown null,\n" +
            "    notes unknown null,\n" +
            "    outcome unknown null,\n" +
            "    premium_status unknown null,\n" +
            "    reason_for_rejection unknown null,\n" +
            "    referral_conditions unknown null,\n" +
            "    second_approver_email unknown null,\n" +
            "    status unknown null,\n" +
            "    transport_and_subsistence unknown null,\n" +
            "    user_email unknown null,\n" +
            "    branch_id unknown null,\n" +
            "    dependent_id unknown null,\n" +
            "    legal_firm_id unknown null,\n" +
            "    nature_of_case_id unknown null,\n" +
            "    policy_id unknown null,\n" +
            "    type_of_case_id unknown null\n" +
            ");\n" +
            "\n" +
            "create table commissions\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    amount unknown null,\n" +
            "    date unknown null,\n" +
            "    installment unknown null,\n" +
            "    notes unknown null,\n" +
            "    status unknown null,\n" +
            "    agent_id unknown null,\n" +
            "    receipt_id unknown null,\n" +
            "    tax_percentage unknown null,\n" +
            "    approved_amount unknown null,\n" +
            "    comm_type unknown null,\n" +
            "    difference unknown null,\n" +
            "    previous_amount unknown null,\n" +
            "    trans_type unknown null\n" +
            ");\n" +
            "\n" +
            "create table corporates\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    city unknown null,\n" +
            "    company_reg_no unknown null,\n" +
            "    email unknown null,\n" +
            "    entry_date unknown null,\n" +
            "    folder unknown null,\n" +
            "    frequency_of_payment unknown null,\n" +
            "    logo_url unknown null,\n" +
            "    msisdn unknown null,\n" +
            "    payment_method unknown null,\n" +
            "    policy_number unknown null,\n" +
            "    registered_address unknown null,\n" +
            "    reject_reason unknown null,\n" +
            "    status unknown null,\n" +
            "    title unknown null,\n" +
            "    updated_at unknown null,\n" +
            "    banking_detail_id unknown null,\n" +
            "    directors_detail_id unknown null\n" +
            ");\n" +
            "\n" +
            "create table currencies\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    currency_name unknown null,\n" +
            "    currency_code unknown null,\n" +
            "    rate unknown null,\n" +
            "    created_at unknown null\n" +
            ");\n" +
            "\n" +
            "create table dependents\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    member_id unknown null,\n" +
            "    dep_type unknown null,\n" +
            "    beneficiary_surname unknown null,\n" +
            "    beneficiary_firstname unknown null,\n" +
            "    relationship unknown null,\n" +
            "    dependent_joining_date unknown null,\n" +
            "    dependent_lapse_date unknown null,\n" +
            "    date_of_birth unknown null,\n" +
            "    identification_type unknown null,\n" +
            "    identification_number unknown null,\n" +
            "    gender unknown null,\n" +
            "    status unknown null,\n" +
            "    product_id unknown null,\n" +
            "    joining_date unknown null,\n" +
            "    benefit_date unknown null,\n" +
            "    marital_status unknown null,\n" +
            "    created_at unknown null,\n" +
            "    is_legal unknown null,\n" +
            "    is_funeral unknown null,\n" +
            "    is_medical unknown null,\n" +
            "    is_savings unknown null,\n" +
            "    savings_percentage unknown null,\n" +
            "    is_combo unknown null,\n" +
            "    depType unknown null\n" +
            ");\n" +
            "\n" +
            "create table dependents_back_up\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    member_id unknown null,\n" +
            "    dep_type unknown null,\n" +
            "    beneficiary_surname unknown null,\n" +
            "    beneficiary_firstname unknown null,\n" +
            "    relationship unknown null,\n" +
            "    dependent_joining_date unknown null,\n" +
            "    dependent_lapse_date unknown null,\n" +
            "    date_of_birth unknown null,\n" +
            "    identification_type unknown null,\n" +
            "    identification_number unknown null,\n" +
            "    gender unknown null,\n" +
            "    status unknown null,\n" +
            "    product_id unknown null,\n" +
            "    joining_date unknown null,\n" +
            "    benefit_date unknown null,\n" +
            "    marital_status unknown null,\n" +
            "    created_at unknown null,\n" +
            "    is_legal unknown null,\n" +
            "    is_funeral unknown null,\n" +
            "    is_medical unknown null,\n" +
            "    is_savings unknown null,\n" +
            "    savings_percentage unknown null,\n" +
            "    is_combo unknown null,\n" +
            "    depType unknown null\n" +
            ");\n" +
            "\n" +
            "create table directors_details\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    msisdn unknown null,\n" +
            "    name unknown null,\n" +
            "    national_id unknown null,\n" +
            "    surname unknown null,\n" +
            "    updated_at unknown null\n" +
            ");\n" +
            "\n" +
            "create table earnings\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    updated_at unknown null,\n" +
            "    earning_interval unknown null,\n" +
            "    earning_name unknown null,\n" +
            "    entry_type unknown null,\n" +
            "    fixed_earning unknown null,\n" +
            "    earning_percentage unknown null,\n" +
            "    status unknown null\n" +
            ");\n" +
            "\n" +
            "create table failed_jobs\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    uuid unknown null,\n" +
            "    connection unknown null,\n" +
            "    queue unknown null,\n" +
            "    payload unknown null,\n" +
            "    exception unknown null,\n" +
            "    failed_at unknown null\n" +
            ");\n" +
            "\n" +
            "create table file_upload\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    updated_at unknown null,\n" +
            "    ec_number unknown null,\n" +
            "    member_name unknown null,\n" +
            "    amount unknown null,\n" +
            "    reference unknown null,\n" +
            "    status unknown null,\n" +
            "    cycle unknown null,\n" +
            "    product unknown null,\n" +
            "    currency unknown null\n" +
            ");\n" +
            "\n" +
            "create table file_upload_temp\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    updated_at unknown null,\n" +
            "    ec_number unknown null,\n" +
            "    member_name unknown null,\n" +
            "    amount unknown null,\n" +
            "    reference unknown null,\n" +
            "    status unknown null,\n" +
            "    cycle unknown null,\n" +
            "    product unknown null,\n" +
            "    currency unknown null\n" +
            ");\n" +
            "\n" +
            "create table files\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    file_name unknown null,\n" +
            "    member_id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    updated_at unknown null,\n" +
            "    claim_id unknown null,\n" +
            "    reference unknown null,\n" +
            "    file_type unknown null\n" +
            ");\n" +
            "\n" +
            "create table funeral_claims\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    approver_email unknown null,\n" +
            "    cause_of_death unknown null,\n" +
            "    claim_date unknown null,\n" +
            "    claim_id unknown null,\n" +
            "    employer_of_deceased unknown null,\n" +
            "    is_deceased_still_born unknown null,\n" +
            "    name_of_deceased unknown null,\n" +
            "    occupation_of_deceased unknown null,\n" +
            "    reason_for_rejection unknown null,\n" +
            "    second_approver_email unknown null,\n" +
            "    status unknown null,\n" +
            "    telephone_number unknown null,\n" +
            "    user_email unknown null,\n" +
            "    branch_id unknown null,\n" +
            "    dependent_id unknown null,\n" +
            "    policy_id unknown null,\n" +
            "    notes unknown null\n" +
            ");\n" +
            "\n" +
            "create table invoices\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    amount unknown null,\n" +
            "    bill_date unknown null,\n" +
            "    created_at unknown null,\n" +
            "    cycle_no unknown null,\n" +
            "    description unknown null,\n" +
            "    rate unknown null,\n" +
            "    currency_id unknown null,\n" +
            "    policy_id unknown null,\n" +
            "    billDate unknown null,\n" +
            "    createdAt unknown null,\n" +
            "    cycleNo unknown null\n" +
            ");\n" +
            "\n" +
            "create table jobs\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    queue unknown null,\n" +
            "    payload unknown null,\n" +
            "    attempts unknown null,\n" +
            "    reserved_at unknown null,\n" +
            "    available_at unknown null,\n" +
            "    created_at unknown null\n" +
            ");\n" +
            "\n" +
            "create table legal_firms\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    address unknown null,\n" +
            "    firm_name unknown null,\n" +
            "    phone unknown null,\n" +
            "    branch_id unknown null,\n" +
            "    account_number unknown null,\n" +
            "    bank_branch unknown null,\n" +
            "    bank_name unknown null,\n" +
            "    email unknown null\n" +
            ");\n" +
            "\n" +
            "create table medical_claims\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    account_name unknown null,\n" +
            "    account_number unknown null,\n" +
            "    address unknown null,\n" +
            "    ahfoz_number unknown null,\n" +
            "    ahfoz_of_discharging_doctor unknown null,\n" +
            "    approver_email unknown null,\n" +
            "    bank_name_and_branch unknown null,\n" +
            "    claim_date unknown null,\n" +
            "    claim_id unknown null,\n" +
            "    contact_details unknown null,\n" +
            "    date_admitted unknown null,\n" +
            "    date_of_discharge unknown null,\n" +
            "    hospitalized_person unknown null,\n" +
            "    medical_aid_provider unknown null,\n" +
            "    mobile_money_number unknown null,\n" +
            "    name_of_admitting_doctor unknown null,\n" +
            "    name_of_discharging_doctor unknown null,\n" +
            "    name_of_hospital unknown null,\n" +
            "    name_of_insured unknown null,\n" +
            "    policy_number unknown null,\n" +
            "    reason_for_hospitalization unknown null,\n" +
            "    reason_for_rejection unknown null,\n" +
            "    second_approver_email unknown null,\n" +
            "    status unknown null,\n" +
            "    time_admitted unknown null,\n" +
            "    time_of_discharge unknown null,\n" +
            "    user_email unknown null,\n" +
            "    branch_id unknown null,\n" +
            "    dependent_id unknown null,\n" +
            "    policy_id unknown null\n" +
            ");\n" +
            "\n" +
            "create table members\n" +
            "(\n" +
            "    id                     int auto_increment\n" +
            "        primary key,\n" +
            "    payer_name             varchar(255)   null,\n" +
            "    employment_code_number varchar(20)    null,\n" +
            "    ssb_reference_number   varchar(45)    null,\n" +
            "    member_surname         varchar(150)   null,\n" +
            "    member_firstname       varchar(255)   null,\n" +
            "    joining_date           date           null,\n" +
            "    lapse_date             varchar(45)    null,\n" +
            "    date_of_birth          date           null,\n" +
            "    national_id_number     varchar(45)    null,\n" +
            "    gender                 varchar(45)    null,\n" +
            "    cellphone_number       varchar(45)    not null,\n" +
            "    status                 varchar(45)    null,\n" +
            "    original_joining_date  date           null,\n" +
            "    original_benefit_date  date           null,\n" +
            "    marital_status         varchar(45)    null,\n" +
            "    address                varchar(255)   null,\n" +
            "    city                   varchar(255)   null,\n" +
            "    email                  varchar(255)   null,\n" +
            "    identification_type    varchar(255)   not null,\n" +
            "    nationality            varchar(255)   null,\n" +
            "    province               varchar(255)   null,\n" +
            "    title                  varchar(255)   null,\n" +
            "    branch_id              int            null,\n" +
            "    created_at             date           null,\n" +
            "    payment_method         varchar(255)   null,\n" +
            "    premium                decimal(19, 2) null,\n" +
            "    reject_reason          varchar(255)   null,\n" +
            "    nok_address            varchar(255)   null,\n" +
            "    nok_contact_number     varchar(255)   null,\n" +
            "    nok_fullname           varchar(255)   null,\n" +
            "    alternative_contact    varchar(255)   null,\n" +
            "    is_not_covered         bit            null,\n" +
            "    payer_id               int            null,\n" +
            "    constraint UK_59oev9fy9b572tn67rrike48w\n" +
            "        unique (cellphone_number),\n" +
            "    constraint UK_9d30a9u1qpg8eou0otgkwrp5d\n" +
            "        unique (email),\n" +
            "    constraint UK_jlxglxcesfokwpkrudniyvwo\n" +
            "        unique (employment_code_number),\n" +
            "    constraint UK_mj0jobe2urpf1n5u80pvx4rhu\n" +
            "        unique (national_id_number),\n" +
            "    constraint members_cellphone_number_uindex\n" +
            "        unique (cellphone_number),\n" +
            "    constraint members_employment_code_number_uindex\n" +
            "        unique (employment_code_number),\n" +
            "    constraint members_national_id_number_uindex\n" +
            "        unique (national_id_number),\n" +
            "    constraint FKmip10cfr063gjykgmnf1uy5u\n" +
            "        foreign key (branch_id) references branches (id),\n" +
            "    constraint FKp8i3xrdsy2yc6mft3in6ch0eo\n" +
            "        foreign key (payer_id) references payers (id)\n" +
            ")\n" +
            "    collate = utf8mb4_0900_ai_ci;\n" +
            "\n" +
            "create table members_back_up\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    payer_name unknown null,\n" +
            "    employment_code_number unknown null,\n" +
            "    ssb_reference_number unknown null,\n" +
            "    member_surname unknown null,\n" +
            "    member_firstname unknown null,\n" +
            "    joining_date unknown null,\n" +
            "    lapse_date unknown null,\n" +
            "    date_of_birth unknown null,\n" +
            "    national_id_number unknown null,\n" +
            "    gender unknown null,\n" +
            "    cellphone_number unknown null,\n" +
            "    status unknown null,\n" +
            "    original_joining_date unknown null,\n" +
            "    original_benefit_date unknown null,\n" +
            "    marital_status unknown null,\n" +
            "    address unknown null,\n" +
            "    city unknown null,\n" +
            "    email unknown null,\n" +
            "    identification_type unknown null,\n" +
            "    nationality unknown null,\n" +
            "    province unknown null,\n" +
            "    title unknown null,\n" +
            "    branch_id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    payment_method unknown null,\n" +
            "    premium unknown null,\n" +
            "    reject_reason unknown null,\n" +
            "    nok_address unknown null,\n" +
            "    nok_contact_number unknown null,\n" +
            "    nok_fullname unknown null,\n" +
            "    alternative_contact unknown null,\n" +
            "    is_not_covered unknown null,\n" +
            "    paymentMethod unknown null,\n" +
            "    ssbReference_number unknown null\n" +
            ");\n" +
            "\n" +
            "create table members_back_up_cell_numbers\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    payer_name unknown null,\n" +
            "    employment_code_number unknown null,\n" +
            "    ssb_reference_number unknown null,\n" +
            "    member_surname unknown null,\n" +
            "    member_firstname unknown null,\n" +
            "    joining_date unknown null,\n" +
            "    lapse_date unknown null,\n" +
            "    date_of_birth unknown null,\n" +
            "    national_id_number unknown null,\n" +
            "    gender unknown null,\n" +
            "    cellphone_number unknown null,\n" +
            "    status unknown null,\n" +
            "    original_joining_date unknown null,\n" +
            "    original_benefit_date unknown null,\n" +
            "    marital_status unknown null,\n" +
            "    address unknown null,\n" +
            "    city unknown null,\n" +
            "    email unknown null,\n" +
            "    identification_type unknown null,\n" +
            "    nationality unknown null,\n" +
            "    province unknown null,\n" +
            "    title unknown null,\n" +
            "    branch_id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    payment_method unknown null,\n" +
            "    premium unknown null,\n" +
            "    reject_reason unknown null,\n" +
            "    nok_address unknown null,\n" +
            "    nok_contact_number unknown null,\n" +
            "    nok_fullname unknown null,\n" +
            "    alternative_contact unknown null,\n" +
            "    is_not_covered unknown null,\n" +
            "    paymentMethod unknown null,\n" +
            "    ssbReference_number unknown null,\n" +
            "    cell unknown null,\n" +
            "    count unknown null\n" +
            ");\n" +
            "\n" +
            "create table members_back_up_nation_id\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    payer_name unknown null,\n" +
            "    employment_code_number unknown null,\n" +
            "    ssb_reference_number unknown null,\n" +
            "    member_surname unknown null,\n" +
            "    member_firstname unknown null,\n" +
            "    joining_date unknown null,\n" +
            "    lapse_date unknown null,\n" +
            "    date_of_birth unknown null,\n" +
            "    national_id_number unknown null,\n" +
            "    gender unknown null,\n" +
            "    cellphone_number unknown null,\n" +
            "    status unknown null,\n" +
            "    original_joining_date unknown null,\n" +
            "    original_benefit_date unknown null,\n" +
            "    marital_status unknown null,\n" +
            "    address unknown null,\n" +
            "    city unknown null,\n" +
            "    email unknown null,\n" +
            "    identification_type unknown null,\n" +
            "    nationality unknown null,\n" +
            "    province unknown null,\n" +
            "    title unknown null,\n" +
            "    branch_id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    payment_method unknown null,\n" +
            "    premium unknown null,\n" +
            "    reject_reason unknown null,\n" +
            "    nok_address unknown null,\n" +
            "    nok_contact_number unknown null,\n" +
            "    nok_fullname unknown null,\n" +
            "    alternative_contact unknown null,\n" +
            "    is_not_covered unknown null,\n" +
            "    paymentMethod unknown null,\n" +
            "    ssbReference_number unknown null,\n" +
            "    nationaId unknown null,\n" +
            "    count unknown null\n" +
            ");\n" +
            "\n" +
            "create table nature_of_cases\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    nature_of_case unknown null,\n" +
            "    created_at unknown null\n" +
            ");\n" +
            "\n" +
            "create table paymentmethod\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    methodOfPayment unknown null,\n" +
            "    method_of_payment unknown null,\n" +
            "    created_at unknown null\n" +
            ");\n" +
            "\n" +
            "create table phone\n" +
            "(\n" +
            "    C1 unknown null\n" +
            ");\n" +
            "\n" +
            "create table platforms\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    ip unknown null,\n" +
            "    url unknown null,\n" +
            "    address unknown null,\n" +
            "    email unknown null,\n" +
            "    platform_name unknown null,\n" +
            "    port unknown null,\n" +
            "    status unknown null\n" +
            ");\n" +
            "\n" +
            "create table policies\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    member_id unknown null,\n" +
            "    product_type_id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    prefix unknown null,\n" +
            "    status unknown null,\n" +
            "    primary_agent unknown null,\n" +
            "    upgrading_agent unknown null,\n" +
            "    upgrade_amount unknown null,\n" +
            "    alternative_ssb_reference unknown null,\n" +
            "    previous_amount unknown null,\n" +
            "    savings_installment unknown null,\n" +
            "    clean_up_status unknown null,\n" +
            "    updated_at unknown null,\n" +
            "    monthly_premium unknown null,\n" +
            "    lapse_reason unknown null,\n" +
            "    is_not_covered unknown null,\n" +
            "    corporate_id unknown null,\n" +
            "    joining_date unknown null,\n" +
            "    lapse_date unknown null\n" +
            ");\n" +
            "\n" +
            "create table policy_changes\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    approved_by unknown null,\n" +
            "    change_type unknown null,\n" +
            "    changed_by unknown null,\n" +
            "    new_amount unknown null,\n" +
            "    old_amount unknown null,\n" +
            "    reason unknown null,\n" +
            "    status unknown null,\n" +
            "    new_product_type unknown null,\n" +
            "    old_product_type unknown null,\n" +
            "    policy_id unknown null,\n" +
            "    upgrade_amount unknown null,\n" +
            "    upgrading_agent unknown null\n" +
            ");\n" +
            "\n" +
            "create table preconditions\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    updated_at unknown null,\n" +
            "    name unknown null,\n" +
            "    member_id unknown null\n" +
            ");\n" +
            "\n" +
            "create table product_types\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    product_id unknown null,\n" +
            "    product_type_name unknown null,\n" +
            "    sub_type unknown null,\n" +
            "    monthly_premium unknown null,\n" +
            "    dependent_premium unknown null,\n" +
            "    cover_limit unknown null,\n" +
            "    currency_id unknown null,\n" +
            "    annual_global_limit unknown null,\n" +
            "    daily_benefit unknown null,\n" +
            "    description unknown null,\n" +
            "    created_at unknown null,\n" +
            "    is_add_on unknown null,\n" +
            "    policy_charge unknown null,\n" +
            "    coverLimit unknown null,\n" +
            "    prod_type unknown null\n" +
            ");\n" +
            "\n" +
            "create table products\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    product_name unknown null,\n" +
            "    description unknown null,\n" +
            "    created_at unknown null,\n" +
            "    business_unit unknown null\n" +
            ");\n" +
            "\n" +
            "create table receiptbatch\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    methodOfPayment unknown null,\n" +
            "    batchDate unknown null,\n" +
            "    batchNumber unknown null,\n" +
            "    noOfRecords unknown null,\n" +
            "    paymentCycle unknown null,\n" +
            "    totalAmount unknown null,\n" +
            "    branch unknown null\n" +
            ");\n" +
            "\n" +
            "create table receipts\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    amount unknown null,\n" +
            "    created_at unknown null,\n" +
            "    cycle_no unknown null,\n" +
            "    rate unknown null,\n" +
            "    transaction_reference unknown null,\n" +
            "    currency_id unknown null,\n" +
            "    policy_id unknown null,\n" +
            "    date_of_payment unknown null,\n" +
            "    receipt_no unknown null,\n" +
            "    payment_type unknown null,\n" +
            "    batch unknown null\n" +
            ");\n" +
            "\n" +
            "create table savings\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    updated_at unknown null,\n" +
            "    amount unknown null,\n" +
            "    charge_name unknown null,\n" +
            "    earning_name unknown null,\n" +
            "    policy_id unknown null,\n" +
            "    transaction_date unknown null,\n" +
            "    transaction_type unknown null,\n" +
            "    approver_email unknown null,\n" +
            "    claim_status unknown null,\n" +
            "    reason_for_rejection unknown null,\n" +
            "    second_approver_email unknown null,\n" +
            "    userer_email unknown null\n" +
            ");\n" +
            "\n" +
            "create table ssbspool\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    amount unknown null,\n" +
            "    deduction unknown null,\n" +
            "    period unknown null,\n" +
            "    ssbcode unknown null,\n" +
            "    trans_type unknown null,\n" +
            "    member unknown null,\n" +
            "    policy_id unknown null,\n" +
            "    status unknown null,\n" +
            "    alternative_ssb_reference unknown null,\n" +
            "    notes unknown null\n" +
            ");\n" +
            "\n" +
            "create table temp\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    ref unknown null,\n" +
            "    ecNo unknown null,\n" +
            "    product unknown null,\n" +
            "    member_id unknown null,\n" +
            "    policy_id unknown null\n" +
            ");\n" +
            "\n" +
            "create table temp1\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    ref unknown null,\n" +
            "    amount unknown null,\n" +
            "    ecNo unknown null,\n" +
            "    product unknown null,\n" +
            "    member_id unknown null\n" +
            ");\n" +
            "\n" +
            "create table temp2\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    ref1 unknown null,\n" +
            "    ref2 unknown null\n" +
            ");\n" +
            "\n" +
            "create table temp3\n" +
            "(\n" +
            "    Reference unknown null,\n" +
            "    Names unknown null,\n" +
            "    Amount unknown null,\n" +
            "    EC_No unknown null,\n" +
            "    Product unknown null,\n" +
            "    Reason unknown null,\n" +
            "    currency unknown null,\n" +
            "    id unknown null\n" +
            ");\n" +
            "\n" +
            "create table type_of_cases\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    threshold unknown null,\n" +
            "    type_of_case unknown null,\n" +
            "    waiting_priod unknown null\n" +
            ");\n" +
            "\n" +
            "create table ussd_claims\n" +
            "(\n" +
            "    id unknown null,\n" +
            "    created_at unknown null,\n" +
            "    mobile unknown null,\n" +
            "    notes unknown null,\n" +
            "    sbu unknown null,\n" +
            "    reference unknown null,\n" +
            "    status unknown null\n" +
            ");";
}
