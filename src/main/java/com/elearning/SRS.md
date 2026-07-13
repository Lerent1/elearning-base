# TÀI LIỆU ĐẶC TẢ YÊU CẦU PHẦN MỀM (SRS)
## HỆ THỐNG QUẢN LÝ HỌC TẬP (E-LEARNING MANAGEMENT SYSTEM) - PHÂN HỆ CHẤM ĐIỂM CHÉO (PEER REVIEW)

### TIÊU CHUẨN THIẾT KẾ: IEEE 830-1998
**Dự án**: RESTful API Backend cho E-Learning Management System  
**Phiên bản**: 1.0  
**Ngày lập**: 03/07/2026  
**Trạng thái**: Đã phê duyệt kế hoạch - Bản đặc tả chi tiết  

---

## MỤC LỤC
1. [Chương 1: Giới thiệu (Introduction)](#chuong-1-gioi-thieu-introduction)
   - 1.1 Mục đích (Purpose)
   - 1.2 Phạm vi hệ thống (Scope)
   - 1.3 Định nghĩa và thuật ngữ viết tắt (Definitions, Acronyms, and Abbreviations)
   - 1.4 Tài liệu tham khảo (References)
   - 1.5 Tổng quan tài liệu (Overview)
2. [Chương 2: Mô tả Tổng quan (Overall Description)](#chuong-2-mo-ta-tong-quan-overall-description)
   - 2.1 Bối cảnh hệ thống (Product Perspective)
   - 2.2 Chức năng hệ thống (Product Functions)
   - 2.3 Đặc điểm người dùng (User Characteristics)
   - 2.4 Các ràng buộc chung (Constraints)
   - 2.5 Giả định và phụ thuộc (Assumptions and Dependencies)
3. [Chương 3: Quy tắc Nghiệp vụ và Thực thể Hệ thống (Business Rules & Entity Specification)](#chuong-3-quy-tac-nghiep-vu-va-thuc-the-he-thong-business-rules--entity-specification)
   - 3.1 Quy tắc Nghiệp vụ Phân công Reviewer (Reviewer Assignment Rules)
   - 3.2 Quy tắc Chấm điểm và Trạng thái (Grading & State Rules)
   - 3.3 Đặc tả Thực thể mới (New Entity Specification)
   - 3.4 Sơ đồ Quan hệ Đối tượng (Object Relationship Diagram - ORD)
4. [Chương 4: Thiết kế Ca sử dụng (Use Case Modeling)](#chuong-4-thiet-ke-ca-su-dung-use-case-modeling)
   - 4.1 Sơ đồ Ca sử dụng Tổng quan (Use Case Diagram)
   - 4.2 Đặc tả Ca sử dụng Chi tiết (Use Case Specifications)
5. [Chương 5: Thiết kế Hoạt động và Tuần tự (Activity & Sequence Diagrams)](#chuong-5-thiet-ke-hoat-dong-va-tuan-tu-activity--sequence-diagrams)
   - 5.1 Sơ đồ Hoạt động (Activity Diagrams)
   - 5.2 Sơ đồ Tuần tự (Sequence Diagrams)
6. [Chương 6: Yêu cầu Chức năng và Phi chức năng (Functional & Non-Functional Requirements)](#chuong-6-yeu-cau-chuc-nang-va-phi-chuc-nang-functional--non-functional-requirements)
   - 6.1 Yêu cầu Chức năng (Functional Requirements)
   - 6.2 Yêu cầu Phi chức năng (Non-Functional Requirements)
7. [Chương 7: An ninh, Phân quyền và Xử lý lỗi (Security, Permissions & Error Handling)](#chuong-7-an-ninh-phan-quyen-va-xu-ly-loi-security-permissions--error-handling)
   - 7.1 Ma trận Phân quyền (Permission Matrix)
   - 7.2 Yêu cầu An ninh & Bảo mật (Security Requirements)
   - 7.3 Quy tắc Kiểm tra Dữ liệu (Validation Rules)
   - 7.4 Danh mục Xử lý Lỗi (Error Handling)
8. [Chương 8: Đề xuất Module API Backend (Proposed API Modules)](#chuong-8-de-xuat-module-api-backend-proposed-api-modules)

---

## CHƯƠNG 1: GIỚI THIỆU (INTRODUCTION)

### 1.1 Mục đích (Purpose)
Tài liệu Đặc tả Yêu cầu Phần mềm (SRS) này xác định và mô tả chi tiết các yêu cầu nghiệp vụ, chức năng, phi chức năng và thiết kế hệ thống cho tính năng **Chấm điểm chéo (Peer Review)** thuộc Hệ thống Quản lý Học tập E-Learning. Tài liệu này được xây dựng theo chuẩn **IEEE 830-1998**, nhằm cung cấp một nền tảng pháp lý và kỹ thuật thống nhất giữa khách hàng, đội ngũ phân tích hệ thống (SA/BA), kiến trúc sư giải pháp (Solution Architect) và các lập trình viên phát triển RESTful API Backend.

### 1.2 Phạm vi hệ thống (Scope)
Hệ thống hiện tại là một ứng dụng E-learning hỗ trợ quản lý người dùng, khóa học, đăng ký học tập, bài học và danh mục khóa học. Tính năng **Peer Review** được bổ sung nhằm tự động hóa quy trình phân công học viên đánh giá bài tập của nhau, tính toán điểm số trung bình và công bố kết quả.
Phạm vi của tài liệu này chỉ tập trung vào thiết kế **Backend RESTful API**, các thực thể dữ liệu, quy tắc nghiệp vụ, kiểm tra tính hợp lệ của dữ liệu, phân quyền và các sơ đồ thiết kế hệ thống (ORD, Use Case, Sequence, Activity, State Diagram). Tài liệu này **không bao gồm** thiết kế giao diện (UI/UX) và mã nguồn triển khai cụ thể.

### 1.3 Định nghĩa và thuật ngữ viết tắt (Definitions, Acronyms, and Abbreviations)

| Thuật ngữ / Từ viết tắt | Định nghĩa |
| :--- | :--- |
| **SRS** | Software Requirements Specification - Tài liệu Đặc tả Yêu cầu Phần mềm. |
| **API** | Application Programming Interface - Giao diện lập trình ứng dụng. |
| **REST** | Representational State Transfer - Phong cách kiến trúc mạng để xây dựng API. |
| **JWT** | JSON Web Token - Phương thức mã hóa dùng để xác thực người dùng qua API. |
| **PK / FK** | Primary Key (Khóa chính) / Foreign Key (Khóa ngoại). |
| **ORD** | Object Relationship Diagram - Sơ đồ Quan hệ Đối tượng. |
| **Peer Review** | Chấm bài chéo - Quy trình học viên tự đánh giá bài làm của nhau. |
| **Reviewer** | Người đánh giá - Học viên được hệ thống phân công để chấm bài của bạn học cùng khóa. |
| **Owner / Submitter** | Tác giả bài nộp - Học viên thực hiện và nộp bài tập. |
| **Assignment** | Bài tập lớn hoặc nhiệm vụ được Giảng viên giao trong Khóa học/Bài học. |
| **Submission** | Bài nộp - Tệp tin hoặc nội dung thực tế do Học viên tải lên để làm bài tập. |

### 1.4 Tài liệu tham khảo (References)
1. IEEE Std 830-1998, *IEEE Recommended Practice for Software Requirements Specifications*.
2. Tài liệu mô tả cấu trúc thực thể hiện tại của E-Learning System (gồm `User`, `Course`, `Enrollment`, `Lesson`, `Category`).
3. Email yêu cầu nghiệp vụ từ khách hàng về mô-đun Chấm bài chéo.

### 1.5 Tổng quan tài liệu (Overview)
Tài liệu được chia làm 8 chương chính, trình bày chi tiết từ bối cảnh tổng quan, nghiệp vụ chi tiết cho đến các mô hình thiết kế cấu trúc và hành vi hệ thống. Độc giả nên đọc tuần tự để nắm bắt được mối quan hệ logic giữa các thực thể dữ liệu mới và các quy tắc nghiệp vụ cốt lõi của tính năng Peer Review.

---

## CHƯƠNG 2: MÔ TẢ TỔNG QUAN (OVERALL DESCRIPTION)

### 2.1 Bối cảnh hệ thống (Product Perspective)
Phân hệ Peer Review là một tiện ích bổ sung trực tiếp vào hệ thống E-Learning hiện tại. Hệ thống đã có sẵn các thực thể nền tảng:
- `User` quản lý thông tin tài khoản và vai trò (`STUDENT`, `INSTRUCTOR`, `ADMIN`).
- `Course` quản lý các khóa học do Giảng viên (`INSTRUCTOR`) tạo ra.
- `Enrollment` quản lý việc đăng ký tham gia khóa học của học viên.
- `Lesson` quản lý các bài học trong một khóa học.
- `Category` quản lý danh mục phân loại khóa học.

Phân hệ Peer Review sẽ liên kết chặt chẽ với các thực thể này bằng cách thêm thực thể `Assignment`, `Submission` và `PeerReview`, từ đó cho phép học viên tự đánh giá năng lực của nhau một cách tự động và khách quan.

### 2.2 Chức năng hệ thống (Product Functions)
Hệ thống cung cấp các nhóm chức năng chính sau:
1. **Quản lý Bài tập (Assignment)**: Giảng viên tạo bài tập gắn liền với Khóa học hoặc Bài học cụ thể.
2. **Nộp bài tập (Submission)**: Học viên tải bài làm của mình lên hệ thống.
3. **Tự động phân công Reviewer**: Khi học viên nộp bài thành công, hệ thống tự động chọn ngẫu nhiên đúng 2 học viên khác cùng đăng ký khóa học đó để chấm bài.
4. **Đánh giá và Chấm điểm (Peer Review)**: Các Reviewer tiến hành chấm điểm (từ 0 đến 100) và viết nhận xét độc lập trên bài nộp được phân công.
5. **Tính toán và công bố điểm**: Hệ thống tự động tính điểm trung bình cộng của 2 Reviewer khi cả hai hoàn thành, sau đó chuyển trạng thái bài nộp thành hoàn tất và thông báo kết quả cho học viên.

### 2.3 Đặc điểm người dùng (User Characteristics)
- **Học viên (Student / Reviewer)**: Có nhu cầu nộp bài tập đúng hạn, sau đó thực hiện chấm chéo bài tập của bạn học khi được phân công. Yêu cầu giao diện API phản hồi nhanh chóng, bảo mật thông tin (không biết mình đang chấm bài của ai hoặc ai chấm bài của mình - Blind Review).
- **Giảng viên (Instructor)**: Tạo bài tập, giám sát quá trình chấm chéo của học viên, có quyền can thiệp điểm số trong các trường hợp tranh chấp.
- **Quản trị viên (Admin)**: Quản lý cấu hình hệ thống, giám sát hiệu năng hoạt động của bộ lập lịch phân công Reviewer, xem nhật ký hệ thống.
- **Bộ lập lịch hệ thống (System Scheduler)**: Tiến hành quét các bài nộp ở trạng thái chờ để thực hiện phân công tự động.

### 2.4 Các ràng buộc chung (Constraints)
- **Kiến trúc**: Chỉ thiết kế RESTful API Backend, định dạng dữ liệu truyền tải qua JSON.
- **Quy tắc Chấm chéo**: Phân công tối thiểu 2 học viên khác trong cùng khóa học. Học viên không bao giờ được tự chấm bài của mình.
- **An ninh**: Tất cả các yêu cầu phải được xác thực qua JWT. Phân quyền chặt chẽ dựa trên vai trò người dùng (Role-Based Access Control).
- **Môi trường vận hành**: Hệ thống backend chạy trên nền tảng JVM (Spring Boot) nhưng không viết mã nguồn triển khai trong phạm vi tài liệu này.

### 2.5 Giả định và phụ thuộc (Assumptions and Dependencies)
- Giả định rằng số lượng học viên tối thiểu tham gia khóa học phải lớn hơn hoặc bằng 3 học viên thì tính năng chấm chéo mới có thể hoạt động bình thường (1 học viên nộp bài, 2 học viên khác làm Reviewer).
- Phụ thuộc vào tính chính xác của dữ liệu trong bảng `Enrollment` để xác định danh sách học viên hợp lệ trong khóa học.

---

## CHƯƠNG 3: QUY TẮC NGHIỆP VỤ VÀ THỰC THỂ HỆ THỐNG (BUSINESS RULES & ENTITY SPECIFICATION)

### 3.1 Quy tắc Nghiệp vụ Phân công Reviewer (Reviewer Assignment Rules)

Các quy tắc nghiệp vụ dưới đây bắt buộc phải được áp dụng khi hệ thống thực hiện phân công Reviewer cho một Submission:

*   **BR-001 (Đúng số lượng)**: Mỗi Submission hợp lệ khi nộp thành công phải được hệ thống phân công chính xác **2 Reviewer** để chấm điểm độc lập.
*   **BR-002 (Cùng khóa học)**: Cả 2 Reviewer được chọn bắt buộc phải là học viên đã đăng ký (có trạng thái `ACTIVE` trong `Enrollment`) của **cùng khóa học** với khóa học chứa bài tập (`Assignment`) đó.
*   **BR-003 (Tránh tự chấm)**: Reviewer được phân công **không được phép là tác giả (Owner)** của Submission đó.
*   **BR-004 (Lựa chọn ngẫu nhiên)**: Việc lựa chọn 2 Reviewer từ danh sách học viên hợp lệ phải được thực hiện **ngẫu nhiên** để đảm bảo tính khách quan.
*   **BR-005 (Độc nhất một lần)**: Một Reviewer chỉ được phân công chấm **đúng một lần** trên một Submission cụ thể.
*   **BR-006 (Không trùng lặp)**: Hai Reviewer được phân công cho một Submission phải là **hai tài khoản người dùng khác nhau** (Reviewer 1 $\neq$ Reviewer 2).
*   **BR-007 (Điều kiện đủ số lượng học viên)**: Tại thời điểm phân công, nếu tổng số học viên hợp lệ khác trong khóa học (ngoại trừ tác giả bài nộp) **nhỏ hơn 2**, hệ thống không thực hiện phân công và giữ nguyên trạng thái bài nộp là `PENDING`, đồng thời ghi nhận cảnh báo.

### 3.2 Quy tắc Chấm điểm và Trạng thái (Grading & State Rules)

#### Bảng 3.2.1: Mô tả Vòng đời trạng thái của Submission
| Trạng thái | Mô tả chi tiết | Điều kiện kích hoạt |
| :--- | :--- | :--- |
| **DRAFT** | Học viên lưu nháp bài tập, chưa gửi chính thức. | Học viên chọn chức năng "Lưu nháp" khi làm bài. |
| **PENDING** | Bài tập đã được nộp chính thức, đang chờ hệ thống quét và phân công Reviewer. | Học viên nhấn nút "Nộp bài" hoặc trạng thái DRAFT chuyển thành nộp. |
| **ASSIGNED** | Hệ thống đã phân công thành công chính xác 2 Reviewer. | Bộ lập lịch chạy thành công và tìm được 2 Reviewer thỏa mãn BR-001 đến BR-007. |
| **UNDER_REVIEW** | Một trong hai Reviewer đã hoàn thành việc đánh giá và gửi điểm số. | Một Reviewer đầu tiên gửi chấm điểm và nhận xét thành công. |
| **COMPLETED** | Cả hai Reviewer đã chấm xong. Điểm số cuối cùng được tính toán. | Reviewer thứ hai gửi chấm điểm thành công. |

#### Công thức tính điểm cuối cùng (Final Score)
Điểm cuối cùng của Submission (`FinalScore`) là trung bình cộng của điểm số từ hai Reviewer:
$$\text{FinalScore} = \frac{\text{Score}_1 + \text{Score}_2}{2}$$
Trong đó:
- $\text{Score}_1$: Điểm do Reviewer 1 chấm (0 đến 100).
- $\text{Score}_2$: Điểm do Reviewer 2 chấm (0 đến 100).
- **Ràng buộc**: `FinalScore` chỉ được cập nhật vào Submission khi và chỉ khi Submission chuyển sang trạng thái `COMPLETED` (tức là cả hai lượt đánh giá `PeerReview` liên quan đều đã hoàn thành).

---

### 3.3 Đặc tả Thực thể mới (New Entity Specification)

#### Bảng 3.3.1: Đặc tả Thực thể `Assignment` (Bài tập)
*   **Mục đích (Purpose)**: Lưu trữ thông tin định nghĩa bài tập do Giảng viên giao trong khóa học.
*   **Danh sách thuộc tính (Attributes)**:

| Thuộc tính | Kiểu dữ liệu | Ràng buộc dữ liệu | Mô tả |
| :--- | :--- | :--- | :--- |
| `id` | Long | PK, Auto Increment | Mã bài tập duy nhất. |
| `title` | String | Not Null, Max 255 chars | Tiêu đề của bài tập. |
| `description` | Text | Nullable | Mô tả chi tiết yêu cầu bài tập. |
| `dueDate` | LocalDateTime | Not Null | Hạn cuối cùng nộp bài. |
| `maxScore` | Integer | Not Null, Default 100 | Điểm tối đa (0 - 100). |
| `lessonId` | Long | FK, Nullable | Tham chiếu tới bài học `lessons(id)`. |
| `courseId` | Long | FK, Not Null | Tham chiếu tới khóa học `courses(id)`. |
| `createdAt` | LocalDateTime | Not Null, System Generated | Thời gian tạo bài tập. |

*   **Quy tắc kiểm tra (Validation Rules)**:
    - `title` không được để trống, độ dài từ 5 đến 255 ký tự.
    - `dueDate` phải nằm trong tương lai (lớn hơn `createdAt`).
    - `maxScore` phải nằm trong khoảng [0, 100].

---

#### Bảng 3.3.2: Đặc tả Thực thể `Submission` (Bài nộp)
*   **Mục đích (Purpose)**: Lưu trữ bài làm thực tế của học viên đối với một bài tập.
*   **Danh sách thuộc tính (Attributes)**:

| Thuộc tính | Kiểu dữ liệu | Ràng buộc dữ liệu | Mô tả |
| :--- | :--- | :--- | :--- |
| `id` | Long | PK, Auto Increment | Mã bài nộp duy nhất. |
| `assignmentId` | Long | FK, Not Null | Tham chiếu tới `assignments(id)`. |
| `studentId` | Long | FK, Not Null | Tham chiếu tới `users(id)` của học viên nộp bài. |
| `submissionFile` | String | Not Null | Đường dẫn URL đến tệp bài làm (PDF, ZIP, v.v.). |
| `submittedAt` | LocalDateTime | Not Null, System Generated | Thời điểm nộp bài thực tế. |
| `status` | Enum (String) | Not Null, Default 'PENDING' | Trạng thái bài nộp (`DRAFT`, `PENDING`, `ASSIGNED`, `UNDER_REVIEW`, `COMPLETED`). |
| `finalScore` | Double | Nullable | Điểm trung bình cộng của bài nộp. |

*   **Quy tắc kiểm tra (Validation Rules)**:
    - `submissionFile` phải là một URL hợp lệ.
    - `studentId` phải có vai trò `STUDENT` và phải đăng ký học khóa học tương ứng.
    - `finalScore` chỉ có giá trị khi `status` là `COMPLETED`.

---

#### Bảng 3.3.3: Đặc tả Thực thể `PeerReview` (Chấm điểm chéo)
*   **Mục đích (Purpose)**: Lưu trữ thông tin chi tiết một lượt chấm bài của Reviewer đối với một bài nộp.
*   **Danh sách thuộc tính (Attributes)**:

| Thuộc tính | Kiểu dữ liệu | Ràng buộc dữ liệu | Mô tả |
| :--- | :--- | :--- | :--- |
| `id` | Long | PK, Auto Increment | Mã lượt đánh giá duy nhất. |
| `submissionId` | Long | FK, Not Null | Tham chiếu tới `submissions(id)`. |
| `reviewerId` | Long | FK, Not Null | Tham chiếu tới `users(id)` của Reviewer. |
| `score` | Integer | Nullable | Điểm số chấm chéo (0 - 100). |
| `feedback` | Text | Nullable | Nhận xét chi tiết của Reviewer. |
| `status` | Enum (String) | Not Null, Default 'ASSIGNED' | Trạng thái chấm (`ASSIGNED`, `COMPLETED`). |
| `assignedAt` | LocalDateTime | Not Null, System Generated | Thời điểm hệ thống thực hiện phân công. |
| `reviewedAt` | LocalDateTime | Nullable | Thời điểm Reviewer hoàn tất việc chấm bài. |

*   **Quy tắc kiểm tra (Validation Rules)**:
    - `reviewerId` bắt buộc phải khác với `studentId` của `Submission` được liên kết.
    - `score` phải nằm trong khoảng [0, 100] khi `status` chuyển sang `COMPLETED`.
    - `reviewedAt` phải lớn hơn hoặc bằng `assignedAt`.

---

### 3.4 Sơ đồ Quan hệ Đối tượng (Object Relationship Diagram - ORD)

Dưới đây là sơ đồ ORD chi tiết thể hiện đầy đủ thuộc tính, khóa chính (PK), khóa ngoại (FK), kiểu dữ liệu và mối quan hệ (tính tương quan - Cardinality) giữa tất cả các thực thể trong hệ thống E-Learning bao gồm cả phân hệ Peer Review mới.

**Hình 3.4.1: Sơ đồ Quan hệ Đối tượng (ORD)**

<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 1000 780" width="100%" height="auto" style="background:#f8fafc; font-family:'Segoe UI',Helvetica,Arial,sans-serif;">
  <!-- Defs for filter and shadow -->
  <defs>
    <filter id="card-shadow" x="-5%" y="-5%" width="110%" height="110%">
      <feDropShadow dx="0" dy="4" stdDeviation="6" flood-color="#0f172a" flood-opacity="0.1"/>
    </filter>
    <marker id="arrow" viewBox="0 0 10 10" refX="5" refY="5" markerWidth="6" markerHeight="6" orient="auto-start-reverse">
      <path d="M 0 0 L 10 5 L 0 10 z" fill="#475569"/>
    </marker>
    <marker id="one" viewBox="0 0 10 10" refX="5" refY="5" markerWidth="8" markerHeight="8" orient="auto-start-reverse">
      <circle cx="5" cy="5" r="2" fill="#475569"/>
    </marker>
  </defs>

  <!-- Title -->
  <text x="500" y="30" text-anchor="middle" font-size="20" font-weight="bold" fill="#1e293b">OBJECT RELATIONSHIP DIAGRAM (ORD) - E-LEARNING SYSTEM</text>

  <!-- ==================== ENTITY: USER ==================== -->
  <g transform="translate(40, 60)" filter="url(#card-shadow)">
    <rect width="200" height="150" rx="8" fill="#ffffff" stroke="#4f46e5" stroke-width="2"/>
    <rect width="200" height="35" rx="8" fill="#4f46e5"/>
    <rect y="30" width="200" height="5" fill="#4f46e5"/>
    <text x="100" y="22" text-anchor="middle" fill="#ffffff" font-size="13" font-weight="bold">USER (users)</text>
    
    <!-- Attributes -->
    <text x="10" y="55" font-size="11" font-weight="bold" fill="#16a34a">🔑 id : Long</text>
    <text x="10" y="75" font-size="11" fill="#334155">   fullName : String</text>
    <text x="10" y="95" font-size="11" fill="#334155">   email : String</text>
    <text x="10" y="115" font-size="11" fill="#334155">   password : String</text>
    <text x="10" y="135" font-size="11" fill="#334155">   role : String (STUDENT/..)</text>
  </g>

  <!-- ==================== ENTITY: ENROLLMENT ==================== -->
  <g transform="translate(40, 290)" filter="url(#card-shadow)">
    <rect width="200" height="150" rx="8" fill="#ffffff" stroke="#0891b2" stroke-width="2"/>
    <rect width="200" height="35" rx="8" fill="#0891b2"/>
    <rect y="30" width="200" height="5" fill="#0891b2"/>
    <text x="100" y="22" text-anchor="middle" fill="#ffffff" font-size="13" font-weight="bold">ENROLLMENT (enrollments)</text>
    
    <!-- Attributes -->
    <text x="10" y="55" font-size="11" font-weight="bold" fill="#16a34a">🔑 id : Long</text>
    <text x="10" y="75" font-size="11" font-weight="bold" fill="#2563eb">🔌 student_id : Long (FK)</text>
    <text x="10" y="95" font-size="11" font-weight="bold" fill="#2563eb">🔌 course_id : Long (FK)</text>
    <text x="10" y="115" font-size="11" fill="#334155">   enrolledAt : DateTime</text>
    <text x="10" y="135" font-size="11" fill="#334155">   status : String</text>
  </g>

  <!-- ==================== ENTITY: COURSE ==================== -->
  <g transform="translate(380, 60)" filter="url(#card-shadow)">
    <rect width="220" height="150" rx="8" fill="#ffffff" stroke="#0d9488" stroke-width="2"/>
    <rect width="220" height="35" rx="8" fill="#0d9488"/>
    <rect y="30" width="220" height="5" fill="#0d9488"/>
    <text x="110" y="22" text-anchor="middle" fill="#ffffff" font-size="13" font-weight="bold">COURSE (courses)</text>
    
    <!-- Attributes -->
    <text x="10" y="55" font-size="11" font-weight="bold" fill="#16a34a">🔑 id : Long</text>
    <text x="10" y="75" font-size="11" fill="#334155">   title : String</text>
    <text x="10" y="95" font-size="11" fill="#334155">   description : Text</text>
    <text x="10" y="115" font-size="11" font-weight="bold" fill="#2563eb">🔌 instructor_id : Long (FK)</text>
    <text x="10" y="135" font-size="11" font-weight="bold" fill="#2563eb">🔌 category_id : Long (FK)</text>
  </g>

  <!-- ==================== ENTITY: CATEGORY ==================== -->
  <g transform="translate(740, 60)" filter="url(#card-shadow)">
    <rect width="200" height="110" rx="8" fill="#ffffff" stroke="#db2777" stroke-width="2"/>
    <rect width="200" height="35" rx="8" fill="#db2777"/>
    <rect y="30" width="200" height="5" fill="#db2777"/>
    <text x="100" y="22" text-anchor="middle" fill="#ffffff" font-size="13" font-weight="bold">CATEGORY (categories)</text>
    
    <!-- Attributes -->
    <text x="10" y="55" font-size="11" font-weight="bold" fill="#16a34a">🔑 id : Long</text>
    <text x="10" y="75" font-size="11" fill="#334155">   name : String</text>
    <text x="10" y="95" font-size="11" fill="#334155">   description : String</text>
  </g>

  <!-- ==================== ENTITY: LESSON ==================== -->
  <g transform="translate(380, 290)" filter="url(#card-shadow)">
    <rect width="220" height="130" rx="8" fill="#ffffff" stroke="#7c3aed" stroke-width="2"/>
    <rect width="220" height="35" rx="8" fill="#7c3aed"/>
    <rect y="30" width="220" height="5" fill="#7c3aed"/>
    <text x="110" y="22" text-anchor="middle" fill="#ffffff" font-size="13" font-weight="bold">LESSON (lessons)</text>
    
    <!-- Attributes -->
    <text x="10" y="55" font-size="11" font-weight="bold" fill="#16a34a">🔑 id : Long</text>
    <text x="10" y="75" font-size="11" fill="#334155">   title : String</text>
    <text x="10" y="95" font-size="11" fill="#334155">   content : Text</text>
    <text x="10" y="115" font-size="11" font-weight="bold" fill="#2563eb">🔌 course_id : Long (FK)</text>
  </g>

  <!-- ==================== ENTITY: ASSIGNMENT ==================== -->
  <g transform="translate(720, 260)" filter="url(#card-shadow)">
    <rect width="240" height="190" rx="8" fill="#ffffff" stroke="#ea580c" stroke-width="2"/>
    <rect width="240" height="35" rx="8" fill="#ea580c"/>
    <rect y="30" width="240" height="5" fill="#ea580c"/>
    <text x="120" y="22" text-anchor="middle" fill="#ffffff" font-size="13" font-weight="bold">ASSIGNMENT (assignments)</text>
    
    <!-- Attributes -->
    <text x="10" y="55" font-size="11" font-weight="bold" fill="#16a34a">🔑 id : Long</text>
    <text x="10" y="75" font-size="11" fill="#334155">   title : String</text>
    <text x="10" y="95" font-size="11" fill="#334155">   description : Text</text>
    <text x="10" y="115" font-size="11" fill="#334155">   dueDate : DateTime</text>
    <text x="10" y="135" font-size="11" fill="#334155">   maxScore : Integer</text>
    <text x="10" y="155" font-size="11" font-weight="bold" fill="#2563eb">🔌 lesson_id : Long (FK, null)</text>
    <text x="10" y="175" font-size="11" font-weight="bold" fill="#2563eb">🔌 course_id : Long (FK)</text>
  </g>

  <!-- ==================== ENTITY: SUBMISSION ==================== -->
  <g transform="translate(720, 520)" filter="url(#card-shadow)">
    <rect width="240" height="200" rx="8" fill="#ffffff" stroke="#2563eb" stroke-width="2"/>
    <rect width="240" height="35" rx="8" fill="#2563eb"/>
    <rect y="30" width="240" height="5" fill="#2563eb"/>
    <text x="120" y="22" text-anchor="middle" fill="#ffffff" font-size="13" font-weight="bold">SUBMISSION (submissions)</text>
    
    <!-- Attributes -->
    <text x="10" y="55" font-size="11" font-weight="bold" fill="#16a34a">🔑 id : Long</text>
    <text x="10" y="75" font-size="11" font-weight="bold" fill="#2563eb">🔌 assignment_id : Long (FK)</text>
    <text x="10" y="95" font-size="11" font-weight="bold" fill="#2563eb">🔌 student_id : Long (FK)</text>
    <text x="10" y="115" font-size="11" fill="#334155">   submissionFile : String</text>
    <text x="10" y="135" font-size="11" fill="#334155">   submittedAt : DateTime</text>
    <text x="10" y="155" font-size="11" font-weight="bold" fill="#d97706">   status : Enum (PENDING,..)</text>
    <text x="10" y="175" font-size="11" fill="#16a34a">   finalScore : Double (null)</text>
  </g>

  <!-- ==================== ENTITY: PEER REVIEW ==================== -->
  <g transform="translate(380, 520)" filter="url(#card-shadow)">
    <rect width="220" height="200" rx="8" fill="#ffffff" stroke="#b91c1c" stroke-width="2"/>
    <rect width="220" height="35" rx="8" fill="#b91c1c"/>
    <rect y="30" width="220" height="5" fill="#b91c1c"/>
    <text x="110" y="22" text-anchor="middle" fill="#ffffff" font-size="13" font-weight="bold">PEER REVIEW (peer_reviews)</text>
    
    <!-- Attributes -->
    <text x="10" y="55" font-size="11" font-weight="bold" fill="#16a34a">🔑 id : Long</text>
    <text x="10" y="75" font-size="11" font-weight="bold" fill="#2563eb">🔌 submission_id : Long (FK)</text>
    <text x="10" y="95" font-size="11" font-weight="bold" fill="#2563eb">🔌 reviewer_id : Long (FK)</text>
    <text x="10" y="115" font-size="11" fill="#334155">   score : Integer (null)</text>
    <text x="10" y="135" font-size="11" fill="#334155">   feedback : Text</text>
    <text x="10" y="155" font-size="11" fill="#334155">   status : Enum</text>
    <text x="10" y="175" font-size="11" fill="#334155">   assignedAt : DateTime</text>
    <text x="10" y="195" font-size="11" fill="#334155">   reviewedAt : DateTime</text>
  </g>

  <!-- ==================== RELATIONSHIP LINES ==================== -->
  
  <!-- User (1) - (0..*) Enrollment (student_id) -->
  <path d="M 140 210 L 140 290" stroke="#475569" stroke-width="1.5" stroke-dasharray="4 4" marker-start="url(#one)" marker-end="url(#arrow)"/>
  <text x="150" y="250" font-size="10" fill="#475569">1 : N</text>

  <!-- User (1) - (0..*) Course (instructor_id) -->
  <path d="M 240 135 L 380 135" stroke="#475569" stroke-width="1.5" marker-start="url(#one)" marker-end="url(#arrow)"/>
  <text x="310" y="125" font-size="10" fill="#475569">1 : N (Dạy)</text>

  <!-- Course (1) - (0..*) Enrollment (course_id) -->
  <path d="M 380 160 L 290 160 L 290 320 L 240 320" fill="none" stroke="#475569" stroke-width="1.5" marker-start="url(#one)" marker-end="url(#arrow)"/>
  <text x="300" y="280" font-size="10" fill="#475569">1 : N</text>

  <!-- Category (1) - (0..*) Course (category_id) -->
  <path d="M 740 115 L 600 115" stroke="#475569" stroke-width="1.5" marker-start="url(#one)" marker-end="url(#arrow)"/>
  <text x="670" y="105" font-size="10" fill="#475569">1 : N</text>

  <!-- Course (1) - (0..*) Lesson -->
  <path d="M 490 210 L 490 290" stroke="#475569" stroke-width="1.5" marker-start="url(#one)" marker-end="url(#arrow)"/>
  <text x="500" y="250" font-size="10" fill="#475569">1 : N</text>

  <!-- Course (1) - (0..*) Assignment -->
  <path d="M 540 210 L 540 230 L 720 280" fill="none" stroke="#475569" stroke-width="1.5" marker-start="url(#one)" marker-end="url(#arrow)"/>
  <text x="630" y="235" font-size="10" fill="#475569">1 : N</text>

  <!-- Lesson (1) - (0..*) Assignment -->
  <path d="M 600 355 L 720 355" stroke="#475569" stroke-width="1.5" stroke-dasharray="4 4" marker-start="url(#one)" marker-end="url(#arrow)"/>
  <text x="650" y="345" font-size="10" fill="#475569">1 : N</text>

  <!-- Assignment (1) - (0..*) Submission -->
  <path d="M 840 450 L 840 520" stroke="#475569" stroke-width="1.5" marker-start="url(#one)" marker-end="url(#arrow)"/>
  <text x="850" y="485" font-size="10" fill="#475569">1 : N</text>

  <!-- User (Student) (1) - (0..*) Submission -->
  <path d="M 70 210 L 70 270 L 20 270 L 20 740 L 840 740 L 840 720" fill="none" stroke="#475569" stroke-width="1.5" marker-start="url(#one)" marker-end="url(#arrow)"/>
  <text x="25" y="730" font-size="10" fill="#475569">1 : N (Nộp)</text>

  <!-- Submission (1) - (2) PeerReview -->
  <path d="M 720 600 L 600 600" stroke="#475569" stroke-width="1.5" marker-start="url(#one)" marker-end="url(#arrow)"/>
  <text x="650" y="590" font-size="10" fill="#475569">1 : 2</text>

  <!-- User (Reviewer) (1) - (0..*) PeerReview -->
  <path d="M 90 440 L 90 500 L 320 500 L 320 600 L 380 600" fill="none" stroke="#475569" stroke-width="1.5" marker-start="url(#one)" marker-end="url(#arrow)"/>
  <text x="200" y="490" font-size="10" fill="#475569">1 : N (Chấm)</text>
</svg>

---

## CHƯƠNG 4: THIẾT KẾ CA SỬ DỤNG (USE CASE MODELING)

### 4.1 Sơ đồ Ca sử dụng Tổng quan (Use Case Diagram)

Sơ đồ thể hiện mối quan hệ giữa các tác nhân (Actors) bao gồm `Admin`, `Instructor` (Giảng viên), `Student` (Học viên), `Reviewer` (Học viên chấm bài chéo) và `System Scheduler` (Bộ lập lịch của hệ thống) với 10 ca sử dụng cốt lộ của phân hệ Peer Review.

**Hình 4.1.1: Sơ đồ Ca sử dụng Tổng quan (Use Case Diagram)**

<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 1000 800" width="100%" height="auto" style="background:#f8fafc; font-family:'Segoe UI',Helvetica,Arial,sans-serif;">
  <defs>
    <filter id="shadow" x="-5%" y="-5%" width="110%" height="110%">
      <feDropShadow dx="2" dy="2" stdDeviation="4" flood-color="#94a3b8" flood-opacity="0.3"/>
    </filter>
  </defs>

  <text x="500" y="35" text-anchor="middle" font-size="20" font-weight="bold" fill="#1e293b">USE CASE DIAGRAM - PEER REVIEW SYSTEM</text>

  <!-- System Boundary Box -->
  <rect x="250" y="60" width="500" height="710" rx="10" fill="#ffffff" stroke="#475569" stroke-width="2" filter="url(#shadow)"/>
  <text x="500" y="85" text-anchor="middle" font-size="14" font-weight="bold" fill="#475569">E-Learning Management System Boundary</text>

  <!-- ==================== ACTORS (LEFT) ==================== -->
  
  <!-- ADMIN -->
  <g transform="translate(60, 100)">
    <circle cx="40" cy="30" r="15" fill="#e2e8f0" stroke="#1e293b" stroke-width="2"/>
    <line x1="40" y1="45" x2="40" y2="85" stroke="#1e293b" stroke-width="2"/>
    <line x1="20" y1="55" x2="60" y2="55" stroke="#1e293b" stroke-width="2"/>
    <line x1="40" y1="85" x2="20" y2="115" stroke="#1e293b" stroke-width="2"/>
    <line x1="40" y1="85" x2="60" y2="115" stroke="#1e293b" stroke-width="2"/>
    <text x="40" y="135" text-anchor="middle" font-weight="bold" font-size="12" fill="#1e293b">Admin</text>
  </g>

  <!-- INSTRUCTOR -->
  <g transform="translate(60, 320)">
    <circle cx="40" cy="30" r="15" fill="#e2e8f0" stroke="#1e293b" stroke-width="2"/>
    <line x1="40" y1="45" x2="40" y2="85" stroke="#1e293b" stroke-width="2"/>
    <line x1="20" y1="55" x2="60" y2="55" stroke="#1e293b" stroke-width="2"/>
    <line x1="40" y1="85" x2="20" y2="115" stroke="#1e293b" stroke-width="2"/>
    <line x1="40" y1="85" x2="60" y2="115" stroke="#1e293b" stroke-width="2"/>
    <text x="40" y="135" text-anchor="middle" font-weight="bold" font-size="12" fill="#1e293b">Instructor</text>
  </g>

  <!-- STUDENT -->
  <g transform="translate(60, 540)">
    <circle cx="40" cy="30" r="15" fill="#e2e8f0" stroke="#1e293b" stroke-width="2"/>
    <line x1="40" y1="45" x2="40" y2="85" stroke="#1e293b" stroke-width="2"/>
    <line x1="20" y1="55" x2="60" y2="55" stroke="#1e293b" stroke-width="2"/>
    <line x1="40" y1="85" x2="20" y2="115" stroke="#1e293b" stroke-width="2"/>
    <line x1="40" y1="85" x2="60" y2="115" stroke="#1e293b" stroke-width="2"/>
    <text x="40" y="135" text-anchor="middle" font-weight="bold" font-size="12" fill="#1e293b">Student</text>
  </g>

  <!-- ==================== ACTORS (RIGHT) ==================== -->

  <!-- SYSTEM SCHEDULER -->
  <g transform="translate(880, 230)">
    <!-- Server/Scheduler representation -->
    <rect x="15" y="10" width="50" height="50" rx="5" fill="#e2e8f0" stroke="#1e293b" stroke-width="2"/>
    <line x1="15" y1="25" x2="65" y2="25" stroke="#1e293b" stroke-width="1.5"/>
    <line x1="15" y1="40" x2="65" y2="40" stroke="#1e293b" stroke-width="1.5"/>
    <circle cx="30" cy="18" r="3" fill="#16a34a"/>
    <circle cx="30" cy="33" r="3" fill="#16a34a"/>
    <circle cx="30" cy="48" r="3" fill="#16a34a"/>
    <text x="40" y="80" text-anchor="middle" font-weight="bold" font-size="12" fill="#1e293b">System Scheduler</text>
  </g>

  <!-- REVIEWER (Inherits from Student) -->
  <g transform="translate(880, 480)">
    <circle cx="40" cy="30" r="15" fill="#e2e8f0" stroke="#1e293b" stroke-width="2"/>
    <line x1="40" y1="45" x2="40" y2="85" stroke="#1e293b" stroke-width="2"/>
    <line x1="20" y1="55" x2="60" y2="55" stroke="#1e293b" stroke-width="2"/>
    <line x1="40" y1="85" x2="20" y2="115" stroke="#1e293b" stroke-width="2"/>
    <line x1="40" y1="85" x2="60" y2="115" stroke="#1e293b" stroke-width="2"/>
    <text x="40" y="135" text-anchor="middle" font-weight="bold" font-size="12" fill="#1e293b">Reviewer</text>
  </g>

  <!-- ==================== USE CASES (CENTER) ==================== -->
  
  <g transform="translate(370, 110)">
    <ellipse cx="130" cy="25" rx="100" ry="20" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
    <text x="130" y="28" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3a8a">UC01 Đăng ký</text>
  </g>

  <g transform="translate(370, 170)">
    <ellipse cx="130" cy="25" rx="100" ry="20" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
    <text x="130" y="28" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3a8a">UC02 Đăng nhập</text>
  </g>

  <g transform="translate(370, 230)">
    <ellipse cx="130" cy="25" rx="100" ry="20" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
    <text x="130" y="28" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3a8a">UC03 Tham gia khóa học</text>
  </g>

  <g transform="translate(370, 290)">
    <ellipse cx="130" cy="25" rx="100" ry="20" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
    <text x="130" y="28" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3a8a">UC04 Xem bài học</text>
  </g>

  <g transform="translate(370, 350)">
    <ellipse cx="130" cy="25" rx="100" ry="20" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
    <text x="130" y="28" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3a8a">UC05 Làm bài tập</text>
  </g>

  <g transform="translate(370, 410)">
    <ellipse cx="130" cy="25" rx="100" ry="20" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
    <text x="130" y="28" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3a8a">UC06 Nộp bài</text>
  </g>

  <g transform="translate(370, 470)">
    <ellipse cx="130" cy="25" rx="110" ry="20" fill="#fef2f2" stroke="#ef4444" stroke-width="1.5"/>
    <text x="130" y="28" text-anchor="middle" font-size="11" font-weight="bold" fill="#7f1d1d">UC07 HT phân công Reviewer</text>
  </g>

  <g transform="translate(370, 530)">
    <ellipse cx="130" cy="25" rx="100" ry="20" fill="#fef2f2" stroke="#ef4444" stroke-width="1.5"/>
    <text x="130" y="28" text-anchor="middle" font-size="11" font-weight="bold" fill="#7f1d1d">UC08 Reviewer chấm bài</text>
  </g>

  <g transform="translate(370, 590)">
    <ellipse cx="130" cy="25" rx="100" ry="20" fill="#fef2f2" stroke="#ef4444" stroke-width="1.5"/>
    <text x="130" y="28" text-anchor="middle" font-size="11" font-weight="bold" fill="#7f1d1d">UC09 Tính điểm trung bình</text>
  </g>

  <g transform="translate(370, 650)">
    <ellipse cx="130" cy="25" rx="100" ry="20" fill="#fef2f2" stroke="#ef4444" stroke-width="1.5"/>
    <text x="130" y="28" text-anchor="middle" font-size="11" font-weight="bold" fill="#7f1d1d">UC10 Công bố điểm</text>
  </g>

  <!-- ==================== ASSOCIATIONS ==================== -->
  
  <!-- Admin lines -->
  <line x1="130" y1="130" x2="370" y2="135" stroke="#94a3b8" stroke-width="1"/>
  <line x1="130" y1="130" x2="370" y2="195" stroke="#94a3b8" stroke-width="1"/>
  
  <!-- Instructor lines -->
  <line x1="130" y1="350" x2="370" y2="195" stroke="#94a3b8" stroke-width="1"/>
  <line x1="130" y1="350" x2="370" y2="675" stroke="#94a3b8" stroke-width="1"/>

  <!-- Student lines -->
  <line x1="130" y1="570" x2="370" y2="135" stroke="#94a3b8" stroke-width="1"/>
  <line x1="130" y1="570" x2="370" y2="195" stroke="#94a3b8" stroke-width="1"/>
  <line x1="130" y1="570" x2="370" y2="255" stroke="#94a3b8" stroke-width="1"/>
  <line x1="130" y1="570" x2="370" y2="315" stroke="#94a3b8" stroke-width="1"/>
  <line x1="130" y1="570" x2="370" y2="375" stroke="#94a3b8" stroke-width="1"/>
  <line x1="130" y1="570" x2="370" y2="435" stroke="#94a3b8" stroke-width="1"/>
  <line x1="130" y1="570" x2="370" y2="675" stroke="#94a3b8" stroke-width="1"/>

  <!-- Scheduler lines -->
  <line x1="880" y1="260" x2="590" y2="495" stroke="#94a3b8" stroke-width="1"/>
  <line x1="880" y1="260" x2="570" y2="615" stroke="#94a3b8" stroke-width="1"/>

  <!-- Reviewer lines -->
  <line x1="880" y1="530" x2="570" y2="555" stroke="#94a3b8" stroke-width="1"/>

  <!-- Reviewer inherits from Student representation (dotted line with triangle pointing to Student) -->
  <path d="M 880 500 L 140 570" stroke="#64748b" stroke-width="1.5" stroke-dasharray="5 5"/>
</svg>

---

### 4.2 Đặc tả Ca sử dụng Chi tiết (Use Case Specifications)

#### Bảng 4.2.1: Ca sử dụng UC01: Đăng ký
*   **Use Case ID**: UC01
*   **Use Case Name**: Đăng ký tài khoản (Register)
*   **Description**: Học viên hoặc giảng viên tự tạo tài khoản trên hệ thống.
*   **Actors**: Student, Instructor, Admin
*   **Preconditions**: Người dùng chưa có tài khoản trong hệ thống hoặc chưa đăng nhập.
*   **Trigger**: Người dùng chọn nút "Đăng ký" tại API Endpoint tương ứng.
*   **Main Flow**:
    1. Người dùng gửi yêu cầu đăng ký kèm: `fullName`, `email`, `password`, `role`.
    2. Hệ thống kiểm tra định dạng email và mật khẩu.
    3. Hệ thống kiểm tra tính duy nhất của email.
    4. Hệ thống thực hiện băm mật khẩu (BCrypt) và tạo mới thực thể `User`.
    5. Hệ thống trả về thông báo tạo tài khoản thành công kèm ID người dùng.
*   **Alternative Flow**: Không có.
*   **Exception Flow**:
    - **[Email trùng lặp]**: Nếu `email` đã tồn tại, hệ thống trả về mã lỗi `409 Conflict`.
    - **[Sai định dạng]**: Yêu cầu chứa trường thông tin không hợp lý, hệ thống trả về `400 Bad Request`.
*   **Post Conditions**: Thực thể `User` mới được lưu vào cơ sở dữ liệu.
*   **Business Rules**: Loại vai trò (`role`) chỉ được chọn từ danh mục quy định (`STUDENT`, `INSTRUCTOR`).

---

#### Bảng 4.2.2: Ca sử dụng UC02: Đăng nhập
*   **Use Case ID**: UC02
*   **Use Case Name**: Đăng nhập hệ thống (Login)
*   **Description**: Người dùng đăng nhập để lấy Token xác thực (JWT).
*   **Actors**: Student, Instructor, Admin, Reviewer
*   **Preconditions**: Người dùng đã có tài khoản hợp lệ.
*   **Trigger**: Người dùng gửi thông tin đăng nhập (`email`, `password`).
*   **Main Flow**:
    1. Người dùng gửi thông tin đăng nhập qua API.
    2. Hệ thống kiểm tra tài khoản theo email.
    3. Hệ thống đối chiếu hash mật khẩu trong cơ sở dữ liệu.
    4. Hệ thống khởi tạo Token JWT chứa thông tin định danh và vai trò của User.
    5. Hệ thống trả về Token JWT và thông tin người dùng cơ bản.
*   **Alternative Flow**: Không có.
*   **Exception Flow**:
    - **[Thông tin sai lệch]**: Email không tồn tại hoặc sai mật khẩu, hệ thống trả về `401 Unauthorized`.
*   **Post Conditions**: Người dùng nhận được Token JWT để thực hiện các thao tác tiếp theo.
*   **Business Rules**: Token JWT có thời hạn hiệu lực cụ thể (ví dụ: 24 giờ).

---

#### Bảng 4.2.3: Ca sử dụng UC03: Tham gia khóa học
*   **Use Case ID**: UC03
*   **Use Case Name**: Tham gia khóa học (Enroll Course)
*   **Description**: Học viên đăng ký học một khóa học cụ thể.
*   **Actors**: Student
*   **Preconditions**: Học viên đã đăng nhập và sở hữu Token JWT hợp lệ.
*   **Trigger**: Học viên gửi yêu cầu đăng ký tham gia khóa học qua API.
*   **Main Flow**:
    1. Học viên gửi ID khóa học (`courseId`) cần đăng ký.
    2. Hệ thống kiểm tra khóa học có tồn tại hay không.
    3. Hệ thống kiểm tra học viên đã đăng ký khóa học này chưa.
    4. Hệ thống tạo thực thể `Enrollment` mới với trạng thái `ACTIVE`.
    5. Hệ thống phản hồi thành công và trả về thông tin đăng ký.
*   **Alternative Flow**: Không có.
*   **Exception Flow**:
    - **[Khóa học không tồn tại]**: Hệ thống trả về `404 Not Found`.
    - **[Đã đăng ký trước đó]**: Học viên đã enroll khóa học này rồi, hệ thống trả về `409 Conflict`.
*   **Post Conditions**: Bản ghi `Enrollment` mới được lưu vào cơ sở dữ liệu.
*   **Business Rules**: Học viên đăng ký thành công mới được xem các bài học và bài tập của khóa học đó.

---

#### Bảng 4.2.4: Ca sử dụng UC04: Xem bài học
*   **Use Case ID**: UC04
*   **Use Case Name**: Xem nội dung bài học (View Lesson)
*   **Description**: Học viên truy cập nội dung một bài học thuộc khóa học đã tham gia.
*   **Actors**: Student
*   **Preconditions**: Học viên đã đăng nhập và đã đăng ký thành công khóa học tương ứng.
*   **Trigger**: Học viên gửi yêu cầu xem chi tiết bài học qua API.
*   **Main Flow**:
    1. Học viên gửi ID bài học (`lessonId`).
    2. Hệ thống kiểm tra bài học thuộc khóa học nào.
    3. Hệ thống đối chiếu quyền đăng ký khóa học của học viên trong bảng `Enrollment`.
    4. Hệ thống trả về chi tiết bài học (`title`, `content`).
*   **Alternative Flow**: Không có.
*   **Exception Flow**:
    - **[Không tìm thấy bài học]**: Trả về `404 Not Found`.
    - **[Chưa đăng ký khóa học]**: Học viên chưa đăng ký khóa học này, trả về `403 Forbidden`.
*   **Post Conditions**: Trả về nội dung bài học thành công.
*   **Business Rules**: Kiểm tra kỹ tính hợp lệ của `Enrollment` trước khi cho phép truy cập.

---

#### Bảng 4.2.5: Ca sử dụng UC05: Làm bài tập
*   **Use Case ID**: UC05
*   **Use Case Name**: Bắt đầu làm bài tập (Do Assignment)
*   **Description**: Học viên xem thông tin chi tiết đề bài và các quy định của bài tập.
*   **Actors**: Student
*   **Preconditions**: Học viên đã đăng ký khóa học và bài tập chưa quá hạn (`dueDate`).
*   **Trigger**: Học viên gửi yêu cầu xem thông tin chi tiết bài tập.
*   **Main Flow**:
    1. Học viên gửi ID bài tập (`assignmentId`).
    2. Hệ thống kiểm tra tính hợp lệ của bài tập và khóa học liên quan.
    3. Hệ thống trả về thông tin bài tập: tiêu đề, mô tả, hạn nộp (`dueDate`), điểm tối đa.
*   **Alternative Flow**: Học viên lưu bài làm dưới dạng nháp trước khi nộp chính thức.
*   **Exception Flow**:
    - **[Không tìm thấy bài tập]**: Trả về `404 Not Found`.
    - **[Đã quá hạn]**: Trả về `400 Bad Request` cảnh báo bài tập đã đóng.
*   **Post Conditions**: Học viên nhận được thông tin đề bài tập.
*   **Business Rules**: Cho phép xem bài tập ngay cả khi đã quá hạn nhưng không cho phép thay đổi bài nộp.

---

#### Bảng 4.2.6: Ca sử dụng UC06: Nộp bài
*   **Use Case ID**: UC06
*   **Use Case Name**: Nộp bài làm (Submit Assignment)
*   **Description**: Học viên tải tệp bài làm lên hệ thống cho một bài tập cụ thể.
*   **Actors**: Student
*   **Preconditions**: Học viên đã đăng ký khóa học và thời gian hiện tại nhỏ hơn `dueDate` của bài tập.
*   **Trigger**: Học viên gửi thông tin bài nộp (`assignmentId`, `submissionFile`) qua API.
*   **Main Flow**:
    1. Học viên gửi tệp bài làm thông qua API.
    2. Hệ thống kiểm tra hạn nộp bài tập.
    3. Hệ thống lưu tệp bài làm và tạo bản ghi `Submission` mới với trạng thái mặc định ban đầu là `PENDING` (hoặc chuyển từ trạng thái `DRAFT` thành `PENDING`).
    4. Hệ thống phản hồi thành công và trả về thông tin `Submission`.
    5. Hệ thống kích hoạt ngầm quy trình phân công Reviewer hoặc gửi sự kiện (Event) cho hệ thống lập lịch phân công.
*   **Alternative Flow**:
    - **[Lưu bản nháp]**: Học viên chọn chỉ lưu bản nháp, hệ thống tạo `Submission` với trạng thái `DRAFT`.
*   **Exception Flow**:
    - **[Quá hạn nộp bài]**: Hệ thống từ chối nộp bài và trả về lỗi `400 Bad Request` ("Assignment Closed").
    - **[Học viên không thuộc khóa học]**: Trả về lỗi `403 Forbidden`.
*   **Post Conditions**: Bản ghi `Submission` được tạo với trạng thái `PENDING` hoặc `DRAFT`.
*   **Business Rules**: Khi trạng thái chuyển sang `PENDING`, học viên không được tự ý chỉnh sửa hoặc xóa bài nộp.

---

#### Bảng 4.2.7: Ca sử dụng UC07: Hệ thống phân công Reviewer
*   **Use Case ID**: UC07
*   **Use Case Name**: Tự động phân công Reviewer (Assign Reviewers)
*   **Description**: Bộ lập lịch hệ thống quét các bài nộp và tự động chọn 2 học viên khác chấm bài chéo.
*   **Actors**: System Scheduler
*   **Preconditions**: Có bài nộp ở trạng thái `PENDING`.
*   **Trigger**: Bộ lập lịch hệ thống (Scheduler) chạy định kỳ hoặc nhận sự kiện từ UC06.
*   **Main Flow**:
    1. Bộ lập lịch quét các Submission có trạng thái `PENDING`.
    2. Với mỗi Submission, hệ thống lấy danh sách học viên đăng ký cùng khóa học đó.
    3. Hệ thống loại trừ tác giả của bài nộp khỏi danh sách ứng viên Reviewer.
    4. Hệ thống kiểm tra số lượng học viên hợp lệ còn lại. Nếu $\ge 2$:
        a. Chọn ngẫu nhiên chính xác 2 học viên khác biệt làm Reviewer.
        b. Tạo 2 bản ghi `PeerReview` với trạng thái `ASSIGNED` và gán cho Submission đó.
        c. Cập nhật trạng thái Submission sang `ASSIGNED`.
        d. Gửi thông báo (Notification) cho 2 Reviewer được chọn.
*   **Alternative Flow**:
    - **[Thiếu học viên]**: Nếu số lượng học viên hợp lệ khác trong khóa học $< 2$, hệ thống giữ nguyên trạng thái Submission là `PENDING`, ghi log cảnh báo và bỏ qua.
*   **Exception Flow**: Không có.
*   **Post Conditions**: Trạng thái Submission chuyển thành `ASSIGNED` và có đúng 2 bản ghi `PeerReview` liên kết.
*   **Business Rules**: Tuân thủ nghiêm ngặt các quy tắc BR-001 đến BR-007.

---

#### Bảng 4.2.8: Ca sử dụng UC08: Reviewer chấm bài
*   **Use Case ID**: UC08
*   **Use Case Name**: Thực hiện đánh giá chấm chéo (Review Submission)
*   **Description**: Reviewer truy cập bài làm được phân công, thực hiện chấm điểm và viết ý kiến nhận xét.
*   **Actors**: Reviewer
*   **Preconditions**: Reviewer đã đăng nhập và được hệ thống phân công chấm chéo bài nộp này (tồn tại bản ghi `PeerReview` ở trạng thái `ASSIGNED` liên kết với tài khoản của Reviewer).
*   **Trigger**: Reviewer gửi kết quả chấm điểm và feedback qua API.
*   **Main Flow**:
    1. Reviewer xem danh sách các bài làm mình được phân công chấm chéo.
    2. Reviewer gửi yêu cầu lấy thông tin bài làm cần chấm (chỉ hiển thị nội dung bài nộp, ẩn danh tính tác giả bài nộp).
    3. Reviewer gửi kết quả chấm điểm (`score` từ 0-100) và `feedback` qua API.
    4. Hệ thống kiểm tra hạn nộp của bài tập liên quan. Nếu chưa quá hạn:
        a. Lưu điểm số và nhận xét vào bản ghi `PeerReview` tương ứng.
        b. Cập nhật trạng thái của bản ghi `PeerReview` thành `COMPLETED` và lưu thời điểm chấm.
        c. Kích hoạt ca sử dụng UC09 để cập nhật trạng thái Submission và tính điểm trung bình.
        d. Phản hồi thành công cho Reviewer.
*   **Alternative Flow**: Không có.
*   **Exception Flow**:
    - **[Không có quyền chấm bài này]**: Không tồn tại bản ghi phân công tương ứng với Reviewer này, trả về lỗi `403 Forbidden`.
    - **[Chấm điểm sai quy định]**: Điểm số gửi lên không nằm trong khoảng 0-100, trả về lỗi `400 Bad Request`.
    - **[Bài tập đã quá hạn chấm bài]**: Quá thời gian quy định cho phép chấm chéo, trả về `400 Bad Request`.
*   **Post Conditions**: Bản ghi `PeerReview` được cập nhật trạng thái thành `COMPLETED`.
*   **Business Rules**: Reviewer chấm bài độc lập, không được xem kết quả chấm của Reviewer còn lại.

---

#### Bảng 4.2.9: Ca sử dụng UC09: Tính điểm trung bình
*   **Use Case ID**: UC09
*   **Use Case Name**: Tính điểm trung bình bài nộp (Calculate Final Score)
*   **Description**: Hệ thống kiểm tra và tự động tính điểm trung bình cộng của bài nộp khi có đủ kết quả đánh giá.
*   **Actors**: System Scheduler (hoặc gọi trực tiếp từ UC08)
*   **Preconditions**: Một bản ghi `PeerReview` vừa được cập nhật sang trạng thái `COMPLETED`.
*   **Trigger**: Sau khi một Reviewer hoàn thành việc chấm bài (UC08).
*   **Main Flow**:
    1. Hệ thống đếm số lượng bản ghi `PeerReview` đã hoàn thành (`COMPLETED`) cho Submission đó.
    2. Nếu số lượng bằng 1:
        - Cập nhật trạng thái Submission sang `UNDER_REVIEW`.
        - Kết thúc ca sử dụng.
    3. Nếu số lượng bằng 2 (đầy đủ cả hai Reviewer):
        - Lấy điểm số từ 2 bản ghi `PeerReview`: $\text{Score}_1$ và $\text{Score}_2$.
        - Tính điểm trung bình cộng: $\text{FinalScore} = (\text{Score}_1 + \text{Score}_2) / 2$.
        - Cập nhật trường `finalScore` và đổi trạng thái Submission thành `COMPLETED`.
        - Gọi UC10 để công bố kết quả chấm điểm.
*   **Alternative Flow**: Không có.
*   **Exception Flow**: Không có.
*   **Post Conditions**: Trạng thái Submission được cập nhật thành `UNDER_REVIEW` hoặc `COMPLETED`.
*   **Business Rules**: Điểm trung bình cộng là giá trị số thực có phần thập phân (Double).

---

#### Bảng 4.2.10: Ca sử dụng UC10: Công bố điểm
*   **Use Case ID**: UC10
*   **Use Case Name**: Công bố kết quả chấm bài (Publish Result)
*   **Description**: Hệ thống gửi thông báo kết quả điểm số cuối cùng và các phản hồi ẩn danh cho học viên nộp bài.
*   **Actors**: System Scheduler, Student, Instructor
*   **Preconditions**: Submission liên quan đã đạt trạng thái `COMPLETED` và tính toán xong `FinalScore`.
*   **Trigger**: Trạng thái Submission chuyển thành `COMPLETED`.
*   **Main Flow**:
    1. Hệ thống gửi thông báo (Notification) qua email/hệ thống cho học viên nộp bài (`studentId`).
    2. Học viên truy cập API xem kết quả của mình.
    3. Hệ thống trả về kết quả gồm: `finalScore`, các nội dung nhận xét (`feedback`) từ 2 Reviewer (giữ nguyên tắc ẩn danh tính của các Reviewer).
    4. Giảng viên (`Instructor`) có thể truy cập API để xem danh sách điểm số và kiểm tra lại điểm chấm của các Reviewer để giám sát chất lượng chấm chéo.
*   **Alternative Flow**: Giảng viên điều chỉnh điểm số trong trường hợp học viên gửi khiếu nại (được xử lý ở tính năng mở rộng khác).
*   **Exception Flow**: Không có.
*   **Post Conditions**: Kết quả điểm số được gửi thành công đến học viên.
*   **Business Rules**: Tuyệt đối bảo mật thông tin định danh của các Reviewer đối với học viên nộp bài.

---

## CHƯƠNG 5: THIẾT KẾ HOẠT ĐỘNG VÀ TUẦT TỰ (ACTIVITY & SEQUENCE DIAGRAMS)

### 5.1 Sơ đồ Hoạt động (Activity Diagrams)

Dưới đây là sơ đồ hoạt động mô tả dòng chảy xử lý của 4 nghiệp vụ cốt lõi: Nộp bài tập, Phân công Reviewer, Chấm điểm bài nộp và Tính toán điểm số.

#### Hình 5.1.1: Sơ đồ Hoạt động - Làm bài và Nộp bài (Submit Assignment)
<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 800 350" width="100%" height="auto" style="background:#f8fafc; font-family:'Segoe UI',Helvetica,Arial,sans-serif;">
  <defs>
    <marker id="arrow-act" viewBox="0 0 10 10" refX="5" refY="5" markerWidth="6" markerHeight="6" orient="auto-start-reverse">
      <path d="M 0 0 L 10 5 L 0 10 z" fill="#334155"/>
    </marker>
  </defs>
  <text x="400" y="30" text-anchor="middle" font-size="16" font-weight="bold" fill="#1e293b">ACTIVITY DIAGRAM: SUBMIT ASSIGNMENT</text>
  
  <!-- Flow nodes -->
  <circle cx="60" cy="180" r="10" fill="#0f172a"/>
  
  <rect x="110" y="150" width="120" height="60" rx="8" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="170" y="185" text-anchor="middle" font-size="11" fill="#1e3b8a">Xem chi tiết bài tập</text>
  
  <!-- Decision -->
  <polygon points="280,180 310,150 340,180 310,210" fill="#fef3c7" stroke="#d97706" stroke-width="1.5"/>
  <text x="310" y="225" text-anchor="middle" font-size="10" fill="#d97706">Quá hạn?</text>
  
  <rect x="250" y="270" width="120" height="50" rx="8" fill="#fef2f2" stroke="#ef4444" stroke-width="1.5"/>
  <text x="310" y="300" text-anchor="middle" font-size="11" fill="#7f1d1d">Báo lỗi &amp; Chặn nộp</text>
  
  <rect x="390" y="150" width="120" height="60" rx="8" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="450" y="185" text-anchor="middle" font-size="11" fill="#1e3b8a">Tải bài làm lên API</text>
  
  <!-- Choice -->
  <polygon points="560,180 590,150 620,180 590,210" fill="#fef3c7" stroke="#d97706" stroke-width="1.5"/>
  <text x="590" y="225" text-anchor="middle" font-size="10" fill="#d97706">Hành động?</text>
  
  <rect x="680" y="90" width="100" height="50" rx="8" fill="#f3f4f6" stroke="#4b5563" stroke-width="1.5"/>
  <text x="730" y="120" text-anchor="middle" font-size="11" fill="#1f2937">Lưu DRAFT</text>
  
  <rect x="680" y="200" width="100" height="50" rx="8" fill="#ecfdf5" stroke="#10b981" stroke-width="1.5"/>
  <text x="730" y="230" text-anchor="middle" font-size="11" fill="#065f46">Lưu PENDING</text>
  
  <!-- Join and End -->
  <circle cx="730" cy="300" r="12" fill="none" stroke="#0f172a" stroke-width="2"/>
  <circle cx="730" cy="300" r="6" fill="#0f172a"/>

  <!-- Lines -->
  <line x1="70" y1="180" x2="110" y2="180" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <line x1="230" y1="180" x2="280" y2="180" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <line x1="310" y1="210" x2="310" y2="270" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <text x="320" y="240" font-size="10" fill="#334155">Có</text>
  
  <line x1="340" y1="180" x2="390" y2="180" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <text x="360" y="170" font-size="10" fill="#334155">Không</text>
  
  <line x1="510" y1="180" x2="560" y2="180" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <line x1="590" y1="150" x2="590" y2="115" x2="680" y2="115" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <text x="610" y="130" font-size="10" fill="#334155">Lưu nháp</text>
  
  <line x1="590" y1="210" x2="590" y2="225" x2="680" y2="225" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <text x="615" y="240" font-size="10" fill="#334155">Nộp bài</text>
  
  <line x1="730" y1="140" x2="730" y2="200" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <line x1="730" y1="250" x2="730" y2="288" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  
  <!-- Connect Block to End -->
  <line x1="370" y1="300" x2="718" y2="300" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
</svg>

---

#### Hình 5.1.2: Sơ đồ Hoạt động - Tự động Phân công Reviewer (Assign Reviewer)
<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 800 480" width="100%" height="auto" style="background:#f8fafc; font-family:'Segoe UI',Helvetica,Arial,sans-serif;">
  <text x="400" y="30" text-anchor="middle" font-size="16" font-weight="bold" fill="#1e293b">ACTIVITY DIAGRAM: ASSIGN REVIEWERS (HT PHÂN CÔNG)</text>
  
  <circle cx="400" cy="70" r="10" fill="#0f172a"/>
  
  <rect x="310" y="105" width="180" height="50" rx="8" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="400" y="135" text-anchor="middle" font-size="11" fill="#1e3b8a">Quét bài nộp PENDING</text>
  
  <rect x="300" y="180" width="200" height="50" rx="8" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="400" y="210" text-anchor="middle" font-size="11" fill="#1e3b8a">Lọc học viên cùng khóa (trừ tác giả)</text>

  <!-- Decision: Count >= 2 -->
  <polygon points="400,285 435,255 470,285 435,315" transform="translate(-35, 0)" fill="#fef3c7" stroke="#d97706" stroke-width="1.5"/>
  <text x="400" y="330" text-anchor="middle" font-size="10" fill="#d97706">Số học viên ≥ 2?</text>

  <!-- No branch -->
  <rect x="150" y="260" width="150" height="50" rx="8" fill="#fef2f2" stroke="#ef4444" stroke-width="1.5"/>
  <text x="225" y="290" text-anchor="middle" font-size="11" fill="#7f1d1d">Ghi log cảnh báo, giữ PENDING</text>

  <!-- Yes branch -->
  <rect x="520" y="260" width="180" height="50" rx="8" fill="#ecfdf5" stroke="#10b981" stroke-width="1.5"/>
  <text x="610" y="290" text-anchor="middle" font-size="11" fill="#065f46">Chọn ngẫu nhiên 2 Reviewer</text>

  <rect x="520" y="340" width="180" height="50" rx="8" fill="#ecfdf5" stroke="#10b981" stroke-width="1.5"/>
  <text x="610" y="370" text-anchor="middle" font-size="11" fill="#065f46">Tạo 2 PeerReview &amp; đổi sang ASSIGNED</text>

  <!-- End point -->
  <circle cx="400" cy="435" r="12" fill="none" stroke="#0f172a" stroke-width="2"/>
  <circle cx="400" cy="435" r="6" fill="#0f172a"/>

  <!-- Connections -->
  <line x1="400" y1="80" x2="400" y2="105" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <line x1="400" y1="155" x2="400" y2="180" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <line x1="400" y1="230" x2="400" y2="255" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  
  <line x1="365" y1="285" x2="300" y2="285" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <text x="330" y="275" font-size="10" fill="#334155">Không</text>

  <line x1="435" y1="285" x2="520" y2="285" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <text x="475" y="275" font-size="10" fill="#334155">Có</text>

  <line x1="610" y1="310" x2="610" y2="340" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  
  <!-- Connect to end -->
  <line x1="225" y1="310" x2="225" y2="435" x2="388" y2="435" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <line x1="610" y1="390" x2="610" y2="435" x2="412" y2="435" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
</svg>

---

#### Hình 5.1.3: Sơ đồ Hoạt động - Thực hiện Chấm bài chéo (Review Submission)
<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 800 380" width="100%" height="auto" style="background:#f8fafc; font-family:'Segoe UI',Helvetica,Arial,sans-serif;">
  <text x="400" y="30" text-anchor="middle" font-size="16" font-weight="bold" fill="#1e293b">ACTIVITY DIAGRAM: REVIEW SUBMISSION (REVIEWER CHẤM)</text>

  <circle cx="100" cy="190" r="10" fill="#0f172a"/>

  <rect x="150" y="160" width="130" height="60" rx="8" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="215" y="195" text-anchor="middle" font-size="11" fill="#1e3b8a">Xem bài nộp ẩn danh</text>

  <rect x="320" y="160" width="130" height="60" rx="8" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="385" y="195" text-anchor="middle" font-size="11" fill="#1e3b8a">Nhập điểm &amp; nhận xét</text>

  <!-- Decision: Valid? -->
  <polygon points="520,190 550,160 580,190 550,220" fill="#fef3c7" stroke="#d97706" stroke-width="1.5"/>
  <text x="550" y="235" text-anchor="middle" font-size="10" fill="#d97706">Hợp lệ?</text>

  <rect x="490" y="280" width="120" height="50" rx="8" fill="#fef2f2" stroke="#ef4444" stroke-width="1.5"/>
  <text x="550" y="310" text-anchor="middle" font-size="11" fill="#7f1d1d">Yêu cầu nhập lại</text>

  <rect x="630" y="160" width="120" height="60" rx="8" fill="#ecfdf5" stroke="#10b981" stroke-width="1.5"/>
  <text x="690" y="195" text-anchor="middle" font-size="11" fill="#065f46">Lưu PeerReview &amp; tính điểm</text>

  <circle cx="690" cy="300" r="12" fill="none" stroke="#0f172a" stroke-width="2"/>
  <circle cx="690" cy="300" r="6" fill="#0f172a"/>

  <!-- Lines -->
  <line x1="110" y1="190" x2="150" y2="190" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <line x1="280" y1="190" x2="320" y2="190" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <line x1="450" y1="190" x2="520" y2="190" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  
  <line x1="550" y1="220" x2="550" y2="280" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <text x="560" y="250" font-size="10" fill="#334155">Không</text>

  <line x1="580" y1="190" x2="630" y2="190" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <text x="600" y="180" font-size="10" fill="#334155">Có</text>

  <line x1="690" y1="220" x2="690" y2="288" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <line x1="490" y1="305" x2="385" y2="305" x2="385" y2="220" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
</svg>

---

#### Hình 5.1.4: Sơ đồ Hoạt động - Tính điểm trung bình (Calculate Score)
<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 800 450" width="100%" height="auto" style="background:#f8fafc; font-family:'Segoe UI',Helvetica,Arial,sans-serif;">
  <text x="400" y="30" text-anchor="middle" font-size="16" font-weight="bold" fill="#1e293b">ACTIVITY DIAGRAM: CALCULATE FINAL SCORE (TÍNH ĐIỂM)</text>

  <circle cx="400" cy="70" r="10" fill="#0f172a"/>

  <rect x="310" y="105" width="180" height="50" rx="8" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="400" y="135" text-anchor="middle" font-size="11" fill="#1e3b8a">Kiểm tra số lượt PeerReview</text>

  <!-- Decision: Count == 2 -->
  <polygon points="400,215 435,185 470,215 435,245" transform="translate(-35, 0)" fill="#fef3c7" stroke="#d97706" stroke-width="1.5"/>
  <text x="400" y="260" text-anchor="middle" font-size="10" fill="#d97706">Đủ 2 Reviewer?</text>

  <!-- No branch (Only 1 reviewer has graded) -->
  <rect x="150" y="190" width="150" height="50" rx="8" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="225" y="220" text-anchor="middle" font-size="11" fill="#1e3b8a">Đặt trạng thái: UNDER_REVIEW</text>

  <!-- Yes branch (Both reviewers graded) -->
  <rect x="520" y="190" width="180" height="50" rx="8" fill="#ecfdf5" stroke="#10b981" stroke-width="1.5"/>
  <text x="610" y="220" text-anchor="middle" font-size="11" fill="#065f46">Tính điểm: (Score1 + Score2) / 2</text>

  <rect x="520" y="270" width="180" height="50" rx="8" fill="#ecfdf5" stroke="#10b981" stroke-width="1.5"/>
  <text x="610" y="300" text-anchor="middle" font-size="11" fill="#065f46">Lưu finalScore, đặt COMPLETED</text>

  <rect x="520" y="350" width="180" height="50" rx="8" fill="#ecfdf5" stroke="#10b981" stroke-width="1.5"/>
  <text x="610" y="380" text-anchor="middle" font-size="11" fill="#065f46">Gửi thông báo kết quả cho Student</text>

  <circle cx="400" cy="415" r="12" fill="none" stroke="#0f172a" stroke-width="2"/>
  <circle cx="400" cy="415" r="6" fill="#0f172a"/>

  <!-- Lines -->
  <line x1="400" y1="80" x2="400" y2="105" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <line x1="400" y1="155" x2="400" y2="185" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  
  <line x1="365" y1="215" x2="300" y2="215" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <text x="330" y="205" font-size="10" fill="#334155">Không</text>

  <line x1="435" y1="215" x2="520" y2="215" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <text x="475" y="205" font-size="10" fill="#334155">Có</text>

  <line x1="610" y1="240" x2="610" y2="270" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <line x1="610" y1="320" x2="610" y2="350" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>

  <!-- Connect to end -->
  <line x1="225" y1="240" x2="225" y2="415" x2="388" y2="415" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
  <line x1="610" y1="400" x2="610" y2="415" x2="412" y2="415" stroke="#334155" stroke-width="1.5" marker-end="url(#arrow-act)"/>
</svg>

---

### 5.2 Sơ đồ Tuần tự (Sequence Diagrams)

Dưới đây là 5 sơ đồ tuần tự chi tiết biểu diễn sự trao đổi thông báo giữa các đối tượng trong hệ thống đối với từng luồng nghiệp vụ.

#### Hình 5.2.1: Sơ đồ Tuần tự - Nộp bài (Submit Assignment)
<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 800 400" width="100%" height="auto" style="background:#f8fafc; font-family:'Segoe UI',Helvetica,Arial,sans-serif;">
  <text x="400" y="30" text-anchor="middle" font-size="16" font-weight="bold" fill="#1e293b">SEQUENCE DIAGRAM: SUBMIT ASSIGNMENT</text>
  
  <!-- Lifelines -->
  <line x1="100" y1="80" x2="100" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="280" y1="80" x2="280" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="500" y1="80" x2="500" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="700" y1="80" x2="700" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>

  <!-- Header boxes -->
  <rect x="40" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="100" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">Student (Client)</text>

  <rect x="220" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="280" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">API Controller</text>

  <rect x="440" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="500" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">SubmissionService</text>

  <rect x="640" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="700" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">Database</text>

  <!-- Activation bars -->
  <rect x="95" y="100" width="10" height="220" fill="#94a3b8"/>
  <rect x="275" y="100" width="10" height="210" fill="#94a3b8"/>
  <rect x="495" y="120" width="10" height="170" fill="#94a3b8"/>
  <rect x="695" y="145" width="10" height="120" fill="#94a3b8"/>

  <!-- Messages -->
  <line x1="105" y1="110" x2="275" y2="110" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="190" y="105" text-anchor="middle" font-size="10">POST /api/submissions (file, ID)</text>

  <line x1="285" y1="130" x2="495" y2="130" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="390" y="125" text-anchor="middle" font-size="10">submitAssignment(dto)</text>

  <line x1="505" y1="155" x2="695" y2="155" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="600" y="150" text-anchor="middle" font-size="10">SELECT checkDeadline()</text>

  <line x1="695" y1="180" x2="505" y2="180" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
  <text x="600" y="175" text-anchor="middle" font-size="10" fill="#64748b">Deadline Valid</text>

  <line x1="505" y1="210" x2="695" y2="210" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="600" y="205" text-anchor="middle" font-size="10">INSERT submission (status=PENDING)</text>

  <line x1="695" y1="235" x2="505" y2="235" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
  <text x="600" y="230" text-anchor="middle" font-size="10" fill="#64748b">Saved (id, status)</text>

  <line x1="505" y1="250" x2="520" y2="250" x2="520" y2="270" x2="505" y2="270" fill="none" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="530" y="265" font-size="9">Trigger review assignment event</text>

  <line x1="495" y1="285" x2="285" y2="285" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
  <text x="390" y="280" text-anchor="middle" font-size="10" fill="#64748b">Return Submission DTO</text>

  <line x1="275" y1="305" x2="105" y2="305" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
  <text x="190" y="300" text-anchor="middle" font-size="10" fill="#64748b">HTTP 201 Created</text>
</svg>

---

#### Hình 5.2.2: Sơ đồ Tuần tự - Tự động Phân công Reviewer (Assign Reviewers)
<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 800 400" width="100%" height="auto" style="background:#f8fafc; font-family:'Segoe UI',Helvetica,Arial,sans-serif;">
  <text x="400" y="30" text-anchor="middle" font-size="16" font-weight="bold" fill="#1e293b">SEQUENCE DIAGRAM: ASSIGN REVIEWERS</text>
  
  <line x1="100" y1="80" x2="100" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="280" y1="80" x2="280" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="500" y1="80" x2="500" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="700" y1="80" x2="700" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>

  <rect x="40" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="100" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">Scheduler Thread</text>

  <rect x="220" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="280" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">PeerReviewScheduler</text>

  <rect x="440" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="500" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">Database (Repo)</text>

  <rect x="640" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="700" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">NotificationService</text>

  <rect x="95" y="100" width="10" height="220" fill="#94a3b8"/>
  <rect x="275" y="100" width="10" height="210" fill="#94a3b8"/>
  <rect x="495" y="115" width="10" height="150" fill="#94a3b8"/>
  <rect x="695" y="275" width="10" height="40" fill="#94a3b8"/>

  <line x1="105" y1="110" x2="275" y2="110" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="190" y="105" text-anchor="middle" font-size="10">trigger assignment run</text>

  <line x1="285" y1="125" x2="495" y2="125" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="390" y="120" text-anchor="middle" font-size="10">SELECT PENDING submissions</text>

  <line x1="495" y1="150" x2="285" y2="150" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
  <text x="390" y="145" text-anchor="middle" font-size="10" fill="#64748b">List of submissions</text>

  <line x1="285" y1="180" x2="495" y2="180" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="390" y="175" text-anchor="middle" font-size="10">SELECT active students in course</text>

  <line x1="495" y1="205" x2="285" y2="205" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
  <text x="390" y="200" text-anchor="middle" font-size="10" fill="#64748b">List of eligible students (size ≥ 3)</text>

  <!-- Self-call representation for random selection -->
  <line x1="285" y1="225" x2="305" y2="225" x2="305" y2="245" x2="285" y2="245" fill="none" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="315" y="240" font-size="9">Randomly pick 2 unique reviewers</text>

  <line x1="285" y1="260" x2="495" y2="260" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="390" y="255" text-anchor="middle" font-size="10">INSERT 2 PeerReview &amp; update Submission state</text>

  <line x1="285" y1="285" x2="695" y2="285" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="490" y="280" text-anchor="middle" font-size="10">notifyReviewers(reviewerIds, submissionId)</text>

  <line x1="275" y1="305" x2="105" y2="305" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
  <text x="190" y="300" text-anchor="middle" font-size="10" fill="#64748b">Success</text>
</svg>

---

#### Hình 5.2.3: Sơ đồ Tuần tự - Reviewer Chấm bài (Review Submission)
<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 800 400" width="100%" height="auto" style="background:#f8fafc; font-family:'Segoe UI',Helvetica,Arial,sans-serif;">
  <text x="400" y="30" text-anchor="middle" font-size="16" font-weight="bold" fill="#1e293b">SEQUENCE DIAGRAM: REVIEW SUBMISSION</text>
  
  <line x1="100" y1="80" x2="100" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="280" y1="80" x2="280" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="500" y1="80" x2="500" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="700" y1="80" x2="700" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>

  <rect x="40" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="100" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">Reviewer (Client)</text>

  <rect x="220" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="280" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">API Controller</text>

  <rect x="440" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="500" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">PeerReviewService</text>

  <rect x="640" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="700" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">Database</text>

  <rect x="95" y="100" width="10" height="220" fill="#94a3b8"/>
  <rect x="275" y="100" width="10" height="210" fill="#94a3b8"/>
  <rect x="495" y="120" width="10" height="170" fill="#94a3b8"/>
  <rect x="695" y="145" width="10" height="120" fill="#94a3b8"/>

  <line x1="105" y1="110" x2="275" y2="110" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="190" y="105" text-anchor="middle" font-size="10">POST /api/reviews (submissionId, score, feedback)</text>

  <line x1="285" y1="130" x2="495" y2="130" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="390" y="125" text-anchor="middle" font-size="10">submitReview(reviewerId, dto)</text>

  <line x1="505" y1="155" x2="695" y2="155" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="600" y="150" text-anchor="middle" font-size="10">SELECT checkAssignmentAndDueDate()</text>

  <line x1="695" y1="180" x2="505" y2="180" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
  <text x="600" y="175" text-anchor="middle" font-size="10" fill="#64748b">Verification Success</text>

  <line x1="505" y1="210" x2="695" y2="210" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="600" y="205" text-anchor="middle" font-size="10">UPDATE PeerReview (score, status=COMPLETED)</text>

  <line x1="695" y1="235" x2="505" y2="235" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
  <text x="600" y="230" text-anchor="middle" font-size="10" fill="#64748b">Updated successfully</text>

  <line x1="505" y1="250" x2="520" y2="250" x2="520" y2="270" x2="505" y2="270" fill="none" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="530" y="265" font-size="9">Trigger Score Calculation Engine</text>

  <line x1="495" y1="285" x2="285" y2="285" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
  <text x="390" y="280" text-anchor="middle" font-size="10" fill="#64748b">Return Review DTO</text>

  <line x1="275" y1="305" x2="105" y2="305" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
  <text x="190" y="300" text-anchor="middle" font-size="10" fill="#64748b">HTTP 200 OK</text>
</svg>

---

#### Hình 5.2.4: Sơ đồ Tuần tự - Tính điểm cuối cùng (Calculate Final Score)
<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 800 400" width="100%" height="auto" style="background:#f8fafc; font-family:'Segoe UI',Helvetica,Arial,sans-serif;">
  <text x="400" y="30" text-anchor="middle" font-size="16" font-weight="bold" fill="#1e293b">SEQUENCE DIAGRAM: CALCULATE FINAL SCORE</text>
  
  <line x1="100" y1="80" x2="100" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="280" y1="80" x2="280" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="500" y1="80" x2="500" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="700" y1="80" x2="700" y2="350" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>

  <rect x="40" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="100" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">PeerReviewService</text>

  <rect x="220" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="280" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">GradingEngine</text>

  <rect x="440" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="500" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">Database (Repo)</text>

  <rect x="640" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="700" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">Notification API</text>

  <rect x="95" y="100" width="10" height="220" fill="#94a3b8"/>
  <rect x="275" y="110" width="10" height="190" fill="#94a3b8"/>
  <rect x="495" y="125" width="10" height="130" fill="#94a3b8"/>
  <rect x="695" y="275" width="10" height="40" fill="#94a3b8"/>

  <line x1="105" y1="115" x2="275" y2="115" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="190" y="110" text-anchor="middle" font-size="10">calculateFinalScore(submissionId)</text>

  <line x1="285" y1="130" x2="495" y2="130" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="390" y="125" text-anchor="middle" font-size="10">SELECT completed PeerReviews</text>

  <line x1="495" y1="155" x2="285" y2="155" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
  <text x="390" y="150" text-anchor="middle" font-size="10" fill="#64748b">List of reviews (count=2)</text>

  <line x1="285" y1="180" x2="305" y2="180" x2="305" y2="200" x2="285" y2="200" fill="none" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="315" y="195" font-size="9">Compute FinalScore = (Score1 + Score2) / 2</text>

  <line x1="285" y1="225" x2="495" y2="225" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="390" y="220" text-anchor="middle" font-size="10">UPDATE submission status=COMPLETED</text>

  <line x1="495" y1="245" x2="285" y2="245" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
  <text x="390" y="240" text-anchor="middle" font-size="10" fill="#64748b">Saved successfully</text>

  <line x1="285" y1="275" x2="695" y2="275" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="490" y="270" text-anchor="middle" font-size="10">publishAndNotify(studentId, finalScore)</text>

  <line x1="95" y1="310" x2="105" y2="310" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
</svg>

---

#### Hình 5.2.5: Sơ đồ Tuần tự - Công bố điểm (Publish Result)
<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 800 350" width="100%" height="auto" style="background:#f8fafc; font-family:'Segoe UI',Helvetica,Arial,sans-serif;">
  <text x="400" y="30" text-anchor="middle" font-size="16" font-weight="bold" fill="#1e293b">SEQUENCE DIAGRAM: PUBLISH RESULT</text>
  
  <line x1="100" y1="80" x2="100" y2="300" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="300" y1="80" x2="300" y2="300" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="500" y1="80" x2="500" y2="300" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>
  <line x1="700" y1="80" x2="700" y2="300" stroke="#64748b" stroke-width="1.5" stroke-dasharray="4 4"/>

  <rect x="40" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="100" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">Grading Engine</text>

  <rect x="240" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="300" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">NotificationService</text>

  <rect x="440" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="500" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">Web Push/Mail Api</text>

  <rect x="640" y="45" width="120" height="35" rx="5" fill="#eff6ff" stroke="#3b82f6" stroke-width="1.5"/>
  <text x="700" y="67" text-anchor="middle" font-size="11" font-weight="bold" fill="#1e3b8a">Student</text>

  <rect x="95" y="100" width="10" height="170" fill="#94a3b8"/>
  <rect x="295" y="100" width="10" height="150" fill="#94a3b8"/>
  <rect x="495" y="125" width="10" height="100" fill="#94a3b8"/>
  <rect x="695" y="150" width="10" height="60" fill="#94a3b8"/>

  <line x1="105" y1="110" x2="295" y2="110" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="200" y="105" text-anchor="middle" font-size="10">sendNotification(studentId, submissionId)</text>

  <line x1="305" y1="130" x2="495" y2="130" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="400" y="125" text-anchor="middle" font-size="10">dispatchMessage(payload)</text>

  <line x1="505" y1="150" x2="695" y2="150" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="600" y="145" text-anchor="middle" font-size="10">pushToClient(ws/email)</text>

  <line x1="695" y1="190" x2="710" y2="190" x2="710" y2="210" x2="695" y2="210" fill="none" stroke="#1e293b" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="720" y="205" font-size="9">Get score &amp; feedbacks</text>

  <line x1="495" y1="215" x2="295" y2="215" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
  <line x1="295" y1="240" x2="105" y2="240" stroke="#64748b" stroke-width="1" stroke-dasharray="3 3" marker-end="url(#arrow)"/>
</svg>

---

## CHƯƠNG 6: YÊU CẦU CHỨC NĂNG VÀ PHI CHỨC NĂNG (FUNCTIONAL & NON-FUNCTIONAL REQUIREMENTS)

### 6.1 Yêu cầu Chức năng (Functional Requirements)

Hệ thống bao gồm các yêu cầu chức năng sau đây, được xây dựng để đáp ứng đầy đủ yêu cầu của phân hệ Peer Review:

#### Bảng 6.1.1: Yêu cầu chức năng FR-001: Đăng ký hệ thống
*   **ID**: FR-001
*   **Name**: Đăng ký tài khoản
*   **Description**: Cho phép học viên và giảng viên đăng ký tài khoản mới qua API.
*   **Priority**: High
*   **Input**: `fullName`, `email` (duy nhất), `password`, `role`.
*   **Output**: Mã trạng thái 201 Created và thông tin user vừa tạo (không bao gồm mật khẩu).
*   **Validation**: Email đúng định dạng và chưa tồn tại, mật khẩu tối thiểu 8 ký tự.
*   **Related Use Case**: UC01

---

#### Bảng 6.1.2: Yêu cầu chức năng FR-002: Đăng nhập hệ thống
*   **ID**: FR-002
*   **Name**: Đăng nhập hệ thống
*   **Description**: Xác thực người dùng và cấp phát JWT Token.
*   **Priority**: High
*   **Input**: `email`, `password`.
*   **Output**: JWT Token hợp lệ cùng thời gian hết hạn (expiredAt).
*   **Validation**: Email và mật khẩu phải khớp với cơ sở dữ liệu.
*   **Related Use Case**: UC02

---

#### Bảng 6.1.3: Yêu cầu chức năng FR-003: Quản lý khóa học
*   **ID**: FR-003
*   **Name**: Tham gia khóa học
*   **Description**: Học viên đăng ký học một khóa học cụ thể để có quyền xem bài tập.
*   **Priority**: High
*   **Input**: ID người dùng (trích xuất từ JWT), `courseId`.
*   **Output**: Bản ghi Enrollment trạng thái `ACTIVE`.
*   **Validation**: Khóa học phải tồn tại và đang mở đăng ký. Học viên chưa đăng ký khóa học này trước đó.
*   **Related Use Case**: UC03

---

#### Bảng 6.1.4: Yêu cầu chức năng FR-004: Nộp bài tập
*   **ID**: FR-004
*   **Name**: Nộp bài làm
*   **Description**: Học viên tải lên bài tập của mình dưới dạng tệp tin.
*   **Priority**: High
*   **Input**: ID người dùng (Student), `assignmentId`, `submissionFile` (đường dẫn tệp).
*   **Output**: Thông tin bài nộp, trạng thái `PENDING`.
*   **Validation**: Phải nộp trước `dueDate` của bài tập. Học viên phải thuộc khóa học đó.
*   **Related Use Case**: UC06

---

#### Bảng 6.1.5: Yêu cầu chức năng FR-005: Phân công Reviewer
*   **ID**: FR-005
*   **Name**: Tự động phân công Reviewer chấm chéo
*   **Description**: Hệ thống tự động phân phối 2 Reviewer ngẫu nhiên để chấm bài chéo.
*   **Priority**: High
*   **Input**: Các bài nộp ở trạng thái `PENDING`.
*   **Output**: 2 bản ghi PeerReview mới và đổi trạng thái Submission sang `ASSIGNED`.
*   **Validation**: Số lượng học viên còn lại trong khóa học $\ge 2$. Reviewer không được là người nộp bài. Reviewer không được trùng nhau.
*   **Related Use Case**: UC07

---

#### Bảng 6.1.6: Yêu cầu chức năng FR-006: Chấm bài
*   **ID**: FR-006
*   **Name**: Đánh giá và chấm bài
*   **Description**: Reviewer nhập điểm và nhận xét về bài làm được phân công.
*   **Priority**: High
*   **Input**: ID người dùng (Reviewer), `submissionId`, `score` (0-100), `feedback` (nhận xét).
*   **Output**: Cập nhật bản ghi PeerReview tương ứng sang trạng thái `COMPLETED`.
*   **Validation**: Phải là Reviewer được phân công cho bài nộp đó. Thời điểm chấm phải trước thời hạn kết thúc chấm bài. Điểm số từ 0 đến 100.
*   **Related Use Case**: UC08

---

#### Bảng 6.1.7: Yêu cầu chức năng FR-007: Tính điểm
*   **ID**: FR-007
*   **Name**: Tự động tính điểm trung bình bài nộp
*   **Description**: Tính điểm trung bình cộng khi đủ 2 điểm chấm từ 2 Reviewer.
*   **Priority**: High
*   **Input**: Điểm số từ 2 lượt PeerReview liên quan.
*   **Output**: Điểm trung bình `finalScore` lưu vào bảng Submission và chuyển trạng thái thành `COMPLETED`.
*   **Validation**: Cả 2 lượt PeerReview phải ở trạng thái `COMPLETED`.
*   **Related Use Case**: UC09

---

#### Bảng 6.1.8: Yêu cầu chức năng FR-008: Công bổ điểm
*   **ID**: FR-008
*   **Name**: Công bố kết quả điểm và nhận xét
*   **Description**: Thông báo điểm số và hiển thị nhận xét ẩn danh cho học viên.
*   **Priority**: Medium
*   **Input**: Submission có trạng thái `COMPLETED`.
*   **Output**: Gửi thông báo đến học viên. Học viên xem được điểm trung bình và nội dung nhận xét ẩn danh.
*   **Validation**: Không được tiết lộ tên và email của các Reviewer.
*   **Related Use Case**: UC10

---

### 6.2 Yêu cầu Phi chức năng (Non-Functional Requirements)

*   **Performance (Hiệu năng)**:
    - Thời gian phản hồi của các API xem danh sách, đăng nhập, nộp bài phải nhỏ hơn 200ms trong điều kiện mạng bình thường.
    - Bộ lập lịch phân công Reviewer tự động phải hoàn tất quét và phân bổ trong vòng dưới 2 giây kể từ khi kích hoạt sự kiện.
*   **Availability (Độ khả dụng)**:
    - Hệ thống phải đạt độ khả dụng tối thiểu là 99.9% (Uptime 24/7).
    - Có khả năng xử lý ngắt quãng kết nối cơ sở dữ liệu thông qua cơ chế Retry.
*   **Security (Bảo mật)**:
    - Mã hóa mật khẩu lưu trữ trong cơ sở dữ liệu bằng thuật toán băm một chiều an toàn (BCrypt).
    - Toàn bộ lưu lượng truyền tải dữ liệu qua REST API phải được mã hóa bằng giao thức HTTPS (TLS 1.3).
*   **Authentication (Xác thực)**:
    - Xác thực không trạng thái (Stateless Authentication) dựa trên token JWT. Token được gửi kèm trong HTTP Header dưới dạng `Authorization: Bearer <Token>`.
*   **Authorization (Phân quyền)**:
    - Kiểm soát truy cập dựa trên vai trò (Role-Based Access Control - RBAC) và quyền sở hữu tài nguyên (Resource Ownership).
*   **Scalability (Khả năng mở rộng)**:
    - Thiết kế RESTful API không lưu trạng thái (Stateless) cho phép dễ dàng mở rộng hàng ngang (Horizontal Scaling) bằng cách nhân bản các API instances đằng sau bộ cân bằng tải (Load Balancer).
*   **Logging & Monitoring (Nhật ký và Giám sát)**:
    - Lưu nhật ký hệ thống bằng logback/slf4j, ghi nhận các sự kiện quan trọng (đăng nhập thất bại, lỗi phân công Reviewer, lỗi tính điểm).
    - Có cơ chế cảnh báo tự động khi tiến trình Scheduler của hệ thống bị dừng đột ngột.
*   **Audit Log (Nhật ký kiểm toán)**:
    - Ghi nhận lại lịch sử tất cả các hành động ghi/cập nhật dữ liệu quan trọng như thời điểm nộp bài, thời điểm phân công Reviewer và thời điểm chấm điểm chéo.
*   **Backup & Recovery (Sao lưu và Phục hồi)**:
    - Cơ sở dữ liệu phải được sao lưu tự động định kỳ hàng ngày (Daily Automatic Backup) và có khả năng phục hồi dữ liệu về trạng thái trước đó tối đa là 24 giờ khi xảy ra thảm họa.
*   **Concurrency (Xử lý đồng thời)**:
    - Sử dụng cơ chế khóa lạc quan (Optimistic Locking) trên thực thể `Submission` để tránh hiện tượng tranh chấp ghi dữ liệu (Race Condition) khi cả 2 Reviewer gửi điểm chấm gần như đồng thời.
*   **Maintainability (Khả năng bảo trì)**:
    - Mã nguồn backend được tổ chức theo kiến trúc phân tầng (Controller -> Service -> Repository) giúp dễ dàng mở rộng, kiểm thử đơn vị (Unit Test) và bảo trì.

---

## CHƯƠNG 7: AN NINH, PHÂN QUYỀN VÀ XỬ LÝ LỖI (SECURITY, PERMISSIONS & ERROR HANDLING)

### 7.1 Ma trận Phân quyền (Permission Matrix)

Ma trận dưới đây mô tả quyền CRUD (Create, Read, Update, Delete) trên các thực thể chính của hệ thống dựa trên vai trò của người dùng.

#### Bảng 7.1.1: Ma trận Phân quyền CRUD
| Thực thể | Admin | Instructor | Student (Tác giả) | Reviewer (Được phân công) |
| :--- | :--- | :--- | :--- | :--- |
| **User** | C R U D | R (Chỉ xem Student) | R U (Chỉ cá nhân) | R (Chỉ cá nhân) |
| **Course** | C R U D | C R U D | R (Xem danh sách/học) | R (Học) |
| **Enrollment** | C R U D | C R U | C R (Chỉ bản thân) | R (Chỉ bản thân) |
| **Lesson** | C R U D | C R U D | R | R |
| **Assignment** | C R U D | C R U D | R | R |
| **Submission** | C R U D | R (Giám sát) | C R U (Khi là DRAFT) | R (Chỉ xem file ẩn danh) |
| **PeerReview** | C R U D | R (Giám sát) | Không có quyền | R U (Chấm điểm & feedback) |

---

### 7.2 Yêu cầu An ninh & Bảo mật (Security Requirements)

1.  **JWT Authentication**: Mọi truy cập vào các tài nguyên được bảo vệ (trừ API Đăng ký và Đăng nhập) bắt buộc phải kèm theo Header Authorization chứa Token JWT hợp lệ. Token phải được mã hóa sử dụng thuật toán HS256 hoặc RS256 và chứa các claims cơ bản: `sub` (User ID), `email`, `role`, và `exp` (Thời gian hết hạn).
2.  **Role-Based Authorization**: Hệ thống Backend phải chặn quyền truy cập ngay ở tầng Filter/Gateway nếu người dùng có vai trò không tương thích với Endpoint yêu cầu.
3.  **HTTPS Enforcement**: Thiết lập máy chủ web để từ chối các kết nối HTTP không an toàn và tự động chuyển hướng về cổng HTTPS bảo mật.
4.  **Password Hash**: Sử dụng thuật toán băm BCrypt với hệ số Salt (Strength) tối thiểu là 10. Tuyệt đối không lưu trữ mật khẩu dưới dạng văn bản thuần túy (Plaintext) hoặc mã hóa đảo ngược được.
5.  **Audit Log**: Hệ thống ghi nhận lại mọi hành vi chỉnh sửa điểm số hoặc can thiệp dữ liệu kèm thông tin IP, User ID thực hiện và thời gian cụ thể.

---

### 7.3 Quy tắc Kiểm tra Dữ liệu (Validation Rules)

*   **VR-001 (Liên kết Assignment - Submission)**: Một Submission gửi lên bắt buộc phải liên kết với một `Assignment` hợp lệ đang tồn tại trong hệ thống.
*   **VR-002 (Liên kết Assignment - Course)**: Mỗi `Assignment` bắt buộc phải được tạo trong phạm vi một `Course` cụ thể.
*   **VR-003 (Mối quan hệ Reviewer - Course)**: Reviewer được phân công chấm chéo bài làm bắt buộc phải là người dùng có `Enrollment` trạng thái `ACTIVE` trong chính `Course` chứa bài tập đó.
*   **VR-004 (Bảo mật Tác giả)**: Reviewer được phân công bắt buộc phải có mã tài khoản (`reviewerId`) khác với tác giả bài nộp (`studentId`) liên quan đến Submission.
*   **VR-005 (Tránh Trùng lặp Reviewer)**: Hệ thống không cho phép lưu hai bản ghi PeerReview có cùng một `reviewerId` cho cùng một `submissionId`.
*   **VR-006 (Thang điểm hợp lệ)**: Điểm số nhập bởi Reviewer phải là một số nguyên nằm trong đoạn $[0, 100]$.
*   **VR-007 (Kiểm soát Deadline)**: Hệ thống từ chối mọi yêu cầu gửi điểm số chấm chéo (`PeerReview`) nếu thời điểm gửi muộn hơn thời hạn đóng chấm bài của Assignment.

---

### 7.4 Danh mục Xử lý Lỗi (Error Handling)

Khi xảy ra các tình huống ngoại lệ hoặc dữ liệu không hợp lý, Backend phải phản hồi cấu trúc JSON thống nhất:
```json
{
  "timestamp": "2026-07-03T15:15:30Z",
  "status": 404,
  "error": "Not Found",
  "message": "Submission not found with ID: 125",
  "path": "/api/peer-reviews"
}
```

#### Bảng 7.4.1: Danh mục Mã lỗi và Mô tả chi tiết
| Mã lỗi API | HTTP Status | Mô tả nghiệp vụ | Nguyên nhân kích hoạt |
| :--- | :--- | :--- | :--- |
| **SUBMISSION_NOT_FOUND** | 404 Not Found | Không tìm thấy Submission. | Truy cập ID bài nộp không tồn tại trong DB. |
| **ASSIGNMENT_CLOSED** | 400 Bad Request | Bài tập đã quá hạn nộp. | Học viên cố gắng nộp bài sau `dueDate`. |
| **REVIEWER_INVALID** | 403 Forbidden | Reviewer không hợp lệ. | Cố tình chấm bài của chính mình hoặc không thuộc khóa học. |
| **DUPLICATE_REVIEW** | 409 Conflict | Đã tồn tại bài đánh giá. | Reviewer cố gắng gửi điểm lần thứ hai cho một bài nộp. |
| **UNAUTHORIZED** | 401 Unauthorized | Chưa xác thực. | Yêu cầu API không có JWT Token hoặc Token đã hết hạn. |
| **FORBIDDEN** | 403 Forbidden | Không có quyền truy cập. | Người dùng cố truy cập dữ liệu của người khác (ví dụ: Học viên xem bài của học viên khác). |
| **CONFLICT** | 409 Conflict | Tranh chấp dữ liệu. | Hai luồng xử lý đồng thời cố ghi điểm vào cùng một bản ghi. |
| **VALIDATION_ERROR** | 400 Bad Request | Lỗi kiểm tra dữ liệu đầu vào. | Gửi thiếu trường bắt buộc hoặc điểm chấm nằm ngoài khoảng 0-100. |

---

## CHƯƠNG 8: ĐỀ XUẤT MODULE API BACKEND (PROPOSED API MODULES)

Hệ thống E-Learning với tính năng Chấm bài chéo sẽ được tổ chức thành 11 Module API RESTful sau đây. Mỗi Module chịu trách nhiệm quản lý các Endpoint và logic nghiệp vụ liên quan:

1.  **Authentication API Module**:
    - `POST /api/auth/register`: Đăng ký tài khoản mới.
    - `POST /api/auth/login`: Đăng nhập hệ thống và nhận JWT Token.
2.  **User API Module**:
    - `GET /api/users/profile`: Lấy thông tin cá nhân hiện tại.
    - `PUT /api/users/profile`: Cập nhật thông tin cá nhân.
3.  **Course API Module**:
    - `GET /api/courses`: Lấy danh sách khóa học.
    - `POST /api/courses`: Giảng viên tạo khóa học mới.
    - `GET /api/courses/{id}`: Xem chi tiết khóa học.
4.  **Lesson API Module**:
    - `GET /api/courses/{courseId}/lessons`: Lấy danh sách bài học thuộc khóa học.
    - `POST /api/lessons`: Giảng viên tạo bài học mới.
5.  **Assignment API Module**:
    - `GET /api/courses/{courseId}/assignments`: Lấy danh sách bài tập của khóa học.
    - `POST /api/assignments`: Giảng viên tạo bài tập mới kèm deadline.
6.  **Submission API Module**:
    - `POST /api/assignments/{assignmentId}/submissions`: Học viên nộp bài làm (Tạo Submission dạng PENDING hoặc DRAFT).
    - `GET /api/submissions/{id}`: Lấy thông tin chi tiết bài nộp và trạng thái.
7.  **Peer Review API Module**:
    - `GET /api/peer-reviews/assigned`: Reviewer lấy danh sách các bài tập được phân công chấm chéo.
    - `POST /api/peer-reviews/{id}`: Gửi điểm số và feedback chấm chéo bài tập.
8.  **Enrollment API Module**:
    - `POST /api/courses/{courseId}/enroll`: Học viên đăng ký tham gia khóa học.
    - `GET /api/enrollments/my`: Học viên xem danh sách các khóa học đã đăng ký.
9.  **Progress API Module**:
    - `GET /api/courses/{courseId}/progress`: Học viên theo dõi tiến độ học tập và điểm số trung bình tích lũy.
10. **Notification API Module**:
    - `GET /api/notifications`: Người dùng lấy danh sách thông báo (phân công chấm chéo, công bố kết quả điểm).
11. **Admin API Module**:
    - `GET /api/admin/system-logs`: Admin xem nhật ký hoạt động hệ thống.
    - `POST /api/admin/scheduler/trigger`: Kích hoạt thủ công luồng phân công Reviewer.

---

## CHƯƠNG 9: SƠ ĐỒ TRẠNG THÁI SUBMISSION (SUBMISSION STATE DIAGRAM)

Trạng thái của một bài nộp (`Submission`) được luân chuyển tuần tự qua các trạng thái dựa trên tiến trình nộp bài, tiến trình phân công tự động của hệ thống, và tiến trình chấm điểm của hai Reviewer độc lập.

**Hình 9.1.1: Sơ đồ Trạng thái Submission (Submission State Diagram)**

<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 1000 300" width="100%" height="auto" style="background:#f8fafc; font-family:'Segoe UI',Helvetica,Arial,sans-serif;">
  <!-- Defs for markers and filters -->
  <defs>
    <filter id="shadow-state" x="-5%" y="-5%" width="110%" height="110%">
      <feDropShadow dx="1" dy="2" stdDeviation="3" flood-color="#475569" flood-opacity="0.15"/>
    </filter>
  </defs>

  <text x="500" y="30" text-anchor="middle" font-size="16" font-weight="bold" fill="#1e293b">SUBMISSION STATE TRANSITION DIAGRAM</text>

  <!-- Start state -->
  <circle cx="50" cy="150" r="12" fill="#0f172a" filter="url(#shadow-state)"/>

  <!-- DRAFT -->
  <g transform="translate(130, 115)" filter="url(#shadow-state)">
    <rect width="110" height="70" rx="8" fill="#f3f4f6" stroke="#4b5563" stroke-width="2"/>
    <text x="55" y="35" text-anchor="middle" font-size="12" font-weight="bold" fill="#1f2937">DRAFT</text>
    <text x="55" y="52" text-anchor="middle" font-size="9" fill="#4b5563">Học viên lưu nháp</text>
  </g>

  <!-- PENDING -->
  <g transform="translate(320, 115)" filter="url(#shadow-state)">
    <rect width="110" height="70" rx="8" fill="#fef3c7" stroke="#d97706" stroke-width="2"/>
    <text x="55" y="35" text-anchor="middle" font-size="12" font-weight="bold" fill="#b45309">PENDING</text>
    <text x="55" y="52" text-anchor="middle" font-size="9" fill="#b45309">Đã nộp, chờ phân công</text>
  </g>

  <!-- ASSIGNED -->
  <g transform="translate(510, 115)" filter="url(#shadow-state)">
    <rect width="110" height="70" rx="8" fill="#eff6ff" stroke="#3b82f6" stroke-width="2"/>
    <text x="55" y="35" text-anchor="middle" font-size="12" font-weight="bold" fill="#1d4ed8">ASSIGNED</text>
    <text x="55" y="52" text-anchor="middle" font-size="9" fill="#1d4ed8">Đã gán 2 Reviewer</text>
  </g>

  <!-- UNDER REVIEW -->
  <g transform="translate(700, 115)" filter="url(#shadow-state)">
    <rect width="120" height="70" rx="8" fill="#faf5ff" stroke="#8b5cf6" stroke-width="2"/>
    <text x="60" y="35" text-anchor="middle" font-size="12" font-weight="bold" fill="#6d28d9">UNDER_REVIEW</text>
    <text x="60" y="52" text-anchor="middle" font-size="9" fill="#6d28d9">1 Reviewer đã chấm</text>
  </g>

  <!-- COMPLETED -->
  <g transform="translate(870, 115)" filter="url(#shadow-state)">
    <rect width="110" height="70" rx="8" fill="#ecfdf5" stroke="#10b981" stroke-width="2"/>
    <text x="55" y="35" text-anchor="middle" font-size="12" font-weight="bold" fill="#047857">COMPLETED</text>
    <text x="55" y="52" text-anchor="middle" font-size="9" fill="#047857">Cả 2 đã chấm &amp; có điểm</text>
  </g>

  <!-- End State -->
  <g transform="translate(940, 240)">
    <circle cx="15" cy="15" r="12" fill="none" stroke="#0f172a" stroke-width="2"/>
    <circle cx="15" cy="15" r="6" fill="#0f172a"/>
  </g>

  <!-- Transitions -->
  <!-- Start -> Draft -->
  <line x1="62" y1="150" x2="130" y2="150" stroke="#475569" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="96" y="142" text-anchor="middle" font-size="9" fill="#475569">Lưu nháp</text>

  <!-- Start -> Pending -->
  <path d="M 50 162 L 50 220 L 375 220 L 375 185" fill="none" stroke="#475569" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="210" y="215" text-anchor="middle" font-size="9" fill="#475569">Nộp bài trực tiếp</text>

  <!-- Draft -> Pending -->
  <line x1="240" y1="150" x2="320" y2="150" stroke="#475569" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="280" y="142" text-anchor="middle" font-size="9" fill="#475569">Gửi nộp</text>

  <!-- Pending -> Assigned -->
  <line x1="430" y1="150" x2="510" y2="150" stroke="#475569" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="470" y="142" text-anchor="middle" font-size="9" fill="#475569">Phân Reviewer</text>

  <!-- Assigned -> Under Review -->
  <line x1="620" y1="150" x2="700" y2="150" stroke="#475569" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="660" y="142" text-anchor="middle" font-size="9" fill="#475569">Reviewer 1 chấm</text>

  <!-- Under Review -> Completed -->
  <line x1="820" y1="150" x2="870" y2="150" stroke="#475569" stroke-width="1.5" marker-end="url(#arrow)"/>
  <text x="845" y="142" text-anchor="middle" font-size="9" fill="#475569">Reviewer 2 chấm</text>

  <!-- Completed -> End -->
  <path d="M 925 185 L 925 210 L 950 210 L 950 238" fill="none" stroke="#475569" stroke-width="1.5" marker-end="url(#arrow)"/>
</svg>

---
*Tài liệu Đặc tả Yêu cầu Phần mềm cho Hệ thống E-Learning - Phân hệ Chấm điểm chéo (Peer Review) kết thúc tại đây.*
