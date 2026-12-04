package gmail

/** Chinh mot file nay TRUOC khi chay. Chi dung tai khoan/tep cua ban hoac cua nhom. */
class GmailConfig {
    static final String GMAIL_URL = 'https://mail.google.com/mail/u/0/#inbox'
    static final String EMAIL_A = '23130041@st.hcmuaf.edu.vn'
    static final String EMAIL_B = 'khoadang200512@gmail.com'
    static final String EMAIL_C = 'khoadang2005121@gmail.com'
    static final String DATA_DIR = 'C:\\GmailTesting'

    // BAT true CHI khi ban da xem code va muon gui thu toi TAI KHOAN THU CUA BAN.
    static final boolean ALLOW_SEND = true
    // BAT true CHI khi ban dong y huy CAC BAN NHAP DO TEST NAY TAO RA.
    static final boolean ALLOW_DISCARD_TEST_DRAFTS = true
    // Neu true, case chi kiem tra duoc mot phan tu dong se bao chua hoan tat.
    static final boolean REQUIRE_FULL_VERIFICATION = false
    static final int WAIT_SECONDS = 25
    static final int LOGIN_WAIT_SECONDS = 120
}
