use jni::JNIEnv;
use jni::objects::JClass;
use jni::sys::jint;
use std::sync::atomic::{AtomicBool, Ordering};
use std::thread;

static RUNNING: AtomicBool = AtomicBool::new(false);

#[unsafe(no_mangle)]
pub extern "system" fn Java_com_example_dpibypass_NativeBridge_startEngine(
    _env: JNIEnv,
    _class: JClass,
    _tun_fd: jint,
) -> jint {
    if RUNNING.load(Ordering::SeqCst) {
        return 0;
    }
    RUNNING.store(true, Ordering::SeqCst);

    thread::spawn(move || {
        while RUNNING.load(Ordering::SeqCst) {
            // منطق اصلی dpi-bypass باید اینجا فراخوانی شود
            std::thread::sleep(std::time::Duration::from_millis(100));
        }
    });

    1
}

#[unsafe(no_mangle)]
pub extern "system" fn Java_com_example_dpibypass_NativeBridge_stopEngine(
    _env: JNIEnv,
    _class: JClass,
) {
    RUNNING.store(false, Ordering::SeqCst);
}
