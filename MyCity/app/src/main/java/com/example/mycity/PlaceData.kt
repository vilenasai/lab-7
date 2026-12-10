package com.example.mycity

enum class Category(val title: String, val icon: String) {
    Restaurants("Рестораны", "🍔"),
    Parks("Парки", "🌳"),
    Coffee("Кофейни", "☕"),
    Cinemas("Кинотеатры", "🎬"),
    Malls("ТЦ", "🛍️")
}

data class Place(
    val id: Int,
    val name: String,
    val description: String,
    val category: Category,
    val imageRes: Int
)

object PlaceData {
    val places = listOf(
        Place(1, "Итальянский дворик", "Паста, пицца и отличное вино. Уютная атмосфера.", Category.Restaurants, R.drawable.food),
        Place(2, "Мясо & Огонь", "Стейки на гриле и огромные бургеры.", Category.Restaurants, R.drawable.food2),
        Place(3, "Токио Суши", "Свежие роллы, суши и роллы с лососем.", Category.Restaurants, R.drawable.food3),
        Place(4, "Веганская кухня", "Полезная еда без мяса. Смузи и салаты.", Category.Restaurants, R.drawable.food4),

        Place(5, "Центральный парк", "Большое озеро, велодорожки и лавочки для отдыха.", Category.Parks, R.drawable.park),
        Place(6, "Парк Победы", "Тихое место с фонтанами и аллеей славы.", Category.Parks, R.drawable.park2),
        Place(7, "Ботанический сад", "Редкие растения, оранжерея и свежий воздух.", Category.Parks, R.drawable.park3),

        Place(8, "Кофе и Точка", "Лучший флэт-уайт в городе. Свежая обжарка.", Category.Coffee, R.drawable.coffee),
        Place(9, "Библиотека кофе", "Тихая кофейня с книгами и мягкими диванами.", Category.Coffee, R.drawable.coffee2),
        Place(10, "Сладкий боб", "Домашняя выпечка, круассаны и капучино.", Category.Coffee, R.drawable.coffee3),

        Place(11, "Синема Парк", "Большие залы, IMAX и попкорн с карамелью.", Category.Cinemas, R.drawable.cinema),
        Place(12, "Иллюзион", "Уютный кинотеатр с артхаусными фильмами.", Category.Cinemas, R.drawable.cinema2),
        Place(13, "Премьер", "Новые блокбастеры и удобные кресла.", Category.Cinemas, R.drawable.cinema3),

        Place(14, "Галерея", "Магазины одежды, фудкорт и кинотеатр.", Category.Malls, R.drawable.mall),
        Place(15, "Атриум", "Европейский шопинг-центр с фонтаном.", Category.Malls, R.drawable.mall2),
        Place(16, "Мега", "Большой ТЦ за городом. Много парковки.", Category.Malls, R.drawable.mall3)
    )
}