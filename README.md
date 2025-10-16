# MSA 실습 자료 (Microservices Architecture Practice)

이 저장소는 모놀리스 아키텍처에서 마이크로서비스 아키텍처(MSA)로의 전환 과정을 단계별로 학습할 수 있는 실습 자료입니다.

## 📚 학습 목차

### Step 1: Monolith (모놀리스 아키텍처)
**폴더**: `step1-monolith/`

**학습 목표**:
- 전통적인 모놀리스 애플리케이션 구조 이해
- 단일 애플리케이션의 장단점 파악
- MSA로 전환하기 전 기본 도메인 로직 이해

**주요 구성**:
- Monolith 애플리케이션 (Order + Inventory 통합)
- Kafka 메시징 기초
- 모놀리스의 한계점 체험

---

### Step 2: Event-Driven MSA (이벤트 기반 마이크로서비스)
**폴더**: `step2-event-driven-msa/`

**학습 목표**:
- 마이크로서비스 분리 전략 학습
- Kafka를 활용한 비동기 이벤트 기반 통신
- API Gateway 패턴 적용
- 서비스 간 느슨한 결합(Loose Coupling) 구현

**주요 구성**:
- Order 서비스 (주문 관리)
- Inventory 서비스 (재고 관리)
- Delivery 서비스 (배송 관리)
- API Gateway (Spring Cloud Gateway)
- Frontend (Vue.js)
- Kafka (이벤트 버스)

**모델링**: [msaez.io](https://www.msaez.io/#/storming/labshoppubsub-0126)

---

### Step 3: Complete MSA (완전한 MSA 아키텍처)
**폴더**: `step3-complete-msa/`

**학습 목표**:
- 프로덕션 레벨 MSA 아키텍처 구현
- 인프라 관리 및 배포 전략
- Kubernetes 기반 오케스트레이션
- AWS EKS 배포

**주요 구성**:
- 완전히 분리된 마이크로서비스들
- Kubernetes 배포 설정
- 인프라 관리 (Infra 폴더)
- CI/CD 파이프라인 준비

**모델링**: [msaez.io](https://www.msaez.io/#/courses/cna-full/4ad4b0c0-172f-11f0-b604-8d37243314f7/event-design)

---

## 🚀 시작하기

### 필수 요구사항

#### 1. Docker 환경
```bash
# Docker와 Docker Compose가 설치되어 있어야 합니다
docker --version
docker-compose --version
```

#### 2. Java 개발 환경
```bash
# Java 17 이상
java -version

# Maven
mvn -version
```

#### 3. Node.js (Frontend 실행용)
```bash
# Node.js 18 이상
node --version
npm --version
```

#### 4. 유틸리티 설치

**HTTPie** (API 테스트용):
```bash
# macOS
brew install httpie

# Linux
pip install httpie
```

**kubectl** (Kubernetes CLI):
```bash
curl -LO "https://dl.k8s.io/release/$(curl -L -s https://dl.k8s.io/release/stable.txt)/bin/darwin/amd64/kubectl"
chmod +x kubectl
sudo mv kubectl /usr/local/bin/
```

**AWS CLI** (AWS 배포용):
```bash
brew install awscli
```

**eksctl** (EKS 관리용):
```bash
brew install eksctl
```

---

## 📖 단계별 실습 가이드

### Step 1: Monolith 실습

```bash
cd step1-monolith

# Kafka 실행
cd kafka
docker-compose up -d

# 모놀리스 애플리케이션 실행
cd ../monolith
mvn spring-boot:run
```

### Step 2: Event-Driven MSA 실습

```bash
cd step2-event-driven-msa

# Kafka 실행
cd kafka
docker-compose up -d

# 각 마이크로서비스 실행 (별도 터미널)
cd order && mvn spring-boot:run
cd inventory && mvn spring-boot:run
cd delivery && mvn spring-boot:run

# API Gateway 실행
cd gateway && mvn spring-boot:run

# Frontend 실행
cd frontend
npm install
npm run serve
```

**테스트**:
```bash
# 주문 생성
http :8088/orders productId="PROD-001" qty=10 customerId="USER-001" amount=50000

# Kafka 메시지 확인
cd kafka
docker-compose exec kafka /bin/bash
cd /bin
./kafka-console-consumer --bootstrap-server localhost:9092 --topic labshoppubsub
```

### Step 3: Complete MSA 실습

```bash
cd step3-complete-msa

# 인프라 실행
cd infra
docker-compose up -d

# 나머지는 Step 2와 동일하게 실행

# Kubernetes 배포
cd kubernetes
kubectl apply -f .
```

---

## 🏗️ 아키텍처 비교

| 특징 | Step 1 (Monolith) | Step 2 (Event-Driven) | Step 3 (Complete) |
|------|-------------------|----------------------|-------------------|
| **서비스 분리** | ❌ 단일 애플리케이션 | ✅ 3개 서비스 분리 | ✅ 완전 분리 |
| **통신 방식** | 내부 메서드 호출 | Kafka 이벤트 | Kafka + REST |
| **API Gateway** | ❌ | ✅ Spring Gateway | ✅ 고급 설정 |
| **Frontend** | ❌ | ✅ Vue.js | ✅ Vue.js |
| **배포** | 단일 JAR | Docker Compose | Kubernetes |
| **확장성** | 낮음 | 중간 | 높음 |
| **복잡도** | 낮음 | 중간 | 높음 |

---

## 🎯 학습 로드맵

```
1. Step 1 실습 (1-2일)
   ↓
   모놀리스의 한계 이해
   ↓
2. Step 2 실습 (3-5일)
   ↓
   MSA 핵심 패턴 습득
   ↓
3. Step 3 실습 (5-7일)
   ↓
   프로덕션 레벨 MSA 구현
```

---

## 🔧 트러블슈팅

### Kafka 연결 실패
```bash
# Kafka 컨테이너 상태 확인
docker-compose ps

# 로그 확인
docker-compose logs kafka
```

### 포트 충돌
```bash
# 사용 중인 포트 확인 (macOS)
lsof -i :8080
lsof -i :8088
lsof -i :9092

# 프로세스 종료
kill -9 <PID>
```

### Maven 빌드 실패
```bash
# 캐시 정리
mvn clean install -U
```

---

## 📝 주요 포트 정보

| 서비스 | 포트 | 설명 |
|--------|------|------|
| API Gateway | 8088 | 외부 API 진입점 |
| Order Service | 8081 | 주문 서비스 |
| Inventory Service | 8082 | 재고 서비스 |
| Delivery Service | 8083 | 배송 서비스 |
| Kafka | 9092 | 메시지 브로커 |
| Frontend | 8080 | Vue.js 개발 서버 |

---

## 🔗 참고 자료

- [MSAEz 모델링 도구](https://www.msaez.io)
- [Spring Cloud Gateway](https://spring.io/projects/spring-cloud-gateway)
- [Apache Kafka](https://kafka.apache.org/)
- [Kubernetes](https://kubernetes.io/)
- [AWS EKS](https://aws.amazon.com/eks/)

---

## 📄 라이선스

이 프로젝트는 교육 목적으로 제작되었습니다.

---

## 🤝 기여

실습 중 발견한 문제나 개선 사항은 이슈로 등록해주세요.
