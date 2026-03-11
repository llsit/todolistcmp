package com.roastkoff.todolist.ui

import platform.UIKit.UIAlertController
import platform.UIKit.UIAlertControllerStyleAlert
import platform.UIKit.UIApplication
import platform.Foundation.NSTimer

actual fun showToast(message: String) {
    val alert = UIAlertController.alertControllerWithTitle(
        title = null,
        message = message,
        preferredStyle = UIAlertControllerStyleAlert
    )
    
    val viewController = UIApplication.sharedApplication.keyWindow?.rootViewController
    viewController?.presentViewController(alert, animated = true, completion = null)
    
    NSTimer.scheduledTimerWithTimeInterval(2.0, repeats = false) {
        alert.dismissViewControllerAnimated(true, completion = null)
    }
}
