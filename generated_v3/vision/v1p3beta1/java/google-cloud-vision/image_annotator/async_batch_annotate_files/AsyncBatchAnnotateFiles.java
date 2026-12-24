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

package com.google.cloud.vision.v1p3beta1;

// [START vision_v1p3beta1_imageannotator_async_batch_annotate_files]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.longrunning.OperationSnapshot;
import com.google.api.gax.rpc.StatusCode;
import com.google.cloud.vision.v1p3beta1.AsyncAnnotateFileRequest;
import com.google.cloud.vision.v1p3beta1.AsyncAnnotateFileResponse;
import com.google.cloud.vision.v1p3beta1.AsyncBatchAnnotateFilesResponse;
import com.google.cloud.vision.v1p3beta1.Feature;
import com.google.cloud.vision.v1p3beta1.GcsDestination;
import com.google.cloud.vision.v1p3beta1.GcsSource;
import com.google.cloud.vision.v1p3beta1.ImageAnnotatorClient;
import com.google.cloud.vision.v1p3beta1.InputConfig;
import com.google.cloud.vision.v1p3beta1.OperationMetadata;
import com.google.cloud.vision.v1p3beta1.OutputConfig;
import com.google.protobuf.Any;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class AsyncBatchAnnotateFiles {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String gcsSourceUri = "gs://example-bucket/input/form.pdf";
    String gcsDestinationUri = "gs://example-bucket/output/";
    asyncBatchAnnotateFiles(gcsSourceUri, gcsDestinationUri);
  }

  /**
   * Annotates a PDF file in Cloud Storage asynchronously and writes results to Cloud Storage.
   */
  public static void asyncBatchAnnotateFiles(String gcsSourceUri, String gcsDestinationUri)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (ImageAnnotatorClient client = ImageAnnotatorClient.create()) {
      GcsSource gcsSource = GcsSource.newBuilder().setUri(gcsSourceUri).build();
      InputConfig inputConfig =
          InputConfig.newBuilder()
              .setMimeType("application/pdf")
              .setGcsSource(gcsSource)
              .build();

      GcsDestination gcsDestination =
          GcsDestination.newBuilder().setUri(gcsDestinationUri).build();
      OutputConfig outputConfig =
          OutputConfig.newBuilder()
              .setBatchSize(20)
              .setGcsDestination(gcsDestination)
              .build();

      Feature feature =
          Feature.newBuilder().setType(Feature.Type.DOCUMENT_TEXT_DETECTION).build();

      AsyncAnnotateFileRequest request =
          AsyncAnnotateFileRequest.newBuilder()
              .setInputConfig(inputConfig)
              .setOutputConfig(outputConfig)
              .addFeatures(feature)
              .build();

      List<AsyncAnnotateFileRequest> requests = Collections.singletonList(request);

      OperationFuture<AsyncBatchAnnotateFilesResponse, OperationMetadata> future =
          client.asyncBatchAnnotateFilesAsync(requests);

      OperationSnapshot snapshot = future.getPollingFuture().get(180, TimeUnit.SECONDS);
      if (snapshot.getErrorCode() != null
          && snapshot.getErrorCode().getCode() != StatusCode.Code.OK) {
        throw new IllegalStateException(
            "Operation " + snapshot.getName() + " failed: " + snapshot.getErrorMessage());
      }

      Object rawResponse = snapshot.getResponse();
      if (rawResponse instanceof Any) {
        Any any = (Any) rawResponse;
        if (any.is(AsyncBatchAnnotateFilesResponse.class)) {
          AsyncBatchAnnotateFilesResponse response =
              any.unpack(AsyncBatchAnnotateFilesResponse.class);
          for (AsyncAnnotateFileResponse fileResponse : response.getResponsesList()) {
            System.out.println(
                "Output URI: " + fileResponse.getOutputConfig().getGcsDestination().getUri());
          }
        } else if (any.is(com.google.cloud.vision.v1.AsyncBatchAnnotateFilesResponse.class)) {
          com.google.cloud.vision.v1.AsyncBatchAnnotateFilesResponse response =
              any.unpack(com.google.cloud.vision.v1.AsyncBatchAnnotateFilesResponse.class);
          for (com.google.cloud.vision.v1.AsyncAnnotateFileResponse fileResponse :
              response.getResponsesList()) {
            System.out.println(
                "Output URI: " + fileResponse.getOutputConfig().getGcsDestination().getUri());
          }
        }
      } else if (rawResponse instanceof AsyncBatchAnnotateFilesResponse) {
        AsyncBatchAnnotateFilesResponse response = (AsyncBatchAnnotateFilesResponse) rawResponse;
        for (AsyncAnnotateFileResponse fileResponse : response.getResponsesList()) {
          System.out.println(
              "Output URI: " + fileResponse.getOutputConfig().getGcsDestination().getUri());
        }
      }
    }
  }
}
// [END vision_v1p3beta1_imageannotator_async_batch_annotate_files]