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

package com.google.cloud.vision.v1p4beta1;

// [START vision_v1p4beta1_imageannotator_async_batch_annotate_images]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.vision.v1p4beta1.AnnotateImageRequest;
import com.google.cloud.vision.v1p4beta1.AsyncBatchAnnotateImagesResponse;
import com.google.cloud.vision.v1p4beta1.Feature;
import com.google.cloud.vision.v1p4beta1.GcsDestination;
import com.google.cloud.vision.v1p4beta1.Image;
import com.google.cloud.vision.v1p4beta1.ImageAnnotatorClient;
import com.google.cloud.vision.v1p4beta1.ImageSource;
import com.google.cloud.vision.v1p4beta1.OperationMetadata;
import com.google.cloud.vision.v1p4beta1.OutputConfig;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class AsyncBatchAnnotateImages {

  public static void main(String[] args) throws Exception {
    String bucketName = args.length > 0 ? args[0] : "example-bucket-id";
    asyncBatchAnnotateImages(bucketName);
  }

  /**
   * Annotates images asynchronously and writes the results to a Cloud Storage bucket.
   *
   * @param bucketName the Cloud Storage bucket name for output results
   */
  public static void asyncBatchAnnotateImages(String bucketName) throws Exception {
    try (ImageAnnotatorClient client = ImageAnnotatorClient.create()) {
      // Configure the Cloud Storage destination where results are stored
      GcsDestination gcsDestination =
          GcsDestination.newBuilder().setUri("gs://" + bucketName + "/vision-output/").build();
      OutputConfig outputConfig =
          OutputConfig.newBuilder().setGcsDestination(gcsDestination).build();

      // Configure the image source and requested detection features
      ImageSource imageSource =
          ImageSource.newBuilder()
              .setImageUri("gs://cloud-samples-data/vision/label/set1/duck.jpg")
              .build();
      Image image = Image.newBuilder().setSource(imageSource).build();
      Feature feature = Feature.newBuilder().setType(Feature.Type.LABEL_DETECTION).build();
      AnnotateImageRequest request =
          AnnotateImageRequest.newBuilder().setImage(image).addFeatures(feature).build();
      List<AnnotateImageRequest> requests = Collections.singletonList(request);

      // Start the asynchronous batch annotation operation
      OperationFuture<AsyncBatchAnnotateImagesResponse, OperationMetadata> future =
          client.asyncBatchAnnotateImagesAsync(requests, outputConfig);

      // Block until the long-running operation completes
      AsyncBatchAnnotateImagesResponse response = future.get(5, TimeUnit.MINUTES);
      System.out.println(
          "Output written to: " + response.getOutputConfig().getGcsDestination().getUri());
    }
  }
}
// [END vision_v1p4beta1_imageannotator_async_batch_annotate_images]