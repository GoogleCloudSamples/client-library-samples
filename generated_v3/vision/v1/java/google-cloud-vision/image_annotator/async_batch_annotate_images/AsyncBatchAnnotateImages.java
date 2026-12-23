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

// [START vision_v1_imageannotator_async_batch_annotate_images]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vision.v1.AnnotateImageRequest;
import com.google.cloud.vision.v1.AsyncBatchAnnotateImagesResponse;
import com.google.cloud.vision.v1.Feature;
import com.google.cloud.vision.v1.GcsDestination;
import com.google.cloud.vision.v1.Image;
import com.google.cloud.vision.v1.ImageAnnotatorClient;
import com.google.cloud.vision.v1.ImageSource;
import com.google.cloud.vision.v1.OutputConfig;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class AsyncBatchAnnotateImages {

  public static void main(String[] args) throws Exception {
    String gcsInputUri = "gs://example-bucket/example-image.jpg";
    String gcsOutputUri = "gs://example-bucket/output/";
    asyncBatchAnnotateImages(gcsInputUri, gcsOutputUri);
  }

  public static void asyncBatchAnnotateImages(String gcsInputUri, String gcsOutputUri)
      throws Exception {
    try (ImageAnnotatorClient client = ImageAnnotatorClient.create()) {
      Feature feature =
          Feature.newBuilder()
              .setType(Feature.Type.LABEL_DETECTION)
              .setMaxResults(5)
              .build();

      ImageSource imageSource = ImageSource.newBuilder().setImageUri(gcsInputUri).build();
      Image image = Image.newBuilder().setSource(imageSource).build();

      AnnotateImageRequest annotateImageRequest =
          AnnotateImageRequest.newBuilder()
              .addFeatures(feature)
              .setImage(image)
              .build();
      List<AnnotateImageRequest> requests = Collections.singletonList(annotateImageRequest);

      GcsDestination gcsDestination =
          GcsDestination.newBuilder().setUri(gcsOutputUri).build();
      OutputConfig outputConfig =
          OutputConfig.newBuilder()
              .setGcsDestination(gcsDestination)
              .setBatchSize(20)
              .build();

      AsyncBatchAnnotateImagesResponse response =
          client.asyncBatchAnnotateImagesAsync(requests, outputConfig).get();

      System.out.println(
          "Batch annotation completed. Output written to: "
              + response.getOutputConfig().getGcsDestination().getUri());
    } catch (ApiException e) {
      System.err.println(
          "Error: AsyncBatchAnnotateImages request failed for input URI "
              + gcsInputUri
              + ": "
              + e.getMessage());
    } catch (InterruptedException | ExecutionException e) {
      System.err.println(
          "Error: AsyncBatchAnnotateImages operation failed for input URI "
              + gcsInputUri
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create ImageAnnotatorClient: " + e.getMessage());
    }
  }
}
// [END vision_v1_imageannotator_async_batch_annotate_images]