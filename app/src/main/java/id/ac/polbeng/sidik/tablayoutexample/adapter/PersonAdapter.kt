package id.ac.polbeng.sidik.tablayoutexample.adapter
import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import id.ac.polbeng.sidik.tablayoutexample.databinding.ItemPersonBinding
import id.ac.polbeng.sidik.tablayoutexample.model.Person

class PersonAdapter(
    private val listPerson: List<Person>
) : RecyclerView.Adapter<PersonAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemPersonBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val binding = ItemPersonBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val person = listPerson[position]

        holder.binding.tvName.text =
            "${person.firstname} ${person.lastname}"

        holder.binding.tvEmail.text = person.email

        holder.binding.tvPhone.text = person.phone

        holder.binding.tvGender.text = person.gender
        Glide.with(holder.itemView.context)
            .load("https://api.dicebear.com/7.x/adventurer/png?seed=${person.firstname}")
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_delete)
            .into(holder.binding.imgPhoto)

        // Klik item tampil detail address
        holder.itemView.setOnClickListener {

            val address = person.address

            AlertDialog.Builder(holder.itemView.context)
                .setTitle("Detail Address")
                .setMessage(
                    """
                    Street : ${address.street}
                    
                    City : ${address.city}
                    
                    Country : ${address.country}
                    
                    Zipcode : ${address.zipcode}
                    """.trimIndent()
                )
                .setPositiveButton("OK", null)
                .show()
        }
    }

    override fun getItemCount(): Int {
        return listPerson.size
    }
}