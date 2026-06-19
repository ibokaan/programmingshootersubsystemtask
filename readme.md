 FRC Shooter Subsystem

Shooter Nedir?

Shooter, FRC robotlarında oyun parçalarını hedefe göndermek için kullanılan bir alt sistemdir. Genellikle yüksek hızlı dönen motorlardan oluşur.

 Çalışma Prensibi

Shooter motorları belirli bir hıza ulaşarak oyun parçasına kinetik enerji aktarır ve parçanın fırlatılmasını sağlar.

Kullanım Alanları

- Speaker'a note atma
- Amp'e note gönderme
- Uzun mesafeli skor alma

 Kod Yapısı

ShooterSubsystem
Shooter sisteminin temel fonksiyonlarını içerir:
- shoot()
- stopShooter()

ShootCommand
Shooter'ın çalıştırılmasını sağlar.

ullanılan Teknolojiler

- Java
- WPILib
- Command-Based Programming

Kaynaklar

- WPILib Documentation
- FRC Documentation
- Çeşitli FRC takım örnekleri(Hazır olarak robotlarını yayınlıyor olanlar)




Intake Subsystem

 Görevi şudur
Intake sistemi, robotun sahadaki objeleri toplamasını ve bırakmasını sağlar.

 Çalışma Mantığı ise
 Motor ileri döndüğünde objeyi içine çeker.
Motor durduğunda obje içeride tutulur.
Motor ters döndüğünde obje dışarı bırakılır.

Kullanım Amaçlari
Maç sırasında objeleri toplamak 
 Skor için objeyi shooter’a taşımak
 Gerektiğinde objeyi bırakmak

 Kontrol
A tuşu: Intake 
 X tuşu: Outtake 
Tuş bırakılınca sistem durur