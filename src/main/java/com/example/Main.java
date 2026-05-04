package com.example;

import io.github.cdimascio.dotenv.Dotenv;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.protocol.http.HttpService;

import java.math.BigInteger;

public class Main {

    public static void main(String[] args) throws Exception {

        Dotenv dotenv = Dotenv.load();
        String ganacheUrl    = dotenv.get("GANACHE_URL");
        String privateKey    = dotenv.get("PRIVATE_KEY_ACC0");

        Web3j web3j = Web3j.build(new HttpService(ganacheUrl));
        Credentials credentials = Credentials.create(privateKey);

        System.out.println("Connected to Ganache!");
        System.out.println("Deployer: " + credentials.getAddress());

        // 1. Contract deploy karo
        System.out.println("\n Deploying SimpleStorage contract...");
        SimpleStorage contract = SimpleStorage.deploy(web3j, credentials).send();
        System.out.println(" Contract deployed at: " + contract.getContractAddress());

        // 2. Initial value check karo
        BigInteger initial = contract.get().send();
        System.out.println("\n Initial value: " + initial);

        // 3. Value set karo - 42
        System.out.println("\n✏  Setting value to 42...");
        TransactionReceipt receipt1 = contract.set(BigInteger.valueOf(42)).send();
        System.out.println(" Tx Hash : " + receipt1.getTransactionHash());
        System.out.println(" Value   : " + contract.get().send());

        // 4. Value update karo - 999
        System.out.println("\n  Updating value to 999...");
        TransactionReceipt receipt2 = contract.set(BigInteger.valueOf(999)).send();
        System.out.println("  Tx Hash : " + receipt2.getTransactionHash());
        System.out.println(" Value   : " + contract.get().send());

        // 5. Contract reload karo address se
        System.out.println("\n Reloading contract from address...");
        SimpleStorage reloaded = SimpleStorage.load(
                contract.getContractAddress(), web3j, credentials);
        System.out.println(" Reloaded value: " + reloaded.get().send());

        web3j.shutdown();
        System.out.println("\n Successful");
    }
}
