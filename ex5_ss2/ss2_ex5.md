**PHẦN 1 - PHÂN TÍCH LOGIC**

**1\. Thiết kế 3 điều ước**

Ta có thể thiết kế Web Service “Thần đèn” gồm 3 điều ước như sau:

| **Điều ước** | **HTTP Method** | **Endpoint** | **Chức năng** |
| --- | --- | --- | --- |
| Điều ước 1 | POST | /api/wishes/create-item | Tạo item |
| Điều ước 2 | PUT | /api/wishes/change-status/{id} | Đổi trạng thái item |
| Điều ước 3 | GET | /api/wishes/random-luck | Nhận thông điệp may mắn |

**2\. HTTP Status Code phù hợp**

| **Trường hợp** | **Status Code** |
| --- | --- |
| Thành công | 200 OK / 201 CREATED |
| Thiếu dữ liệu | 400 BAD REQUEST |
| Hết lượt ước | 403 FORBIDDEN |
| Không tìm thấy item | 404 NOT FOUND |

**3\. Xử lý lỗi nghiệp vụ**

Ví dụ:

- Ước lần thứ 4
- Dữ liệu gửi lên thiếu name
- Item không tồn tại

Ta nên trả JSON rõ ràng:

{  
"message": "Thần đèn đã hết lượt ước!"  
}

Điều này giúp:

- frontend dễ xử lý
- API chuyên nghiệp hơn
- client hiểu lỗi nhanh

**4\. Quản lý số lượt ước**

Dùng biến:

private static int remainingWishes = 3;

Mỗi request hợp lệ:

- giảm 1 lượt

Khi bằng 0:

- trả về 403 Forbidden

**5\. Lưu lịch sử điều ước**

Dùng:

List&lt;String&gt; history

Lưu:

- điều ước thành công
- điều ước bị từ chối

Ví dụ:

Created item: Magic Lamp  
Wish rejected: Out of wishes