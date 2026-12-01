package vn.edu.ute.phongkham.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import vn.edu.ute.phongkham.model.LichHen

class LichHenViewModel : ViewModel() {
    private val _dsLichHen = MutableLiveData<List<LichHen>>(emptyList())
    val dsLichHen: LiveData<List<LichHen>> get() = _dsLichHen

    fun themLichHen(lichHen: LichHen) {
        val hienTai = _dsLichHen.value.orEmpty().toMutableList()
        hienTai.add(lichHen)
        _dsLichHen.value = hienTai
    }

    fun capNhatDanhSach(danhSachMoi: List<LichHen>) {
        _dsLichHen.value = danhSachMoi
    }
}