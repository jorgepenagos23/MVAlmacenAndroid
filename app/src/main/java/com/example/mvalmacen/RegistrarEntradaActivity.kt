package com.example.mvalmacen

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.annotation.OptIn
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.example.mvalmacen.databinding.ActivityRegistrarEntradaBinding
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.common.InputImage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class RegistrarEntradaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistrarEntradaBinding
    private lateinit var cameraExecutor: ExecutorService
    private var isScanning = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistrarEntradaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSkuSelector()
        cameraExecutor = Executors.newSingleThreadExecutor()

        binding.btnScan.setOnClickListener {
            if (allPermissionsGranted()) {
                toggleCamera()
            } else {
                ActivityCompat.requestPermissions(
                    this, REQUIRED_PERMISSIONS, REQUEST_CODE_PERMISSIONS
                )
            }
        }

        binding.btnGuardar.setOnClickListener {
            guardarEntrada()
        }
    }

    private fun setupSkuSelector() {
        lifecycleScope.launch {
            val skus = withContext(Dispatchers.IO) {
                AppDatabase.getDatabase(this@RegistrarEntradaActivity).almacenDao().obtenerSkus()
            }
            val adapter = ArrayAdapter(this@RegistrarEntradaActivity, android.R.layout.simple_dropdown_item_1line, skus)
            binding.actvSku.setAdapter(adapter)
        }
    }

    private fun toggleCamera() {
        if (!isScanning) {
            binding.previewView.visibility = View.VISIBLE
            startCamera()
            isScanning = true
            binding.btnScan.text = "❌"
        } else {
            binding.previewView.visibility = View.GONE
            isScanning = false
            binding.btnScan.text = "📷"
        }
    }

    private fun startCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(this)

        cameraProviderFuture.addListener({
            val cameraProvider: ProcessCameraProvider = cameraProviderFuture.get()

            val preview = Preview.Builder().build().also {
                it.setSurfaceProvider(binding.previewView.surfaceProvider)
            }

            val imageAnalyzer = ImageAnalysis.Builder()
                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                .build()
                .also {
                    it.setAnalyzer(cameraExecutor) { imageProxy ->
                        processImageProxy(imageProxy)
                    }
                }

            val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA

            try {
                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(this, cameraSelector, preview, imageAnalyzer)
            } catch (exc: Exception) {
                Log.e("Scanner", "Error al iniciar cámara", exc)
            }

        }, ContextCompat.getMainExecutor(this))
    }

    @OptIn(ExperimentalGetImage::class)
    private fun processImageProxy(imageProxy: ImageProxy) {
        val mediaImage = imageProxy.image
        if (mediaImage != null) {
            val image = InputImage.fromMediaImage(mediaImage, imageProxy.imageInfo.rotationDegrees)
            val scanner = BarcodeScanning.getClient()

            scanner.process(image)
                .addOnSuccessListener { barcodes ->
                    for (barcode in barcodes) {
                        barcode.rawValue?.let { value ->
                            runOnUiThread {
                                binding.actvSku.setText(value)
                                binding.previewView.visibility = View.GONE
                                isScanning = false
                                binding.btnScan.text = "📷"
                                Toast.makeText(this, "Código detectado: $value", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }
                .addOnCompleteListener {
                    imageProxy.close()
                }
        }
    }

    private fun guardarEntrada() {
        val sku = binding.actvSku.text.toString()
        val cantText = binding.etCantPorTarima.text.toString()
        val numTarimasText = binding.etNumTarimas.text.toString()

        if (sku.isBlank() || cantText.isBlank() || numTarimasText.isBlank()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        val entrada = EntradaProducto(
            sku = sku,
            cantidadPorTarima = cantText.toInt(),
            numeroTarimas = numTarimasText.toInt()
        )

        lifecycleScope.launch {
            withContext(Dispatchers.IO) {
                AppDatabase.getDatabase(this@RegistrarEntradaActivity)
                    .almacenDao().insertarEntrada(entrada)
            }
            
            runOnUiThread {
                Toast.makeText(this@RegistrarEntradaActivity, "Entrada de $sku guardada con éxito", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    private fun allPermissionsGranted() = REQUIRED_PERMISSIONS.all {
        ContextCompat.checkSelfPermission(baseContext, it) == PackageManager.PERMISSION_GRANTED
    }

    override fun onDestroy() {
        super.onDestroy()
        cameraExecutor.shutdown()
    }

    companion object {
        private const val REQUEST_CODE_PERMISSIONS = 10
        private val REQUIRED_PERMISSIONS = arrayOf(Manifest.permission.CAMERA)
    }
}
