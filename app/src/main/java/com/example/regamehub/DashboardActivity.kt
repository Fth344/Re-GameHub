package com.example.regamehub

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.textfield.TextInputEditText
import android.widget.TextView

class DashboardActivity : AppCompatActivity() {

    private lateinit var gameList: List<GameModel>
    private lateinit var rvFeatured: RecyclerView
    private lateinit var rvGames: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val tvWelcome = findViewById<TextView>(R.id.tvWelcome) // <<< INI
        val username = Prefs.getUsername(this)
        tvWelcome.text = "Welcome back, $username! 🎮"

        // Data 10 game
        val gameList = listOf(
            GameModel(
                title = "The Witcher 3: Wild Hunt",
                genre = "Open World RPG",
                rating = "⭐⭐⭐⭐⭐ (4.8/5)",
                imageRes = R.drawable.thewitcher,
                description = "The Witcher 3 adalah open-world RPG masterpiece dari CD Projekt RED. Kamu main sebagai Geralt of Rivia, monster hunter yang mencari Ciri di dunia luas penuh monster, politik, dan pilihan moral. Cerita utama emosional, side quest sering lebih bagus dari main quest, combat tactical dengan sihir & pedang. Dunia hidup, cuaca dinamis, dan DLC Blood and Wine jadi standar baru. Di 2026 masih jadi benchmark RPG dengan next-gen update."
            ),
            GameModel(
                title = "Elden Ring",
                genre = "Action RPG / Soulslike",
                rating = "⭐⭐⭐⭐⭐ (4.7/5)",
                imageRes = R.drawable.eldenring,
                description = "Kolaborasi FromSoftware & George R.R. Martin. Dunia open-world Lands Between penuh misteri, boss brutal, dan lore tersembunyi. Eksplorasi bebas, build variety (magic/melee), dan rasa pencapaian tinggi saat kalahkan boss seperti Malenia. DLC Shadow of the Erdtree tambah konten baru. Salah satu game tersulit tapi paling rewarding sepanjang masa."
            ),
            GameModel(
                title = "Baldur's Gate 3",
                genre = "Turn-based RPG",
                rating = "⭐⭐⭐⭐⭐ (4.9/5)",
                imageRes = R.drawable.baldurgate,
                description = "Adaptasi sempurna D&D 5e dari Larian Studios. Buat karakter custom, kumpulkan party, lawan ancaman mind flayer. Sistem dice roll, dialog bercabang gila, romansa mendalam, dan freedom total (bisa bunuh NPC penting). Writing, voice acting, dan replayability luar biasa. GOTY 2023, masih juara di 2026."
            ),
            GameModel(
                title = "Red Dead Redemption 2",
                genre = "Open World Adventure",
                rating = "⭐⭐⭐⭐⭐ (4.8/5)",
                imageRes = R.drawable.reddead,
                description = "Prekuel Wild West dari Rockstar. Main sebagai Arthur Morgan di geng yang mulai runtuh. Dunia paling detail: NPC punya jadwal, hewan realistis, cuaca dinamis. Cerita tentang loyalitas & akhir era outlaw, emosional banget. Detail hunting, poker, camp life tak tertandingi."
            ),
            GameModel(
                title = "Cyberpunk 2077",
                genre = "Cyberpunk RPG",
                rating = "⭐⭐⭐⭐ (4/5)",
                imageRes = R.drawable.cyber,
                description = "Setelah update besar dan Phantom Liberty DLC, Cyberpunk 2077 jadi salah satu RPG open-world terbaik. Night City hidup dengan neon, cyberware, dan cerita mendalam tentang identitas & korporasi. Combat first/third person, driving, hacking, dan romansa. Di 2026 sudah diakui sebagai comeback story terhebat."
            ),
            GameModel(
                title = "Disco Elysium",
                genre = "Narrative RPG",
                rating = "⭐⭐⭐⭐ (4.1/5)",
                imageRes = R.drawable.disco,
                description = "RPG naratif tanpa combat tradisional, fokus pada dialog, pikiran karakter, dan skill check. Kamu detektif amnesia dengan suara-suara dalam kepala yang bantu atau ganggu. Writing paling mendalam di industri, politik, filsafat, dan psikologi. Final Cut tambah voice acting full. Masih jadi standar storytelling di 2026."
            ),
            GameModel(
                title = "Hades",
                genre = "Roguelike Action",
                rating = "⭐⭐⭐⭐⭐ (4.7/5)",
                imageRes = R.drawable.hades,
                description = "Roguelike action dari Supergiant Games. Kamu Zagreus, anak Hades, yang coba kabur dari Underworld. Combat cepat, upgrade beragam, dan cerita yang berkembang setiap run. Musik, voice acting, dan art style luar biasa. Hades 2 Early Access di 2026 tambah konten baru, tapi Hades 1 masih legenda."
            ),
            GameModel(
                title = "Portal 2",
                genre = "Puzzle Platformer",
                rating = "⭐⭐⭐⭐⭐ (4.8/5)",
                imageRes = R.drawable.portal,
                description = "Puzzle genius dari Valve. Main sebagai Chell dengan portal gun, lawan GLaDOS dan Wheatley di Aperture Science. Co-op mode dengan robot, writing lucu & cerdas, physics puzzle inovatif. Masih jadi game puzzle terbaik sepanjang masa, bahkan di 2026."
            ),
            GameModel(
                title = "Half-Life 2",
                genre = "FPS Classic",
                rating = "⭐⭐⭐⭐⭐ (4.9/5)",
                imageRes = R.drawable.half,
                description = "FPS revolusioner dari Valve. Main sebagai Gordon Freeman di City 17 yang dikuasai Combine. Physics gun, AI companion (Alyx), dan cerita sci-fi mendalam. Masih relevan di 2026 dengan VR mod dan remaster community. Standar storytelling & gameplay FPS."
            ),
            GameModel(
                title = "God of War (2018)",
                genre = "Action-Adventure",
                rating = "⭐⭐⭐⭐⭐½ (4.8/5)",
                imageRes = R.drawable.god,
                description = "Reboot God of War dari Santa Monica Studio. Kratos dan anaknya Atreus di dunia Norse, cerita ayah-anak emosional, combat brutal dengan axe Leviathan. Dunia semi-open, puzzle, dan side quest mendalam. Di 2026 masih jadi salah satu action-adventure terbaik dengan PC port dan sequel Ragnarok."
            )
        )

        rvFeatured = findViewById(R.id.rvFeatured)
        rvFeatured.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvFeatured.adapter = GameAdapter(this, gameList.take(5))

        rvGames = findViewById(R.id.rvGames)
        rvGames.layoutManager = GridLayoutManager(this, 2)
        rvGames.adapter = GameAdapter(this, gameList)
        rvGames.isNestedScrollingEnabled = false

        // Search bar filter real-time
        val etSearch: TextInputEditText = findViewById(R.id.etSearch)
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().trim().lowercase()
                val filtered = if (query.isEmpty()) gameList else gameList.filter {
                    it.title.lowercase().contains(query) || it.genre.lowercase().contains(query)
                }
                (rvFeatured.adapter as GameAdapter).updateData(filtered.take(5))
                (rvGames.adapter as GameAdapter).updateData(filtered)
            }
        })

        // Bottom Navigation
        val bottomNavigation: BottomNavigationView = findViewById(R.id.bottom_navigation)
        bottomNavigation.selectedItemId = R.id.nav_home

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_add -> {
                    startActivity(Intent(this, AddFriendActivity::class.java))
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}