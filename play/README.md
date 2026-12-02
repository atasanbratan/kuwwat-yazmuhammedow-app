# Публикация в Google Play

Всё, что нужно для страницы приложения, лежит в этой папке:

| Что | Файл |
|---|---|
| Тексты страницы (рус., англ., туркм.) | [listing.md](listing.md) |
| Иконка 512×512 | [icon-512.png](icon-512.png) |
| Баннер 1024×500 (feature graphic) | [feature-graphic.png](feature-graphic.png) |
| 6 скриншотов телефона 1080×1920 | [screenshots/](screenshots) |
| Политика конфиденциальности | [../PRIVACY.md](../PRIVACY.md) |
| Сборка для Play (AAB) | артефакт `play-bundle` запуска CI для тега, например [v1.2](https://github.com/atasanbratan/kuwwat-yazmuhammedow-app/actions/runs/46643144849) |

## 1. До начала

- Аккаунт разработчика: https://play.google.com/console — разовый взнос $25 и проверка личности.
- Приложение о реальном человеке. Если аккаунт не принадлежит самому Куввату Язмухаммедову, возьмите у него письменное разрешение (сообщение или письмо): Google может попросить его при проверке. Строка «Programma awtoryň rugsady bilen taýýarlandy» в описании должна быть правдой — иначе удалите её.

## 2. Создать приложение

Play Console → **Create app**: название `Kuwwat Ýazmuhammedow: Goşgular`, язык по умолчанию **Русский (ru-RU)**, тип **App**, **Free**, согласиться с правилами.

## 3. Подпись: тот же ключ, что у APK на GitHub

Чтобы версии из Play и с GitHub обновляли друг друга, Google должен подписывать приложение **вашим** ключом, а не своим.

Release → Setup → **App signing** (или при первой загрузке AAB) → **Use a different key** → **Export and upload a key from Java keystore**. Скачайте `pepk.jar` и `encryption_public_key.pem`, затем выполните команду, которую покажет Play Console. Она примерно такая (пароль спросит сама):

```powershell
& "C:\Program Files\Android\Android Studio\jbr\bin\java.exe" -jar pepk.jar --keystore="D:\projects\kuwwat-yazmuhammedow-signing\kuwwat-yazmuhammedow.jks" --alias=kuwwat --output=output.zip --include-cert --rsa-aes-encryption --encryption-key-path=encryption_public_key.pem
```

Загрузите `output.zip`. Тот же ключ будет и ключом загрузки — отдельный не нужен.

Сертификат должен совпасть: SHA-256 `0A:1F:03:5C:B7:47:DF:9F:32:DB:95:C3:DC:35:A2:DE:22:01:FA:00:87:5A:9F:60:BC:15:DE:51:66:3E:EA:EB`.

## 4. App content (Policy → App content)

| Раздел | Ответ |
|---|---|
| Privacy policy | `https://github.com/atasanbratan/kuwwat-yazmuhammedow-app/blob/main/PRIVACY.md` |
| Ads | No, my app does not contain ads |
| App access | All functionality is available without any access restrictions |
| Content rating | Категория **Reference, News, or Educational**; на вопросы о насилии, сексе, наркотиках, азартных играх, общении пользователей — **No**. Ожидаемый рейтинг: 3+ / Everyone |
| Target audience | 13–15, 16–17, 18+ (не выбирайте возраст до 13 — иначе действуют правила Families) |
| News app | No |
| Data safety | «Does your app collect or share any of the required user data types?» → **No**. Больше вопросов не будет |
| Advertising ID | No |
| Government / Financial / Health apps | No |

Почему «No» в Data safety честно: приложение не имеет разрешения на интернет, не собирает аналитику, избранное и настройки остаются на телефоне ([PRIVACY.md](../PRIVACY.md)).

## 5. Store listing

Grow users → Store presence → **Main store listing**: тексты из [listing.md](listing.md), иконка, баннер, скриншоты. Затем **Manage translations → Add your own translations → English (United States)** и английские тексты. Категория **Books & Reference**, контактный email `atasanbratan@gmail.com`.

## 6. Закрытый тест — обязателен для личных аккаунтов

Если аккаунт личный и создан после 13 ноября 2023 года, Google открывает публикацию для всех только после закрытого теста: **не меньше 12 тестировщиков, которые подписаны на тест 14 дней подряд** ([правило Google](https://support.google.com/googleplay/android-developer/answer/14151465)). Аккаунты организаций от этого освобождены.

1. Test and release → Testing → **Closed testing** → Create track.
2. Testers: список email (Gmail-аккаунты людей) — возьмите 15–20 человек с запасом, кто-то отпишется.
3. Create release → загрузите `Kuwwat-Yazmuhammedow-v1.2.aab` (лежит в корне проекта, не в git; или из артефакта CI) → release notes из listing.md → Review → Start rollout.
4. Отправьте тестировщикам ссылку на тест: каждый должен нажать «Become a tester» и установить приложение из Play.
5. Через 14 дней: Dashboard → **Apply for production** и ответьте на вопросы о тесте.

## 7. Публикация

После одобрения: Production → **Countries/regions** (Туркменистан, Россия, Турция… — какие есть в списке) → Create release → тот же или новый AAB → Review → **Start rollout to Production**. Проверка Google обычно занимает от нескольких часов до нескольких дней.

## Следующие версии

1. Поднимите `versionCode` и `versionName` в `app/build.gradle.kts`, коммит и push.
2. `git tag v1.3` и `git push origin v1.3` — CI выпустит релиз на GitHub и соберёт AAB.
3. Скачайте артефакт `play-bundle` из запуска CI и загрузите его в Play (Production → Create release).

## Если захотите баннер в другом стиле

Текущий баннер собран из портрета автора и шрифта книги. Для художественного варианта можно дать ChatGPT портрет и такой запрос:

> Create a 1024×500 Google Play feature graphic for a Turkmen poetry app. Use the attached portrait of the poet on the right half, keep his face exactly as in the photo. Left half: warm cream paper background (#F4F1E7) with subtle Turkmen carpet ornament in gold (#C9A227) at low opacity. Leave the left 55% calm and empty for text (I will add the title myself). Elegant, literary, no other text, no logos.
