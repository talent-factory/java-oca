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

import org.apache.http.HttpStatus;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.s3.AmazonS3;

@SuppressWarnings("unused")
public class AWSS3ObjectUtils {

    private final AmazonS3 s3Client;

    public AWSS3ObjectUtils(AmazonS3 s3client) {
        this.s3Client = s3client;
    }

    public boolean doesObjectExistByDefaultMethod(String bucket, String key) {
        return s3Client.doesObjectExist(bucket, key);
    }

    public boolean doesObjectExistByListObjects(String bucket, String key) {
        return s3Client.listObjects(bucket)
                .getObjectSummaries()
                .stream()
                .anyMatch(s3ObjectSummary -> s3ObjectSummary.getKey().equals(key));
    }

    public boolean doesObjectExistByMetaData(String bucket, String key) {
        try {
            s3Client.getObjectMetadata(bucket, key);
            return true;
        } catch (AmazonServiceException e) {
            if (e.getStatusCode() == HttpStatus.SC_NOT_FOUND) {
                return false;
            } else {
                throw e;
            }
        }
    }
}
