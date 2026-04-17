# **Danh sách câu hỏi**



**VAL1:**



**-**“Nếu database cho phép null nhưng validation không cho null thì có vấn đề gì?”

👉 Trả lời:

&#x20;Có mismatch giữa:

&#x20;Application layer

&#x20;Database layer

&#x20;→ có thể gây lỗi nếu bypass validation





**-**“Nếu tại thời điểm user submit thì ‘Ngày nhận’ hợp lệ (ở tương lai), nhưng do hệ thống xử lý chậm hoặc delay, đến lúc validate lại thì thời điểm đó đã trở thành quá khứ — vậy request đó có nên bị từ chối không?”

👉Phải validate lại tại thời điểm xử lý cuối cùng. Nếu lúc đó dữ liệu không còn hợp lệ thì nên từ chối.





\*\*-\*\*Hỏi: Nếu đổi biến Integer quantity thành kiểu nguyên thủy int quantity, khi người dùng bỏ trống ô này thì @NotNull có báo lỗi đỏ được không?



Đáp: Không. Hệ thống sẽ báo lỗi sập web (Error 400/500). Vì kiểu int không thể chứa giá trị null, Spring sẽ văng lỗi sai kiểu (Binding) ngay từ vòng ngoài, trước cả khi @NotNull kịp chạy. Bắt buộc phải dùng Integer thì mới bắt lỗi an toàn được.



**VAL2:**



**-**“Nếu user ở múi giờ khác server thì kiểm tra ‘ngày tương lai’ có sai không?”

👉 Trả lời:

&#x20;Có thể sai

&#x20;→ cần:

&#x20;Chuẩn hóa timezone (UTC hoặc server time)

&#x20;→ đây là vấn đề thực tế





**-**“Nếu 2–3 người bấm submit gần như cùng lúc, thì cái ‘current time’ mà hệ thống dùng để validate có giống nhau không?”vậy làm sao fix triệt để 0 đồng bộ này

&#x20;này?

“Không giống nhau hoàn toàn do mỗi request được xử lý ở thời điểm khác nhau, tuy nhiên sai lệch rất nhỏ. Với hệ thống yêu cầu độ chính xác cao, cần dùng nguồn thời gian thống nhất từ server để đảm bảo tính nhất quán.”

👉 Không có cách “triệt để 100%” trong mọi trường hợp, chỉ có cách giảm thiểu và kiểm soát inconsistency.





\*\*-\*\*Xử lý mượn/trả trong cùng 1 ngày



Hỏi: NẾU sinh viên chọn "Ngày nhận" và "Ngày trả" trùng nhau (ví dụ mượn sáng, trả chiều) THÌ hệ thống có cho qua không?



Đáp: Không. Vì VAL-02 quy định "Ngày trả phải diễn ra SAU ngày nhận". Trong code nhóm đang dùng hàm returnDate.isAfter(receiveDate) nên ngày trùng nhau sẽ bị chặn báo lỗi.





**VAL3:**



\*\*-\*\*Sinh viên nhập 1.5 vào trường Integer quantity.

Câu hỏi: Tại sao @Min(1) không chặn được trường hợp này và cách xử lý triệt để?

Đáp án: @Min chỉ kiểm tra giá trị sau khi đã Binding. Khi nhập 1.5 vào Integer, Spring có thể tự làm tròn hoặc báo lỗi Binding tùy cấu hình. Cách tốt nhất là dùng @Digits(integer=3, fraction=0) để ép buộc phần thập phân (fraction) phải bằng





\*\*-\*\*Câu hỏi: qua yêu cầu REQ-S02: "Nếu mượn phòng Lab thì mặc định là 1". Vậy khi viết logic kiểm tra VAL-03 cho phòng Lab, bạn có cần thiết phải viết code so sánh "Số lượng mượn <= Tồn kho phòng Lab" không? Tại sao?

Đáp án: Không cần (hoặc logic rất đơn giản là luôn pass). Vì REQ-S02 đã quy định mặc định là 1, và tồn kho phòng Lab thực chất chỉ là 1 (Trống hoặc Đã có người mượn). Logic VAL-03 phức tạp chỉ áp dụng cho "Thiết bị" (Màn hình, cáp...).





\*\*-\*\*Câu hỏi: Giả sử sinh viên tinh chỉnh thẻ <input type="hidden" name="deviceId"> trên trình duyệt, đổi thành một ID không tồn tại trong Database. Trong hàm isValid() của VAL-03, khi truy vấn DB trả về null, bạn nên return true hay return false?

Đáp án: Nên return true (bỏ qua lỗi VAL-03). Lỗi ID không tồn tại là lỗi bảo mật/ngoại lệ, không phải lỗi nhập sai số lượng. Nếu trả về false sẽ báo lỗi VAL-03 rất vô lý với người dùng.





**VAL4:**



\*\*-\*\*Câu hỏi:

\*"Mã sinh viên 'bắt đầu bằng 2 chữ cái' - vậy 2 chữ cái đó có phân biệt chữ hoa và chữ thường không? 'SV123' và 'sv123' có được coi là giống nhau không?"\*

Trả lời:

Theo yêu cầu, chỉ nói "2 chữ cái" không nói rõ hoa hay thường. Có 2 cách hiểu:

Cách 1 (thông thường): KHÔNG phân biệt hoa/thường, cả SV123 và sv123 đều hợp lệ vì cùng là chữ cái.

Cách 2 (chặt chẽ): Có phân biệt, yêu cầu viết hoa như ví dụ SV123.

Khuyến nghị: Nên cho phép cả hoa lẫn thường vì sinh viên dễ nhập sai, nhưng khi lưu vào database nên chuẩn hóa về chữ hoa để đồng bộ.

Quan trọng: Cần quy định rõ trong hướng dẫn hoặc thông báo lỗi để sinh viên biết.





\*\*-\*\*Câu hỏi:

\*"Nếu sinh viên nhập mã 'AB12345' (hợp lệ) nhưng trong hệ thống đã có sinh viên khác dùng mã này rồi, VAL-04 có trách nhiệm phát hiện không?"\*

Trả lời:

KHÔNG. VAL-04 chỉ kiểm tra định dạng, không kiểm tra trùng lặp.

Phân chia trách nhiệm:

VAL-04: "Mã AB12345 có đúng format 2 chữ + số không?" → ✅ Có

Business logic: "Mã AB12345 đã tồn tại trong database chưa?" → Đây là việc của service layer

Ví dụ: Giống như kiểm tra căn cước công dân:

VAL-04 kiểm tra có đúng 12 số không

Business kiểm tra số này đã cấp cho ai chưa

Kết luận: Không nên nhồi nhét logic trùng lặp vào VAL-04, mỗi tầng làm một việc.





\*\*-\*\*Câu hỏi:

"Mã sinh viên 'ABc123' (có chữ cái viết thường xen lẫn) có được coi là 'bắt đầu bằng 2 chữ cái' không? Hay 2 chữ cái đầu phải đồng nhất về kiểu chữ?"

Trả lời:

Về mặt lý thuyết: Vẫn hợp lệ vì 'A', 'B', 'c' đều là chữ cái, không phân biệt hoa/thường.

Về mặt thực tế: Có 2 cách xử lý:

Cách 1 (thông thường): Chấp nhận ABc123 vì format không cấm

Ưu điểm: Linh hoạt, sinh viên không bị lỗi oan

Nhược điểm: Mã số không đồng nhất, khó nhìn

Cách 2 (chặt chẽ): Từ chối, yêu cầu 2 chữ cái đầu VIẾT HOA

Ưu điểm: Đồng nhất, chuyên nghiệp

Nhược điểm: Có thể bực mình nếu sinh viên vô tình viết thường

Khuyến nghị: Nên yêu cầu viết hoa 2 chữ cái đầu, và thông báo lỗi rõ ràng. Nhưng nếu muốn thân thiện hơn, có thể tự động chuyển sang chữ hoa trước khi lưu.





**VAL5:**



\*\*-\*\*Bẫy 3 (VAL-05): Bẫy mất trắng dữ liệu



Hỏi: Khi validation báo lỗi, tại sao Controller lại dùng return "borrow-form" mà không dùng redirect?



Đáp: Vì redirect sẽ tạo một request mới, làm xóa sạch toàn bộ dữ liệu người dùng vừa gõ và các thông báo lỗi. Bắt buộc phải return tên View để giữ nguyên Model đúng theo VAL-05.





\*\*-\*\*Cơ chế giữ nguyên dữ liệu



Hỏi: NẾU người dùng nhập sai và form tải lại, THÌ bằng cách nào hệ thống giữ nguyên được những chữ người dùng vừa gõ mà không bắt họ nhập lại từ đầu?



Đáp: Nhờ Controller giữ nguyên và trả về chính đối tượng dto bị lỗi đó. Sang đến View, thẻ th:field của Thymeleaf sẽ tự động trích xuất dữ liệu từ dto để điền ngược lại vào các ô Input.





\*\*-\*\*Cơ chế hiển thị lỗi đúng vị trí



Hỏi: NẾU có nhiều trường cùng bị lỗi một lúc (ví dụ sai cả Email lẫn Mã SV), THÌ làm sao hệ thống biết đường in câu báo lỗi Tiếng Việt ra đúng ngay bên dưới ô tương ứng?



Đáp: Nhờ Spring có đối tượng BindingResult để ghi chép lại lỗi của từng trường. Trên giao diện, nhóm dùng thẻ th:errors="\*{tên\_trường}". Thẻ này sẽ tự động chạy vào BindingResult tìm đúng lỗi của trường đó và in ra.

