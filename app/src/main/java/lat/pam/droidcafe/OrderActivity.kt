package lat.pam.droidcafe

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// 1. Tambahkan implementasi listener untuk Spinner
class OrderActivity : AppCompatActivity(), AdapterView.OnItemSelectedListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        // --- TAMBAHAN KODE UNTUK SPINNER ---

        // 2. Inisialisasi Spinner dari layout
        val spinner: Spinner = findViewById(R.id.city_spinner)
        // 3. Set listener (this) untuk Spinner
        spinner.onItemSelectedListener = this

        // 4. Buat ArrayAdapter menggunakan array string dan layout spinner default
        ArrayAdapter.createFromResource(
            this,
            R.array.cities_array, // Ambil array dari strings.xml
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            // 5. Tentukan layout yang digunakan saat daftar pilihan muncul
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            // 6. Terapkan adapter ke spinner
            spinner.adapter = adapter
        }
        // --- AKHIR KODE TAMBAHAN ---
    }

    // Fungsi ini sudah benar (dari Modul 2)
    fun onRadioButtonClicked(view: View) {
        if (view is RadioButton) {
            val checked = view.isChecked
            when (view.getId()) {
                R.id.sameday -> if (checked)
                    displayToast(getString(R.string.same_day_messenger_service))
                R.id.nextday -> if (checked)
                    displayToast(getString(R.string.next_day_ground_delivery))
                R.id.pickup -> if (checked)
                    displayToast(getString(R.string.pick_up))
            }
        }
    }

    // Fungsi ini sudah benar (dari Modul 2)
    private fun displayToast(message: String) {
        Toast.makeText(
            applicationContext, message,
            Toast.LENGTH_SHORT
        ).show()
    }

    // --- TAMBAHAN DUA FUNGSI UNTUK SPINNER LISTENER ---

    // 7. Fungsi ini dipanggil saat item baru dipilih
    override fun onItemSelected(parent: AdapterView<*>, view: View?, pos: Int, id: Long) {
        // Ambil item yang dipilih
        val item = parent.getItemAtPosition(pos).toString()
        // Tampilkan Toast
        displayToast("Kota yang dipilih: $item")
    }

    // 8. Fungsi ini dipanggil saat tidak ada item yang dipilih
    override fun onNothingSelected(parent: AdapterView<*>) {
        // Tidak perlu melakukan apa-apa
    }
}