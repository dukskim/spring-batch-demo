# Spring Batch

### 주요기능
Spring Batch 샘플이고 Shedlock 으로 중복실행방지 (이중화 구성으로 띄울 경우 대비)

* application 프로퍼티의 batch.jdbc.initialize-schema=always 값으로 기본 테이블 자동 생성
* shedlock 테이블 생성
* SchedulerConfig 에 PT10M 으로 shedlock의 기본 락 시간을 10분으로 조정(10분간 중복실행방지 - 상세스케쥴러에서 조정가능. 이것은 기본값)
* ShedLockConfig 에 기본 shedlock 설정

### 주요 Dependency

* Spring Batch
* shedlock
* lombok
* jpa
* mariadb driver

### 패키지구조
* com.demo.sample.spring_batch_demo
  * base
  * core
    * config
  * domain
    * dto
    * entity
  * job
    * example (Job Config 는 각 도메인별 구성)
  * repository
  * scheduler
    * example (Scheduler 는 각 도메인별 구성)