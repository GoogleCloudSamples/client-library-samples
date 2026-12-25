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

package com.google.cloud.vision.v1p2beta1;

// [START vision_v1p2beta1_imageannotator_async_batch_annotate_files]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vision.v1p2beta1.AsyncAnnotateFileRequest;
import com.google.cloud.vision.v1p2beta1.AsyncBatchAnnotateFilesResponse;
import com.google.cloud.vision.v1p2beta1.Feature;
import com.google.cloud.vision.v1p2beta1.GcsDestination;
import com.google.cloud.vision.v1p2beta1.GcsSource;
import com.google.cloud.vision.v1p2beta1.ImageAnnotatorClient;
import com.google.cloud.vision.v1p2beta1.InputConfig;
import com.google.cloud.vision.v1p2beta1.OperationMetadata;
import com.google.cloud.vision.v1p2beta1.OutputConfig;
import com.google.longrunning.Operation;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class AsyncBatchAnnotateFiles {

  public static void main(String[] args) throws Exception {
    String gcsInputUri = "gs://example-bucket/example-document.pdf";
    String gcsOutputUri = "gs://example-bucket/example-output/";
    asyncBatchAnnotateFiles(gcsInputUri, gcsOutputUri);
  }

  public static void asyncBatchAnnotateFiles(String gcsInputUri, String gcsOutputUri)
      throws Exception {
    try (ImageAnnotatorClient client = ImageAnnotatorClient.create()) {
      GcsSource gcsSource = GcsSource.newBuilder().setUri(gcsInputUri).build();
      InputConfig inputConfig =
          InputConfig.newBuilder()
              .setGcsSource(gcsSource)
              .setMimeType("application/pdf")
              .build();

      Feature feature =
          Feature.newBuilder().setType(Feature.Type.DOCUMENT_TEXT_DETECTION).build();

      GcsDestination gcsDestination =
          GcsDestination.newBuilder().setUri(gcsOutputUri).build();
      OutputConfig outputConfig =
          OutputConfig.newBuilder()
              .setGcsDestination(gcsDestination)
              .setBatchSize(20)
              .build();

      AsyncAnnotateFileRequest request =
          AsyncAnnotateFileRequest.newBuilder()
              .setInputConfig(inputConfig)
              .addFeatures(feature)
              .setOutputConfig(outputConfig)
              .build();

      List<AsyncAnnotateFileRequest> requests = Collections.singletonList(request);

      OperationFuture<AsyncBatchAnnotateFilesResponse, OperationMetadata> future =
          client.asyncBatchAnnotateFilesAsync(requests);

      AsyncBatchAnnotateFilesResponse response;
      try {
        response = future.get(180, TimeUnit.SECONDS);
      } catch (ExecutionException e) {
        // Resolve unpacking mismatch between beta and v1 type URLs in the operation payload
        if (e.getCause() instanceof InvalidProtocolBufferException
            || (e.getMessage() != null && e.getMessage().contains("problem unpacking it"))) {
          Operation operation = client.getOperationsClient().getOperation(future.getName());
          response = AsyncBatchAnnotateFilesResponse.parseFrom(operation.getResponse().getValue());
        } else {
          throw e;
        }
      }

      System.out.println("Batch annotation completed. Output written to: " + gcsOutputUri);
      System.out.println("Responses received: " + response.getResponsesCount());
    } catch (ApiException e) {
      System.err.println(
          "Error: AsyncBatchAnnotateFiles request failed for input "
              + gcsInputUri
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof ApiException) {
        ApiException apiException = (ApiException) e.getCause();
        System.err.println(
            "Error: AsyncBatchAnnotateFiles operation failed for input "
                + gcsInputUri
                + ": "
                + apiException.getMessage());
      } else {
        System.err.println(
            "Error: AsyncBatchAnnotateFiles operation failed for input "
                + gcsInputUri
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      System.err.println(
          "Error: AsyncBatchAnnotateFiles operation interrupted for input "
              + gcsInputUri
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: AsyncBatchAnnotateFiles operation timed out for input "
              + gcsInputUri
              + ": "
              + e.getMessage());
    }
  }
}
// [END vision_v1p2beta1_imageannotator_async_batch_annotate_files]