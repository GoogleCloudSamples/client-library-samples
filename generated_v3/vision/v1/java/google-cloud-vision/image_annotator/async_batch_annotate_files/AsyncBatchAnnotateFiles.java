// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.vision.v1;

// [START vision_v1_imageannotator_async_batch_annotate_files]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.vision.v1.AsyncAnnotateFileRequest;
import com.google.cloud.vision.v1.AsyncAnnotateFileResponse;
import com.google.cloud.vision.v1.AsyncBatchAnnotateFilesResponse;
import com.google.cloud.vision.v1.Feature;
import com.google.cloud.vision.v1.GcsDestination;
import com.google.cloud.vision.v1.GcsSource;
import com.google.cloud.vision.v1.ImageAnnotatorClient;
import com.google.cloud.vision.v1.InputConfig;
import com.google.cloud.vision.v1.OperationMetadata;
import com.google.cloud.vision.v1.OutputConfig;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class AsyncBatchAnnotateFiles {

  public static void main(String[] args) throws Exception {
    String bucketName = args.length > 0 ? args[0] : "example-bucket";
    asyncBatchAnnotateFiles(bucketName);
  }

  /**
   * Performs asynchronous document text detection on a PDF file in Cloud Storage.
   *
   * @param bucketName Cloud Storage bucket containing the input PDF and receiving output JSON.
   */
  public static void asyncBatchAnnotateFiles(String bucketName)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (ImageAnnotatorClient client = ImageAnnotatorClient.create()) {
      GcsSource gcsSource =
          GcsSource.newBuilder()
              .setUri(String.format("gs://%s/invoice.pdf", bucketName))
              .build();
      InputConfig inputConfig =
          InputConfig.newBuilder()
              .setGcsSource(gcsSource)
              .setMimeType("application/pdf")
              .build();

      Feature feature =
          Feature.newBuilder()
              .setType(Feature.Type.DOCUMENT_TEXT_DETECTION)
              .build();

      GcsDestination gcsDestination =
          GcsDestination.newBuilder()
              .setUri(String.format("gs://%s/results/", bucketName))
              .build();
      OutputConfig outputConfig =
          OutputConfig.newBuilder()
              .setGcsDestination(gcsDestination)
              .build();

      AsyncAnnotateFileRequest request =
          AsyncAnnotateFileRequest.newBuilder()
              .setInputConfig(inputConfig)
              .addFeatures(feature)
              .setOutputConfig(outputConfig)
              .build();
      List<AsyncAnnotateFileRequest> requests = Collections.singletonList(request);

      // AsyncBatchAnnotateFiles initiates a long-running operation.
      OperationFuture<AsyncBatchAnnotateFilesResponse, OperationMetadata> future =
          client.asyncBatchAnnotateFilesAsync(requests);

      AsyncBatchAnnotateFilesResponse response = future.get(180, TimeUnit.SECONDS);
      for (AsyncAnnotateFileResponse fileResponse : response.getResponsesList()) {
        System.out.printf(
            "Output written to Cloud Storage location: %s%n",
            fileResponse.getOutputConfig().getGcsDestination().getUri());
      }
    }
  }
}
// [END vision_v1_imageannotator_async_batch_annotate_files]