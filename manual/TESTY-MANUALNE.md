# Testy manualne: strona CaveMarkStudio i dema

Adres: https://cavemarkstudio.com. Każdy przypadek zaczynaj w nowym oknie prywatnym.
Do formularzy wpisuj wyłącznie zmyślone dane, np. „Marek Przykładowy”, `marek@example.com`.

**Priorytet:** P1 = blokuje klienta, P2 = przeszkadza, P3 = drobiazg.
**Auto:** „tak” oznacza, że ten sam numer ma scenariusz w `src/test/resources/features`. Pozostałe sprawdza człowiek.

Wynik zapisuj jako PASS / FAIL / BLOCKED z datą, przeglądarką i rozmiarem ekranu, a przy FAIL dodaj zrzut i kroki.

## 1. Strona główna i podstrony (WEB)

| ID | Prio | Auto | Kroki | Oczekiwany wynik |
|---|---|---|---|---|
| WEB-01 | P1 | tak | Otwórz po kolei: Start, Blog, Sklep, Aplikacja, Profil na nowo, Kontakt, E-booki, Regulamin, Polityka prywatności. | Każda strona ma swój nagłówek i wszystkie obrazy, konsola (F12) nie pokazuje błędów. |
| WEB-02 | P1 | tak | Na stronie głównej klikaj kolejne pozycje menu. | Otwiera się właściwa strona, a jej pozycja w menu jest wyróżniona. |
| WEB-03 | P1 | tak | W sekcji „Portfolio” otwórz każdy z 6 kafli. | Kafel prowadzi do swojego przykładu. |
| WEB-04 | P2 | tak | Porównaj adres e-mail w sekcji Kontakt i w stopce. | Oba adresy są takie same. |
| WEB-05 | P1 | tak | Przeklikaj linki wewnętrzne na stronach z WEB-01. | Żaden link nie prowadzi do strony błędu. |
| WEB-06 | P2 | tak | Wpisz adres, którego nie ma, np. `/nie-ma-takiej/`. | Strona „Tu nic nie ma” z przyciskiem powrotu, serwer zwraca 404. |
| WEB-07 | P1 | tak | Na telefonie dotknij „Menu” dwa razy. | Menu otwiera się i zamyka. |
| WEB-08 | P2 | tak | Otwórz strony i dema na ekranie 390 × 844. | Nic nie wystaje, strona nie przewija się w bok. |
| WEB-09 | P2 | tak | Otwórz stronę główną: grafika jaskini zaczyna się tuż pod menu, tekst leży w ciemnej ramce na grafice, a całe wejście mieści się w pierwszym ekranie. Potem przewiń w dół. | Dłoń rośnie, obraca się lekko i świeci, wokół niej lecą iskry. Przy ograniczeniu ruchu w systemie dłoń stoi nieruchomo. |
| WEB-09 | P2 | nie | Na stronie głównej powoli przewijaj w dół i w górę. | Znak 3D obraca się płynnie i nie zasłania tekstu ani przycisków. |
| WEB-10 | P3 | nie | W systemie włącz ograniczenie animacji i odśwież stronę główną. | Znak jest nieruchomy, strona działa normalnie. |
| WEB-11 | P2 | nie | Przejdź stronę główną samym klawiszem Tab, linki otwieraj Enterem. | Zawsze widać, który element jest zaznaczony; kolejność jest logiczna. |
| WEB-12 | P2 | nie | Powiększ stronę w przeglądarce do 200%. | Tekst się nie nakłada, menu i przyciski są dostępne. |
| WEB-13 | P2 | nie | Kliknij adres e-mail w Kontakcie. | Otwiera się program pocztowy z właściwym adresem. |

## 1a. E-booki w sprzedaży (EBOOK)

| ID | Prio | Auto | Kroki | Oczekiwany wynik |
|---|---|---|---|---|
| EBOOK-01 | P1 | tak | Na stronie `/e-booki/` sprawdź przycisk „Kup” przy każdym e-booku. | Przycisk pokazuje cenę ze sklepu Naffy i otwiera w nowej karcie właściwy produkt. |
| EBOOK-02 | P1 | tak | Kliknij „Kup komplet za 59 zł”. | Otwiera się komplet trzech e-booków w Naffy. |
| EBOOK-03 | P1 | tak | Kliknij „Zajrzyj do środka” i przejdź strzałkami (także klawiaturą) do końca. | Pięć stron podglądu: strona tytułowa, spis treści, wstęp i dwie strony ze środka, potem „Dalsza część po zakupie” z przyciskiem kupna. Esc zamyka okno. |
| EBOOK-04 | P2 | nie | Porównaj ceny na stronie z cenami w sklepie Naffy. | Ceny są takie same. Po każdej zmianie ceny w Naffy trzeba poprawić stronę. |

## 2. Blog: Dziennik Olivii (BLOG)

| ID | Prio | Auto | Kroki | Oczekiwany wynik |
|---|---|---|---|---|
| BLOG-01 | P1 | tak | Otwórz `/blog/dziennik-olivii/`. | Lista ma 5 wpisów, każdy z obrazem, tytułem i zajawką. |
| BLOG-02 | P1 | tak | Otwórz z listy trzeci wpis. | Widać wpis „Randka”, dzień 3. |
| BLOG-03 | P2 | tak | „Czytaj od początku”, potem 4 razy przejdź do następnego wpisu. | Ostatni wpis to „Karteczka” i nie ma już przycisku dalej. |
| BLOG-04 | P3 | tak | W adresie wpisu podaj `nr=0`, `nr=99`, `nr=abc`. | Otwiera się pierwszy wpis, bez błędu. |
| BLOG-05 | P2 | nie | Przeczytaj wszystkie wpisy. | Brak literówek, obraz pasuje do treści wpisu. |

## 3. Sklep PULSAR (SHOP)

| ID | Prio | Auto | Kroki | Oczekiwany wynik |
|---|---|---|---|---|
| SHOP-01 | P1 | tak | Otwórz wszystkie produkty, a potem każdą serię. | 12 produktów razem, po 4 w serii. |
| SHOP-02 | P2 | tak | Klikaj kolejne kategorie. | Białko 5, Kreatyna 2, Przed treningiem 2, Akcesoria 1, Przekąski 2. |
| SHOP-03 | P2 | tak | Sortuj po cenie rosnąco i malejąco. | Ceny ułożone we właściwej kolejności. |
| SHOP-04 | P1 | tak | Białko NOVA → 2 kg → ilość 3. | Cena kolejno: 129,00 zł, 279,00 zł, 837,00 zł. |
| SHOP-05 | P2 | tak | Na karcie produktu klikaj „−” przy ilości 1, potem wiele razy „+”. | Ilość nie spada poniżej 1 i nie przekracza 20. |
| SHOP-06 | P1 | tak | Dodaj Białko NOVA 2 kg, otwórz koszyk, odśwież. | 1 sztuka, wariant 2 kg, 279,00 zł także po odświeżeniu. |
| SHOP-07 | P2 | tak | Dodaj dwa razy ten sam produkt z listy. | Jedna pozycja, ilość 2, suma podwojona. |
| SHOP-08 | P1 | tak | Koszyk za 198,00 zł, potem dodaj sztukę. | Najpierw „brakuje 1,00 zł”, potem „Masz darmową dostawę”. |
| SHOP-09 | P1 | tak | Usuń jedyną pozycję. | „Koszyk jest pusty”, licznik 0. |
| SHOP-10 | P1 | tak | Shaker za 39,00 zł, zmieniaj dostawę. | Automat 12,99 zł, kurier 16,99 zł, odbiór gratis; suma się zgadza. |
| SHOP-11 | P1 | tak | Koszyk powyżej 199 zł, wybierz kuriera. | Dostawa gratis. |
| SHOP-12 | P1 | tak | Zamówienie bez imienia, ze złym e-mailem, ze złym kodem, bez zgody. | Za każdym razem komunikat i brak zamówienia. |
| SHOP-13 | P1 | tak | Złóż poprawne zamówienie. | Podziękowanie z numerem i właściwą kwotą, pusty koszyk. |
| SHOP-14 | P2 | tak | Przy pustym koszyku otwórz adres zamówienia. | Przekierowanie do koszyka. |
| SHOP-15 | P3 | tak | Otwórz produkt z nieznanym `id`. | „Nie ma takiego produktu” i przycisk powrotu. |
| SHOP-16 | P3 | tak | W polu imienia wpisz same spacje i zamów. | Formularz nie przyjmuje zamówienia. (BUG-01, naprawione 20-12-2026) |
| SHOP-17 | P2 | nie | Porównaj wygląd serii PULSAR, MNIAM FIT i MAGMA MIX. | Każda ma własny styl, tekst jest czytelny. |
| SHOP-18 | P2 | nie | Otwórz koszyk w dwóch kartach, w jednej usuń produkt, w drugiej zmień jego ilość. | Koszyk nie psuje się i nie pokazuje błędnej sumy. |

## 4. Klika: mini społeczność (KLIKA)

| ID | Prio | Auto | Kroki | Oczekiwany wynik |
|---|---|---|---|---|
| KLIKA-01 | P1 | tak | Wpisz kod „7B” i kliknij „Wchodzę”. | Ekran zaproszenia zostaje. |
| KLIKA-02 | P2 | tak | Dobry kod, pseudonim „A”. | Ekran profilu zostaje. |
| KLIKA-03 | P1 | tak | Wejdź, dodaj wpis. | Wpis jest pierwszy i ma Twój pseudonim. |
| KLIKA-04 | P2 | tak | Dodaj wpis z samych spacji. | Wpis się nie pojawia. |
| KLIKA-05 | P1 | tak | Dodaj wpis z kodem HTML, np. `<b>test</b>`. | Widać zwykły tekst, kod się nie wykonuje. |
| KLIKA-06 | P2 | tak | Pod wpisem kliknij jedną naklejkę, potem inną, potem tę samą. | Aktywna jest najwyżej jedna, drugie kliknięcie ją zdejmuje. |
| KLIKA-07 | P2 | tak | Wyzwanie → „Mam to!” dwa razy. | 13 z 22, drugie kliknięcie nic nie zmienia. |
| KLIKA-08 | P1 | tak | Otwórz wszystkie zakładki. | Każda pokazuje swoją treść. |
| KLIKA-09 | P3 | tak | Profil → zapisz puste „O mnie”, potem wypełnione. | Najpierw prośba o zdanie, potem „Zapisane”. |
| KLIKA-10 | P3 | tak | Załóż profil „Zuza” (taka osoba już jest). | Pseudonim nie jest przyjęty. (BUG-02, naprawione 20-12-2026) |
| KLIKA-11 | P2 | nie | Wybierz kolor i naklejkę przy zakładaniu profilu, potem otwórz Profil. | Awatar ma wybrany kolor, obok pseudonimu jest naklejka. |
| KLIKA-12 | P2 | tak | Wpisz za krótki kod, potem za krótki pseudonim. | Komunikat mówi, ile znaków trzeba. |
| KLIKA-13 | P2 | nie | Odśwież stronę po dodaniu wpisu. | Demo zaczyna od nowa, nic nie zostało zapisane. |

## 5. Bąbelik: strona żłobka (BABEL)

| ID | Prio | Auto | Kroki | Oczekiwany wynik |
|---|---|---|---|---|
| BABEL-01 | P1 | tak | Otwórz demo i przejrzyj stronę. | 8 punktów dnia (6:30–17:30), 3 aktualności, 3 wydarzenia, 4 grupy, wszystkie ilustracje. |
| BABEL-02 | P1 | tak | Klikaj menu oraz „Zapisz dziecko” i „Umów się na wizytę”. | Strona przewija się do właściwej sekcji. |
| BABEL-03 | P1 | tak | Wypełnij formularz zmyślonymi danymi i wyślij. | „To demo: wiadomość nie została wysłana”. |
| BABEL-04 | P2 | tak | Wyślij pusty formularz bez zgody. | Formularz prosi o uzupełnienie. (BUG-03, naprawione 20-12-2026) |
| BABEL-05 | P1 | nie | Wyślij formularz z otwartą zakładką Sieć (F12). | Żadne żądanie z danymi nie wychodzi. |
| BABEL-06 | P3 | nie | Kliknij „Czytaj dalej” i „Dodaj do kalendarza”. | Jest jasne, że w demie te linki nie mają dalszej treści. |
| BABEL-07 | P2 | nie | Oceń czytelność tekstu na ciemnym tle, też na telefonie. | Tekst czyta się bez wysiłku. |

## 6. BOXWERK: konfigurator (BOX)

| ID | Prio | Auto | Kroki | Oczekiwany wynik |
|---|---|---|---|---|
| BOX-01 | P1 | tak | Wybierz kolejno 5 gotowych zestawów. | Ceny od: 27 400, 124 000, 47 700, 85 200, 115 700 zł; zgadza się powierzchnia, taras i termin. |
| BOX-02 | P1 | tak | Na starcie zaznaczaj pojedyncze dodatki. | Klimatyzacja +4 200, sanitariaty +9 800, LED +1 500, logo +900 zł. |
| BOX-03 | P2 | tak | 3 moduły na parterze i 3 na piętrze, potem zmniejsz parter do 1. | Piętro samo spada do 1. |
| BOX-04 | P1 | tak | Zmień liczbę modułów. | Rysunek od razu się zmienia. |
| BOX-05 | P1 | tak | Zestaw Biuro + LED → „Wyślij zapytanie” → „Zamknij”. | Okno powtarza wybór i cenę 49 200 zł, mówi, że to demo, zamyka się. |
| BOX-06 | P3 | tak | Zaznacz taras, potem ustaw 1 moduł na parterze i 1 na piętrze. | Taras sam się odznacza i nie da się go zaznaczyć, bo brakuje miejsca. (BUG-04, naprawione 20-12-2026) |
| BOX-07 | P3 | tak | Spójrz na powierzchnię pod rysunkiem. | Zapis „m²”. (BUG-05, naprawione 20-12-2026) |
| BOX-08 | P2 | nie | Przejrzyj 6 kolorów i 4 fronty na różnych rozmiarach. | Rysunek wygląda poprawnie: nic się nie nakłada, front pasuje do opisu. |

## 7. Rumianek: aplikacja (RUM)

Najlepiej na prawdziwym telefonie z Androidem i iPhonie. Demo otwórz ze strony `/aplikacja/`.

| ID | Prio | Auto | Kroki | Oczekiwany wynik |
|---|---|---|---|---|
| RUM-01 | P1 | tak | Pierwsze uruchomienie → „Pomiń” → „Tylko niezbędne” → odśwież. | Ekran startowy, powitanie i pytanie o zgody nie wracają. |
| RUM-02 | P1 | tak | Wyszukaj „witaminy c”. | Jest Witamina C 1000 mg, nie ma Omega-3. |
| RUM-03 | P3 | tak | Wyszukaj przypadkowe litery. | Podpowiedź, co zrobić dalej. |
| RUM-04 | P1 | tak | Witamina D3 → 120 kaps. → 2 szt. → koszyk. | Właściwy wariant i 85,98 zł. |
| RUM-05 | P1 | tak | Zamów bez wpisywania danych. | Lista braków: imię, e-mail, telefon, regulamin. |
| RUM-06 | P1 | tak | Konto → Duży tekst i Wysoki kontrast → odśwież. | Ustawienia zostają. |
| RUM-07 | P1 | tak | Pomoc 112 → „Zadzwoń pod 112”. **Nie dzwoń.** | Najpierw pytanie o potwierdzenie, nic nie wybiera numeru jednym dotknięciem. |
| RUM-08 | P1 | nie | Telefon: wyszukaj produkt głosem. | Aplikacja prosi o mikrofon i rozumie nazwę produktu. |
| RUM-09 | P1 | nie | Na karcie produktu „Przeczytaj na głos”, potem „Zatrzymaj czytanie”. | Głos jest wyraźny i od razu cichnie. |
| RUM-10 | P2 | nie | Odmów dostępu do mikrofonu i szukaj dalej. | Aplikacja działa, można pisać. |
| RUM-11 | P2 | nie | Poproś osobę 65+ o kupienie witaminy C bez podpowiedzi. | Osoba kończy zakup sama; zapisz, gdzie się zawahała. |

## 1b. Demo na górze i kontakt (CONTACT)

| ID | Kroki | Oczekiwany wynik |
|---|---|---|
| CONTACT-01 | Otwórz /sklep/, /blog/, /aplikacja/ na komputerze i telefonie | Bez przewijania widać napis „Tu sprawdź, jak działa:” i duży przycisk demo; opis rozwija się dopiero po „Czytaj więcej i sprawdź specyfikację” |
| CONTACT-02 | Na każdej podstronie oferty znajdź pytanie „Potrzebujesz takiego…?” | Jest adres hello@cavemarkstudio.com i przycisk „Napisz do nas” prowadzący do formularza z wybranym tematem |
| CONTACT-03 | Otwórz każde demo | W pasku demo jest link „Napisz do nas”, w lewym dolnym rogu przypinka; po zamknięciu × przypinka nie wraca do końca wizyty |
| CONTACT-04 | Wyślij pusty formularz /kontakt/, potem poprawny | Pusty: komunikat przy pierwszym brakującym polu. Poprawny (tylko na serwerze): „Dziękujemy! Wiadomość dotarła.” i mail na skrzynce, odpowiedź trafia do nadawcy |
| CONTACT-05 | Kliknij ikonę Instagrama w nagłówku | Profil CaveMarkStudio otwiera się w nowej karcie |
| CONTACT-06 | Przeszukaj strony i dema | Nigdzie nie ma słowa „zmyślona”; przykłady opisuje słowo „przykładowa” |
| CONTACT-07 | Wyślij formularz 4 razy w ciągu kwadransa | Czwarta próba: prośba o odczekanie (ochrona przed spamem) |
| CONTACT-08 | Przejrzyj menu, stronę główną i stopkę | Nigdzie nie ma zakładki ani kafla „Testy” (podstrona schowana 21-12-2026) |

## 1c. Prawo, prywatność i bezpieczeństwo (LEG)

| ID | Prio | Auto | Kroki | Oczekiwany wynik |
|---|---|---|---|---|
| LEG-01 | P1 | tak | Otwórz /regulamin/ | Jest adres do korespondencji, zapis o zgodzie z art. 38 ust. 1 pkt 13, wzór formularza odstąpienia i zdanie, że brak odpowiedzi na reklamację w 14 dni oznacza jej uznanie |
| LEG-02 | P1 | tak | Otwórz /polityka-prywatnosci/ | Jest adres do korespondencji, punkt „Czy musisz podać dane” i informacja, że skrypt Google wczytuje się dopiero po kliknięciu |
| LEG-03 | P1 | tak | Otwórz /, /e-booki/, /kontakt/, /panel/, /kalkulator/, /demo/babelik/ i w narzędziach programisty sprawdź zakładkę Sieć | Brak zapytań do fonts.googleapis.com i accounts.google.com przed jakimkolwiek kliknięciem |
| LEG-04 | P2 | tak | Panel: „Zarejestruj się” | Nad przyciskiem jest zdanie „Zakładając konto, akceptujesz Regulamin” z linkiem |
| LEG-05 | P2 | tak | Panel: kliknij „Zaloguj się przez Google” | Dopiero teraz wczytuje się logowanie Google i pojawia się niebieski przycisk Google |
| LEG-06 | P3 | tak | Otwórz /kontakt/ | Przy polu wyboru jest „Wiem, że moje dane posłużą tylko do odpowiedzi…”, nie ma „Zgadzam się…” |
| LEG-07 | P1 | tak | Sprawdź nagłówki odpowiedzi strony głównej | Są Strict-Transport-Security, X-Content-Type-Options: nosniff, X-Frame-Options: SAMEORIGIN, Referrer-Policy |
| LEG-08 | P1 | tak | Otwórz adres strony przez http:// | Serwer przenosi na https:// (kod 301) |
| LEG-09 | P1 | nie | Kup e-book (tryb testowy Stripe), otwórz link „Pobierz e-book” z maila w ciągu 14 dni | Przed listą plików pole zgody na dostarczenie od razu; bez zaznaczenia plik się nie pobiera; po zaznaczeniu PDF się pobiera i przychodzi mail z potwierdzeniem zgody i datą |
| LEG-10 | P1 | nie | Ten sam zakup: otwórz link „Otwórz moje narzędzia” w nowej przeglądarce | Okno „Zanim otworzysz e-book” z polem zgody; „Nie teraz” nie dodaje e-booka; po zgodzie e-book trafia na konto |
| LEG-11 | P2 | nie | Podaruj e-book z konta i otwórz mail u osoby obdarowanej | Na dole wiadomości jest informacja, skąd mamy jej adres, i link do polityki prywatności |
