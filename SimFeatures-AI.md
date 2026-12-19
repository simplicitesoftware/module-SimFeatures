# User:designer

## General informations

**Name**:  Designer

**Preferred date format**: MM/DD/YYYY

**Preferred number format**: CD


# Module: SimFeatures

## Relationships

```mermaid
erDiagram
    FtActionRedirect {
        id row_id PK
        string ftActCode PK
        date ftActDate
        string ftActDocument
        image ftActImage
        enum ftActState
        string ftActMultiDocs
    }
    FtActions {
        id row_id PK
        string ftActCode PK
        date ftActDate
        string ftActDocument
        image ftActImage
        enum ftActState
        string ftActMultiDocs
    }
    FtAttributes {
        id row_id PK
        string ftAttrCode PK
        string ftAttrShortText
        string ftAttrValidatedText
        longString ftAttrLongText
        longString ftAttrLongTextEditor
        longString ftAttrLongTextMarkdown
        longString ftAttrLongTextGrid
        longString ftAttrLongTextGridSource
        html ftAttrHtml
        int ftAttrInteger
        int ftAttrIntegerMonetary
        int ftAttrIntegerPercentage
        int ftAttrIntegerEuro
        int ftAttrIntegerProgressBar
        int ftAttrIntegerStars
        int ftAttrIntegerSlider
        float ftAttrDecimal
        float ftAttrDecimalMonetary
        float ftAttrDecimalPercentage
        float ftAttrDecimalEuro
        float ftAttrDecimalProgressBar
        float ftAttrDecimalCalculator
        date ftAttrDate
        date ftAttrDateToMonth
        date ftAttrDateToYear
        time ftAttrTime
        time ftAttrTimeToMinute
        time ftAttrTimeToHour
        datetime ftAttrDateTime
        datetime ftAttrDateTimeToMinute
        datetime ftAttrDateTimeToHour
        datetime ftAttrDateTimeToDay
        datetime ftAttrDateTimeToMonth
        datetime ftAttrDateTimeToYear
        enum ftAttrEnum
        enum ftAttrEnumRadioHorizontal
        enum ftAttrEnumCheckboxHorizontal
        enum ftAttrEnumCheckboxVertical
        enum ftAttrEnumRadioVertical
        enum ftAttrEnumPillbox
        enumMulti ftAttrEnumMulti
        enumMulti ftAttrEnumMultiCheckboxHorizontal
        enum ftAttrEnumMultiCheckboxVertical
        enumMulti ftAttrEnumMultiRadioHorizontal
        enum ftAttrEnumMultiRadioVertical
        enumMulti ftAttrEnumMultiPillbox
        boolean ftAttrBoolean
        boolean ftAttrBooleanCheckbox
        boolean ftAttrBooleanCombobox
        boolean ftAttrBooleanSlide
        string ftAttrDocument
        string ftAttrDocumentName
        string ftAttrDocumentMultiBox
        string ftAttrDocumentMultiList
        string ftAttrExternalFile
        image ftAttrImage
        url ftAttrUrl
        email ftAttrEmail
        password ftAttrPassword
        phone ftAttrPhoneNumber
        color ftAttrColor
        geocoords ftAttrGeographicalCoordinates
        notepad ftAttrNotepad
        notepad ftAttrNotepadUserActivities
        date ftAttrDateStart
        date ftAttrDateEnd
        html ftAttrHtmlReadOnly
        image ftAttrSignaturePad
    }
    FtCustomUser {
        id row_id PK
        id usr_home_id FK
        id usr_scope_id FK
        image usr_image_id
        string usr_login PK
        string usr_first_name
        string usr_last_name
        enum usr_lang
        email usr_email
        phone usr_cell_num
        enum usr_active
        enum ftUsrType
    }
    FtGuidedObject {
        id row_id PK
        string ftGoUserKey PK
    }
    FtHistory {
        id row_id PK
        string ftHistCode PK
        float ftHistDecimal
        datetime ftHistDateAndTime
        enum ftHistEnumeration
        enumMulti ftHistMultipleEnumeration
        boolean ftHistBoolean
        string ftHistDocument
        string ftHistMultiDoc
    }
    FtHistoryHistoric {
        id row_id PK
        id row_ref_id FK
        html row_diff
        string ftHistCode PK
        float ftHistDecimal
        datetime ftHistDateAndTime
        enum ftHistEnumeration
        enumMulti ftHistMultipleEnumeration
        boolean ftHistBoolean
        string ftHistDocument
        string ftHistMultiDoc
    }
    FtListItem {
        id row_id PK
        string ftLstCode PK
        int ftLstOrder
        enum ftLstType
        html ftLstDescription
        image ftLstImage
    }
    FtListOrdering {
        id row_id PK
        int ftLoOrder
        string ftLoLabel PK
    }
    FtM2m {
        id row_id PK
        id ftM2mId FK
        id ftM2mcId FK
    }
    FtM2mChild {
        id row_id PK
        string ftM2mcCode PK
    }
    FtNotification {
        id row_id PK
        string ftNtfCode PK
    }
    FtO2mChild {
        id row_id PK
        id ftO2mcO2mId FK
        string ftO2mcCode PK
    }
    FtObjInlineChild {
        id row_id PK
        id ftObjInlineChildParentId FK
        string ftObjInlineName
        datetime ftObjInlineDateTime
        float ftObjInlineNumber
        string ftObjInlineDocument
        string ftObjInlineDocMulti
        image ftObjInlineImage
    }
    FtObjInlineParent {
        id row_id PK
        string ftObjInlineParentName PK
        longString ftObjInlineParentDescription
    }
    FtPublications {
        id row_id PK
        string ftPubCode PK
        longString ftPubHtml
        string ftPubFile
    }
    FtReflexiveMany {
        id row_id PK
        string ftRxmCode PK
        id ftRxmId
    }
    FtRelationshipM2m {
        id row_id PK
        string ftM2mCode PK
    }
    FtRelationshipO2m {
        id row_id PK
        string ftO2mCode PK
        string ftO2mDescription
    }
    FtRxmLink {
        id row_id PK
        id ftRxlRxm1 FK
        id ftRxlRxm2 FK
    }
    FtSearch {
        id row_id PK
        id ftSchSrfId FK
        string ftSchCode PK
        date ftSchDate
        geocoords ftSchCoordinates
        string ftSchFormField
    }
    FtSearchReference {
        id row_id PK
        string ftSrfCode PK
    }
    FtSelectObject {
        id row_id PK
        string ftSlcField1
        string ftSlcField2
        date ftSlcFieldDt
    }
    FtStates {
        id row_id PK
        int ftStOrder
        string ftStCode PK
        enum ftStState
    }
    FtStatesHistoric {
        id row_id PK
        id row_ref_id FK
        html row_diff
        string ftStCode PK
        enum ftStState
    }
    FtTag {
        id row_id PK
        string ftTagName PK
    }
    FtTaggedObject {
        id row_id PK
        string ftTgoCode PK
        string ftTgoStatus
    }
    FtTask {
        id row_id PK
        id ftTskParentId FK
        string ftTskCode PK
        string ftTskName
        longString ftTskDescription
    }
    FtTaskUser {
        id row_id PK
        id ftTsuTskId FK
        id ftTsuUsrId FK
        date ftTsuStartDate PK
        date ftTsuEndDate
        float ftTsuWorkload
    }
    FtTaskUserFtTaskUserTimesheet {
        id row_id PK
        id tsh_parent_id FK
        string tsh_year PK
        string tsh_month PK
        enum ftTshStatus
        string tsh_input1
        float tsh_total1
    }
    FtTgoTag {
        id row_id PK
        id ftTgotagTgoId FK
        id ftTgotagTagId FK
    }
    ViewHome |o--o{ FtCustomUser : "usr_home_id"
    Scope |o--o{ FtCustomUser : "usr_scope_id"
    FtHistory ||--o{ FtHistoryHistoric : "row_ref_id"
    FtRelationshipM2m ||--o{ FtM2m : "ftM2mId"
    FtM2mChild ||--o{ FtM2m : "ftM2mcId"
    FtRelationshipO2m ||--o{ FtO2mChild : "ftO2mcO2mId"
    FtObjInlineParent ||--o{ FtObjInlineChild : "ftObjInlineChildParentId"
    FtReflexiveMany ||--o{ FtRxmLink : "ftRxlRxm1"
    FtReflexiveMany ||--o{ FtRxmLink : "ftRxlRxm2"
    FtSearchReference |o--o{ FtSearch : "ftSchSrfId"
    FtStates ||--o{ FtStatesHistoric : "row_ref_id"
    FtTask |o--o{ FtTask : "ftTskParentId"
    FtTask ||--o{ FtTaskUser : "ftTsuTskId"
    FtCustomUser ||--o{ FtTaskUser : "ftTsuUsrId"
    FtTaskUser ||--o{ FtTaskUserFtTaskUserTimesheet : "tsh_parent_id"
    FtTaggedObject ||--o{ FtTgoTag : "ftTgotagTgoId"
    FtTag ||--o{ FtTgoTag : "ftTgotagTagId"

```

## Domains

Domains organize the application's main navigation menu. Each domain groups the objects, processes, and external pages accessible to users from it. Domains can be nested: a domain may have a parent domain.

```yaml
FtDomain:
  parent: ~
  items:
    - name: FtAttributes
      type: object
    - name: FtListItem
      type: object
    - name: FtCustomUser
      type: object
    - name: FtStates
      type: object
    - name: FtRelationshipO2m
      type: object
    - name: FtRelationshipM2m
      type: object
    - name: FtM2mChild
      type: object
    - name: FtReflexiveMany
      type: object
    - name: FtTaggedObject
      type: object
    - name: FtTag
      type: object
    - name: FtSelectObject
      type: object
    - name: FtTestMermaid
      type: external
    - name: FtNotification
      type: object
    - name: FtActions
      type: object
    - name: FtPublications
      type: object
    - name: FtSearch
      type: object
    - name: FtListOrdering
      type: object
    - name: FtGuidedObject
      type: object
    - name: FtHistory
      type: object
FtDomainInline:
  parent: FtDomain
  items:
    - name: FtObjInlineParent
      type: object
    - name: FtObjInlineChild
      type: object
FtDomainWidgets:
  parent: FtDomain
FtDomainTimesheet:
  parent: FtDomain
  items:
    - name: FtTask
      type: object
    - name: FtTaskUser
      type: object
```

## System parameters

```yaml
WEBPUSH: "yes"
```

## FtActionRedirect

```yaml
label: Action redirect
table: ft_actions
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many: []
```

### Fields

```yaml
auto:
  ftActCode: char(100)  # [label:Code] [unique key] [col:ft_act_code]

required:
  ftActState: enum(1) using FT_ACT_STATE list  # [label:Ft act state] [col:ft_act_state] [default:A]

optional:
  ftActDate: date  # [label:Ft act date] [col:ft_act_date]
  ftActDocument: document  # [label:Ft act document] [col:ft_act_document]
  ftActImage: image  # [label:Ft act image] [col:ft_act_image]
  ftActMultiDocs: document  # [label:Multi docs] [col:ft_act_multi_docs]

```

### Enumerations

```yaml
FT_ACT_STATE:
  A: Step A
  B: Step B
```

### State transitions (ftActState) accessible to the current user

```yaml
A: [B]
B: [A]
```

---

## FtActions

```yaml
label: Action
table: ft_actions
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many: []
```

### Fields

```yaml
auto:
  ftActCode: char(100)  # [label:Code] [unique key] [col:ft_act_code]

required:
  ftActState: enum(1) using FT_ACT_STATE list  # [label:Ft act state] [col:ft_act_state] [default:A]

optional:
  ftActDate: date  # [label:Ft act date] [col:ft_act_date]
  ftActDocument: document  # [label:Ft act document] [col:ft_act_document]
  ftActImage: image  # [label:Ft act image] [col:ft_act_image]
  ftActMultiDocs: document  # [label:Multi docs] [col:ft_act_multi_docs]

```

### Enumerations

```yaml
FT_ACT_STATE:
  A: Step A
  B: Step B
```

### State transitions (ftActState) accessible to the current user

```yaml
A: [B]
B: [A]
```

### Actions

```yaml
ActAskFields:
ActAsync:
ActConfirmFields:
```

### Hooks

```yaml
getTargetObject: |
  Redirect hook to FtActionRedirect inherited object 
  to test the redirect feature of actions
  and bulk update/reorder on a list of objects
```

---

## FtAttributes

```yaml
label: Attributes
table: ft_attributes
```

Object showcasing all the possible attributes

### Relationships

```yaml
belongs_to: []
has_many: []
```

### Fields

```yaml
auto:
  ftAttrLongTextGridSource: text(4000)  # [label:Long Text Grid Source]
  ftAttrHtmlReadOnly: html(100000)  # [label:Html read only] [col:ft_attr_html_read_only]

required:
  ftAttrCode: char(10)  # [label:Code] [unique key] [col:ft_attr_code]

optional:
  ftAttrShortText: char(255)  # [label:Short Text] [col:ft_attr_short_text]
  ftAttrValidatedText: regexp(250)  # [label:Validated Text] [col:ft_attr_validated_text]
  ftAttrLongText: text(4000)  # [label:Long Text] [col:ft_attr_long_text]
  ftAttrLongTextEditor: text(4000)  # [label:Long Text Editor] [col:ft_attr_long_text_editor]
  ftAttrLongTextMarkdown: text(4000)  # [label:Long Text Markdown] [col:ft_attr_long_text_markdown]
  ftAttrLongTextGrid: text(4000)  # [label:Long Text Grid] [col:ft_attr_long_text_grid]
  ftAttrHtml: html(100000)  # [label:Html] [col:ft_attr_html]
  ftAttrInteger: int(5)  # [label:Integer] [col:ft_attr_integer]
  ftAttrIntegerMonetary: int(5)  # [label:Integer Monetary] [col:ft_attr_integer_monetary]
  ftAttrIntegerPercentage: int(3)  # [label:Integer Percentage] [col:ft_attr_integer_percentage]
  ftAttrIntegerEuro: int(5)  # [label:Integer Euro] [col:ft_attr_integer_euro]
  ftAttrIntegerProgressBar: int(5)  # [label:Integer Progress Bar] [col:ft_attr_integer_progress_bar]
  ftAttrIntegerStars: int(1)  # [label:Integer Stars] [col:ft_attr_integer_stars]
  ftAttrIntegerSlider: int(2)  # [label:Integer Slider] [col:ft_attr_integer_slider]
  ftAttrDecimal: float(10, 2)  # [label:Decimal] [col:ft_attr_decimal]
  ftAttrDecimalMonetary: float(10, 2)  # [label:Decimal Monetary] [col:ft_attr_decimal_monetary]
  ftAttrDecimalPercentage: float(6, 4)  # [label:Decimal Percentage] [col:ft_attr_decimal_percentage]
  ftAttrDecimalEuro: float(10, 2)  # [label:Decimal Euro] [col:ft_attr_decimal_euro]
  ftAttrDecimalProgressBar: float(15, 4)  # [label:Decimal Progress Bar] [col:ft_attr_decimal_progress_bar]
  ftAttrDecimalCalculator: float(10, 2)  # [label:Decimal Calculator] [col:ft_attr_decimal_calculator]
  ftAttrDate: date  # [label:Date] [col:ft_attr_date]
  ftAttrDateToMonth: date  # [label:Date (To Month)] [col:ft_attr_date_to_month]
  ftAttrDateToYear: date  # [label:Date (To Year)] [col:ft_attr_date_to_year]
  ftAttrTime: time  # [label:Time] [col:ft_attr_time]
  ftAttrTimeToMinute: time  # [label:Time (To Minute)] [col:ft_attr_time_to_minute]
  ftAttrTimeToHour: time  # [label:Time (To Hour)] [col:ft_attr_time_to_hour]
  ftAttrDateTime: datetime  # [label:Date Time] [col:ft_attr_date_time]
  ftAttrDateTimeToMinute: datetime  # [label:Date Time (To Minute)] [col:ft_attr_date_time_to_minute]
  ftAttrDateTimeToHour: datetime  # [label:Date Time (To Hour)] [col:ft_attr_date_time_to_hour]
  ftAttrDateTimeToDay: datetime  # [label:Date Time (To Day)] [col:ft_attr_date_time_to_day]
  ftAttrDateTimeToMonth: datetime  # [label:Date Time (To Month)] [col:ft_attr_date_time_to_month]
  ftAttrDateTimeToYear: datetime  # [label:Date Time (To Year)] [col:ft_attr_date_time_to_year]
  ftAttrEnum: enum(10) using FTATTRENUM list  # [label:Enum] [col:ft_attr_enum]
  ftAttrEnumRadioHorizontal: enum(3) using FTATTRENUMRADIOHORIZONTAL list  # [label:Enum Radio Horizontal] [col:ft_attr_enum_radio_horizontal]
  ftAttrEnumCheckboxHorizontal: enum(3) using FTATTRENUMCHECKBOXHORIZONTAL list  # [label:Enum Checkbox Horizontal] [col:ft_attr_enum_checkbox_horizontal]
  ftAttrEnumCheckboxVertical: enum(3) using FTATTRENUMCHECKBOXVERTICAL list  # [label:Enum Checkbox Vertical] [col:ft_attr_enum_checkbox_vertical]
  ftAttrEnumRadioVertical: enum(3) using FTATTRENUMRADIOVERTICAL list  # [label:Enum Radio Vertical] [col:ft_attr_enum_radio_vertical]
  ftAttrEnumPillbox: enum(100) using FTATTRENUMPILLBOX list  # [label:Enum Pillbox] [col:ft_attr_enum_pillbox]
  ftAttrEnumMulti: multi(100) using FTATTRENUMMULTI list  # [label:Enum Multi] [col:ft_attr_enum_multi]
  ftAttrEnumMultiCheckboxHorizontal: multi(5) using FTATTRENUMMULTICHECKBOXHORIZONTAL list  # [label:Enum Multi Checkbox Horizontal] [col:ft_attr_enum_multi_checkbox_horizontal]
  ftAttrEnumMultiCheckboxVertical: enum(100) using FTATTRENUMMULTICHECKBOXVERTICAL list  # [label:Enum Multi Checkbox Vertical] [col:ft_attr_enum_multi_checkbox_vertical]
  ftAttrEnumMultiRadioHorizontal: multi(5) using FTATTRENUMMULTIRADIOHORIZONTAL list  # [label:Enum Multi Radio Horizontal] [col:ft_attr_enum_multi_radio_horizontal]
  ftAttrEnumMultiRadioVertical: enum(3) using FTATTRENUMMULTIRADIOVERTICAL list  # [label:Enum Multi Radio Vertical] [col:ft_attr_enum_multi_radio_vertical]
  ftAttrEnumMultiPillbox: multi(5) using FTATTRENUMMULTIPILLBOX list  # [label:Enum Multi Pillbox] [col:ft_attr_enum_multi_pillbox]
  ftAttrBoolean: boolean  # [label:Boolean] [col:ft_attr_boolean]
  ftAttrBooleanCheckbox: boolean  # [label:Boolean Checkbox] [col:ft_attr_boolean_checkbox]
  ftAttrBooleanCombobox: boolean  # [label:Boolean Combobox] [col:ft_attr_boolean_combobox]
  ftAttrBooleanSlide: boolean  # [label:Boolean Slide] [col:ft_attr_boolean_slide]
  ftAttrDocument: document  # [label:Document] [col:ft_attr_document]
  ftAttrDocumentName: document  # [label:Document (Name)] [col:ft_attr_document_name]
  ftAttrDocumentMultiBox: document  # [label:Document (Multi, Box)] [col:ft_attr_document_multi_box]
  ftAttrDocumentMultiList: document  # [label:Document (Multi, List)] [col:ft_attr_document_multi_list]
  ftAttrExternalFile: extfile(100)  # [label:External File] [col:ft_attr_external_file]
  ftAttrImage: image  # [label:Image] [col:ft_attr_image]
  ftAttrUrl: url(500)  # [label:Url] [col:ft_attr_url]
  ftAttrEmail: email(255)  # [label:Email] [col:ft_attr_email]
  ftAttrPassword: password(100)  # [label:Password] [col:ft_attr_password]
  ftAttrPhoneNumber: phone(100)  # [label:Phone Number] [col:ft_attr_phone_number]
  ftAttrColor: color  # [label:Color] [col:ft_attr_color]
  ftAttrGeographicalCoordinates: geocoords  # [label:Geographical Coordinates] [col:ft_attr_geographical_coordinates] [default:48.8753213,2.3455624]
  ftAttrNotepad: notepad(2147483647)  # [label:Notepad] [col:ft_attr_notepad]
  ftAttrNotepadUserActivities: notepad(2147483647)  # [label:Notepad (User Activities)] [col:ft_attr_notepad_user_activities]
  ftAttrDateStart: date  # [label:Date start] [col:ft_attr_date_start]
  ftAttrDateEnd: date  # [label:Date end] [col:ft_attr_date_end]
  ftAttrSignaturePad: image  # [label:Signature pad] [col:ft_attr_signature_pad]

```

### Enumerations

```yaml
FTATTRENUM:
  A: code A
  B: code B
  C: code C

FTATTRENUMRADIOHORIZONTAL:
  A: code A
  B: code B
  C: code C

FTATTRENUMCHECKBOXHORIZONTAL:
  A: code A
  B: code B
  C: code C

FTATTRENUMCHECKBOXVERTICAL:
  A: code A
  B: code B
  C: code C

FTATTRENUMRADIOVERTICAL:
  A: code A
  B: code B
  C: code C

FTATTRENUMPILLBOX:
  A: code A
  B: code B
  C: code C

FTATTRENUMMULTI:
  A: code A
  B: code B
  C: code C

FTATTRENUMMULTICHECKBOXHORIZONTAL:
  A: code A
  B: code B
  C: code C

FTATTRENUMMULTICHECKBOXVERTICAL:
  A: code A
  B: code B
  C: code C

FTATTRENUMMULTIRADIOHORIZONTAL:
  A: code A
  B: code B
  C: code C

FTATTRENUMMULTIRADIOVERTICAL:
  A: code A
  B: code B
  C: code C

FTATTRENUMMULTIPILLBOX:
  A: code A
  B: code B
  C: code C
```

---

## FtCustomUser

```yaml
label: Custom User
table: m_user
```

_No description._

### Relationships

```yaml
belongs_to:
  - ViewHome (usr_home_id, optional)  # deprecated / use usr_scope_id.viw_home_id
  - Scope (usr_scope_id, optional)
has_many:
  - FtTaskUser via ftTsuUsrId [on delete: cascade, visible]
```

### Fields

```yaml
required:
  usr_login: regexp(100)  # [label:Login] Login [unique key] [personal] [col:usr_login]
  usr_lang: enum(3) using LANG list  # [label:Language] Language [personal] [col:usr_lang] [default:[LANG]]
  ftUsrType: enum(10) using FTUSRTYPE list  # [label:Type] [col:ft_usr_type] [default:FT_ADMIN]

optional:
  usr_image_id: image  # [label:Picture] Picture [personal] [col:usr_image_id]
  usr_first_name: char(50)  # [label:First name] First name [personal] [col:usr_first_name]
  usr_last_name: char(50)  # [label:Name] Last name [personal] [col:usr_last_name]
  usr_email: email(100)  # [label:Email] Email address [personal] [col:usr_email]
  usr_cell_num: phone(20)  # [label:Cellular phone] Mobile/cellular phone number [personal] [col:usr_cell_num]
  usr_active: enum(1) using USER_STATUS list  # [label:Active] [col:usr_active] [default:0]

referenced:
  viw_name: char(100)  # [label:Home page Name] [col:viw_name]
  sco_name: char(100)  # [label:Scope] [col:sco_name]
  sco_home_id: id  # [label:Scope Home page] [col:sco_home_id]
  viw_name: char(100)  # [label:Scope home] [col:viw_name]
  mdl_name: regexp(100)  # [label:Module Name] Module name [col:mdl_name]

```

### Enumerations

```yaml
LANG:
  ENU: English language
  FRA: French language
  SPA: Spanish language
  GER: German language
  ITA: Italian language

USER_STATUS:
  0: Inactive
  1: Active
  2: Pending
  3: Web services only

FTUSRTYPE:
  FT_ADMIN: SimFeatures Admin
  FT_READ: SimFeatures Reader
```

---

## FtGuidedObject

```yaml
label: Guided object
table: ft_guided_object
```

[Object with user guide](https://docs.simplicite.io/versions/release-notes/v6-3/#ui-guides)

### Relationships

```yaml
belongs_to: []
has_many: []
```

### Fields

```yaml
required:
  ftGoUserKey: char(100)  # [label:User key] [unique key] [col:ft_go_user_key]

```

---

## FtHistory

```yaml
label: History
table: ft_history
```

History object

### Relationships

```yaml
belongs_to: []
has_many:
  - FtHistoryHistoric via row_ref_id [on delete: cascade, visible]
```

### Fields

```yaml
auto:
  ftHistCode: char(100)  # [label:Code] [unique key] [col:ft_hist_code]

optional:
  ftHistDecimal: float(100, 2)  # [label:Decimal] [col:ft_hist_decimal]
  ftHistDateAndTime: datetime  # [label:Date and time] [col:ft_hist_date_and_time]
  ftHistEnumeration: enum(100) using FT_HIST_ENUMERATION list  # [label:Enumeration] [col:ft_hist_enumeration]
  ftHistMultipleEnumeration: multi(100) using FT_HIST_MULTIPLE_ENUMERATION list  # [label:Multiple enumeration] [col:ft_hist_multiple_enumeration]
  ftHistBoolean: boolean  # [label:Boolean] [col:ft_hist_boolean]
  ftHistDocument: document  # [label:Document] [col:ft_hist_document]
  ftHistMultiDoc: document  # [label:Multi-doc] [col:ft_hist_multi_doc]

```

### Enumerations

```yaml
FT_HIST_ENUMERATION:
  A: code A
  B: code B
  C: code C

FT_HIST_MULTIPLE_ENUMERATION:
  A: code A
  B: code B
  C: code C
```

---

## FtHistoryHistoric

```yaml
label: Historic
table: ft_history_hist
```

_No description._

History of FtHistory.

### Relationships

```yaml
belongs_to:
  - FtHistory (row_ref_id, required, on parent delete: cascade)  # record row id
has_many: []
```

### Fields

```yaml
referenced:
  ftHistCode: char(100)  # [label:Reference Code] [col:ft_hist_code]

tracked:
  row_diff: html(2000000)  # [label:Summary of updates] Computed differences between a row and its previous sibling row of the same object.

To enable it:
- add the `row_diff` field to the object
- call `setRowDiff(true)` in `postLoad`

It is enabled by default on the history panel of the parent object.
  ftHistCode: char(100)  # [label:Code] [unique key] [col:ft_hist_code]
  ftHistDecimal: float(100, 2)  # [label:Decimal] [col:ft_hist_decimal]
  ftHistDateAndTime: datetime  # [label:Date and time] [col:ft_hist_date_and_time]
  ftHistEnumeration: enum(100) using FT_HIST_ENUMERATION list  # [label:Enumeration] [col:ft_hist_enumeration]
  ftHistMultipleEnumeration: multi(100) using FT_HIST_MULTIPLE_ENUMERATION list  # [label:Multiple enumeration] [col:ft_hist_multiple_enumeration]
  ftHistBoolean: boolean  # [label:Boolean] [col:ft_hist_boolean]
  ftHistDocument: document  # [label:Document] [col:ft_hist_document]
  ftHistMultiDoc: document  # [label:Multi-doc] [col:ft_hist_multi_doc]
```

### Enumerations

```yaml
FT_HIST_ENUMERATION:
  A: code A
  B: code B
  C: code C

FT_HIST_MULTIPLE_ENUMERATION:
  A: code A
  B: code B
  C: code C
```

---

## FtListItem

```yaml
label: Lists
table: ft_list_item
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many: []
```

### Fields

```yaml
auto:
  ftLstCode: char(100)  # [label:Code] [unique key] [col:ft_lst_code]

optional:
  ftLstOrder: int(10)  # [label:Order] [col:ft_lst_order]
  ftLstType: enum(10) using FT_LST_TYPE list  # [label:Type] [col:ft_lst_type]
  ftLstDescription: html(5000)  # [label:Description] [col:ft_lst_description]
  ftLstImage: image  # [label:Image] [col:ft_lst_image]

```

### Enumerations

```yaml
FT_LST_TYPE:
  A: code A
  B: code B
  C: code C
```

### Description (from code)

Business object FtListItem

---

## FtListOrdering

```yaml
label: List ordering
table: ft_list_ordering
```

[Quick list ordering](https://docs.simplicite.io/versions/release-notes/v6-3/#quick-list-ordering)

### Relationships

```yaml
belongs_to: []
has_many: []
```

### Fields

```yaml
required:
  ftLoLabel: char(100)  # [label:Label] [unique key] [col:ft_lo_label]

optional:
  ftLoOrder: int(100)  # [label:Order] [col:ft_lo_order]

```

---

## FtM2m

```yaml
label: N/N
table: ft_m2m
```

_No description._

### Relationships

```yaml
belongs_to:
  - FtRelationshipM2m (ftM2mId, required, on parent delete: cascade)
  - FtM2mChild (ftM2mcId, required, on parent delete: cascade)
has_many: []
```

### Fields

```yaml
referenced:
  ftM2mCode: char(100)  # [label:Ft M2mm 2mc M2m id Code] [col:ft_m2m_code]
  ftM2mcCode: char(100)  # [label:Ft M2mm 2mc M2mc id Code] [col:ft_m2mc_code]

```

---

## FtM2mChild

```yaml
label: Child (many to many)
table: ft_m2m_child
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many:
  - FtM2m via ftM2mcId [on delete: cascade, visible]
```

### Fields

```yaml
required:
  ftM2mcCode: char(100)  # [label:Code] [unique key] [col:ft_m2mc_code]

```

---

## FtNotification

```yaml
label: Notification Tester
table: ft_notification
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many: []
```

### Fields

```yaml
auto:
  ftNtfCode: char(100)  # [label:Code] [unique key] [col:ft_ntf_code]

```

---

## FtO2mChild

```yaml
label: Child object
table: ft_o2m_child
```

_No description._

### Relationships

```yaml
belongs_to:
  - FtRelationshipO2m (ftO2mcO2mId, required, on parent delete: restrict)
has_many: []
```

### Fields

```yaml
required:
  ftO2mcCode: char(20)  # [label:Code] [unique key] [col:ft_o2mc_code]

referenced:
  ftO2mCode: char(30)  # [label:Father Code] [col:ft_o2m_code]
  ftO2mDescription: char(100)  # [label:Father Description] [col:ft_o2m_description]

```

---

## FtObjInlineChild

```yaml
label: Inlined object
table: ft_obj_inline_child
```

_No description._

### Relationships

```yaml
belongs_to:
  - FtObjInlineParent (ftObjInlineChildParentId, required, on parent delete: cascade)
has_many: []
```

### Fields

```yaml
required:
  ftObjInlineName: char(50)  # [label:Name] [col:ft_objinline_name]

optional:
  ftObjInlineDateTime: datetime  # [label:Date time] [col:ft_objinline_date_time]
  ftObjInlineNumber: float(10, 2)  # [label:Number] [col:ft_objinline_number]
  ftObjInlineDocument: document  # [label:Document] [col:ft_objinline_document]
  ftObjInlineDocMulti: document  # [label:Doc multi] [col:ft_objinline_doc_multi]
  ftObjInlineImage: image  # [label:Image] [col:ft_objinline_image]

referenced:
  ftObjInlineParentName: char(50)  # [label:Parent name] [col:ft_objinline_parent_name]

```

---

## FtObjInlineParent

```yaml
label: Parent of inlined object
table: ft_obj_inline_parent
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many:
  - FtObjInlineChild via ftObjInlineChildParentId [on delete: cascade, visible]
```

### Fields

```yaml
required:
  ftObjInlineParentName: char(50)  # [label:Parent name] [unique key] [col:ft_objinline_parent_name]

optional:
  ftObjInlineParentDescription: text(4000)  # [label:Description] [col:ft_obj_inline_parent_description]

```

---

## FtPublications

```yaml
label: Publication
table: ft_publications
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many: []
```

### Fields

```yaml
auto:
  ftPubCode: char(100)  # [label:Code] [unique key] [col:ft_pub_code]

optional:
  ftPubHtml: text(4000)  # [label:Html->Pdf Content] [col:ft_pub_html]
  ftPubFile: document  # [label:Html->Pdf File] [col:ft_pub_file]

```

---

## FtReflexiveMany

```yaml
label: Reflexive item (many)
table: ft_reflexive_many
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many:
  - FtRxmLink via ftRxlRxm1 [on delete: cascade, visible]
  - FtRxmLink via ftRxlRxm2 [on delete: cascade, visible]
```

### Fields

```yaml
required:
  ftRxmCode: char(100)  # [label:Code] [unique key] [col:ft_rxm_code]

optional:
  ftRxmId: id  # [label:Reflexive item (many)] Virtual link

```

---

## FtRelationshipM2m

```yaml
label: Relationship (many to many)
table: ft_relationship_m2m
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many:
  - FtM2m via ftM2mId [on delete: cascade, visible]
```

### Fields

```yaml
required:
  ftM2mCode: char(100)  # [label:Code] [unique key] [col:ft_m2m_code]

```

---

## FtRelationshipO2m

```yaml
label: Relationship (one to many)
table: ft_relationship_o2m
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many:
  - FtO2mChild via ftO2mcO2mId [on delete: restrict, visible]
```

### Fields

```yaml
auto:
  ftO2mCode: char(30)  # [label:Code] [unique key] [col:ft_o2m_code]

optional:
  ftO2mDescription: char(100)  # [label:Description] [col:ft_o2m_description]

```

---

## FtRxmLink

```yaml
label: Associated items
table: ft_rxm_link
```

_No description._

### Relationships

```yaml
belongs_to:
  - FtReflexiveMany (ftRxlRxm1, required, on parent delete: cascade)
  - FtReflexiveMany (ftRxlRxm2, required, on parent delete: cascade)
has_many: []
```

### Fields

```yaml
referenced:
  ftRxmCode: char(100)  # [label:Item 1 Code] [col:ft_rxm_code]
  ftRxmCode: char(100)  # [label:Code] [col:ft_rxm_code]

```

---

## FtSearch

```yaml
label: Search
table: ft_search
```

_No description._

### Relationships

```yaml
belongs_to:
  - FtSearchReference (ftSchSrfId, optional, on parent delete: restrict)
has_many: []
```

### Fields

```yaml
required:
  ftSchCode: char(20)  # [label:Code] [unique key] [col:ft_sch_code]

optional:
  ftSchDate: date  # [label:Date] [col:ft_sch_date]
  ftSchCoordinates: geocoords  # [label:Coordinates] [col:ft_sch_coordinates]
  ftSchFormField: char(100)  # [label:Form Field] [col:ft_sch_form_field]

referenced:
  ftSrfCode: char(100)  # [label:Reference Code] [col:ft_srf_code]

```

---

## FtSearchReference

```yaml
label: Reference
table: ft_search_reference
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many:
  - FtSearch via ftSchSrfId [on delete: restrict, visible]
```

### Fields

```yaml
required:
  ftSrfCode: char(100)  # [label:Code] [unique key] [col:ft_srf_code]

```

---

## FtSelectObject

```yaml
label: Select object
table: select
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many: []
```

### Fields

```yaml
required:
  ftSlcField1: char(255)  # [label:Field 1] [col:field1]

optional:
  ftSlcField2: char(255)  # [label:Field 2] [col:field2]
  ftSlcFieldDt: date  # [label:Slc field dt]

```

---

## FtStates

```yaml
label: States
table: ft_states
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many:
  - FtStatesHistoric via row_ref_id [on delete: cascade, visible]
```

### Fields

```yaml
auto:
  ftStCode: char(100)  # [label:Code] [unique key] [col:ft_st_code]

required:
  ftStOrder: int(11)  # [label:Order] [col:ft_st_order]
  ftStState: enum(10) using FT_ST_STATE list  # [label:State] [col:ft_st_state] [default:INITIAL]

```

### Enumerations

```yaml
FT_ST_STATE:
  INITIAL: Initial State
  A: State A
  OPTIONAL: Optional State
  B: State B
  EXCEPTION: Exceptional State
  FINAL: Final State
```

### State transitions (ftStState) accessible to the current user

```yaml
INITIAL: [A]
A: [OPTIONAL, B]
OPTIONAL: [A, B]
B: [EXCEPTION, FINAL]
EXCEPTION: [B]
FINAL: []  # terminal
```

---

## FtStatesHistoric

```yaml
label: Ft states historic
table: ft_states_hist
```

_No description._

History of FtStates.

### Relationships

```yaml
belongs_to:
  - FtStates (row_ref_id, required, on parent delete: cascade)  # record row id
has_many: []
```

### Fields

```yaml
referenced:
  ftStCode: char(100)  # [label:Reference Code] [col:ft_st_code]

tracked:
  row_diff: html(2000000)  # [label:Summary of updates] Computed differences between a row and its previous sibling row of the same object.

To enable it:
- add the `row_diff` field to the object
- call `setRowDiff(true)` in `postLoad`

It is enabled by default on the history panel of the parent object.
  ftStCode: char(100)  # [label:Code] [unique key] [col:ft_st_code]
  ftStState: enum(10) using FT_ST_STATE list  # [label:State] [col:ft_st_state] [default:INITIAL]
```

### Enumerations

```yaml
FT_ST_STATE:
  INITIAL: Initial State
  A: State A
  OPTIONAL: Optional State
  B: State B
  EXCEPTION: Exceptional State
  FINAL: Final State
```

---

## FtTag

```yaml
label: Tag
table: ft_tag
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many:
  - FtTgoTag via ftTgotagTagId [on delete: cascade, visible]
```

### Fields

```yaml
required:
  ftTagName: char(50)  # [label:Name] [unique key] [col:ft_tag_name]

```

---

## FtTaggedObject

```yaml
label: Tagged object
table: ft_tagged_object
```

_No description._

### Relationships

```yaml
belongs_to: []
has_many:
  - FtTgoTag via ftTgotagTgoId [on delete: cascade, visible]
```

### Fields

```yaml
required:
  ftTgoCode: char(100)  # [label:Code] [unique key] [col:ft_tgo_code]

optional:
  ftTgoStatus: char(10)  # [label:Tgo status] [col:ft_tgo_status] [default:DRAFT]

```

---

## FtTask

```yaml
label: Task
table: ft_task
```

_No description._

### Relationships

```yaml
belongs_to:
  - FtTask (ftTskParentId, optional, on parent delete: set-null)
has_many:
  - FtTaskUser via ftTsuTskId [on delete: cascade, visible]
```

### Fields

```yaml
required:
  ftTskCode: char(100)  # [label:Code] [unique key] [col:ft_tsk_code]
  ftTskName: char(255)  # [label:Name] [col:ft_tsk_name]

optional:
  ftTskDescription: text(100000)  # [label:Description] [col:ft_tsk_description]

referenced:
  ftTskCode: char(100)  # [label:Parent task code] [col:ft_tsk_code]
  ftTskName: char(255)  # [label:Parent task name] [col:ft_tsk_name]

```

---

## FtTaskUser

```yaml
label: Task assignment
table: ft_task_user
```

_No description._

### Relationships

```yaml
belongs_to:
  - FtTask (ftTsuTskId, required, on parent delete: cascade)
  - FtCustomUser (ftTsuUsrId, required, on parent delete: cascade)
has_many:
  - FtTaskUserFtTaskUserTimesheet via tsh_parent_id [on delete: cascade, hidden]
```

### Fields

```yaml
required:
  ftTsuStartDate: date  # [label:Start date] [unique key] [col:ft_tsu_start_date]

optional:
  ftTsuEndDate: date  # [label:End date] [col:ft_tsu_end_date]
  ftTsuWorkload: float(7, 2)  # [label:Planned workload] [col:ft_tsu_workload]

referenced:
  ftTskCode: char(100)  # [label:Task Code] [col:ft_tsk_code]
  ftTskName: char(255)  # [label:Task Name] [col:ft_tsk_name]
  usr_login: regexp(100)  # [label:User Login] Login [col:usr_login]

```

---

## FtTaskUserFtTaskUserTimesheet

```yaml
label: Task assignment timesheet
table: ft_task_user_fttaskusertimeshe
```

Timesheet of FtTaskUserFtTaskUserTimesheet

### Relationships

```yaml
belongs_to:
  - FtTaskUser (tsh_parent_id, required, on parent delete: cascade)  # assign reference
has_many: []
```

### Fields

```yaml
required:
  tsh_year: char(4)  # [label:Year] Year [unique key] [col:tsh_year]
  tsh_month: char(2)  # [label:Month] Month [unique key] [col:tsh_month]
  ftTshStatus: enum(10) using FT_TSH_STATUS list  # [label:Status] [col:ft_tsh_status] [default:DRAFT]

optional:
  tsh_input1: char(255)  # [label:Input1] [col:tsh_input1]
  tsh_total1: float(11, 2)  # [label:Total1] [col:tsh_total1]

referenced:
  ftTsuTskId: id  # [label:Parent Task] [col:ft_tsu_tsk_id]
  ftTskCode: char(100)  # [label:Parent Task Code] [col:ft_tsk_code]
  ftTsuUsrId: id  # [label:Parent User] [col:ft_tsu_usr_id]
  usr_login: regexp(100)  # [label:Parent User Login] Login [col:usr_login]
  ftTsuStartDate: date  # [label:Parent Start date] [col:ft_tsu_start_date]

```

### Enumerations

```yaml
FT_TSH_STATUS:
  DRAFT: Draft
  VALID: Validated
  LOCKED: Locked
```

### State transitions (ftTshStatus) accessible to the current user

```yaml
DRAFT: [VALID]
VALID: [DRAFT, LOCKED]
LOCKED: []  # terminal
```

---

## FtTgoTag

```yaml
label: Pillbox N/N
table: ft_tgo_tag
```

_No description._

### Relationships

```yaml
belongs_to:
  - FtTaggedObject (ftTgotagTgoId, required, on parent delete: cascade)
  - FtTag (ftTgotagTagId, required, on parent delete: cascade)
has_many: []
```

### Fields

```yaml
referenced:
  ftTgoCode: char(100)  # [label:Ft tgotag tgo id Code] [col:ft_tgo_code]
  ftTagName: char(50)  # [label:Ft tgotag tag id Name] [col:ft_tag_name]

```

---

## External Objects

```yaml
widgets:
  FtTestMermaid: No description.
  FtWidgetAccordion: No description.
  FtWidgetCards: No description.
  FtWidgetCarousel: No description.
  FtWidgetCounters: No description.
  FtWidgetTimeline: No description.
```

## Shared Code

```yaml
CleanTestAppUser: SQL
FtActionsTest: TST
FtAttributesTest: TST
FtCustomUserTest: TST
FtObjInlineChildTest: TST
FtPublicationsTest: TST
FtPurgeAll: SQL
FtSelectObjectTest: TST
FtTestMain: TST
FtTestMermaidTest: TST
FtTgoTagTest: TST
```

