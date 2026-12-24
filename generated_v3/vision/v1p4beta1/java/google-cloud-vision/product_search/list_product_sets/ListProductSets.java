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

// [START vision_v1p4beta1_productsearch_productsets_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vision.v1p4beta1.LocationName;
import com.google.cloud.vision.v1p4beta1.ProductSearchClient;
import com.google.cloud.vision.v1p4beta1.ProductSet;
import java.io.IOException;

public class ListProductSets {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listProductSets(projectId, locationId);
  }

  public static void listProductSets(String projectId, String locationId) throws Exception {
    try (ProductSearchClient client = ProductSearchClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();

      for (ProductSet productSet : client.listProductSets(parent).iterateAll()) {
        System.out.println("Product set name: " + productSet.getName());
        System.out.println("Product set display name: " + productSet.getDisplayName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListProductSets request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END vision_v1p4beta1_productsearch_productsets_list]