# aionn-platform-contracts

Wire contracts (proto3 + event schema/docs) cho Aionn microservices. Không chứa runtime logic; tách khỏi ionn-platform-shared.

## Trạng thái
- Scaffold Phase 1: \uf.yaml\ (lint STANDARD, breaking FILE), proto mẫu \identity/v1\, \catalog/v1\; Gradle protobuf plugin generate Java/gRPC stubs + test.
- Các domain còn lại và event schema sẽ bổ sung theo mục 2.6 / 5.2 của migration plan.

## Chạy local
`ash
./gradlew build
buf lint
buf breaking --against '.git#branch=main'
`

## CI
- \uf-lint\: \uf lint\
- \uf-breaking\: \uf breaking\ so với \main\ (bỏ qua nếu chưa có commit cha)
- \uild-stubs\: \./gradlew build\
- Không có CD/deploy; publish artifact thủ công qua \workflow_dispatch\ khi cần.