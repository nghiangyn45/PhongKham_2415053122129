package vn.edu.ute.phongkham.model

import java.io.Serializable

data class BacSi(
    val ma: String,
    val hoTen: String,
    val chuyenKhoa: String,
    val phiKham: Long,
    val dsKhungGio: List<String>,
    val hocVi: String = "ThS.BS"
) : Serializable