import gmail.GmailUi

def driver = GmailUi.ready()
println('PASS - 00_SETUP_GMAIL: '+driver.getCurrentUrl())
GmailUi.screenshot()
