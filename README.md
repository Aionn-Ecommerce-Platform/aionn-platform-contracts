# Aionn Platform Contracts

Versioned Protocol Buffer and gRPC contracts shared across the Aionn microservices. The repository defines service-to-service APIs and the UCP commerce contract, generates Java/gRPC stubs, and publishes the UCP contract package for the services that need it.

## What it provides

- Service-to-service Proto definitions under `proto/aionn/<domain>/v1/`:
  - `identity`: access-token verification, user roles, addresses, profiles, recipients, agent credentials, notification preferences, KYC status.
  - `catalog`: products, batch product lookup, search, pricing, rating stats, merchants, ownership checks, product attributes.
  - `inventory`: stock reserve/commit/release, availability, readiness, warehouse selection and pickup info.
  - `ordering`: cart, voucher application, checkout quote, headless order placement, order snapshots and lookup, return lookup.
  - `payment`: payment initiation, saved-card and redirect payments, sync/cancel, refunds, saved payment methods.
  - `promotion`: voucher preview/apply/release/describe, user voucher wallet, active flash sales.
  - `shipping`: shipping quotes, shipment create/cancel, shipment items, warehouse address validation.
  - `notification`: sending notifications and notification preferences.
  - `recommendation`: home recommendations, similar products, also-bought, interaction recording.
  - `chat`: merchant chat statistics.
- UCP commerce contract in `proto/aionn/ucp/commerce/v1/ucp_commerce.proto`: the `UcpCommerceService` used by the UCP adapter for catalog search/find/lookup, pricing, cart and voucher operations, checkout quoting, headless order placement, saved-card/redirect payment initiation and sync, order lookup, address resolution, buyer/agent authentication, and role checks.
- Generated Java and gRPC stubs for every contract, with stub tests that verify generated messages and service descriptors are usable.
- Publishable artifact `com.aionn.ucp:ucp-commerce-contracts:0.1.0` (sources jar included), consumed by `aionn-ucp` and `ordering-service`.

## Repository layout

- `proto/aionn/<domain>/v1/*.proto`: internal service contracts.
- `proto/aionn/ucp/commerce/v1/ucp_commerce.proto`: UCP commerce contract.
- `ucp-commerce-contracts/`: Gradle subproject that builds, tests, and publishes `ucp-commerce-contracts`.
- `buf.yaml`: Buf module configuration (`STANDARD` lint and `FILE` breaking rules).
- `.github/workflows/ci.yml`: Buf lint, Buf breaking check on pull requests, and Gradle stub build.
- `.github/workflows/publish-packages.yml`: publishes `ucp-commerce-contracts` to GitHub Packages on changes to the UCP contract on `main`, or via manual dispatch.

## Build and validate

Requires Java 21.

```bash
./gradlew build
buf lint
buf breaking --against '.git#branch=main'
```

The Gradle build runs `protoc` and the gRPC Java plugin from dependencies declared in `build.gradle` and `ucp-commerce-contracts/build.gradle`. `ContractStubTest` and `UcpCommerceContractStubTest` check the generated stubs.

## Publishing and consuming

Publish the UCP commerce contract to GitHub Packages (CI does this automatically on relevant `main` changes):

```bash
export GITHUB_ACTOR=<github-user>
export GITHUB_TOKEN=<token-with-packages-write>
./gradlew :ucp-commerce-contracts:publish --no-daemon
```

Publish locally for development:

```bash
./gradlew :ucp-commerce-contracts:publishToMavenLocal
```

Consumers resolve `com.aionn.ucp:ucp-commerce-contracts:0.1.0` from GitHub Packages (needs `read:packages`) or from `mavenLocal()` when using a local publish.

## Contract compatibility

- Proto packages are versioned (`v1`); breaking changes require a new contract version rather than editing existing field numbers or removing fields.
- Pull requests run `buf breaking --against '.git#branch=main'` with `FILE` breaking rules.
- Keep `ucp-commerce-contracts` aligned with the `aionn-ucp` and `ordering-service` gRPC clients when changing the UCP contract, and update the published version explicitly when consumers need the new artifact.
