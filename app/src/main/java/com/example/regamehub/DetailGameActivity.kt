package com.example.regamehub

import Comment
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DetailGameActivity : AppCompatActivity() {

    private lateinit var imgGame: ImageView
    private lateinit var tvTitle: TextView
    private lateinit var tvGenre: TextView
    private lateinit var tvRating: TextView
    private lateinit var tvDescription: TextView
    private lateinit var rvComments: RecyclerView
    private lateinit var ratingBarComment: RatingBar  // Interaktif untuk komen
    private lateinit var etComment: EditText
    private lateinit var btnSubmitComment: Button
    private lateinit var btnBack: Button

    private val comments = mutableListOf<Comment>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_game)

        // Init views
        imgGame = findViewById(R.id.imgDetailGame)
        tvTitle = findViewById(R.id.tvDetailTitle)
        tvGenre = findViewById(R.id.tvDetailGenre)
        tvRating = findViewById(R.id.tvDetailRating)
        tvDescription = findViewById(R.id.tvDetailDescription)
        rvComments = findViewById(R.id.rvComments)
        ratingBarComment = findViewById(R.id.ratingBarComment)  // ← Penting! Ini yang bikin bisa geser
        etComment = findViewById(R.id.etComment)
        btnSubmitComment = findViewById(R.id.btnSubmitComment)
        btnBack = findViewById(R.id.btnBackDetail)

        // Ambil semua data dari dashboard (termasuk description)
        val title = intent.getStringExtra("GAME_TITLE") ?: "Unknown"
        val genre = intent.getStringExtra("GAME_GENRE") ?: "Unknown"
        val ratingText = intent.getStringExtra("GAME_RATING_TEXT") ?: "⭐⭐⭐⭐☆"
        val description = intent.getStringExtra("GAME_DESCRIPTION") ?: "Deskripsi tidak ada"
        val imageRes = intent.getIntExtra("GAME_IMAGE", R.drawable.logo_regamehub)

        // Tampilkan data game (sama persis seperti dashboard)
        tvTitle.text = title
        tvGenre.text = genre
        tvRating.text = ratingText
        tvDescription.text = description  // ← Sekarang deskripsi panjang dari dashboard muncul!
        imgGame.setImageResource(imageRes)

        // Setup RecyclerView komentar
        rvComments.layoutManager = LinearLayoutManager(this)
        rvComments.adapter = CommentAdapter(comments)

        // Dummy komentar awal
        loadDummyComments(title)

        // RatingBar untuk komen: INTERAKTIF (bisa digeser)
        ratingBarComment.rating = 0f
        ratingBarComment.stepSize = 0.5f
        ratingBarComment.numStars = 5

        // Tombol submit komentar
        btnSubmitComment.setOnClickListener {
            val rating = ratingBarComment.rating
            val text = etComment.text.toString().trim()
            if (text.isNotEmpty()) {
                comments.add(Comment("Kamu", text, rating))
                rvComments.adapter?.notifyDataSetChanged()
                rvComments.scrollToPosition(comments.size - 1)
                etComment.text.clear()
                ratingBarComment.rating = 0f
                Toast.makeText(this, "Komentar dikirim! Rating: $rating ⭐", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Isi komentar dulu!", Toast.LENGTH_SHORT).show()
            }
        }

        // Tombol kembali
        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun loadDummyComments(title: String) {
        comments.clear()
        when (title) {
            "The Witcher 3: Wild Hunt" -> {
                comments.add(Comment("GamerPro69", "Cerita emosional banget, Ciri quest bikin nangis!", 5f))
                comments.add(Comment("MonsterHunter", "Combat addicting, tapi horse control agak aneh", 4.5f))
                comments.add(Comment("YenneferFan", "Romansa dengan Yennefer bikin hati meleleh. Best RPG ever!", 5f))
            }
            "Elden Ring" -> {
                comments.add(Comment("SoulsVeteran", "Boss fight terbaik, Malenia gila! Waterfowl Dance trauma abadi.", 5f))
                comments.add(Comment("NoobSlayer", "Susah banget awalnya, tapi pas menang rasanya puas luar biasa.", 4.8f))
                comments.add(Comment("LoreMaster", "Lore-nya dalam banget, dunia terasa hidup meski susah.", 4.9f))
            }
            "Baldur's Gate 3" -> {
                comments.add(Comment("DnDFanatic", "RPG turn-based terbaik! Dialog bercabang gila.", 5f))
                comments.add(Comment("TacticianPro", "Combatnya super taktis, freedomnya gak ada duanya.", 4.9f))
                comments.add(Comment("ShadowheartLover", "Companion-nya semua punya story mendalam.", 5f))
            }
            "Red Dead Redemption 2" -> {
                comments.add(Comment("CowboyKing", "Dunia paling hidup pernah dibuat. Arthur story-nya bikin nangis.", 5f))
                comments.add(Comment("WesternLover", "Detailnya gila: hunting, poker, NPC punya jadwal.", 4.9f))
                comments.add(Comment("OutlawFan", "Cerita tentang akhir era outlaw emosional abis.", 5f))
            }
            "Cyberpunk 2077" -> {
                comments.add(Comment("NeonRunner", "Setelah update, Night City jadi hidup banget.", 4.7f))
                comments.add(Comment("HackerKid", "Hacking & combat mantap, cerita V mendalam.", 4.6f))
                comments.add(Comment("KeplerFan", "Visual & musiknya gila, romansa sama Panam best.", 4.8f))
            }
            "Disco Elysium" -> {
                comments.add(Comment("PhilosophyNerd", "Writing paling dalam di industri game.", 5f))
                comments.add(Comment("NoCombatGang", "RPG tanpa combat tapi skill check dialognya ketagihan.", 4.9f))
                comments.add(Comment("ArtLover", "Art style & voice acting top tier.", 5f))
            }
            "Hades" -> {
                comments.add(Comment("RoguelikeFan", "Roguelike action paling addicting.", 5f))
                comments.add(Comment("ZagreusMain", "Combat cepat, musik Supergiant gila.", 4.8f))
                comments.add(Comment("GodMode", "Relationship system bikin nyaman main berulang.", 5f))
            }
            "Portal 2" -> {
                comments.add(Comment("PuzzleGod", "Puzzle genius Valve, portal gun ikonik.", 5f))
                comments.add(Comment("GLaDOSFan", "Writing lucu & cerdas, Wheatley bikin ngakak.", 4.9f))
                comments.add(Comment("CoopBuddy", "Co-op mode super fun.", 5f))
            }
            "Half-Life 2" -> {
                comments.add(Comment("FPSLegend", "FPS klasik timeless, physics gun revolusioner.", 5f))
                comments.add(Comment("GordonSilent", "Cerita sci-fi mendalam tanpa dialog player.", 4.9f))
                comments.add(Comment("VRModder", "Masih dimainin di VR mod 2026.", 5f))
            }
            "God of War (2018)" -> {
                comments.add(Comment("KratosFan", "Cerita ayah-anak Kratos & Atreus emosional abis.", 5f))
                comments.add(Comment("AxeMaster", "Combat axe Leviathan brutal & satisfying.", 4.8f))
                comments.add(Comment("RagnarokWaiter", "PC port mantap, sequel Ragnarok epik.", 5f))
            }
        }
        rvComments.adapter?.notifyDataSetChanged()
    }
}
