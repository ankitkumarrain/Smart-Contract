# Smart Contract Java

A Java project using **web3j** to deploy and interact with a Solidity smart contract on a local Ethereum blockchain.

## Features
- Deploy a Solidity smart contract using web3j Java wrapper
- Write data to blockchain via set(uint256)
- Read data from blockchain via get()
- Reload an already-deployed contract from its address
- Inspect transaction receipts and hashes
- Secure config using .env file

## Tech Stack
- Java 11
- web3j 4.12.3
- Maven
- Solidity 0.8.0
- solcjs (Solidity compiler)
- Ganache (local Ethereum testnet)
- dotenv-java (secure key management)

## Setup

### 1. Install Ganache
npm install -g ganache
ganache --port 8545

### 2. Create .env file
GANACHE_URL=http://127.0.0.1:8545
PRIVATE_KEY_ACC0=your_ganache_private_key
ADDRESS_ACC1=your_ganache_account_address

### 3. Run
mvn compile
mvn exec:java

## What it demonstrates
- web3j Contract wrapper pattern using Contract base class
- Compiling Solidity to bytecode using solcjs
- Deploying contracts via deployRemoteCall
- State-changing transactions and view calls
- Loading existing deployed contracts by address
- Secure private key management using .env
