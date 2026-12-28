package id.grizly.app

import android.app.Activity
import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var status: TextView
    private val admin by lazy { ComponentName(this, GrizlyAdminReceiver::class.java) }
    private val dpm by lazy { getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 48, 36, 36)
        }
        fun button(label: String, action: () -> Unit) {
            layout.addView(Button(this).apply { text = label; setOnClickListener { action() } })
        }
        layout.addView(TextView(this).apply {
            text = "GRIZLY"
            textSize = 32f
            setPadding(0, 0, 0, 12)
        })
        layout.addView(TextView(this).apply {
            text = "Pengelola Profil Kerja Android"
            textSize = 16f
            setPadding(0, 0, 0, 20)
        })
        status = TextView(this).apply {
            text = "Buat profil kerja untuk memisahkan aplikasi dan data."
            textSize = 14f
            setPadding(0, 12, 0, 20)
        }
        layout.addView(status)
        button("Buat / Siapkan Profil Kerja") { provisionProfile() }
        button("Tambahkan WhatsApp Business") {
            installIntoWorkProfile("com.whatsapp.w4b", "WhatsApp Business")
        }
        button("Tambahkan WhatsApp Messenger") {
            installIntoWorkProfile("com.whatsapp", "WhatsApp Messenger")
        }
        button("Tambahkan Facebook Messenger") {
            installIntoWorkProfile("com.facebook.orca", "Facebook Messenger")
        }
        setContentView(layout)
    }

    private fun provisionProfile() {
        if (!packageManager.hasSystemFeature("android.software.managed_users")) {
            status.text = "Perangkat ini tidak mendukung Work Profile."
            return
        }
        if (dpm.isProfileOwnerApp(packageName)) {
            status.text = "GRIZLY sudah menjadi pengelola Profil Kerja."
            return
        }
        val intent = Intent(DevicePolicyManager.ACTION_PROVISION_MANAGED_PROFILE).apply {
            putExtra(
                DevicePolicyManager.EXTRA_PROVISIONING_DEVICE_ADMIN_COMPONENT_NAME,
                admin
            )
        }
        try {
            startActivityForResult(intent, 100)
            status.text = "Ikuti petunjuk Android untuk membuat Profil Kerja."
        } catch (_: Exception) {
            status.text = "Pembuatan profil kerja tidak tersedia pada perangkat ini."
        }
    }

    private fun installIntoWorkProfile(packageId: String, displayName: String) {
        if (!dpm.isProfileOwnerApp(packageName)) {
            status.text = "Buat Profil Kerja terlebih dahulu. GRIZLY harus menjadi pengelolanya."
            return
        }
        try {
            val installed = dpm.installExistingPackage(admin, packageId)
            status.text = if (installed) {
                "$displayName berhasil ditambahkan ke Profil Kerja."
            } else {
                "$displayName belum tersedia untuk dipasang. Pastikan aplikasi sudah terpasang di perangkat utama."
            }
        } catch (e: Exception) {
            status.text = "Tidak dapat menambahkan $displayName: ${e.message ?: "akses ditolak"}"
        }
    }
}
