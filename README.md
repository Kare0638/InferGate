# InferGate
Enterprise-grade LLM Gateway bridging Spring Cloud &amp; vLLM. Features distributed rate-limiting (Redis), SSE streaming, unified auth, and Kubernetes auto-scaling.

# InferGate: Enterprise AI Model Gateway

![Build Status](https://img.shields.io/github/actions/workflow/status/YourUsername/InferGate/java-ci.yml?style=flat-square)
![License](https://img.shields.io/badge/license-Apache%202.0-blue?style=flat-square)
![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-green?style=flat-square)
![vLLM](https://img.shields.io/badge/Infra-vLLM-blueviolet?style=flat-square)
![Kubernetes](https://img.shields.io/badge/Orchestration-Kubernetes-326ce5?style=flat-square)

> **A high-performance, cloud-native API Gateway designed to unify enterprise access to Large Language Models (LLMs).** > Bridging the gap between robust Java microservices architectures and high-throughput Python AI inference engines.

---

## 📖 Introduction

**InferGate** is an infrastructure-first solution that solves the "Model Sprawl" problem in enterprise environments. Instead of allowing microservices to call OpenAI or local models directly, InferGate acts as a centralized control plane providing authentication, rate-limiting, and observability.

It leverages **Spring Cloud Gateway (Netty)** for non-blocking I/O in the control plane and orchestrates **vLLM** containers for high-throughput token generation in the data plane.

## 🏗 System Architecture

```mermaid
graph TD
    User[Client / Microservices] -->|HTTPS / SSE| LB[Load Balancer]
    LB --> Gateway[<b>InferGate Control Plane</b><br/>Spring Cloud Gateway]
    
    subgraph "Control Plane (Java)"
        Gateway -->|Auth Check| Oauth[OAuth2 / JWT]
        Gateway -->|Rate Limit| Redis[(Redis<br/>Token Bucket)]
    end
    
    Gateway -->|gRPC / REST| InferenceCluster
    
    subgraph "Data Plane (Python/GPU)"
        InferenceCluster[<b>Model Serving Mesh</b>]
        InferenceCluster -->|Llama-3-8B| vLLM1[vLLM Container 1]
        InferenceCluster -->|DeepSeek-Coder| vLLM2[vLLM Container 2]
    end
    
    subgraph "Observability"
        Gateway -.->|Metrics| Prom[Prometheus]
        vLLM1 -.->|GPU Stats| Prom
        Prom --> Grafana[Grafana Dashboard]
    end
