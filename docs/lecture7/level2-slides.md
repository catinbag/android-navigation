# Лекция 7. Навигация между фрагментами

Уровень 2. Информация для слайдов.

Этапы и минуты взяты из [плана](level1-plan.md). Основной маршрут занимает 90 минут. Кадры с меткой `R` дают 45 минут запаса. Порядок вставки и сокращения задан в плане.

Кадр — часть показа в режиме этапа. На этапе 3 показывайте код в Android Studio. На этапе 5 разберите стек по схеме и покажите настройку хоста в макете. Пометки «Демо» и источники — заметки лектора. Пути к ресурсам и манифесту указаны от `src/main` модуля. Метка `[СТРОКИ]` указывает, где сверить файл и подставить номера строк после подготовки кода.

## Этап 0. Связь с лекцией 6 (10 мин)

### 0.1. Навигация между фрагментами (1 мин)

```text
Список фильмов ── выбор фильма ──► Детали
Список фильмов ◄──── «Назад» ───── Детали
```

### 0.2. Переход из лекции 6 (3 мин)

Activity передаёт ID фильма в `newInstance(movieId)`. `FragmentManager` выполняет транзакцию. «Назад» откатывает её.

**Демо** — `fr-transactions`. Выключите режимы ошибок. Если включали режим дубля, уберите задачу из списка недавних и запустите модуль снова. Откройте фильм и вернитесь. В `MainActivity.java`, `showDetails()` (стр. 39–48) покажите `newInstance(movieId)`, `replace()` и `addToBackStack()`.

### 0.3. Поворот при ручной навигации (2 мин)

`FragmentManager` восстанавливает фрагменты. Если Activity повторит стартовый `add()`, появится второй список. Условие `savedInstanceState == null` защищает от повторного добавления.

### 0.4. Тот же переход с Navigation (4 мин)

Граф задаёт стартовый экран и действие «список → детали». Код вызывает действие при выборе фильма.

**Демо** — готовый `nav-basic`. Откройте тот же фильм и вернитесь. В `res/navigation/movies_nav.xml` `[СТРОКИ]` покажите действие из списка.

## Этап 1. Роли Navigation (10 мин)

### 1.1. Граф, хост и контроллер (3 мин)

| Часть | Задача |
|---|---|
| Граф | Задаёт экраны, стартовый экран и действия. В графе можно объявить аргументы и ссылки |
| `NavHostFragment` | Размещает фрагмент текущего экрана |
| `NavController` | Обрабатывает команды навигации и ведёт стек экранов |

### 1.2. Как появляется экран (4 мин)

```text
Размещение: Activity → NavHostFragment → фрагмент экрана

Переход:    navigate() → NavController → FragmentNavigator
                               ↑                    │
                           XML-граф                 ▼
                                         дочерний FragmentManager хоста
```

Стартовый экран задаёт граф. При переходе между фрагментами Navigation выполняет транзакции через `FragmentManager`. Жизненный цикл фрагмента и его View действует как в лекции 6.

### 1.3. Что настраивает разработчик (3 мин)

- Для фрагментов нужны зависимость `androidx.navigation:navigation-fragment`, хост и граф.
- Свяжите ID действий в Java с ID в графе.
- По аргументу `movieId` экран деталей получает данные из репозитория.
- `NavigationUI` из `androidx.navigation:navigation-ui` связывает верхнюю панель и меню с контроллером.

[Подключение Navigation](https://developer.android.com/guide/navigation), [FragmentNavigator](https://developer.android.com/reference/androidx/navigation/fragment/FragmentNavigator), [NavigationUI](https://developer.android.com/guide/navigation/integrations/ui)

## Этап 2. XML-граф (10 мин)

### 2.1. Стартовый экран и действие (3 мин)

```text
Старт → Список ── action_list_to_details ──► Детали
```

`<fragment>` объявляет экран. `<action>` внутри списка задаёт переход из списка. `app:destination` ссылается на ID экрана деталей.

### 2.2. Граф «Фильмов» (4 мин)

`nav-basic/res/navigation/movies_nav.xml` `[СТРОКИ]`.

```xml
<navigation xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@+id/movies_nav"
    app:startDestination="@id/movie_list">
    <fragment
        android:id="@+id/movie_list"
        android:name="org.demo.fragments.navbasic.MovieListFragment">
        <action
            android:id="@+id/action_list_to_details"
            app:destination="@id/movie_details" />
    </fragment>
    <fragment
        android:id="@+id/movie_details"
        android:name="org.demo.fragments.navbasic.MovieDetailsFragment" />
</navigation>
```

### 2.3. Граф в редакторе (3 мин)

**Демо** — `nav-basic`, заготовка XML. Укажите стартовый экран. Выберите стрелку от списка к деталям и найдите её ID в XML.

[Действия в XML-графе](https://developer.android.com/guide/navigation/design/actions)

## Этап 3. Хост и переход (12 мин)

### 3.1. Хост в макете Activity (4 мин)

`android:name` задаёт класс хоста. `app:navGraph` подключает граф. Activity загружает макет через `setContentView()`.

`nav-basic/res/layout/activity_main.xml` `[СТРОКИ]`.

```xml
<androidx.fragment.app.FragmentContainerView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@+id/nav_host"
    android:name="androidx.navigation.fragment.NavHostFragment"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    app:defaultNavHost="true"
    app:navGraph="@navigation/movies_nav" />
```

### 3.2. Переход по ID действия (4 мин)

В обработчике выбора фильма получите контроллер своего хоста. Передайте ID действия в `navigate()`.

`nav-basic`, `MovieListFragment.java`, обработчик выбора фильма `[СТРОКИ]`.

```java
NavController navController = NavHostFragment.findNavController(this);
navController.navigate(R.id.action_list_to_details);
```

### 3.3. Первый переход (4 мин)

**Демо** — список открывается при запуске. Выберите фильм. Откроется заготовка деталей с общим заголовком. На следующем этапе заголовок будет зависеть от фильма.

[NavHostFragment](https://developer.android.com/reference/androidx/navigation/fragment/NavHostFragment), [Переход по ID](https://developer.android.com/guide/navigation/use-graph/navigate)

## Этап 4. Аргумент `movieId` (12 мин)

### 4.1. Аргумент экрана деталей (3 мин)

Передайте ID фильма. Данные фильма хранит репозиторий. Имя аргумента — `movieId`, тип — `long`. Значение обязательно для этого экрана.

`nav-basic/res/navigation/movies_nav.xml`, внутри `movie_details` `[СТРОКИ]`.

```xml
<argument
    android:name="movieId"
    app:argType="long" />
```

### 4.2. Передать ID в Java (3 мин)

`nav-basic`, `MovieListFragment.java`, обработчик выбора фильма `[СТРОКИ]`. `movieId` приходит из строки списка.

```java
Bundle args = new Bundle();
args.putLong("movieId", movieId);
NavHostFragment.findNavController(this)
        .navigate(R.id.action_list_to_details, args);
```

### 4.3. Прочитать ID и найти фильм (3 мин)

`nav-basic`, `MovieDetailsFragment.java`, чтение аргумента и поиск в `core` `[СТРОКИ]`.

```java
long movieId = requireArguments().getLong("movieId");
Movie movie = Movies.find(movieId);
```

Фрагмент показывает название найденного фильма. Обработку неизвестного ID разберём на этапе 6.

### 4.4. Два фильма (3 мин)

**Демо** — откройте первый фильм. Вернитесь в список и откройте второй. Сверьте оба заголовка со списком.

[Аргументы и `Bundle`](https://developer.android.com/guide/navigation/use-graph/pass-data)

### 4.R1.1. Safe Args (2 мин)

Плагин `androidx.navigation.safeargs` генерирует Java-классы из графа. `Directions` задаёт действие и принимает `long`. `Args` читает аргументы экрана.

### 4.R1.2. Тот же фильм через Safe Args (3 мин)

`nav-basic`, заготовка Safe Args. `MovieListFragment.java` и `MovieDetailsFragment.java` `[СТРОКИ]`.

```java
NavDirections action =
        MovieListFragmentDirections.actionListToDetails(movieId);
NavHostFragment.findNavController(this).navigate(action);
```

```java
long movieId = MovieDetailsFragmentArgs
        .fromBundle(requireArguments()).getMovieId();
```

**Демо** — откройте фильм и сверьте заголовок со списком. После показа откройте основную заготовку для этапа 5.

[Safe Args](https://developer.android.com/guide/navigation/use-graph/pass-data#safe-args)

## Этап 5. Стек экранов и «Назад» (12 мин)

### 5.1. Как меняется стек экранов (4 мин)

```text
Старт          Выбор фильма       Поворот            «Назад»
               [Детали, ID 1]     [Детали, ID 1]
[Список]       [Список]           [Список]           [Список]
```

Верхняя запись задаёт текущий экран. «Назад» снимает детали со стека. Список снова виден.

### 5.2. Хост и восстановление (3 мин)

- `app:defaultNavHost="true"` назначает `NavHostFragment` основным фрагментом навигации. Хост может обработать системное действие «Назад».
- После поворота Navigation восстанавливает стек экранов с аргументами. `FragmentManager` восстанавливает фрагменты.
- Экран деталей снова получает фильм по `movieId`.

### 5.3. Поворот и «Назад» (5 мин)

**Демо** — `nav-basic`. Откройте фильм. Поверните устройство. Сверьте заголовок. Нажмите системную кнопку «Назад». Список виден после одного нажатия.

[Стек Navigation](https://developer.android.com/guide/navigation/backstack), [Основной хост](https://developer.android.com/guide/navigation/use-graph/programmatic)

### 5.R1.1. Два списка в стеке (3 мин)

В этом графе «Отзывы» — отдельный экран.

```text
Список → Детали → Отзывы → Список
                          ↑ текущий
«Назад» → Отзывы
```

**Демо** — `nav-basic`, расширенный граф. Пройдите круг. Проверьте «Назад».

### 5.R1.2. Убрать старый путь при переходе (4 мин)

`nav-basic/res/navigation/movies_nav.xml`, действие из отзывов `[СТРОКИ]`.

```xml
<action
    android:id="@+id/action_reviews_to_list"
    app:destination="@id/movie_list"
    app:popUpTo="@id/movie_list"
    app:popUpToInclusive="true" />
```

`popUpTo` снимает записи до списка. `popUpToInclusive="true"` снимает и старый список. Действие открывает новый список.

### 5.R1.3. Проверка стека (3 мин)

**Демо** — снова пройдите круг. Нажмите «Назад» из нового списка. Отзывы больше не находятся в стеке. Откройте основную заготовку для этапа 6.

[Циклическая навигация](https://developer.android.com/guide/navigation/backstack/circular)

## Этап 6. Deep Links (10 мин)

### 6.1. Ссылка на детали фильма (2 мин)

Deep Link открывает конкретный экран по ссылке. Шаблон использует имя аргумента из графа. Navigation преобразует значение `{movieId}` в `long`.

`nav-basic/res/navigation/movies_nav.xml`, внутри `movie_details` `[СТРОКИ]`.

```xml
<deepLink app:uri="movies-demo://movie/{movieId}" />
```

### 6.2. Вход через Activity (2 мин)

Activity доступна для внешнего запуска. Режим запуска — стандартный. При сборке `<nav-graph>` заменяется фильтром `Intent` для ссылки.

`nav-basic/AndroidManifest.xml`, входная Activity `[СТРОКИ]`. Фрагмент объявления.

```xml
<activity
    android:name=".MainActivity"
    android:exported="true">
    <nav-graph android:value="@navigation/movies_nav" />
</activity>
```

**Демо** — покажите фильтр в итоговом манифесте.

### 6.3. Внешний запуск и возврат (3 мин)

Неявный `Intent` с `ACTION_VIEW` и `FLAG_ACTIVITY_NEW_TASK`. Navigation создаёт стек со стартовым списком под деталями. «Назад» из деталей возвращает в список.

```sh
adb shell am start -a android.intent.action.VIEW -f 0x10000000 \
  -d 'movies-demo://movie/1'
```

**Демо** — уберите задачу `nav-basic` из списка недавних. Откройте фильм `1` командой. Нажмите «Назад» и покажите список.

### 6.4. Три значения ID (3 мин)

| ID в ссылке | Результат |
|---|---|
| `1` | Детали нужного фильма |
| `999` | Детали с текстом «Фильм не найден». Экран обрабатывает `NoSuchElementException` из репозитория |
| `abc` | Navigation не открывает детали по этому шаблону |

В демо своя схема URI. Android App Links открывают страницы по веб-ссылкам подтверждённого домена.

**Демо** — запустите ссылку с `999`. Вернитесь в список. Затем запустите ссылку с `abc`. При отставании покажите результаты проверки автора.

[Deep Links](https://developer.android.com/guide/navigation/design/deep-link), [Фильтры Intent](https://developer.android.com/guide/components/intents-filters), [Android App Links](https://developer.android.com/training/app-links)

## Этап 7. Android Views и iOS UIKit (5 мин)

### 7.1. Как открыть детали и вернуться (5 мин)

| Действие | Android Views с Navigation | iOS UIKit |
|---|---|---|
| Открыть детали | `NavController.navigate()` выполняет действие из графа | `UINavigationController` добавляет контроллер деталей через `pushViewController(_:animated:)` |
| Вернуться к списку | Системное действие «Назад» снимает детали со стека экранов | Кнопка в панели снимает контроллер деталей. Из кода это делает `popViewController(animated:)` |

Android App Links и Universal Links требуют связи приложения с веб-доменом.

[Стек Navigation](https://developer.android.com/guide/navigation/backstack), [UINavigationController](https://developer.apple.com/documentation/uikit/uinavigationcontroller), [Android App Links](https://developer.android.com/training/app-links), [Universal Links](https://developer.apple.com/documentation/xcode/supporting-universal-links-in-your-app)

### 7.R1.1. Нижняя панель и разделы (4 мин)

```text
Фильмы              Избранное        Жанры
└─ Список → Детали  └─ Список        └─ Список
```

`BottomNavigationView` переключает основные разделы. ID пунктов совпадают с ID графов разделов. Экран деталей входит в граф «Фильмы».

### 7.R1.2. Вернуться к фильму (6 мин)

`nav-bottom`, `MainActivity.java`, подключение нижней панели `[СТРОКИ]`.

```java
NavigationUI.setupWithNavController(bottomNavigationView, navController);
```

Navigation 2.4 и новее сохраняет и восстанавливает стеки разделов при таком подключении.

**Демо** — откройте фильм. Выберите «Избранное», затем «Фильмы». Проверьте, что снова видны детали и выделен раздел «Фильмы».

[Несколько стеков](https://developer.android.com/guide/navigation/backstack/multi-back-stacks)

### 7.R2.1. Боковое меню и верхняя панель (4 мин)

`DrawerLayout` открывает и закрывает боковое меню. `NavigationView` показывает «Фильмы», «Избранное», «Настройки». ID пунктов совпадают с ID экранов разделов.

| Экран | Кнопка в верхней панели |
|---|---|
| Экран раздела | Кнопка меню |
| Детали фильма | «Вверх» |

### 7.R2.2. Подключить меню и панель (6 мин)

`nav-drawer`, `MainActivity.java`, подключение меню и верхней панели `[СТРОКИ]`.

```java
AppBarConfiguration config = new AppBarConfiguration.Builder(
        R.id.movie_list, R.id.favorites, R.id.settings)
        .setOpenableLayout(drawerLayout)
        .build();
NavigationUI.setupWithNavController(toolbar, navController, config);
NavigationUI.setupWithNavController(navigationView, navController);
```

**Демо** — откройте меню и смените раздел. В «Фильмах» откройте детали. Нажмите «Вверх». Появится список с кнопкой меню.

[NavigationUI](https://developer.android.com/guide/navigation/integrations/ui), [AppBarConfiguration.Builder](https://developer.android.com/reference/androidx/navigation/ui/AppBarConfiguration.Builder)

### 7.R3.1. «Вверх» и «Назад» (5 мин)

| Вход в детали | Системное «Назад» | «Вверх» в панели |
|---|---|---|
| Из списка | Список | Список |
| По ссылке из другого приложения без `FLAG_ACTIVITY_NEW_TASK` | Приложение, из которого открыли ссылку | Список в задаче «Фильмов» |

**Демо** — `nav-drawer`. Для каждой кнопки откройте детали из списка. Внешний вход разберите по таблице.

[Принципы навигации](https://developer.android.com/guide/navigation/principles), [Deep Links и стек](https://developer.android.com/guide/navigation/design/deep-link)

### 7.R4.1. Вкладки внутри деталей (5 мин)

```text
Детали фильма
┌────────────────────────┐
│ Описание │ Отзывы      │
├────────────────────────┤
│ Страница ViewPager2    │
└────────────────────────┘
```

`ViewPager2` переключает страницы. `TabLayoutMediator` связывает страницы с `TabLayout`. В стеке экранов открыт один экран деталей.

**Демо** — `nav-tabs`. Смените страницу нажатием и свайпом. Нажмите «Назад». Появится список фильмов.

[Вкладки с ViewPager2](https://developer.android.com/guide/navigation/navigation-swipe-view-2)

## Этап 8. Диагностика (5 мин)

### 8.1. Три проверки (2 мин)

| Признак | Что проверить |
|---|---|
| `navigate()` не находит действие | Сверьте текущий экран и ID действия в графе |
| Переход прервался или детали получили неверный ID | Проверьте передачу `Bundle`, ключ `movieId` и тип `long` |
| При запуске хост пуст | Проверьте `app:navGraph` в макете и `app:startDestination` в графе |

`requireArguments()` проверяет наличие `Bundle`. Если `Bundle` есть, `getLong("movieId")` возвращает `0` при отсутствии ключа или несовпадении типа. [BaseBundle.getLong](https://developer.android.com/reference/android/os/BaseBundle#getLong(java.lang.String))

### 8.2. Действие вызвано с другого экрана (3 мин)

Действие `action_list_to_details` объявлено у списка. В деталях вызов этого действия даёт `IllegalArgumentException`.

**Демо** — `nav-basic`, заготовка сбоя. Вызовите действие списка из деталей. Покажите сообщение в Logcat и исходный экран действия в графе. При отставании используйте таблицу из кадра 8.1.

[NavController.navigate](https://developer.android.com/reference/androidx/navigation/NavController)

## Этап 9. Итоги (4 мин)

### 9.1. Два входа в детали и один возврат (4 мин)

```text
Выбор в списке → действие + Bundle с movieId ┐
                                             ├─► Детали → фильм из репозитория
Внешняя ссылка → URI с movieId ──────────────┘

В обоих показах: Детали ── «Назад» ──► Список
```
