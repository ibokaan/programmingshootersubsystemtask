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


FRC Climber Subsystem Görevi

 Proje;

Bu proje, FRC robotlarında kullanılan Climber (tırmanma) alt sisteminin WPILib Command-Based yapısı kullanılarak geliştirilmesi amacıyla hazıelandı

 Yapılan işlemler

- ClimberSubsystem oluşturuldu
- ClimberCommand ile yukarı çıkma komutu eklendi.
- ClimbDownCommand ile aşağı inme komutu eklendi
- RobotContainer üzerinden Xbox Controller tuş atamaları yapıldı.
- Climber durdurma fonksiyonu eklendi
- Kod başarıyla derlenerek çalıştırıldı

 Tuş Atamaları

- Y Tuşu: Climber yukarı çıkar.
- Left Bumper: Climber aşağı iner.

Güvenlik Önlemleri

 Endstop (Limit Switch)

Climber üst veya alt limite ulaştığında sistem motoru durdurur. Böylece mekanik parçalara zarar verilmesi önlenir.

 Encoder

Encoder değeri takip edilerek climber'ın belirlenen maksimum ve minimum konumların dışına çıkması engellenir. Sınır değerlerine ulaşıldığında motor otomatik olarak durdurulur.

 Kullanılan yapılar

- WPILib Command-Based Framework
- Subsystem
- Command
- RobotContainer
- Xbox Controller

 Proje dosyaları

- ClimberSubsystem.java
- ClimberCommand.java
- ClimbDownCommand.java
- RobotContainer.java
- Robot.java

 Sonuç

Bu proje kapsamında Climber alt sistemi başarıyla oluşturulmuş, yukarı ve aşağı hareket komutları eklenmiş, güvenlik amacıyla Endstop ve Encoder mantıkları uygulanmıştır