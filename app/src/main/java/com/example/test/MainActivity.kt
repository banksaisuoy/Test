package com.example.test

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class Feature(val title: String, val description: String)

class FeatureAdapter(private val features: List<Feature>, private val onClick: (Feature) -> Unit) : RecyclerView.Adapter<FeatureAdapter.FeatureViewHolder>() {

    class FeatureViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.featureTitle)
        val description: TextView = view.findViewById(R.id.featureDescription)
        val actionButton: Button = view.findViewById(R.id.actionButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FeatureViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_feature, parent, false)
        return FeatureViewHolder(view)
    }

    override fun onBindViewHolder(holder: FeatureViewHolder, position: Int) {
        val feature = features[position]
        holder.title.text = feature.title
        holder.description.text = feature.description
        holder.actionButton.setOnClickListener {
            onClick(feature)
        }
    }

    override fun getItemCount() = features.size
}

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val features = listOf(
            Feature("Advanced Analytics", "Gain deep insights into your workflow with our AI-powered analytics engine."),
            Feature("Unlimited Cloud Storage", "Store all your magnificent designs in the cloud without limits."),
            Feature("Custom Branding", "Apply your own branding and domains to all generated content."),
            Feature("24/7 Priority Support", "Get direct access to our engineering team anytime you need help.")
        )

        val adapter = FeatureAdapter(features) { feature ->
            Toast.makeText(this, "${feature.title} Activated!", Toast.LENGTH_SHORT).show()
        }
        recyclerView.adapter = adapter
    }
}
