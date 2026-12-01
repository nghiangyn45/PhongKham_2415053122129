package vn.edu.ute.phongkham.data

import vn.edu.ute.phongkham.model.BacSi

object DuLieuMau {
    val dsBacSi: List<BacSi> = listOf(
        BacSi(
            ma = "BS129",
            hoTen = "Nguyễn Văn An",
            chuyenKhoa = "Nội tổng quát",
            phiKham = 200000L,
            dsKhungGio = listOf("08:00", "08:30", "09:00", "09:30"),
            hocVi = "CKI.BS"
        ),
        BacSi(
            ma = "BS130",
            hoTen = "Trần Thị Bình",
            chuyenKhoa = "Nhi khoa",
            phiKham = 180000L,
            dsKhungGio = listOf("08:00", "09:00", "10:00", "14:00"),
            hocVi = "ThS.BS"
        ),
        BacSi(
            ma = "BS131",
            hoTen = "Lê Minh Châu",
            chuyenKhoa = "Tim mạch",
            phiKham = 350000L,
            dsKhungGio = listOf("08:30", "09:30", "10:30", "15:00"),
            hocVi = "TS.BS"
        ),
        BacSi(
            ma = "BS132",
            hoTen = "Phạm Quốc Dũng",
            chuyenKhoa = "Da liễu",
            phiKham = 250000L,
            dsKhungGio = listOf("09:00", "10:00", "11:00", "16:00"),
            hocVi = "ThS.BS"
        )
    )
}