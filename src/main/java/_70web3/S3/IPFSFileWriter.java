/*
 * Released under MIT License
 *
 * Copyright (©) 2023 Daniel Senften
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights to
 * use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies
 * of the Software, and to permit persons to whom the Software is furnished to
 * do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES
 * OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NON INFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT
 * HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY,
 * WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
 * FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE
 * OR OTHER DEALINGS IN THE SOFTWARE.
 */

package _70web3.S3;import io.ipfs.api.IPFS;
import io.ipfs.api.NamedStreamable;
import io.ipfs.api.MerkleNode;
import io.ipfs.multihash.Multihash;

import java.io.IOException;

public class IPFSFileWriter {

    private final IPFS ipfs;

    public IPFSFileWriter() {
        ipfs = new IPFS("/ip4/127.0.0.1/tcp/5002"); // Corrected IPFS endpoint
    }

    public Multihash writeFileToIPFS(String fileName, byte[] fileContent) throws IOException {
        NamedStreamable.ByteArrayWrapper file = new NamedStreamable.ByteArrayWrapper(fileName, fileContent);
        MerkleNode node = ipfs.add(file).get(0);
        return node.hash;
    }

    public static void main(String[] args) {
        IPFSFileWriter fileWriter = new IPFSFileWriter();

        try {
            // Example usage: write a text file to IPFS
            String fileName = "example.txt";
            byte[] fileContent = "Hello, IPFS!".getBytes();
            Multihash hash = fileWriter.writeFileToIPFS(fileName, fileContent);
            System.out.println("File uploaded to IPFS with hash: " + hash);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
