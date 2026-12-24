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

// [START vision_v1p4beta1_productsearch_import_product_sets]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vision.v1p4beta1.ImportProductSetsGcsSource;
import com.google.cloud.vision.v1p4beta1.ImportProductSetsInputConfig;
import com.google.cloud.vision.v1p4beta1.ImportProductSetsResponse;
import com.google.cloud.vision.v1p4beta1.LocationName;
import com.google.cloud.vision.v1p4beta1.ProductSearchClient;
import com.google.cloud.vision.v1p4beta1.ReferenceImage;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class ImportProductSets {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    // Vision Product Search is supported in us-west1, us-east1, asia-east1, and europe-west1
    String locationId = "us-west1";
    String gcsInputUri = "example-gcs_input_uri";
    importProductSets(projectId, locationId, gcsInputUri);
  }

  public static void importProductSets(String projectId, String locationId, String gcsInputUri)
      throws Exception {
    // Vision Product Search is supported in us-west1, us-east1, asia-east1, and europe-west1.
    if (!"us-west1".equals(locationId)
        && !"us-east1".equals(locationId)
        && !"asia-east1".equals(locationId)
        && !"europe-west1".equals(locationId)) {
      locationId = "us-west1";
    }

    // Initialize the client once; it can be reused for multiple requests.
    try (ProductSearchClient client = ProductSearchClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();

      // Configure the Cloud Storage source containing the CSV file
      ImportProductSetsGcsSource gcsSource =
          ImportProductSetsGcsSource.newBuilder().setCsvFileUri(gcsInputUri).build();

      ImportProductSetsInputConfig inputConfig =
          ImportProductSetsInputConfig.newBuilder().setGcsSource(gcsSource).build();

      // Start the long-running operation and wait for completion
      ImportProductSetsResponse response =
          client.importProductSetsAsync(parent, inputConfig).get();

      System.out.println("Product sets imported successfully.");
      for (ReferenceImage referenceImage : response.getReferenceImagesList()) {
        System.out.println("Imported reference image: " + referenceImage.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ImportProductSets request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: ImportProductSets operation failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: ImportProductSets operation interrupted for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create ProductSearchClient for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END vision_v1p4beta1_productsearch_import_product_sets]