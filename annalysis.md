# Báo cáo phân tích và Thiết kế giải pháp

## 1. Xác định Input/Output
- **Input:**
  - Biến `withdrawAmount` (kiểu dữ liệu: `Long` hoặc `BigDecimal` - ở đây chọn `Long` cho đơn giản).
  - **Bẫy dữ liệu cần chặn:**
    - `null`
    - Giá trị âm (ví dụ: -50.000)
    - Giá trị không chia hết cho 10.000 (ví dụ: 55.000)
    - Giá trị quá nhỏ (ví dụ: 20.000)
- **Output:**
  - `true`: Nếu thỏa mãn tất cả điều kiện.
  - `false` + ErrorMessage: Nếu vi phạm bất kỳ điều kiện nào.

## 2. Đề xuất phương án
- Sử dụng Custom Constraint Annotation của Bean Validation (JSR 380).
  - **Annotation:** `@MultipleOfTenThousand`
  - **Validator:** `MultipleOfTenThousandValidator`

## 3. Sơ đồ các bước kiểm tra (Logic Flow)
1. **Bắt đầu**
2. **Kiểm tra null:**
   - Nếu giá trị là `null`, trả về `true`. (Lý do: Để `@NotNull` đảm nhiệm việc báo lỗi trống, giúp tách biệt trách nhiệm)
3. **Kiểm tra tối thiểu:**
   - Nếu giá trị `< 50.000`, trả về `false`.
4. **Kiểm tra bội số:**
   - Lấy giá trị `% 10.000`. Nếu số dư khác 0, trả về `false`.
5. **Kết thúc:**
   - Trả về `true`.
