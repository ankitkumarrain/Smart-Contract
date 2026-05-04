package com.example;

import org.web3j.abi.TypeReference;
import org.web3j.abi.datatypes.Function;
import org.web3j.abi.datatypes.Type;
import org.web3j.abi.datatypes.generated.Uint256;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.RemoteCall;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.tx.Contract;
import org.web3j.tx.gas.ContractGasProvider;
import org.web3j.tx.gas.DefaultGasProvider;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collections;

public class SimpleStorage extends Contract {

    private static final String BINARY = "6080604052348015600e575f5ffd5b506101298061001c5f395ff3fe6080604052348015600e575f5ffd5b50600436106030575f3560e01c806360fe47b11460345780636d4ce63c14604c575b5f5ffd5b604a60048036038101906046919060a9565b6066565b005b6052606f565b604051605d919060dc565b60405180910390f35b805f8190555050565b5f5f54905090565b5f5ffd5b5f819050919050565b608b81607b565b81146094575f5ffd5b50565b5f8135905060a3816084565b92915050565b5f6020828403121560bb5760ba6077565b5b5f60c6848285016097565b91505092915050565b60d681607b565b82525050565b5f60208201905060ed5f83018460cf565b9291505056fea2646970667358221220a6a94ff4e69b602d33dfc23eaf493f02b0ff5f78b8495b7b34d4758fb9c2bbfa64736f6c63430008230033";

    protected SimpleStorage(String contractAddress, Web3j web3j,
                             Credentials credentials,
                             ContractGasProvider gasProvider) {
        super(BINARY, contractAddress, web3j, credentials, gasProvider);
    }

    public static RemoteCall<SimpleStorage> deploy(
            Web3j web3j, Credentials credentials) {
        return deployRemoteCall(
                SimpleStorage.class,
                web3j,
                credentials,
                new DefaultGasProvider(),
                BINARY,
                ""
        );
    }

    public static SimpleStorage load(
            String contractAddress, Web3j web3j, Credentials credentials) {
        return new SimpleStorage(
                contractAddress, web3j, credentials, new DefaultGasProvider());
    }

    public RemoteCall<TransactionReceipt> set(BigInteger value) {
        Function function = new Function(
                "set",
                Arrays.<Type>asList(new Uint256(value)),
                Collections.emptyList()
        );
        return executeRemoteCallTransaction(function);
    }

    public RemoteCall<BigInteger> get() {
        Function function = new Function(
                "get",
                Collections.emptyList(),
                Arrays.<TypeReference<?>>asList(new TypeReference<Uint256>() {})
        );
        return executeRemoteCallSingleValueReturn(function, BigInteger.class);
    }
}
