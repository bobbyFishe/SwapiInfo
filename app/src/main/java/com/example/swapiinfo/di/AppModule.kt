import androidx.room.Room
import com.example.swapiinfo.data.StarWarsRepositoryImpl
import com.example.swapiinfo.data.local.AppDatabase
import com.example.swapiinfo.data.remote.SwapiApi
import com.example.swapiinfo.domain.StarWarsRepository
import com.example.swapiinfo.domain.usecase.GetCategoriesUseCase
import com.example.swapiinfo.domain.usecase.GetFilmsUseCase
import com.example.swapiinfo.domain.usecase.GetPeopleUseCase
import com.example.swapiinfo.domain.usecase.GetPlanetUseCase
import com.example.swapiinfo.presentation.MainViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


val networkModule = module {
//    val client = okhttp3.OkHttpClient.Builder()
//        .connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
//        .readTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
//        .writeTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
//        .build()
    single {
        Retrofit.Builder()
            .baseUrl("https://swapi.info")
            //.client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SwapiApi::class.java)
    }
}

val databaseModule = module {
    single {
        Room.databaseBuilder(get(), AppDatabase::class.java, "swapi_db")
            .fallbackToDestructiveMigration()
            .build()
    }
    single { get<AppDatabase>().categoryDao() }
    single { get<AppDatabase>().filmDao() }
    single { get<AppDatabase>().peopleDao() }
    single { get<AppDatabase>().planetDao() }
}

val repositoryModule = module {
    single<StarWarsRepository> { StarWarsRepositoryImpl(get(), get(), get(), get(), get()) }
}

val domainModule = module {
    factory { GetCategoriesUseCase(get()) }
    factory { GetFilmsUseCase(get()) }
    factory { GetPeopleUseCase(get()) }
    factory { GetPlanetUseCase(get()) }
}

val viewModelModule = module {
    viewModel { MainViewModel(get(), get(), get(), get(), get()) }
}