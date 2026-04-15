PHần 1:

Input	                        Output
password != confirmPassword	    lỗi
1 hoặc cả 2 null	            lỗi
giống nhau	                    hợp lệ

Giải pháp 1: IF-ELSE trong Controller
if (!dto.getPassword().equals(dto.getConfirmPassword())) {
    model.addAttribute("error", "Mật khẩu không khớp");
}
Giải pháp 2: Custom Annotation
@PasswordMatch
public class RegisterDto { ... }

PHẦN 2:
Tiêu chí	            IF-ELSE	    Custom Annotation
Boilerplate code	    nhiều	    ít
Tái sử dụng	            không	    rất tốt
Clean Code	            vi phạm	    chuẩn
Separation of Concerns	no          yes
Dễ mở rộng	            no	        yes

Chọn: Class-level Annotation