package uk.ac.greenwich.kyawmyohtay.contactdatabaseapp

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class AvatarSpinnerAdapter(
    private val context: Context,
    private val avatars: List<AvatarItem>
) : BaseAdapter() {

    data class AvatarItem(
        val name: String,
        val imageResId: Int
    )

    override fun getCount(): Int = avatars.size

    override fun getItem(position: Int): AvatarItem = avatars[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.spinner_item_avatar, parent, false)
        
        val avatar = getItem(position)
        val imageView = view.findViewById<ImageView>(R.id.imageAvatar)
        val textView = view.findViewById<TextView>(R.id.textAvatarName)
        
        imageView.setImageResource(avatar.imageResId)
        textView.text = avatar.name
        
        return view
    }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.spinner_dropdown_item_avatar, parent, false)
        
        val avatar = getItem(position)
        val imageView = view.findViewById<ImageView>(R.id.imageAvatar)
        val textView = view.findViewById<TextView>(R.id.textAvatarName)
        
        imageView.setImageResource(avatar.imageResId)
        textView.text = avatar.name
        
        return view
    }
}
