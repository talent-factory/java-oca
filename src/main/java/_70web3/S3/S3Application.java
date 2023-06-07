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

package _70web3.S3;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.client.builder.AwsClientBuilder;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.model.*;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;

public class S3Application {

    private static final AWSCredentials credentials;
    private static String bucketName;

    static {
        //put your accesskey and secretkey here
        credentials = new BasicAWSCredentials(
                "0DE07FC0A2A61FCFD383",
                "FQWDQYbVRxROVqWd2k8nLmPszSkwDcwz3lqaTKG2"
        );
    }

    public static void main(String[] args) throws IOException {

        //set-up the client
        AmazonS3 s3client = AmazonS3ClientBuilder
                .standard()
                .withCredentials(new AWSStaticCredentialsProvider(credentials))
                .withEndpointConfiguration(new AwsClientBuilder.EndpointConfiguration("https://s3.filebase.com", "us-east-1"))
                .build();

        AWSS3Service awsService = new AWSS3Service(s3client);

        bucketName = "baeldung-bucket";

        //creating a bucket
        if (awsService.doesBucketExist(bucketName)) {
            System.out.println("Bucket name is not available. Try again with a different Bucket name.");
            return;
        }
        awsService.createBucket(bucketName);

        //list all the buckets
        for (Bucket s : awsService.listBuckets()) {
            System.out.println(s.getName());
        }

        //deleting bucket
        // awsService.deleteBucket("baeldung-bucket-test2");

        //uploading object
        String dir = "/Users/daniel/GitRepository/java-oca/src/main/java/_70web3/S3/";
        awsService.putObject(
                bucketName,
                "Document/hello.txt",
                new File(dir + "package-info.java")
        );

        //listing objects
        ObjectListing objectListing = awsService.listObjects(bucketName);
        for (S3ObjectSummary os : objectListing.getObjectSummaries()) {
            System.out.println(os.getKey());
        }

        //downloading an object
        S3Object s3object = awsService.getObject(bucketName, "Document/hello.txt");
        S3ObjectInputStream inputStream = s3object.getObjectContent();
        FileUtils.copyInputStreamToFile(inputStream, new File("/tmp/hello.txt"));

        //copying an object
        awsService.copyObject(
                "baeldung-bucket",
                "picture/pic.png",
                "baeldung-bucket2",
                "Document/picture.png"
        );

        //deleting an object
        awsService.deleteObject(bucketName, "Document/hello.txt");

        //deleting multiple objects
        String[] objkeyArr = {
                "Document/hello2.txt",
                "Document/picture.png"
        };

        DeleteObjectsRequest delObjReq = new DeleteObjectsRequest("baeldung-bucket")
                .withKeys(objkeyArr);
        awsService.deleteObjects(delObjReq);
    }
}
